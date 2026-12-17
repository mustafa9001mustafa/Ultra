package com.ancolonam.ultra.model

import com.ancolonam.ultra.R

enum class QuestionType {
    MCQ,
    TRUE_FALSE,
    MATCHING
}

data class MatchPairItem(
    val id: Int,
    val imageRes: Int,
    val labelEn: String,
    val labelAr: String,
    val descEn: String,
    val descAr: String
)

data class CompetitionQuestion(
    val id: Int,
    val level: Int,
    val type: QuestionType,
    val imageRes: Int? = null,
    val questionEn: String,
    val questionAr: String,
    val optionsEn: List<String> = emptyList(),
    val optionsAr: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val matchPairs: List<StationMatchPair> = emptyList()
)

object CompetitionRepository {

    fun getQuestionsForLevel(level: Int): List<CompetitionQuestion> {
        return allQuestions.filter { it.level == level }
    }

    private val allQuestions: List<CompetitionQuestion> = listOf(
        CompetitionQuestion(
            id = 1, level = 1, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS FUNCTION:",
            questionAr = "رتّب كل عنصر مع التعريف المناسب له:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_diode_real, "DIODE", "دايود", "PASSES CURRENT ONE WAY", "يمرر التيار باتجاه واحد"),
                StationMatchPair(2, R.drawable.ic_resistor_real, "RESISTOR", "مقاومة", "LIMITS CURRENT FLOW", "تحدّ من مرور التيار"),
                StationMatchPair(3, R.drawable.ic_fuse_real, "FUSE", "فيوز", "MELTS ON OVERCURRENT", "ينصهر لحماية الدائرة"),
                StationMatchPair(4, R.drawable.ic_capacitor_real, "CAPACITOR", "مكثف", "STORES ELECTRIC CHARGE", "يخزن الشحنة الكهربائية")
            )
        ),
        CompetitionQuestion(
            id = 2, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_resistor_diagram,
            questionEn = "TRUE OR FALSE: A RESISTOR HAS POSITIVE (+) AND NEGATIVE (-) POLARITY.",
            questionAr = "صح أم خطأ: المقاومة الكهربائية لها قطبية موجبة (+) وسالبة (-).",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 1
        ),
        CompetitionQuestion(
            id = 3, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_test_fuse,
            questionEn = "TRUE OR FALSE: A HEALTHY FUSE SHOULD BEEP ON CONTINUITY MODE.",
            questionAr = "صح أم خطأ: الفيوز السليم يُصدر صوت صفير عند فحصه بوضع الاستمرارية.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 4, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_capacitor_real,
            questionEn = "WHAT MUST YOU DO BEFORE TESTING A HIGH-VOLTAGE CAPACITOR?",
            questionAr = "ما الذي يجب فعله قبل فحص مكثف عالي الجهد؟",
            optionsEn = listOf("DISCHARGE IT SAFELY FIRST", "HEAT IT WITH SOLDERING IRON", "CONNECT TO 220V AC"),
            optionsAr = listOf("تفريغ شحنته الكهربائية بأمان أولاً", "تسخينه بكاوية اللحام", "توصيله بكهرباء 220 فولت"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 5, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_diode_diagram,
            questionEn = "WHAT IS THE MAIN FUNCTION OF A DIODE?",
            questionAr = "ما هي الوظيفة الأساسية للدايود؟",
            optionsEn = listOf("ALLOWS CURRENT IN ONE DIRECTION ONLY", "STORES ENERGY LIKE A BATTERY", "AMPLIFIES AUDIO SIGNALS"),
            optionsAr = listOf("يسمح بمرور التيار في اتجاه واحد فقط", "يخزن الطاقة مثل البطارية", "يكبّر الإشارات الصوتية"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 6, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_bridge_diagram,
            questionEn = "HOW MANY DIODES ARE INSIDE A STANDARD BRIDGE RECTIFIER?",
            questionAr = "كم عدد الدايودات داخل قنطرة التوحيد القياسية؟",
            optionsEn = listOf("4 DIODES", "2 DIODES", "6 DIODES"),
            optionsAr = listOf("4 دايودات", "2 دايود", "6 دايودات"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 7, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_led_real,
            questionEn = "TRUE OR FALSE: THE LONGER LEG OF A STANDARD LED IS THE ANODE (+).",
            questionAr = "صح أم خطأ: الطرف الأطول في مصباح الليد القياسي هو الأنود الموجب (+).",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 8, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_switch_diagram,
            questionEn = "TRUE OR FALSE: AN OPEN SWITCH ALLOWS ELECTRIC CURRENT TO PASS.",
            questionAr = "صح أم خطأ: المفتاح المفتوح (Open) يسمح بمرور التيار الكهربائي.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 1
        ),
        CompetitionQuestion(
            id = 9, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_zener_diagram,
            questionEn = "IN WHICH BIAS MODE DOES A ZENER DIODE REGULATE VOLTAGE?",
            questionAr = "في أي وضع انحياز يقوم دايود الزينر بتثبيت الجهد؟",
            optionsEn = listOf("REVERSE BIAS", "FORWARD BIAS", "ZERO BIAS"),
            optionsAr = listOf("الانحياز العكسي", "الانحياز الأمامي", "بدون انحياز"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 10, level = 1, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS FUNCTION:",
            questionAr = "رتّب كل عنصر مع وظيفته الصحيحة:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_led_real, "LED", "ليد", "EMITS LIGHT ON CURRENT", "يبعث الضوء عند مرور التيار"),
                StationMatchPair(2, R.drawable.ic_switch_real, "SWITCH", "مفتاح", "OPENS OR CLOSES CIRCUIT", "يفتح أو يغلق الدائرة"),
                StationMatchPair(3, R.drawable.ic_bridge_real, "BRIDGE", "قنطرة توحيد", "CONVERTS AC TO FULL DC", "تحول المتردد إلى مستمر"),
                StationMatchPair(4, R.drawable.ic_zener_real, "ZENER", "زينر", "REGULATES VOLTAGE LEVEL", "يثبّت قيمة الجهد")
            )
        ),
        CompetitionQuestion(
            id = 11, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_ldr_real,
            questionEn = "TRUE OR FALSE: LDR RESISTANCE INCREASES IN COMPLETE DARKNESS.",
            questionAr = "صح أم خطأ: تزداد قيمة مقاومة LDR في الظلام الدامس.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 12, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_relay_diagram,
            questionEn = "WHAT CREATES THE MAGNETIC FIELD INSIDE A RELAY?",
            questionAr = "ما الذي يولّد المجال المغناطيسي داخل الريليه؟",
            optionsEn = listOf("INTERNAL COPPER COIL", "SILICON DIODE", "CERAMIC CAPACITOR"),
            optionsAr = listOf("الملف النحاسي الداخلي", "دايود السيليكون", "مكثف السيراميك"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 13, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_ntc_real,
            questionEn = "TRUE OR FALSE: NTC RESISTANCE INCREASES WHEN HEATED.",
            questionAr = "صح أم خطأ: تزداد قيمة مقاومة NTC عند تسخينها.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 1
        ),
        CompetitionQuestion(
            id = 14, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_test_coil,
            questionEn = "TRUE OR FALSE: A GOOD COPPER COIL SHOWS 'OL' ON A MULTIMETER.",
            questionAr = "صح أم خطأ: الملف النحاسي السليم يظهر قراءة OL على الملتيميتر.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 1
        ),
        CompetitionQuestion(
            id = 15, level = 1, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH SENSOR OR COMPONENT WITH ITS ROLE:",
            questionAr = "رتّب كل عنصر مع التعريف المقابل له:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_ldr_real, "LDR", "مقاومة ضوئية", "SENSITIVE TO LIGHT", "تتأثر بشدة الضوء"),
                StationMatchPair(2, R.drawable.ic_ntc_real, "NTC", "مقاومة NTC", "DROPS OHMS WITH HEAT", "تقل مقاومتها بالحرارة"),
                StationMatchPair(3, R.drawable.ic_relay_real, "RELAY", "ريليه", "MAGNETIC POWER SWITCH", "مفتاح كهرومغناطيسي"),
                StationMatchPair(4, R.drawable.ic_coil_real, "COIL", "ملف", "GENERATES MAGNETIC FIELD", "يولد مجالاً مغناطيسياً")
            )
        ),
        CompetitionQuestion(
            id = 16, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_coil_diagram,
            questionEn = "WHAT IS THE UNIT OF MEASUREMENT FOR INDUCTANCE?",
            questionAr = "ما هي وحدة قياس الحث الكهربائي؟",
            optionsEn = listOf("HENRY (H)", "FARAD (F)", "OHM (Ω)"),
            optionsAr = listOf("الهنري (H)", "الفاراد (F)", "الأوم (Ω)"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 17, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_thermistor_diagram,
            questionEn = "WHAT DOES PTC STAND FOR IN THERMISTORS?",
            questionAr = "ماذا يعني اختصار PTC في المقاومات الحرارية؟",
            optionsEn = listOf("POSITIVE TEMPERATURE COEFFICIENT", "POWER TRANSISTOR CIRCUIT", "PRIMARY THERMAL CAPACITOR"),
            optionsAr = listOf("معامل حراري موجب", "دائرة ترانزستور القدرة", "مكثف حراري أولي"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 18, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_ic_real,
            questionEn = "TRUE OR FALSE: A SHORT BETWEEN VCC AND GND INDICATES A FAULT.",
            questionAr = "صح أم خطأ: وجود قصر بين VCC و GND يدل على وجود عطل.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 19, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_transistor_diagram,
            questionEn = "WHAT ARE THE THREE TERMINALS OF AN IGBT?",
            questionAr = "ما هي الأطراف الثلاثة لترانزستور IGBT؟",
            optionsEn = listOf("GATE, COLLECTOR, EMITTER", "ANODE, CATHODE, GATE", "BASE, DRAIN, SOURCE"),
            optionsAr = listOf("Gate, Collector, Emitter", "Anode, Cathode, Gate", "Base, Drain, Source"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 20, level = 1, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS UNIT OR SYMBOL:",
            questionAr = "رتّب كل عنصر مع التعريف الصحيح له:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_resistor_diagram, "RESISTOR", "مقاومة", "MEASURED IN OHMS (Ω)", "تُقاس بوحدة الأوم (Ω)"),
                StationMatchPair(2, R.drawable.ic_capacitor_diagram, "CAPACITOR", "مكثف", "MEASURED IN FARADS (F)", "يُقاس بوحدة الفاراد (F)"),
                StationMatchPair(3, R.drawable.ic_coil_diagram, "INDUCTOR", "محث", "MEASURED IN HENRIES (H)", "يُقاس بوحدة الهنري (H)"),
                StationMatchPair(4, R.drawable.ic_transformer_diagram, "TRANSFORMER", "محول", "STEPS AC VOLTAGE UP/DOWN", "يرفع أو يخفض جهد AC")
            )
        ),
        CompetitionQuestion(
            id = 21, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_transistor_real,
            questionEn = "WHICH TERMINAL CONTROLS THE SWITCHING OF A MOSFET?",
            questionAr = "أي طرف يتحكم في فتح وإغلاق ترانزستور الموسفت؟",
            optionsEn = listOf("GATE (G)", "DRAIN (D)", "SOURCE (S)"),
            optionsAr = listOf("البوابة Gate (G)", "المصرف Drain (D)", "المنبع Source (S)"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 22, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_transformer_real,
            questionEn = "TRUE OR FALSE: A TRANSFORMER CAN STEP UP STEADY DC DIRECTLY.",
            questionAr = "صح أم خطأ: يمكن للمحول الكهربائي رفع التيار المستمر الثابت مباشرة.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 1
        ),
        CompetitionQuestion(
            id = 23, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_amplifier_diagram,
            questionEn = "WHICH FAMOUS IC IS A DUAL OPERATIONAL AMPLIFIER?",
            questionAr = "أي من الشرائح الشهيرة التالية تُعد مضخم عمليات مزدوج؟",
            optionsEn = listOf("LM358", "1N4007", "7805"),
            optionsAr = listOf("LM358", "1N4007", "7805"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 24, level = 1, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_test_varistor,
            questionEn = "TRUE OR FALSE: A HEALTHY VARISTOR READS 'OL' AT NORMAL VOLTAGE.",
            questionAr = "صح أم خطأ: الفاريستور السليم يُظهر قراءة OL في الظروف الطبيعية.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 25, level = 1, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH ADVANCED COMPONENT WITH ITS DEFINITION:",
            questionAr = "رتّب كل عنصر مع وظيفته الأساسية:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_ic_real, "IC", "دائرة متكاملة", "SILICON CHIP WITH TRANSISTORS", "شريحة سيليكون متكاملة"),
                StationMatchPair(2, R.drawable.ic_transistor_real, "MOSFET", "موسفت", "FAST VOLTAGE SWITCH", "مفتاح تبديل سريع بالجهد"),
                StationMatchPair(3, R.drawable.ic_varistor_real, "VARISTOR", "فاريستور", "PROTECTS FROM VOLTAGE SURGES", "يحمي من الصواعق والجهد"),
                StationMatchPair(4, R.drawable.ic_amplifier_real, "OP-AMP", "مضخم", "AMPLIFIES WEAK SIGNALS", "يضخم الإشارات الضعيفة")
            )
        ),
        CompetitionQuestion(
            id = 26, level = 1, type = QuestionType.MCQ, imageRes = R.drawable.ic_test_diode,
            questionEn = "WHAT IS THE NORMAL FORWARD VOLTAGE DROP OF A SILICON DIODE?",
            questionAr = "ما هو هبوط الجهد الطبيعي للدايود السيليكوني في الانحياز الأمامي؟",
            optionsEn = listOf("0.5V - 0.7V", "5.0V - 9.0V", "0.0V (SHORT)"),
            optionsAr = listOf("0.5 إلى 0.7 فولت", "5 إلى 9 فولت", "0 فولت (قصر)"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 27, level = 1, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: COLOR BANDS ON A RESISTOR INDICATE ITS OHM VALUE.",
            questionAr = "صح أم خطأ: الحلقات الملونة على المقاومة تحدد قيمتها بالأوم.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 28, level = 1, type = QuestionType.MCQ,
            questionEn = "WHICH COMPONENT SMOOTHS DC RIPPLES IN POWER SUPPLIES?",
            questionAr = "أي عنصر يقوم بتنعيم تموجات التيار المستمر في مزودات الطاقة؟",
            optionsEn = listOf("ELECTROLYTIC CAPACITOR", "GLASS FUSE", "PUSH SWITCH"),
            optionsAr = listOf("المكثف الكيميائي", "الفيوز الزجاجي", "المفتاح الضاغط"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 29, level = 1, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: THE SILVER STRIPE ON A DIODE MARKS THE CATHODE (-).",
            questionAr = "صح أم خطأ: الخط الفضي على جسم الدايود يشير إلى طرف الكاثود (-).",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 30, level = 1, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH TEST RESULT WITH ITS MEANING:",
            questionAr = "رتّب كل عنصر مع حالة فحصه السليمة:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_test_fuse, "FUSE", "فيوز", "CONTINUOUS BEEP (0Ω)", "صفير مستمر (0 أوم)"),
                StationMatchPair(2, R.drawable.ic_test_varistor, "VARISTOR", "فاريستور", "OPEN CIRCUIT (OL)", "دائرة مفتوحة (OL)"),
                StationMatchPair(3, R.drawable.ic_test_diode, "DIODE", "دايود", "0.58V ONE WAY ONLY", "0.58 فولت باتجاه واحد"),
                StationMatchPair(4, R.drawable.ic_test_led, "LED", "ليد", "GLOWS DIMLY AT ~2.1V", "يضيء بشكل خافت ~2.1V")
            )
        ),

        // ==================== المستوى الثاني: 35 سؤال (14 اختر + 14 صح/خطأ + 7 ترتيب) ====================
        CompetitionQuestion(
            id = 31, level = 2, type = QuestionType.MCQ, imageRes = R.drawable.ic_resistor_real,
            questionEn = "WHAT IS THE RESISTANCE OF BROWN-BLACK-RED BANDS?",
            questionAr = "ما قيمة المقاومة ذات الألوان (بني - أسود - أحمر)؟",
            optionsEn = listOf("1,000 Ω (1KΩ)", "100 Ω", "10,000 Ω (10KΩ)"),
            optionsAr = listOf("1000 أوم (1 كيلو)", "100 أوم", "10000 أوم (10 كيلو)"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 32, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: CONNECTING TWO IDENTICAL RESISTORS IN PARALLEL HALVES RESISTANCE.",
            questionAr = "صح أم خطأ: توصيل مقاومتين متساويتين على التوازي يقلل المقاومة الكلية للنصف.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 33, level = 2, type = QuestionType.MCQ, imageRes = R.drawable.ic_capacitor_real,
            questionEn = "WHAT DOES A BULGING TOP ON AN ELECTROLYTIC CAPACITOR MEAN?",
            questionAr = "على ماذا يدل انتفاخ السطح العلوي للمكثف الكيميائي؟",
            optionsEn = listOf("DAMAGED CAPACITOR", "FULLY CHARGED", "HIGH PRECISION"),
            optionsAr = listOf("تلف المكثف ووجوب استبداله", "أنه مشحون بالكامل", "أنه عالي الدقة"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 34, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: CERAMIC CAPACITORS ARE POLARIZED LIKE ELECTROLYTIC ONES.",
            questionAr = "صح أم خطأ: المكثفات السيراميكية لها قطبية مثل المكثفات الكيميائية.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 1
        ),
        CompetitionQuestion(
            id = 35, level = 2, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS TYPICAL APPLICATION:",
            questionAr = "رتّب كل عنصر مع مكان استخدامه الشائع:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_ntc_real, "NTC", "مقاومة NTC", "LIMITS INRUSH CURRENT", "تحدّ من تيار البدء العالي"),
                StationMatchPair(2, R.drawable.ic_varistor_real, "VARISTOR", "فاريستور", "PLACED AFTER AC FUSE", "يوضع بعد الفيوز للحماية"),
                StationMatchPair(3, R.drawable.ic_zener_real, "ZENER", "دايود زينر", "VOLTAGE REFERENCE", "مرجع لتثبيت الجهد"),
                StationMatchPair(4, R.drawable.ic_ldr_real, "LDR", "مقاومة ضوئية", "AUTOMATIC STREET LIGHTS", "إنارة الشوارع التلقائية")
            )
        ),
        CompetitionQuestion(
            id = 36, level = 2, type = QuestionType.MCQ,
            questionEn = "WHICH RESISTOR MUST ALWAYS BE USED IN SERIES WITH AN LED ON 12V?",
            questionAr = "ما وظيفة المقاومة الموصولة على التوالي مع مصباح LED على جهد 12V؟",
            optionsEn = listOf("LIMIT CURRENT TO PREVENT BURNING", "INCREASE VOLTAGE TO 24V", "CONVERT DC TO AC"),
            optionsAr = listOf("تحديد التيار لمنع احتراق الليد", "رفع الجهد إلى 24 فولت", "تحويل المستمر إلى متردد"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 37, level = 2, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_test_bridge,
            questionEn = "TRUE OR FALSE: A SHORT BETWEEN (~) PINS OF A BRIDGE RECTIFIER BLOWS THE FUSE.",
            questionAr = "صح أم خطأ: وجود قصر بين طرفي (~) في قنطرة التوحيد يؤدي لاحتراق الفيوز فوراً.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 38, level = 2, type = QuestionType.MCQ, imageRes = R.drawable.ic_relay_real,
            questionEn = "WHAT DO 'NC' AND 'NO' STAND FOR ON A RELAY?",
            questionAr = "ماذا يعني الرمزان NC و NO على أطراف الريليه؟",
            optionsEn = listOf("NORMALLY CLOSED & NORMALLY OPEN", "NEGATIVE COIL & NEUTRAL OUT", "NO CURRENT & NEW OUTPUT"),
            optionsAr = listOf("مغلق طبيعياً ومفتوح طبيعياً", "ملف سالب وخرج متعادل", "بدون تيار وخرج جديد"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 39, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: CONNECTING TWO CAPACITORS IN PARALLEL INCREASES TOTAL CAPACITANCE.",
            questionAr = "صح أم خطأ: توصيل مكثفين على التوازي يزيد من السعة الكلية لهما.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 40, level = 2, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH MULTIMETER MODE WITH ITS PURPOSE:",
            questionAr = "رتّب كل عنصر مع طريقة فحصه بالملتيميتر:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_test_resistor, "RESISTOR", "مقاومة", "MEASURED ON OHM (Ω)", "يُفحص على تدريج الأوم (Ω)"),
                StationMatchPair(2, R.drawable.ic_test_capacitor, "CAPACITOR", "مكثف", "MEASURED ON (µF) MODE", "يُفحص على تدريج الفاراد (µF)"),
                StationMatchPair(3, R.drawable.ic_test_diode, "DIODE", "دايود", "MEASURED ON DIODE MODE", "يُفحص على وضع الدايود"),
                StationMatchPair(4, R.drawable.ic_test_switch, "SWITCH", "مفتاح", "MEASURED ON BUZZER MODE", "يُفحص على وضع الصفير")
            )
        ),
        CompetitionQuestion(
            id = 41, level = 2, type = QuestionType.MCQ,
            questionEn = "WHICH DIODE TYPE HAS THE FASTEST SWITCHING SPEED AND LOWEST VOLTAGE DROP?",
            questionAr = "أي نوع من الدايودات يتميز بسرعة تبديل فائقة وهبوط جهد منخفض (0.2V)؟",
            optionsEn = listOf("SCHOTTKY DIODE", "STANDARD 1N4007", "ZENER DIODE"),
            optionsAr = listOf("دايود شوتكي (Schottky)", "الدايود العادي 1N4007", "دايود الزينر"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 42, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: AN INDUCTOR OPPOSES SUDDEN CHANGES IN ELECTRIC CURRENT.",
            questionAr = "صح أم خطأ: المحث يقاوم التغيرات المفاجئة في شدة التيار الكهربائي.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 43, level = 2, type = QuestionType.MCQ, imageRes = R.drawable.ic_thermistor_real,
            questionEn = "WHERE ARE THERMISTORS COMMONLY USED IN LITHIUM BATTERY PACKS?",
            questionAr = "أين يُستخدم الثرمستور في بطاريات الليثيوم؟",
            optionsEn = listOf("BMS TEMPERATURE PROTECTION", "VOLTAGE STEP-UP", "AC RECTIFICATION"),
            optionsAr = listOf("حماية الحرارة في لوحة BMS", "رفع الجهد الكهربائي", "تقويم التيار المتردد"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 44, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A CAPACITOR BLOCKS STEADY DC CURRENT ONCE CHARGED.",
            questionAr = "صح أم خطأ: المكثف يمنع مرور التيار المستمر الثابت بعد اكتمال شحنه.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 45, level = 2, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS FAULT SYMPTOM:",
            questionAr = "رتّب كل عنصر مع علامة تلفه الشائعة:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_fuse_real, "FUSE", "فيوز", "NO BEEP (OPEN WIRE)", "انقطاع السلك وعدم وجود صفير"),
                StationMatchPair(2, R.drawable.ic_capacitor_real, "CAPACITOR", "مكثف", "SWOLLEN OR LEAKING TOP", "انتفاخ الرأس أو تسريب السائل"),
                StationMatchPair(3, R.drawable.ic_varistor_real, "VARISTOR", "فاريستور", "CRACKED OR SHORTED (0Ω)", "تشقق الجسم أو وجود قصر"),
                StationMatchPair(4, R.drawable.ic_resistor_real, "RESISTOR", "مقاومة", "BURNT BLACK / READS OL", "احتراق اللون وقراءة OL")
            )
        ),
        CompetitionQuestion(
            id = 46, level = 2, type = QuestionType.MCQ,
            questionEn = "WHAT IS OHM'S LAW FORMULA FOR CALCULATING VOLTAGE?",
            questionAr = "ما هي معادلة قانون أوم لحساب الجهد الكهربائي (V)؟",
            optionsEn = listOf("V = I × R", "V = I / R", "V = R / I"),
            optionsAr = listOf("V = I × R", "V = I / R", "V = R / I"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 47, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A RELAY ALLOWS A 5V MICROCONTROLLER TO SWITCH A 220V LOAD.",
            questionAr = "صح أم خطأ: يتيح الريليه لمتحكم 5 فولت التحكم في حمل يعمل بجهد 220 فولت بأمان.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 48, level = 2, type = QuestionType.MCQ, imageRes = R.drawable.ic_ic_diagram,
            questionEn = "WHICH LINEAR REGULATOR IC OUTPUTS A FIXED +5V DC?",
            questionAr = "أي من منظمات الجهد الخطية التالية يُخرج جهداً ثابتاً +5V؟",
            optionsEn = listOf("LM7805", "LM7812", "LM358"),
            optionsAr = listOf("LM7805", "LM7812", "LM358"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 49, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: DIODES ARE USED ACROSS RELAY COILS TO ABSORB BACK-EMF SPIKES.",
            questionAr = "صح أم خطأ: يوضع دايود على التوازي مع ملف الريليه لامتصاص الجهد العكسي.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 50, level = 2, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS CIRCUIT ROLE:",
            questionAr = "رتّب كل عنصر مع وظيفته في الدائرة:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_coil_real, "EMI COIL", "ملف تنقية", "FILTERS AC LINE NOISE", "ينقّي تشويش خط الكهرباء"),
                StationMatchPair(2, R.drawable.ic_thermistor_real, "THERMISTOR", "ثرمستور", "MEASURES HEATSINK TEMP", "يقيس حرارة المشتت الحراري"),
                StationMatchPair(3, R.drawable.ic_bridge_real, "RECTIFIER", "قنطرة", "FULL-WAVE AC CONVERSION", "تقويم موجة كاملة"),
                StationMatchPair(4, R.drawable.ic_led_real, "LED", "ليد", "VISUAL STATUS INDICATOR", "مؤشر ضوئي لحالة التشغيل")
            )
        ),
        CompetitionQuestion(
            id = 51, level = 2, type = QuestionType.MCQ,
            questionEn = "IF A 100µF CAPACITOR IS TESTED IN-CIRCUIT, WHY CAN THE READING BE INACCURATE?",
            questionAr = "لماذا قد تكون قراءة المكثف غير دقيقة عند فحصه وهو ملحوم داخل البورد؟",
            optionsEn = listOf("PARALLEL COMPONENTS AFFECT READING", "MULTIMETER BATTERY DIES", "CAPACITORS CHANGE COLOR"),
            optionsAr = listOf("تأثير العناصر الموصولة معه على التوازي", "انتهاء بطارية الملتيميتر", "تغير لون المكثف"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 52, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: IN A SERIES CIRCUIT, THE SAME CURRENT FLOWS THROUGH ALL PARTS.",
            questionAr = "صح أم خطأ: في دائرة التوالي يمر نفس التيار في جميع العناصر.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 53, level = 2, type = QuestionType.MCQ,
            questionEn = "WHAT HAPPENS WHEN A ZENER DIODE IS CONNECTED IN FORWARD BIAS?",
            questionAr = "كيف يعمل دايود الزينر إذا تم توصيله بالانحياز الأمامي؟",
            optionsEn = listOf("ACTS LIKE A NORMAL SILICON DIODE", "EXPLODES IMMEDIATELY", "BLOCKS ALL CURRENT"),
            optionsAr = listOf("يعمل كدايود سيليكون عادي (~0.6V)", "ينفجر فوراً", "يمنع مرور التيار تماماً"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 54, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A POTENTIOMETER IS A VARIABLE RESISTOR WITH THREE TERMINALS.",
            questionAr = "صح أم خطأ: المقاومة المتغيرة (Potentiometer) لها ثلاثة أطراف.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 55, level = 2, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS SOLAR INVERTER STAGE:",
            questionAr = "رتّب كل عنصر مع مرحلته في الانفرتر الشمسي:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_transistor_real, "MOSFET", "موسفت", "DC-DC BATTERY BOOST STAGE", "مرحلة رفع جهد البطارية"),
                StationMatchPair(2, R.drawable.ic_transistor_diagram, "IGBT", "ترانزستور IGBT", "DC TO AC INVERTER BRIDGE", "مرحلة تحويل المستمر لمتردد"),
                StationMatchPair(3, R.drawable.ic_relay_real, "RELAY", "ريليه", "GRID BYPASS TRANSFER", "تحويل خط الشبكة والخرج"),
                StationMatchPair(4, R.drawable.ic_coil_real, "INDUCTOR", "محث", "MPPT SOLAR BUCK/BOOST", "تنظيم شحن الألواح الشمسية")
            )
        ),
        CompetitionQuestion(
            id = 56, level = 2, type = QuestionType.MCQ,
            questionEn = "WHAT IS THE PURPOSE OF THERMAL PASTE UNDER A MOSFET OR IGBT?",
            questionAr = "ما فائدة المعجون الحراري أسفل الموسفت أو IGBT؟",
            optionsEn = listOf("IMPROVE HEAT TRANSFER TO HEATSINK", "INCREASE ELECTRICAL RESISTANCE", "GLUE THE COMPONENT"),
            optionsAr = listOf("تحسين انتقال الحرارة للمشتت", "زيادة المقاومة الكهربائية", "تثبيت القطعة بدون براغي"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 57, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: FERRITE CORES ARE USED IN HIGH-FREQUENCY TRANSFORMERS.",
            questionAr = "صح أم خطأ: تُستخدم قلوب الفيريت في المحولات عالية التردد.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 58, level = 2, type = QuestionType.MCQ,
            questionEn = "WHICH COMPONENT PREVENTS SOLAR PANEL BATTERIES FROM DISCHARGING AT NIGHT?",
            questionAr = "أي عنصر يمنع تفريغ شحنة البطارية نحو اللوح الشمسي ليلاً؟",
            optionsEn = listOf("BLOCKING DIODE", "CERAMIC CAPACITOR", "PTC THERMISTOR"),
            optionsAr = listOf("دايود المنع (Blocking Diode)", "مكثف السيراميك", "ثرمستور PTC"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 59, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A SHORTED CAPACITOR ACROSS POWER RAILS PREVENTS A DEVICE FROM STARTING.",
            questionAr = "صح أم خطأ: وجود مكثف به قصر على خط التغذية يمنع الجهاز من الإقلاع.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 60, level = 2, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH TERM WITH ITS CORRECT DESCRIPTION:",
            questionAr = "رتّب كل عنصر مع التعريف المقابل له:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_ic_diagram, "PWM IC", "متحكم PWM", "CONTROLS SWITCHING DUTY CYCLE", "يتحكم بنبضات التقطيع"),
                StationMatchPair(2, R.drawable.ic_amplifier_diagram, "OP-AMP", "مضخم عمليات", "SENSES SHUNT CURRENT DROP", "يستشعر هبوط جهد التيار"),
                StationMatchPair(3, R.drawable.ic_transformer_diagram, "TRANSFORMER", "محول", "GALVANIC CIRCUIT ISOLATION", "يعزل الدوائر كهربائياً"),
                StationMatchPair(4, R.drawable.ic_ntc_diagram, "NTC", "مقاومة NTC", "PROTECTS BRIDGE AT POWER-ON", "تحمي القنطرة لحظة التشغيل")
            )
        ),
        CompetitionQuestion(
            id = 61, level = 2, type = QuestionType.MCQ,
            questionEn = "HOW MANY PINS DOES A STANDARD LM358 OP-AMP DIP PACKAGE HAVE?",
            questionAr = "كم عدد أرجل شريحة مضخم العمليات الشهيرة LM358؟",
            optionsEn = listOf("8 PINS", "4 PINS", "16 PINS"),
            optionsAr = listOf("8 أرجل", "4 أرجل", "16 رجلاً"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 62, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A BLOWN FUSE SHOULD BE REPLACED WITH ONE OF THE SAME AMPERE RATING.",
            questionAr = "صح أم خطأ: يجب استبدال الفيوز التالف بآخر يحمل نفس قيمة الأمبير الأصلية.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 63, level = 2, type = QuestionType.MCQ,
            questionEn = "WHAT DOES 'OL' STAND FOR ON A DIGITAL MULTIMETER SCREEN?",
            questionAr = "ماذا يعني اختصار OL على شاشة الملتيميتر الرقمي؟",
            optionsEn = listOf("OPEN LOOP / OVER LIMIT", "OUTPUT LOW", "OHM LEVEL"),
            optionsAr = listOf("دائرة مفتوحة / خارج النطاق", "خرج منخفض", "مستوى الأوم"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 64, level = 2, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: GOLD BAND ON A 4-BAND RESISTOR REPRESENTS ±5% TOLERANCE.",
            questionAr = "صح أم خطأ: اللون الذهبي في المقاومة رباعية الألوان يعني نسبة خطأ ±5%.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 65, level = 2, type = QuestionType.MCQ,
            questionEn = "WHICH COMPONENT CONVERTS ELECTRICAL ENERGY INTO MECHANICAL MOTION IN A RELAY?",
            questionAr = "أي جزء داخل الريليه يحول الطاقة الكهربائية إلى حركة ميكانيكية؟",
            optionsEn = listOf("ELECTROMAGNETIC COIL", "SILICON WAFER", "CARBON FILM"),
            optionsAr = listOf("الملف الكهرومغناطيسي", "شريحة السيليكون", "طبقة الكربون"),
            correctIndex = 0
        ),

        // ==================== المستوى الثالث: 35 سؤال صعب (14 اختر + 14 صح/خطأ + 7 ترتيب) ====================
        CompetitionQuestion(
            id = 66, level = 3, type = QuestionType.MCQ, imageRes = R.drawable.ic_test_transistor,
            questionEn = "DURING N-CHANNEL MOSFET TESTING, WHY DOES DRAIN-SOURCE CONDUCT AFTER TOUCHING GATE WITH RED PROBE?",
            questionAr = "أثناء فحص موسفت N-Channel، لماذا يمرر بين Drain و Source بعد ملامسة البوابة بالمجس الأحمر؟",
            optionsEn = listOf("GATE CAPACITANCE HOLDS CHARGE", "INTERNAL FUSE MELTS", "BODY DIODE REVERSES"),
            optionsAr = listOf("سعة البوابة تحتفظ بالشحنة الموجبة", "ينصهر فيوز داخلي", "ينعكس الدايود الداخلي"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 67, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A DAMAGED GATE DRIVER RESISTOR CAN CAUSE A NEW MOSFET TO BLOW IMMEDIATELY.",
            questionAr = "صح أم خطأ: تلف مقاومة بوابة الموسفت (Gate Resistor) قد يسبب احتراق الموسفت الجديد فوراً.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 68, level = 3, type = QuestionType.MCQ, imageRes = R.drawable.ic_test_ic,
            questionEn = "IF AN SMPS PWM CONTROLLER IC HAS 0V ON VCC AND NO SHORT, WHAT SHOULD YOU CHECK FIRST?",
            questionAr = "إذا كان جهد تغذية شريحة PWM يساوي 0 فولت ولا يوجد قصر، ما أول عنصر تفحصه؟",
            optionsEn = listOf("STARTUP RESISTOR & VCC CAPACITOR", "OUTPUT USB PORT", "COOLING FAN BLADES"),
            optionsAr = listOf("مقاومة البدء ومكثف تغذية الشريحة", "منفذ الخرج USB", "ريش مروحة التبريد"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 69, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: HIGH ESR IN AN OUTPUT CAPACITOR CAUSES VOLTAGE RIPPLE AND INSTABILITY.",
            questionAr = "صح أم خطأ: ارتفاع المقاومة الداخلية (ESR) لمكثف الخرج يسبب تموج الجهد وعدم استقرار الجهاز.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 70, level = 3, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH INVERTER FAULT WITH ITS LIKELY CULPRIT:",
            questionAr = "رتّب كل عنصر مع العطل المتقدم المرتبط به:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_transistor_diagram, "IGBT", "ترانزستور IGBT", "AC OUTPUT SHORT / BUS ERROR", "قصر في خرج 220V أو خطأ الباص"),
                StationMatchPair(2, R.drawable.ic_transistor_real, "MOSFET", "موسفت", "BATTERY INPUT SHORT CIRCUIT", "قصر مباشر على مدخل البطارية"),
                StationMatchPair(3, R.drawable.ic_ic_real, "PWM IC", "متحكم التقطيع", "NO GATE DRIVE PULSES", "انعدام نبضات تشغيل البوابات"),
                StationMatchPair(4, R.drawable.ic_amplifier_real, "OP-AMP", "مضخم العمليات", "FALSE OVERLOAD ALARM", "إنذار حمل زائد وهمي")
            )
        ),
        CompetitionQuestion(
            id = 71, level = 3, type = QuestionType.MCQ,
            questionEn = "WHAT IS THE MAIN ADVANTAGE OF AN IGBT OVER A MOSFET IN HIGH-VOLTAGE INVERTERS?",
            questionAr = "ما الميزة الرئيسية لترانزستور IGBT مقارنة بالموسفت في الانفرترات عالية الجهد؟",
            optionsEn = listOf("LOWER CONDUCTION LOSS AT HIGH VOLTAGE", "FASTER MHZ SWITCHING", "NO GATE TERMINAL NEEDED"),
            optionsAr = listOf("فقد توصيل أقل عند الجهود والتيارات العالية", "سرعة تبديل بالميجاهرتز", "لا يحتاج إلى طرف بوابة"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 72, level = 3, type = QuestionType.TRUE_FALSE, imageRes = R.drawable.ic_test_transformer,
            questionEn = "TRUE OR FALSE: CONTINUITY BETWEEN PRIMARY AND SECONDARY WINDINGS INDICATES INSULATION FAILURE.",
            questionAr = "صح أم خطأ: وجود اتصال (صفير) بين الملف الابتدائي والثانوي للمحول يعني انهيار العزل وتلفه.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 73, level = 3, type = QuestionType.MCQ,
            questionEn = "WHICH COMPONENT ISOLATES HIGH-VOLTAGE AND LOW-VOLTAGE SIDES IN SMPS FEEDBACK?",
            questionAr = "أي عنصر يعزل دائرة الجهد العالي عن دائرة التحكم في التغذية العكسية للباور سبلاي؟",
            optionsEn = listOf("OPTOCOUPLER (E.G. PC817)", "BRIDGE RECTIFIER", "NTC THERMISTOR"),
            optionsAr = listOf("الفوتوكبلر (مثل PC817)", "قنطرة التوحيد", "مقاومة NTC"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 74, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A ZENER DIODE CLAMPED ACROSS A MOSFET GATE PROTECTS IT FROM OVERVOLTAGE SPIKES.",
            questionAr = "صح أم خطأ: يوضع دايود زينر بين بوابة ومنبع الموسفت لحماية البوابة من ارتفاع الجهد.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 75, level = 3, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH SMPS STAGE COMPONENT WITH ITS TECHNICAL ROLE:",
            questionAr = "رتّب كل عنصر مع دوره الدقيق في مزودات الطاقة SMPS:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_bridge_diagram, "BRIDGE", "قنطرة التوحيد", "RECTIFIES 220V AC TO 310V DC", "تحول 220V AC إلى 310V DC"),
                StationMatchPair(2, R.drawable.ic_capacitor_diagram, "BULK CAP", "مكثف التنعيم", "FILTERS 310V HIGH-VOLTAGE BUS", "ينعّم خط الجهد العالي 310V"),
                StationMatchPair(3, R.drawable.ic_transformer_diagram, "FERRITE XFMR", "محول الفيريت", "STEPS DOWN HIGH-FREQ PULSES", "يخفض نبضات التردد العالي"),
                StationMatchPair(4, R.drawable.ic_diode_diagram, "FAST DIODE", "دايود سريع", "RECTIFIES SECONDARY OUTPUT", "يقوّم خرج المحول عالي التردد")
            )
        ),
        CompetitionQuestion(
            id = 76, level = 3, type = QuestionType.MCQ,
            questionEn = "WHY DO HIGH-FREQUENCY SMPS OUTPUTS USE SCHOTTKY OR ULTRA-FAST DIODES INSTEAD OF 1N4007?",
            questionAr = "لماذا تُستخدم دايودات شوتكي أو فائقة السرعة في خرج الباور سبلاي بدلاً من 1N4007؟",
            optionsEn = listOf("1N4007 IS TOO SLOW AND OVERHEATS", "1N4007 HANDLES ONLY AC", "SCHOTTKY HAS HIGHER RESISTANCE"),
            optionsAr = listOf("دايود 1N4007 بطيء جداً ويسخن وينفجر", "1N4007 يعمل على AC فقط", "شوتكي مقاومته أعلى"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 77, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: SNUBBER CIRCUITS (RCD) PROTECT SWITCHING MOSFETS FROM TRANSFORMER LEAKAGE SPIKES.",
            questionAr = "صح أم خطأ: دائرة الخامد (Snubber RCD) تحمي الموسفت من نبضات الجهد العكسي للمحول.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 78, level = 3, type = QuestionType.MCQ, imageRes = R.drawable.ic_test_amplifier,
            questionEn = "IN A CURRENT-SENSING OP-AMP CIRCUIT, WHAT COMPONENT CONVERTS CURRENT INTO A TINY VOLTAGE?",
            questionAr = "في دائرة استشعار التيار بمضخم العمليات، أي عنصر يحول التيار إلى فرق جهد صغير؟",
            optionsEn = listOf("LOW-OHM SHUNT RESISTOR", "HIGH-VOLTAGE VARISTOR", "ELECTROLYTIC CAPACITOR"),
            optionsAr = listOf("مقاومة الشنت منخفضة الأوم (Shunt)", "الفاريستور عالي الجهد", "المكثف الكيميائي"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 79, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: REPLACING ONLY ONE SHORTED MOSFET IN A PARALLEL BANK WITHOUT MATCHING CAN CAUSE UNEQUAL LOAD.",
            questionAr = "صح أم خطأ: استبدال موسفت واحد تالف ضمن مجموعة موصولة على التوازي دون مطابقة يسبب عدم توازن التيار.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 80, level = 3, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH COMPONENT WITH ITS CRITICAL PARAMETER:",
            questionAr = "رتّب كل عنصر مع المعامل الفني الأهم عند استبداله:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_transistor_real, "MOSFET", "موسفت", "VDS, ID & RDS(ON)", "أقصى جهد وتيار ومقاومة القناة"),
                StationMatchPair(2, R.drawable.ic_capacitor_real, "CAPACITOR", "مكثف", "CAPACITANCE (µF) & MAX VOLTAGE", "السعة وأقصى جهد تحمل"),
                StationMatchPair(3, R.drawable.ic_zener_real, "ZENER", "زينر", "ZENER BREAKDOWN VOLTAGE (VZ)", "جهد الانهيار والتثبيت (VZ)"),
                StationMatchPair(4, R.drawable.ic_varistor_real, "VARISTOR", "فاريستور", "CLAMPING VOLTAGE (E.G. 275V)", "جهد الحماية والانهيار (مثل 275V)")
            )
        ),
        CompetitionQuestion(
            id = 81, level = 3, type = QuestionType.MCQ,
            questionEn = "WHAT HAPPENS IF A VARISTOR SHORTS OUT AFTER A LIGHTNING SURGE?",
            questionAr = "ماذا يحدث مباشرة عند حدوث قصر في الفاريستور بسبب صاعقة كهربائية؟",
            optionsEn = listOf("THE INPUT FUSE BLOWS TO ISOLATE CIRCUIT", "OUTPUT VOLTAGE DOUBLES", "RELAY STAYS LOCKED ON"),
            optionsAr = listOf("يحترق الفيوز لفصل الكهرباء وحماية البورد", "يتضاعف جهد الخرج", "يبقى الريليه مغلقاً"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 82, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: AN OPEN NTC THERMISTOR AT THE AC INPUT PREVENTS ANY POWER FROM REACHING THE BRIDGE RECTIFIER.",
            questionAr = "صح أم خطأ: انقطاع مقاومة NTC في مدخل الكهرباء يمنع وصول الجهد إلى قنطرة التوحيد.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 83, level = 3, type = QuestionType.MCQ,
            questionEn = "WHICH PARAMETER MEASURES HOW FAST A MOSFET TURNS ON AND OFF?",
            questionAr = "ما الذي يسبب سخونة الموسفت عند العمل بترددات عالية جداً؟",
            optionsEn = listOf("SWITCHING LOSSES & GATE CHARGE", "CASE COLOR", "LEAD LENGTH ONLY"),
            optionsAr = listOf("مفاقيد التبديل وشحنة البوابة (Qg)", "لون الغلاف الخارجي", "طول الأرجل فقط"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 84, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: A CRACKED FERRITE CORE IN AN INDUCTOR CAN CAUSE SATURATION AND OVERHEATING.",
            questionAr = "صح أم خطأ: تشقق قلب الفيريت في المحث يسبب تشبعه المغناطيسي وسخونته المفرطة.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 85, level = 3, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH PROTECTION COMPONENT WITH ITS TRIGGER CONDITION:",
            questionAr = "رتّب كل عنصر حماية مع سبب استجابته:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_fuse_diagram, "FUSE", "فيوز", "EXCESSIVE CURRENT (AMPS)", "ارتفاع شدة التيار (أمبير)"),
                StationMatchPair(2, R.drawable.ic_varistor_diagram, "VARISTOR", "فاريستور", "SUDDEN VOLTAGE SPIKE (VOLTS)", "ارتفاع مفاجئ في الجهد (فولت)"),
                StationMatchPair(3, R.drawable.ic_thermistor_diagram, "PTC", "ثرمستور PTC", "EXCESSIVE HEAT (°C)", "ارتفاع درجة الحرارة المفرط"),
                StationMatchPair(4, R.drawable.ic_diode_diagram, "TVS / DIODE", "دايود حماية", "REVERSE POLARITY CONNECTION", "عكس قطبية التوصيل")
            )
        ),
        CompetitionQuestion(
            id = 86, level = 3, type = QuestionType.MCQ,
            questionEn = "IN A BUCK DC-DC CONVERTER, WHICH THREE POWER COMPONENTS FORM THE CORE SWITCHING STAGE?",
            questionAr = "في دائرة خفض الجهد (Buck Converter)، ما هي العناصر الثلاثة الرئيسية لمرحلة القدرة؟",
            optionsEn = listOf("MOSFET, INDUCTOR & CATCH DIODE", "RELAY, FUSE & LDR", "TRANSFORMER, NTC & LED"),
            optionsAr = listOf("موسفت، محث، ودايود شوتكي", "ريليه، فيوز، ومقاومة ضوئية", "محول، NTC، وليد"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 87, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: AN OP-AMP COMPARATOR OUTPUTS HIGH OR LOW DEPENDING ON WHICH INPUT HAS HIGHER VOLTAGE.",
            questionAr = "صح أم خطأ: مضخم العمليات كمقارن (Comparator) يغيّر خرجه حسب أي المدخلين (+) أو (-) أعلى جهداً.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 88, level = 3, type = QuestionType.MCQ,
            questionEn = "WHAT CAUSES A RELAY TO CHATTER (CLICK REPEATEDLY) WITHOUT STAYING ENGAGED?",
            questionAr = "ما السبب الشائع لسماع صوت تكتكة متكررة وسريعة من الريليه دون ثباته؟",
            optionsEn = listOf("WEAK COIL SUPPLY / DRIED CAPACITOR", "HIGH AMBIENT LIGHT", "BROKEN LED INDICATOR"),
            optionsAr = listOf("ضعف جهد تغذية الملف أو جفاف مكثف التغذية", "شدة الإضاءة المحيطة", "تلف لمبة البيان"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 89, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: PARASITIC BODY DIODE EXISTS INTERNALLY BETWEEN DRAIN AND SOURCE OF POWER MOSFETS.",
            questionAr = "صح أم خطأ: يوجد دايود داخلي (Body Diode) بين Drain و Source في ترانزستورات الموسفت.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 90, level = 3, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH PINOUT WITH ITS SEMICONDUCTOR DEVICE:",
            questionAr = "رتّب كل عنصر مع أسماء أطرافه الثلاثة:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_transistor_real, "MOSFET", "موسفت", "GATE - DRAIN - SOURCE", "Gate - Drain - Source"),
                StationMatchPair(2, R.drawable.ic_transistor_diagram, "IGBT", "ترانزستور IGBT", "GATE - COLLECTOR - EMITTER", "Gate - Collector - Emitter"),
                StationMatchPair(3, R.drawable.ic_relay_real, "RELAY CONTACTS", "نقاط الريليه", "COM - NO - NC", "COM - NO - NC"),
                StationMatchPair(4, R.drawable.ic_ic_diagram, "7805 REGULATOR", "منظم 7805", "INPUT - GROUND - OUTPUT", "Input - Ground - Output")
            )
        ),
        CompetitionQuestion(
            id = 91, level = 3, type = QuestionType.MCQ,
            questionEn = "IF AN IGBT GATE-EMITTER READS 0 OHMS ON A MULTIMETER, WHAT IS ITS CONDITION?",
            questionAr = "إذا أعطى القياس بين Gate و Emitter في IGBT قراءة 0 أوم، فما حالته؟",
            optionsEn = listOf("SHORTED / DESTROYED GATE", "HEALTHY & READY", "NEEDS DISCHARGING ONLY"),
            optionsAr = listOf("تالف وبوابته محترقة (Short)", "سليم وجاهز للعمل", "يحتاج تفريغ شحنة فقط"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 92, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: INDUCTORS STORE ENERGY IN A MAGNETIC FIELD WHILE CAPACITORS STORE IT IN AN ELECTRIC FIELD.",
            questionAr = "صح أم خطأ: تخزن المحثات الطاقة في مجال مغناطيسي بينما تخزنها المكثفات في مجال كهربائي.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 93, level = 3, type = QuestionType.MCQ,
            questionEn = "WHAT HAPPENS IF THE FEEDBACK ZENER OR TL431 OPENS IN AN SMPS POWER SUPPLY?",
            questionAr = "ماذا يحدث إذا انقطع مسار التغذية العكسية (TL431 / Optocoupler) في الباور سبلاي؟",
            optionsEn = listOf("OUTPUT VOLTAGE SPIKES DANGEROUSLY", "OUTPUT DROPS TO ZERO VOLTS", "FUSE BECOMES STRONGER"),
            optionsAr = listOf("يرتفع جهد الخرج بشكل خطير وقد يتلف الحمل", "ينخفض الخرج إلى صفر", "تزداد قوة الفيوز"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 94, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: SURFACE MOUNT (SMD) RESISTOR MARKED '103' HAS A VALUE OF 10,000 OHMS (10KΩ).",
            questionAr = "صح أم خطأ: المقاومة السطحية (SMD) المكتوب عليها 103 قيمتها 10,000 أوم (10KΩ).",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 95, level = 3, type = QuestionType.MATCHING,
            questionEn = "MATCH EACH DIAGNOSTIC STEP WITH THE RIGHT TOOL SETTING:",
            questionAr = "رتّب كل حالة فحص مع وضع الملتيميتر الصحيح:",
            matchPairs = listOf(
                StationMatchPair(1, R.drawable.ic_test_ic, "IC VCC-GND CHECK", "فحص تغذية الشريحة", "CONTINUITY / DIODE MODE", "وضع الصفير أو الدايود"),
                StationMatchPair(2, R.drawable.ic_test_amplifier, "OP-AMP RAIL CHECK", "فحص جهد المضخم", "DC VOLTAGE (V⎓) MODE", "وضع قياس الجهد المستمر"),
                StationMatchPair(3, R.drawable.ic_test_ntc, "NTC HEAT TEST", "اختبار حرارة NTC", "RESISTANCE (Ω) + HEAT", "وضع الأوم مع التسخين"),
                StationMatchPair(4, R.drawable.ic_test_transformer, "ISOLATION CHECK", "فحص عزل المحول", "HIGH OHMS / CONTINUITY (OL)", "فحص العزل بين الملفات (OL)")
            )
        ),
        CompetitionQuestion(
            id = 96, level = 3, type = QuestionType.MCQ,
            questionEn = "WHAT IS THE RESISTANCE OF AN SMD RESISTOR MARKED '4R7'?",
            questionAr = "ما قيمة المقاومة السطحية (SMD) المكتوب عليها 4R7؟",
            optionsEn = listOf("4.7 Ω", "47 Ω", "4,700 Ω"),
            optionsAr = listOf("4.7 أوم", "47 أوم", "4700 أوم"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 97, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: DEAD-TIME IN H-BRIDGE INVERTERS PREVENTS HIGH-SIDE AND LOW-SIDE IGBTS FROM CONDUCTING SIMULTANEOUSLY.",
            questionAr = "صح أم خطأ: الزمن الميت (Dead-Time) في قنطرة الانفرتر يمنع عمل ترانزستوري القمة والقاع معاً.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 98, level = 3, type = QuestionType.MCQ,
            questionEn = "WHICH COMPONENT IS MOST LIKELY TO FAIL IF AN INVERTER SHOWS 'OVER TEMPERATURE' AT ROOM TEMP?",
            questionAr = "أي عنصر يُرجح تلفه إذا أظهر الانفرتر خطأ ارتفاع الحرارة (Over Temp) وهو بارد تماماً؟",
            optionsEn = listOf("FAULTY NTC THERMISTOR", "BLOWN AC FUSE", "BURNT LED"),
            optionsAr = listOf("تلف حساس الحرارة NTC", "احتراق فيوز الدخل", "تلف لمبة LED"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 99, level = 3, type = QuestionType.TRUE_FALSE,
            questionEn = "TRUE OR FALSE: ELECTROLYTIC CAPACITORS LOSE CAPACITANCE FASTER WHEN PLACED NEAR HOT HEATSINKS.",
            questionAr = "صح أم خطأ: تفقد المكثفات الكيميائية سعتها بسرعة أكبر عند وضعها بالقرب من المشتتات الساخنة.",
            optionsEn = listOf("TRUE", "FALSE"),
            optionsAr = listOf("صح", "خطأ"),
            correctIndex = 0
        ),
        CompetitionQuestion(
            id = 100, level = 3, type = QuestionType.MCQ,
            questionEn = "WHAT IS THE FIRST SAFETY STEP BEFORE REPAIRING ANY HIGH-VOLTAGE INVERTER BOARD?",
            questionAr = "ما هي أول خطوة أمان قبل صيانة أي لوحة انفرتر أو باور سبلاي عالي الجهد؟",
            optionsEn = listOf("DISCONNECT POWER & DISCHARGE BUS CAPS", "MEASURE AC OUTPUT FIRST", "SHORT THE FUSE HOLDER"),
            optionsAr = listOf("فصل الكهرباء وتفريغ مكثفات الجهد العالي", "قياس خرج 220V أولاً", "عمل قصر على قاعدة الفيوز"),
            correctIndex = 0
        )
    )
}