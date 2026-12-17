package com.ancolonam.ultra.model

import com.ancolonam.ultra.R

enum class StationEngineType {
    WORKSHOP_SEARCH,
    HOTSPOT_LABEL,
    DRAG_AND_DROP,
    COLUMN_MATCH,
    CIRCUIT_LAB,
    MULTIMETER_SIM
}

enum class MultimeterDialMode(val labelAr: String) {
    DC_VOLT("V⎓ (فولت مستمر DC)"),
    AC_VOLT("V~ (فولت متردد AC)"),
    OHM("Ω (مقاومة Ohm)"),
    BUZZER("🔊 (الجرس / التوصيلية)"),
    CLAMP_AMP("A~ (كلامب أمبير Clamp)")
}

data class WorkshopHiddenItem(
    val id: Int,
    val nameAr: String,
    val iconRes: Int,
    val xPercent: Float,
    val yPercent: Float,
    val infoAr: String
)

data class HotspotQuestion(
    val promptAr: String,
    val badges: List<String>,
    val correctBadgeIndex: Int,
    val explanationAr: String
)

data class DragDropRound(
    val targetTitleAr: String,
    val targetIconRes: Int,
    val choices: List<String>,
    val correctChoiceIndex: Int,
    val explanationAr: String
)

data class StationMatchPair(
    val leftText: String,
    val rightText: String,
    val iconRes: Int
)

data class LabActionOption(
    val labelAr: String,
    val isCorrect: Boolean,
    val statusReadingAr: String,
    val ultraFeedbackAr: String,
    val isDangerousShort: Boolean = false
)

data class CourseStation(
    val number: Int,
    val phaseTitleAr: String,
    val titleAr: String,
    val iconRes: Int,
    val engineType: StationEngineType,
    val ultraIntroAr: String,
    val taskPromptAr: String,
    val workshopItems: List<WorkshopHiddenItem> = emptyList(),
    val labelHeaderAr: String = "",
    val labelSpecsAr: String = "",
    val hotspotQuestions: List<HotspotQuestion> = emptyList(),
    val dragRounds: List<DragDropRound> = emptyList(),
    val matchPairs: List<StationMatchPair> = emptyList(),
    val labOptions: List<LabActionOption> = emptyList(),
    val targetComponentNameAr: String = "",
    val targetImageRes: Int = 0,
    val requiredDial: MultimeterDialMode = MultimeterDialMode.DC_VOLT,
    val fatalDials: Set<MultimeterDialMode> = emptySet(),
    val expectedReading: String = "",
    val nonFatalHintsAr: Map<MultimeterDialMode, String> = emptyMap(),
    val hasPolarityTrap: Boolean = false,

    val successExplanationAr: String

)

object CourseLevel1Repository {

