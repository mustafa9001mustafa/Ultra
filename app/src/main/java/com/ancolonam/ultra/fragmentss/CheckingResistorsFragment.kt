package com.ancolonam.ultra.view

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.FragmentCheckingResistorsBinding
import java.math.BigDecimal
import java.math.RoundingMode

class CheckingResistorsFragment : Fragment() {

    private var _binding: FragmentCheckingResistorsBinding? = null
    private val binding get() = _binding!!

    private data class ColorBand(
        val nameEn: String,
        val nameAr: String,
        val colorHex: String,
        val isDarkText: Boolean,
        val digit: Int? = null,
        val multiplier: Double? = null,
        val tolerance: String? = null,
        val tc: Int? = null
    )

    private val allBands = listOf(
        ColorBand("Black", "أسود", "#111111", false, digit = 0, multiplier = 1.0, tc = 250),
        ColorBand("Brown", "بني", "#6D4C41", false, digit = 1, multiplier = 10.0, tolerance = "± 1%", tc = 100),
        ColorBand("Red", "أحمر", "#E53935", false, digit = 2, multiplier = 100.0, tolerance = "± 2%", tc = 50),
        ColorBand("Orange", "برتقالي", "#FB8C00", true, digit = 3, multiplier = 1_000.0, tc = 15),
        ColorBand("Yellow", "أصفر", "#FDD835", true, digit = 4, multiplier = 10_000.0, tc = 25),
        ColorBand("Green", "أخضر", "#43A047", true, digit = 5, multiplier = 100_000.0, tolerance = "± 0.5%", tc = 20),
        ColorBand("Blue", "أزرق", "#1E88E5", false, digit = 6, multiplier = 1_000_000.0, tolerance = "± 0.25%", tc = 10),
        ColorBand("Violet", "بنفسجي", "#8E24AA", false, digit = 7, multiplier = 10_000_000.0, tolerance = "± 0.1%", tc = 5),
        ColorBand("Grey", "رمادي", "#757575", false, digit = 8, multiplier = 100_000_000.0, tolerance = "± 0.05%", tc = 1),
        ColorBand("White", "أبيض", "#FFFFFF", true, digit = 9, multiplier = 1_000_000_000.0),
        ColorBand("Gold", "ذهبي", "#D4AF37", true, multiplier = 0.1, tolerance = "± 5%"),
        ColorBand("Silver", "فضي", "#C0C0C0", true, multiplier = 0.01, tolerance = "± 10%")
    )

    private var bandCount = 4
    private var selectedBand1 = allBands[1] // Brown (1)
    private var selectedBand2 = allBands[0] // Black (0)
    private var selectedBand3 = allBands[0] // Black (0)
    private var selectedMul = allBands[2]   // Red (x100)
    private var selectedTol = allBands[10]  // Gold (±5%)
    private var selectedTC = allBands[1]    // Brown (100 ppm)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCheckingResistorsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupBandCountSelector()
        setupColorPickers()
        updateUI()
        calculateAndDisplay()

        binding.btnCalculate.setOnClickListener {
            calculateAndDisplay()
        }