    fun getAllStations(): List<CourseStation> = listOf(
        CourseStation(
            number = 1,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "غرفة الورشة (البحث عن المكونات)",
            iconRes = R.drawable.hello,
            engineType = StationEngineType.WORKSHOP_SEARCH,
            ultraIntroAr = "أهلاً بك في ورشة ULTRA ONE! ابحث عن الأدوات الـ 10 المبعثرة في الغرفة واضغط عليها لتتعرف على وظيفتها.",
            taskPromptAr = "اعثر على جميع العناصر الـ 10 داخل الورشة:",
            workshopItems = listOf(
                WorkshopHiddenItem(1, "لوح طاقة شمسية", R.drawable.solar_panel, 0.14f, 0.16f, "يحوّل ضوء الشمس مباشرة إلى كهرباء تيار مستمر (DC)."),
                WorkshopHiddenItem(2, "بطارية شمسية", R.drawable.car_battery, 0.78f, 0.22f, "تخزّن الطاقة الكهربائية لتشغيل الأجهزة ليلاً وعند غياب الشمس."),
                WorkshopHiddenItem(3, "أسلاك كهربائية", R.drawable.cables, 0.45f, 0.14f, "تنقل التيار الكهربائي بأمان بين مكونات المنظومة دون فقدان للطاقة."),
                WorkshopHiddenItem(4, "قطع إلكترونية", R.drawable.ic_elec_resistor, 0.22f, 0.44f, "عناصر دقيقة مثل المقاومات والمكثفات تتحكم في مسار وقيمة التيار."),
                WorkshopHiddenItem(5, "إنفيرتر شمسي", R.drawable.ic_elec_transformer, 0.76f, 0.48f, "عقل المنظومة؛ يحوّل كهرباء البطارية (DC) إلى كهرباء منزلية (220V AC)."),
                WorkshopHiddenItem(6, "ملتيميتر رقمي", R.drawable.ic_elec_ic, 0.50f, 0.38f, "جهاز القياس الأساسي لفحص الفولت، المقاومة، والتوصيلية."),
                WorkshopHiddenItem(7, "كاوي لحام", R.drawable.ic_lightning, 0.16f, 0.72f, "أداة صيانة لتذويب القصدير وتثبيت القطع الإلكترونية على البورد."),
                WorkshopHiddenItem(8, "باور سبلاي", R.drawable.ic_elec_relay, 0.48f, 0.68f, "مزود طاقة مختبري يعطي جهداً وتياراً مضبوطاً لتجربة الدوائر."),
                WorkshopHiddenItem(9, "لمبة كشاف", R.drawable.ic_elec_led, 0.80f, 0.74f, "حمل إضاءة يعمل بكفاءة عالية لاختبار الدوائر الكهربائية."),
                WorkshopHiddenItem(10, "خلايا ليثيوم LiFePO4", R.drawable.ic_elec_capacitor, 0.50f, 0.86f, "أحدث خلايا تخزين الطاقة بعمر افتراضي طويل يتجاوز 4000 دورة شحن.")
            ),
            successExplanationAr = "رائع! تعرفت على جميع معدات الورشة الـ 10 بنجاح."
        ),
        CourseStation(
            number = 2,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "تشريح البطارية (قراءة الملصق)",
            iconRes = R.drawable.car_battery,
            engineType = StationEngineType.HOTSPOT_LABEL,
            ultraIntroAr = "اقرأ ملصق البطارية بدقة؛ كل رقم على البطارية يحدد طريقة توصيلها وعمرها.",
            taskPromptAr = "أجب عن الجولات الـ 5 بالضغط على القيمة الصحيحة من ملصق البطارية:",
            labelHeaderAr = "SOLAR DEEP CYCLE BATTERY",
            labelSpecsAr = "Voltage: 12V DC  |  Capacity: 100Ah\nType: LiFePO4 Lithium  |  Terminals: (+) Red / (-) Black\nCycle Life: 4000 Cycles (10 Years)",
            hotspotQuestions = listOf(
                HotspotQuestion("1/5: ما هو جهد (فولت) هذه البطارية؟", listOf("12V DC", "100Ah", "4000 Cycles"), 0, "صحيح! الجهد الاسمي للبطارية هو 12 فولت تيار مستمر."),
                HotspotQuestion("2/5: ما هي السعة التخزينية للبطارية بالأمبير-ساعة؟", listOf("12V", "100Ah", "Red (+)"), 1, "ممتاز! 100Ah تعني أنها تعطي 10 أمبير لمدة 10 ساعات."),
                HotspotQuestion("3/5: ما هو نوع كيمياء هذه البطارية؟", listOf("Lead-Acid", "LiFePO4 Lithium", "Nickel"), 1, "رائع! ليثيوم فوسفات الحديد هي الأفضل والأطول عمراً للطاقة الشمسية."),
                HotspotQuestion("4/5: ما لون القطب الموجب (+) في البطارية؟", listOf("الأسود (-)", "الأحمر (+)", "الأخضر"), 1, "دقيق! القطب الأحمر هو الموجب (+) والأسود هو السالب (-)."),
                HotspotQuestion("5/5: كم يبلغ العمر الافتراضي لهذه البطارية؟", listOf("500 دورة", "4000 دورة (10 سنوات)", "سنة واحدة"), 1, "أحسنت! بطاريات الليثيوم تدوم لآلاف الدورات بكفاءة عالية.")
            ),
            successExplanationAr = "أصبحت خبيراً في قراءة بيانات البطاريات الشمسية!"
        ),
        CourseStation(
            number = 3,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "عالم الأسلاك والمقاطع",
            iconRes = R.drawable.cables,
            engineType = StationEngineType.DRAG_AND_DROP,
            ultraIntroAr = "اختيار مقطع السلك الخطأ يسبب سخونة واحتراق! تذكر أن النحاس أفضل توصيلاً من الألمنيوم.",
            taskPromptAr = "اسحب السلك المناسب لكل حمل كهربائي:",
            dragRounds = listOf(
                DragDropRound("دائرة إنارة منزلية LED (تيار خفيف)", R.drawable.ic_elec_led, listOf("1.5 mm² نحاس", "16 mm² ألمنيوم", "0.5 mm²"), 0, "ممتاز! سلك 1.5 ملم² نحاس مثالي لدوائر الإنارة."),
                DragDropRound("ثلاجة وغسالة ملابس منزلية", R.drawable.ic_plug, listOf("1.5 mm²", "2.5 mm² نحاس", "16 mm²"), 1, "صحيح! الأباريز والأجهزة المتوسطة تحتاج سلك 2.5 ملم² نحاس."),
                DragDropRound("توصيل مصفوفة الألواح الشمسية للمنظم", R.drawable.solar_panel, listOf("1.5 mm²", "6 mm² نحاس معزول DC", "2.5 mm² ألمنيوم"), 1, "رائع! سلك 6 ملم² نحاس يمنع هبوط الجهد من الألواح."),
                DragDropRound("توصيل البطارية بالإنفرتر (تيار عالي جداً)", R.drawable.car_battery, listOf("2.5 mm²", "4 mm²", "16 mm² نحاس مرن"), 2, "تصرف محترف! كابل 16 ملم² يتحمل الأمبير العالي للبطارية دون سخونة.")
            ),
            successExplanationAr = "ممتاز! أتقنت اختيار مقاطع الأسلاك النحاسية المناسبة لكل حمل."
        ),
        CourseStation(
            number = 4,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "الحماية والقواطع (الأمانات)",
            iconRes = R.drawable.ic_elec_fuse,
            engineType = StationEngineType.DRAG_AND_DROP,
            ultraIntroAr = "القواطع تحمي الأسلاك والأجهزة من الحريق! انتبه للفرق بين قواطع AC وقواطع DC.",
            taskPromptAr = "اسحب القاطع المناسب لحماية كل دائرة:",
            dragRounds = listOf(
                DragDropRound("حماية دائرة الإنارة (أحمال خفيفة)", R.drawable.ic_elec_led, listOf("قاطع 10A AC", "قاطع 63A AC", "بدون قاطع"), 0, "صحيح! قاطع 10 أمبير يحمي أسلاك الإنارة الرفيعة."),
                DragDropRound("حماية سخان الماء أو المكيف المنزلي", R.drawable.ic_plug, listOf("قاطع 10A AC", "قاطع 16A AC", "فيوز 2A"), 1, "ممتاز! قاطع 16 أمبير مناسب للأحمال الحرارية المتوسطة."),
                DragDropRound("حماية خط البطاريات الشمسية (تيار مستمر)", R.drawable.car_battery, listOf("قاطع AC عادي", "قاطع DC خاص 63A", "سلك نحاسي"), 1, "قاعدة أمان ذهبية! يجب استخدام قاطع DC مخصص لإطفاء القوس الكهربائي للبطارية.")
            ),
            successExplanationAr = "أحسنت! أتقنت اختيار قواطع الحماية AC و DC."
        ),
        CourseStation(
            number = 5,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "بطاقة هوية اللوح الشمسي",
            iconRes = R.drawable.solar_panel,
            engineType = StationEngineType.HOTSPOT_LABEL,
            ultraIntroAr = "خلف كل لوح شمسي بطاقة هوية تحدد قدرته القصوى وفولت الدائرة المفتوحة وتيار القصر.",
            taskPromptAr = "اضغط مباشرة على الرقم الصحيح في ملصق اللوح الشمسي:",
            labelHeaderAr = "MONOCRYSTALLINE SOLAR MODULE",
            labelSpecsAr = "Max Power (Pmax): 450W\nOpen Circuit Voltage (Voc): 49.5V\nShort Circuit Current (Isc): 11.4A",
            hotspotQuestions = listOf(
                HotspotQuestion("أين توجد قدرة اللوح القصوى بالواط (Pmax)؟", listOf("450W", "49.5V", "11.4A"), 0, "صحيح! 450 واط هي القدرة القصوى للوح في الظروف القياسية."),
                HotspotQuestion("أين يوجد فولت الدائرة المفتوحة (Voc)؟", listOf("450W", "49.5V", "11.4A"), 1, "رائع! Voc = 49.5V هو أقصى جهد يخرجه اللوح قبل توصيله بالحمل."),
                HotspotQuestion("أين يوجد تيار القصر (Isc) بالأمبير؟", listOf("450W", "49.5V", "11.4A"), 2, "ممتاز! 11.4 أمبير هو أقصى تيار يمر عند قصر طرفي اللوح.")
            ),
            successExplanationAr = "رائع! تستطيع الآن قراءة أي لوح شمسي في السوق."
        ),
        CourseStation(
            number = 6,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "تحدي المطابقة (مراجعة وتثبيت)",
            iconRes = R.drawable.ic_elec_ic,
            engineType = StationEngineType.COLUMN_MATCH,
            ultraIntroAr = "لنثبّت ما تعلمناه! صِل كل مكون في العمود الأيمن بوظيفته الصحيحة في العمود الأيسر.",
            taskPromptAr = "اختر العنصر ثم اضغط على وظيفته المطابقة:",
            matchPairs = listOf(
                StationMatchPair("اللوح الشمسي", "يحوّل الضوء إلى كهرباء DC", R.drawable.solar_panel),
                StationMatchPair("الإنفرتر الشمسي", "يحوّل DC إلى 220V AC", R.drawable.ic_elec_transformer),
                StationMatchPair("البطارية الشمسية", "تخزّن الطاقة للاستخدام الليلي", R.drawable.car_battery),
                StationMatchPair("القاطع الكهربائي", "يفصل الدائرة عند زيادة التيار", R.drawable.ic_elec_fuse)
            ),
            successExplanationAr = "تطابق كامل 100%! ذاكرتك الهندسية حاضرة بقوة."
        ),
        CourseStation(
            number = 7,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "ملصقات الأجهزة المنزلية",
            iconRes = R.drawable.ic_plug,
            engineType = StationEngineType.HOTSPOT_LABEL,
            ultraIntroAr = "قبل تصميم أي منظومة شمسية، يجب أن نقرأ ملصق الاستهلاك بالواط على كل جهاز منزلي.",
            taskPromptAr = "اضغط على المعلومة الصحيحة من ملصقات الأجهزة الثلاثة:",
            labelHeaderAr = "الأجهزة: لمبة LED | سخان ماء | ثلاجة منزلية",
            labelSpecsAr = "اللمبة: 15W - 220V  |  السخان: 1500W - 220V - 50Hz\nالثلاجة: 180W - 220V - استهلاك سنوي 320 kWh",
            hotspotQuestions = listOf(
                HotspotQuestion("كم تبلغ قدرة سخان الماء بالواط؟", listOf("15W", "1500W", "180W"), 1, "دقيق! السخان يستهلك 1500 واط وهو حمل حراري كبير."),
                HotspotQuestion("كم تبلغ قدرة الثلاجة الكهربائية؟", listOf("15W", "1500W", "180W"), 2, "صحيح! الثلاجة قدرتها التشغيلية 180 واط."),
                HotspotQuestion("ما هو تردد الكهرباء المكتوب على ملصق السخان؟", listOf("50Hz", "320 kWh", "15W"), 0, "ممتاز! 50 هرتز هو التردد القياسي للشبكة والإنفرتر.")
            ),
            successExplanationAr = "رائع! معرفة استهلاك الأجهزة بالواط هو مفتاح حساب المنظومات."
        ),
        CourseStation(
            number = 8,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "عقل المنظومة (الإنفرتر)",
            iconRes = R.drawable.ic_elec_transformer,
            engineType = StationEngineType.DRAG_AND_DROP,
            ultraIntroAr = "يجب أن يتوافق جهد بطارية الإنفيرتر (12V أو 24V) مع البطاريات، وأن تكفي قدرته لتشغيل الأحمال.",
            taskPromptAr = "اختر الإنفيرتر المناسب لكل حالة تشغيل:",
            dragRounds = listOf(
                DragDropRound("لديك بطارية واحدة 12V وأحمال منزلية مجموعها 600W", R.drawable.car_battery, listOf("إنفرتر 1000W / 12V DC", "إنفرتر 3000W / 24V DC", "إنفرتر 300W / 12V"), 0, "صحيح! 1000W على 12V يناسب البطارية ويتحمل 600W بأمان."),
                DragDropRound("لديك بطاريتان موصولتان على التوالي (24V) وأحمال 1800W", R.drawable.ic_elec_transformer, listOf("إنفرتر 1000W / 12V", "إنفرتر 2500W / 24V DC", "إنفرتر 1500W / 48V"), 1, "ممتاز! جهد البطارية 24V والقدرة 2500W تغطي الـ 1800W باريحية.")
            ),
            successExplanationAr = "أحسنت! اختيار الإنفيرتر الصحيح يحمي المنظومة من التوقف المفاجئ."
        ),
        CourseStation(
            number = 9,
            phaseTitleAr = "المرحلة 1: التعرف وقراءة البيانات",
            titleAr = "أدوات الصيانة (كاوي اللحام)",
            iconRes = R.drawable.ic_lightning,
            engineType = StationEngineType.HOTSPOT_LABEL,
            ultraIntroAr = "الحرارة الزائدة لكاوي اللحام تحرق مسارات البورد النحاسية، والحرارة المنخفضة لا تذيب القصدير جيداً!",
            taskPromptAr = "اقرأ بطاقة كاوي اللحام وأجب عن الأسئلة:",
            labelHeaderAr = "DIGITAL SOLDERING IRON",
            labelSpecsAr = "Power: 60W  |  Input: 220V AC\nTemp Range: 200°C - 450°C  |  Tip: Fine Conical",
            hotspotQuestions = listOf(
                HotspotQuestion("ما هي قدرة كاوي اللحام بالواط؟", listOf("60W", "220V", "450°C"), 0, "صحيح! 60 واط قدرة مثالية لأعمال الصيانة الإلكترونية."),
                HotspotQuestion("ما هي درجة الحرارة الأنسب للحام الأسلاك الدقيقة دون حرق البورد؟", listOf("200°C (بارد جداً)", "320°C - 350°C (مثالي)", "450°C (حارق للبورد)"), 1, "تصرف فني محترف! 320°C-350°C تذيب القصدير بسرعة دون إتلاف البورد.")
            ),
            successExplanationAr = "ممتاز! أنهيت المرحلة الأولى بالكامل."
        ),
        CourseStation(
            number = 10,
            phaseTitleAr = "المرحلة 2: الدوائر الكهربائية والإلكترونية",
            titleAr = "مختبر الدائرة الكهربائية التفاعلية",
            iconRes = R.drawable.ic_elec_led,
            engineType = StationEngineType.CIRCUIT_LAB,
            ultraIntroAr = "أمامك بطارية ولمبة بأسلاك حقيقية! جرّب إضافة القطع من الشريط السفلي ولاحظ تأثيرها على الإضاءة.",
            taskPromptAr = "اختبر إضافة القطع التالية إلى الدائرة التفاعلية:",
            labOptions = listOf(
                LabActionOption("إضافة مقاومة (Resistor) على التوالي", true, "💡 إضاءة اللمبة خفتت (انخفض التيار)", "لاحظت؟ المقاومة قللت مرور الإلكترونات فخفتت إضاءة اللمبة!"),
                LabActionOption("توصيل لمبة ثانية على التوازي (Parallel)", true, "💡💡 اللمبتان تضيئان بقوة كاملة!", "في التوازي تأخذ كل لمبة نفس جهد البطارية فتبقى الإضاءة قوية!"),
                LabActionOption("توصيل لمبة ثانية على التوالي (Series)", true, "🔅🔅 إضاءة اللمبتين ضعيفة (تقسّم الجهد)", "في التوالي يتقسم الجهد بين اللمبتين فتضعف الإضاءة!")
            ),
            successExplanationAr = "رائع! فهمت عملياً الفرق بين التوالي والتوازي وتأثير المقاومة."
        ),
        CourseStation(
            number = 11,
            phaseTitleAr = "المرحلة 2: الدوائر الكهربائية والإلكترونية",
            titleAr = "لغة المهندسين (الرموز المبسطة)",
            iconRes = R.drawable.ic_elec_resistor,
            engineType = StationEngineType.COLUMN_MATCH,
            ultraIntroAr = "المهندسون يرسمون المخططات برموز موحدة عالمياً. اربط كل قطعة حقيقية برمزها الهندسي!",
            taskPromptAr = "صِل القطعة الحقيقية بالرمز الهندسي الصحيح:",
            matchPairs = listOf(
                StationMatchPair("البطارية (Battery)", "خط طويل (+) وخط قصير (-)", R.drawable.car_battery),
                StationMatchPair("المقاومة (Resistor)", "خط متعرج (Zigzag / المستطيل)", R.drawable.ic_elec_resistor),
                StationMatchPair("المفتاح (Switch)", "قاطع يفتح ويغلق مسار السلك", R.drawable.ic_elec_switch),
                StationMatchPair("الدايود / LED", "مثلث يشير إلى خط عمودي", R.drawable.ic_elec_led)
            ),
            successExplanationAr = "ممتاز! تستطيع الآن قراءة رموز المخططات الإلكترونية."
        ),
        CourseStation(
            number = 12,
            phaseTitleAr = "المرحلة 3: القياس والفحص بالملتيميتر",
            titleAr = "فحص القطع الإلكترونية بالملتيميتر",
            iconRes = R.drawable.ic_elec_fuse,
            engineType = StationEngineType.MULTIMETER_SIM,
            ultraIntroAr = "نريد فحص فيوز وسلك مقطوع للتأكد من التوصيلية. أي وضع نختار على الملتيميتر؟",
            taskPromptAr = "اضبط الملتيميتر على وضع الجرس/التوصيلية والمس طرفي الفيوز السليم:",
            targetComponentNameAr = "فيوز زجاجي وسلك توصيل (غير موصلين بالكهرباء)",
            targetImageRes = R.drawable.ic_elec_fuse,
            requiredDial = MultimeterDialMode.BUZZER,
            fatalDials = emptySet(),
            expectedReading = "000 Ω  🔊 BEEP!",
            nonFatalHintsAr = mapOf(
                MultimeterDialMode.DC_VOLT to "الفيوز غير موصل ببطارية. اختر وضع الجرس 🔊 لسماع الصفارة.",
                MultimeterDialMode.AC_VOLT to "لا يوجد جهد AC هنا. اختر وضع الجرس 🔊.",
                MultimeterDialMode.OHM to "وضع الأوم يعطي المقاومة، لكن لفحص التوصيل السريع اختر الجرس 🔊."
            ),
            successExplanationAr = "بييييب! الصفارة تعني أن المسار متصل والفيوز سليم 100%."
        ),
        CourseStation(
            number = 13,
            phaseTitleAr = "المرحلة 3: القياس والفحص بالملتيميتر",
            titleAr = "قياس جهد البطارية (واحذر مصيدة 220V!)",
            iconRes = R.drawable.car_battery,
            engineType = StationEngineType.MULTIMETER_SIM,
            ultraIntroAr = "تنبيه! بجانب البطارية يوجد مقبس كهرباء منزلي 220V AC كمصيدة. اضبط القرص على DC Volt لقياس البطارية بأمان!",
            taskPromptAr = "اختر الوضع الصحيح لقياس جهد البطارية (12V DC):",
            targetComponentNameAr = "بطارية 12V DC (احذر وضع الأوم أو الجرس!)",
            targetImageRes = R.drawable.car_battery,
            requiredDial = MultimeterDialMode.DC_VOLT,
            fatalDials = setOf(MultimeterDialMode.OHM, MultimeterDialMode.BUZZER),
            expectedReading = "12.65 V DC (مشحونة)",
            nonFatalHintsAr = mapOf(
                MultimeterDialMode.AC_VOLT to "البطارية تيار مستمر DC وأنت على وضع AC! حوّل القرص إلى V⎓."
            ),
            successExplanationAr = "12.65V تعني أن البطارية مشحونة بالكامل وفي حالة ممتازة!"
        ),
        CourseStation(
            number = 14,
            phaseTitleAr = "المرحلة 3: القياس والفحص بالملتيميتر",
            titleAr = "قياس الألواح الشمسية والكلامب أمبير",
            iconRes = R.drawable.solar_panel,
            engineType = StationEngineType.MULTIMETER_SIM,
            ultraIntroAr = "لقياس التيار العالي المار في السلك دون قطعه، نستخدم الكلامب أمبير (Clamp Meter) حول سلك واحد فقط!",
            taskPromptAr = "اختر وضع الكلامب أمبير (Clamp Amp) لقياس تيار السلك دون قطعه:",
            targetComponentNameAr = "كابل شحن الألواح الشمسية (قياس التيار)",
            targetImageRes = R.drawable.cables,
            requiredDial = MultimeterDialMode.CLAMP_AMP,
            fatalDials = setOf(MultimeterDialMode.OHM, MultimeterDialMode.BUZZER),
            expectedReading = "9.80 A (تيار الشحن)",
            nonFatalHintsAr = mapOf(
                MultimeterDialMode.DC_VOLT to "الفولت يقاس على التوازي، أما قياس تيار السلك دون قطعه فيتم بوضع الكلامب أمبير A~.",
                MultimeterDialMode.AC_VOLT to "هذا وضع الفولت المتردد. اختر وضع الكلامب أمبير A~."
            ),
            successExplanationAr = "ممتاز! الكلامب أمبير يقرأ المجال المغناطيسي حول السلك ويعطيك الأمبير بأمان."
        ),
        CourseStation(
            number = 15,
            phaseTitleAr = "المرحلة 3: القياس والفحص بالملتيميتر",
            titleAr = "فحص التوصيلات والقطبية المجهولة",
            iconRes = R.drawable.solar_panel,
            engineType = StationEngineType.MULTIMETER_SIM,
            ultraIntroAr = "أمامنا سلكان أسودان خارجان من لوح شمسي بدون ألوان! إذا ظهرت علامة (-) على الشاشة فالأطراف معكوسة.",
            taskPromptAr = "اضبط الملتيميتر على DC Volt لتحديد القطب الموجب من السالب وتصحيح القطبية:",
            targetComponentNameAr = "أسلاك لوح شمسي مجهولة القطبية",
            targetImageRes = R.drawable.solar_panel,
            requiredDial = MultimeterDialMode.DC_VOLT,
            fatalDials = setOf(MultimeterDialMode.OHM, MultimeterDialMode.BUZZER),
            expectedReading = "+38.4 V DC (تم تصحيح القطبية ✓)",
            hasPolarityTrap = true,
            nonFatalHintsAr = mapOf(
                MultimeterDialMode.AC_VOLT to "تحديد القطبية (+ و -) يتم فقط على وضع الفولت المستمر V⎓!"
            ),
            successExplanationAr = "عبقري! اختفاء إشارة السالب (-) يؤكد أن المجس الأحمر على السلك الموجب (+) تماماً."
        ),
        CourseStation(
            number = 16,
            phaseTitleAr = "المرحلة 4: التطبيق العملي والصيانة الشاملة",
            titleAr = "توصيل البطاريات (توالي أم توازي؟)",
            iconRes = R.drawable.car_battery,
            engineType = StationEngineType.CIRCUIT_LAB,
            ultraIntroAr = "لديك بطاريتان (12V 100Ah). انتبه! توصيل موجب الأولى بموجب الثانية مع سالب الأولى بسالب الثانية يرفع السعة، أما عكس ذلك فيسبب قصراً!",
            taskPromptAr = "نفّذ التوصيلين الصحيحين دون إحداث قصر كهربائي (Short Circuit):",
            labOptions = listOf(
                LabActionOption("موجب الأولى مع سالب الثانية (توالي 24V / 100Ah)", true, "🔋+🔋 = 24V DC / 100Ah", "ممتاز! التوصيل على التوالي ضاعف الجهد إلى 24 فولت!"),
                LabActionOption("موجب مع موجب وسالب مع سالب (توازي 12V / 200Ah)", true, "🔋||🔋 = 12V DC / 200Ah", "رائع! التوصيل على التوازي ضاعف السعة التخزينية إلى 200 أمبير-ساعة!"),
                LabActionOption("توصيل موجب وسالب نفس البطارية معاً!", false, "💥 قصر كهربائي خطير!", "توقف! هذا قصر مباشر (Short Circuit) يسبب شرارة وتلف البطارية!", isDangerousShort = true)
            ),
            successExplanationAr = "أحسنت! أصبحت تتقن توصيل بنوك البطاريات بأمان واحترافية."
        ),
        CourseStation(
            number = 17,
            phaseTitleAr = "المرحلة 4: التطبيق العملي والصيانة الشاملة",
            titleAr = "بناء منظومة شمسية مصغرة",
            iconRes = R.drawable.solar_panel,
            engineType = StationEngineType.CIRCUIT_LAB,
            ultraIntroAr = "القاعدة الذهبية في التركيب: وصّل البطارية بمنظم الشحن أولاً ليتعرف المنظم على جهد النظام (12V/24V) قبل وصول كهرباء الألواح!",
            taskPromptAr = "طبّق خطوات التركيب الآمن بالترتيب الصحيح:",
            labOptions = listOf(
                LabActionOption("1. توصيل البطارية بمنظم الشحن أولاً مع قاطع DC", true, "✓ تم تعريف جهد البطارية في المنظم", "ممتاز! هذه أهم خطوة لحماية منظم الشحن من الاحتراق."),
                LabActionOption("2. توصيل الألواح الشمسية بمنظم الشحن", true, "✓ بدأ شحن البطارية من الشمس", "رائع! المنظم الآن ينظم تيار الألواح ويشحن البطارية بأمان."),
                LabActionOption("3. توصيل الإنفيرتر بالبطارية وتشغيل الأحمال", true, "✓ المنظومة تعمل بكفاءة 100%", "اكتملت المنظومة الشمسية بنجاح وأمان تام!")
            ),
            successExplanationAr = "مبارك! بنيت منظومة طاقة شمسية متكاملة بالترتيب الهندسي الصحيح."
        ),
        CourseStation(
            number = 18,
            phaseTitleAr = "المرحلة 4: التطبيق العملي والصيانة الشاملة",
            titleAr = "مدير الطاقة (حساب الأحمال)",
            iconRes = R.drawable.ic_elec_transformer,
            engineType = StationEngineType.CIRCUIT_LAB,
            ultraIntroAr = "لدينا إنفرتر بقدرة 1000W. إذا تجاوز مجموع الأجهزة 1000W سيتوقف الإنفيرتر بسبب الحمل الزائد (Overload)!",
            taskPromptAr = "اختر التوليفات الآمنة التي لا تتجاوز قدرة الإنفيرتر (1000W):",
            labOptions = listOf(
                LabActionOption("تشغيل اللمبات (50W) + التلفاز (100W) + الثلاجة (150W)", true, "المجموع: 300W / 1000W (آمن ✓)", "ممتاز! 300 واط أقل بكثير من حد الإنفيرتر ويعمل باستقرار."),
                LabActionOption("تشغيل المكيف (1500W) مع الثلاجة (150W)", false, "⚠️ OVERLOAD! المجموع 1650W > 1000W", "تحذير Overload! المكيف وحده 1500W ويتجاوز قدرة الإنفيرتر 1000W!", isDangerousShort = true),
                LabActionOption("إطفاء المكيف والاكتفاء بالأحمال الأساسية (300W)", true, "✓ عاد الإنفيرتر للعمل الطبيعي", "إدارة ذكية للطاقة! دائماً راقب مجموع الواط للأجهزة.")
            ),
            successExplanationAr = "رائع! أصبحت مديراً محترفاً للأحمال الكهربائية."
        ),
        CourseStation(
            number = 19,
            phaseTitleAr = "المرحلة 4: التطبيق العملي والصيانة الشاملة",
            titleAr = "طبيب الصيانة (اكتشاف الأعطال)",
            iconRes = R.drawable.ic_elec_fuse,
            engineType = StationEngineType.MULTIMETER_SIM,
            ultraIntroAr = "منظومة شمسية متوقفة عن العمل! فحصنا اللوح الشمسي ووجدناه سليماً. الآن افحص الفيوز الرئيسي بالملتيميتر!",
            taskPromptAr = "اضبط الملتيميتر على وضع الجرس/الأوم لاكتشاف الفيوز التالف:",
            targetComponentNameAr = "الفيوز الرئيسي للمنظومة (فحص العطل)",
            targetImageRes = R.drawable.ic_elec_fuse,
            requiredDial = MultimeterDialMode.BUZZER,
            fatalDials = setOf(MultimeterDialMode.AC_VOLT),
            expectedReading = "OL (لا توجد صفارة - الفيوز محروق!) ← تم الاستبدال ✓",
            nonFatalHintsAr = mapOf(
                MultimeterDialMode.DC_VOLT to "لفحص سلامة الفيوز المفصول اختر وضع الجرس 🔊.",
                MultimeterDialMode.OHM to "ممتاز! قراءة OL تعني أن الفيوز مقطوع، واستخدام الجرس 🔊 أسرع."
            ),
            successExplanationAr = "تشخيص طبيب صيانة محترف! استبدلنا الفيوز المحروق وعادت المنظومة للعمل."
        ),
        CourseStation(
            number = 20,
            phaseTitleAr = "المرحلة 4: التطبيق العملي والصيانة الشاملة",
            titleAr = "التحدي النهائي وشهادة التخرج",
            iconRes = R.drawable.hello,
            engineType = StationEngineType.CIRCUIT_LAB,
            ultraIntroAr = "طلب عميل: 'أريد تشغيل ثلاجة ولمبات وتلفاز في مزرعة بدون كهرباء'. أنجز الخطوات الثلاث لتحصل على شهادتك!",
            taskPromptAr = "أكمل مشروع العميل من الصفر حتى التسليم:",
            labOptions = listOf(
                LabActionOption("1. تجهيز لوح 450W + بطارية 12V 100Ah + كابل 6mm² + إنفرتر 1000W", true, "✓ تم تجهيز المعدات بالمقاسات الصحيحة", "اختيار مثالي يغطي الثلاجة واللمبات والتلفاز بكفاءة!"),
                LabActionOption("2. توصيل البطارية بالمنظم أولاً ثم اللوح ثم القواطع والإنفرتر", true, "✓ التوصيل مطابق لمعايير الأمان", "توصيل نظيف وآمن 100% بدون أي أخطاء قطبية!"),
                LabActionOption("3. فحص الخرج النهائي بالملتيميتر (220V AC مستقر)", true, "✓ 220V AC سليم — مبروك شهادة التخرج!", "ألف مبروك يا مهندس! لقد أتممت جميع المستويات الـ 20 بنجاح!")
            ),
            successExplanationAr = "تهانينا! لقد حصلت على شهادة إتمام المستوى الأول من أكاديمية ULTRA ONE!"
        )
    )
}