        binding.toolbar.setNavigationIcon(R.drawable.outline_chevron_forward_24)
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().finish()
        }
    }

    private fun setupBandCountSelector() {
        val buttons = listOf(
            3 to binding.btn3Bands,
            4 to binding.btn4Bands,
            5 to binding.btn5Bands,
            6 to binding.btn6Bands
        )

        buttons.forEach { (count, button) ->
            button.setOnClickListener {
                bandCount = count
                buttons.forEach { (c, btn) ->
                    if (c == bandCount) {
                        btn.setBackgroundResource(R.drawable.bg_band_selector)
                        btn.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.accent_yellow)
                        btn.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_dark))
                    } else {
                        btn.background = null
                        btn.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_white))
                    }
                }
                updateUI()
            }
        }
    }

    private fun setupColorPickers() {
        val digitBands = allBands.filter { it.digit != null }
        val mulBands = allBands.filter { it.multiplier != null }
        val tolBands = allBands.filter { it.tolerance != null }
        val tcBands = allBands.filter { it.tc != null }

        binding.rowBand1.setOnClickListener {
            // اللون الأول لا يمكن أن يكون أسود (0) في المقاومات القياسية
            showColorDialog(getString(R.string.band_1), digitBands.filter { it.digit != 0 }) {
                selectedBand1 = it
                updateUI()
            }
        }

        binding.rowBand2.setOnClickListener {
            showColorDialog(getString(R.string.band_2), digitBands) {
                selectedBand2 = it
                updateUI()
            }
        }

        binding.rowBand3.setOnClickListener {
            showColorDialog(getString(R.string.band_3), digitBands) {
                selectedBand3 = it
                updateUI()
            }
        }

        binding.rowMultiplier.setOnClickListener {
            showColorDialog(getString(R.string.multiplier), mulBands) {
                selectedMul = it
                updateUI()
            }
        }

        binding.rowTolerance.setOnClickListener {
            showColorDialog(getString(R.string.tolerance), tolBands) {
                selectedTol = it
                updateUI()
            }
        }

        binding.rowTC.setOnClickListener {
            showColorDialog(getString(R.string.temp_coeff), tcBands) {
                selectedTC = it
                updateUI()
            }
        }
    }

    private fun showColorDialog(title: String, options: List<ColorBand>, onSelect: (ColorBand) -> Unit) {
        val isArabic = resources.configuration.locales[0].language == "ar"
        val labels = options.map { band ->
            val name = if (isArabic) band.nameAr else band.nameEn
            val detail = when {
                title == getString(R.string.multiplier) -> formatMultiplier(band.multiplier ?: 1.0)
                title == getString(R.string.tolerance) -> band.tolerance ?: ""
                title == getString(R.string.temp_coeff) -> "${band.tc} ppm/°C"
                else -> "${band.digit}"
            }
            "$name  ($detail)"
        }.toTypedArray()

        AlertDialog.Builder(requireContext())
            .setTitle(title)
            .setItems(labels) { _, index ->
                onSelect(options[index])
            }
            .show()
    }

    private fun updateUI() {
        val isArabic = resources.configuration.locales[0].language == "ar"

        // إظهار وإخفاء الصفوف والحلقات حسب عدد الألوان
        binding.rowBand3.visibility = if (bandCount >= 5) View.VISIBLE else View.GONE
        binding.bandView3.visibility = if (bandCount >= 5) View.VISIBLE else View.GONE

        binding.rowTolerance.visibility = if (bandCount >= 4) View.VISIBLE else View.GONE
        binding.bandViewTol.visibility = if (bandCount >= 4) View.VISIBLE else View.GONE

        binding.rowTC.visibility = if (bandCount == 6) View.VISIBLE else View.GONE
        binding.bandViewTC.visibility = if (bandCount == 6) View.VISIBLE else View.GONE

        // تحديث ألوان المقاومة المرسومة والأزرار
        applyBandStyle(binding.tvBand1Value, binding.bandView1, selectedBand1, "${selectedBand1.digit} (${if (isArabic) selectedBand1.nameAr else selectedBand1.nameEn})")
        applyBandStyle(binding.tvBand2Value, binding.bandView2, selectedBand2, "${selectedBand2.digit} (${if (isArabic) selectedBand2.nameAr else selectedBand2.nameEn})")
        applyBandStyle(binding.tvBand3Value, binding.bandView3, selectedBand3, "${selectedBand3.digit} (${if (isArabic) selectedBand3.nameAr else selectedBand3.nameEn})")
        applyBandStyle(binding.tvMultiplierValue, binding.bandViewMul, selectedMul, formatMultiplier(selectedMul.multiplier ?: 1.0))
        applyBandStyle(binding.tvToleranceValue, binding.bandViewTol, selectedTol, selectedTol.tolerance ?: "± 5%")
        applyBandStyle(binding.tvTCValue, binding.bandViewTC, selectedTC, "${selectedTC.tc} ppm/°C")
    }

    private fun applyBandStyle(badgeView: TextView, stripeView: View, band: ColorBand, label: String) {
        val parsedColor = Color.parseColor(band.colorHex)
        badgeView.setBackgroundColor(parsedColor)
        badgeView.setTextColor(if (band.isDarkText) Color.BLACK else Color.WHITE)
        badgeView.text = label
        stripeView.setBackgroundColor(parsedColor)
    }

    private fun calculateAndDisplay() {
        val d1 = selectedBand1.digit ?: 0
        val d2 = selectedBand2.digit ?: 0
        val d3 = selectedBand3.digit ?: 0
        val mul = BigDecimal.valueOf(selectedMul.multiplier ?: 1.0)

        val baseValue = if (bandCount >= 5) {
            BigDecimal.valueOf((d1 * 100 + d2 * 10 + d3).toLong())
        } else {
            BigDecimal.valueOf((d1 * 10 + d2).toLong())
        }

        val totalOhms = baseValue.multiply(mul)
        val formattedResistance = formatOhms(totalOhms)

        val resultText = when (bandCount) {
            3 -> "$formattedResistance ± 20%"
            4, 5 -> "$formattedResistance ${selectedTol.tolerance}"
            6 -> "$formattedResistance ${selectedTol.tolerance} @${selectedTC.tc} ppm/°C"
            else -> formattedResistance
        }

        binding.tvResistorResult.text = resultText
    }

    private fun formatOhms(ohms: BigDecimal): String {
        val giga = BigDecimal("1000000000")
        val mega = BigDecimal("1000000")
        val kilo = BigDecimal("1000")

        return when {
            ohms >= giga -> "${ohms.divide(giga, 2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()} GΩ"
            ohms >= mega -> "${ohms.divide(mega, 2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()} MΩ"
            ohms >= kilo -> "${ohms.divide(kilo, 2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()} KΩ"
            else -> "${ohms.setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()} Ω"
        }
    }

    private fun formatMultiplier(mul: Double): String {
        return when (mul) {
            1.0 -> "×1 Ω"
            10.0 -> "×10 Ω"
            100.0 -> "×100 Ω"
            1_000.0 -> "×1 KΩ"
            10_000.0 -> "×10 KΩ"
            100_000.0 -> "×100 KΩ"
            1_000_000.0 -> "×1 MΩ"
            10_000_000.0 -> "×10 MΩ"
            100_000_000.0 -> "×100 MΩ"
            1_000_000_000.0 -> "×1 GΩ"
            0.1 -> "×0.1 Ω"
            0.01 -> "×0.01 Ω"
            else -> "×$mul Ω"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}