package com.example.data

import com.example.model.BodySystem
import com.example.model.DiseaseCondition

internal object SymptomsCatalogData {
    val conditions: List<DiseaseCondition> = listOf(
        DiseaseCondition(
            id = "common_cold",
            nameFa = "سرماخوردگی ویروسی",
            latinName = "Acute Viral Nasopharyngitis",
            system = BodySystem.RESPIRATORY,
            shortSummaryFa = "عفونت خفیف مجاری تنفسی فوقانی با آبریزش بینی، گلودرد و عطسه.",
            commonSymptoms = listOf("آبریزش یا گرفتگی بینی", "گلودرد خفیف", "عطسه و سرفه خشک", "تب خفیف و خستگی"),
            possibleCauses = listOf("راینوویروس‌ها و سایر ویروس‌های تنفسی فصلی", "تماس نزدیک با قطرات تنفسی فرد مبتلا"),
            selfCareTips = listOf("استراحت کافی و مصرف مایعات گرم", "شستشوی بینی با سرم فیزیولوژی (نرمال سالین)", "استفاده از بخور سرد یا گرم و غرغره آب نمک ولرم"),
            redFlags = listOf("تب بالای ۳۹ درجه که بیش از ۳ روز ادامه یابد", "تنگی نفس، خس‌خس سینه یا درد قفسه سینه", "گلودرد شدید همراه با چرک لوزه بدون آبریزش بینی"),
            recommendedSpecialistFa = "پزشک عمومی یا متخصص داخلی",
            relatedDrugIds = listOf("acetaminophen", "cetirizine")
        ),
        DiseaseCondition(
            id = "influenza",
            nameFa = "آنفولانزای فصلی",
            latinName = "Seasonal Influenza",
            system = BodySystem.RESPIRATORY,
            shortSummaryFa = "عفونت ویروسی حاد تنفسی با شروع ناگهانی تب بالا، بدن‌درد و کوفتگی شدید.",
            commonSymptoms = listOf("تب بالای ۳۸.۵ درجه و لرز", "بدن‌درد و کوفتگی عضلانی شدید", "سردرد و ضعف ناگهانی", "سرفه خشک و گلودرد"),
            possibleCauses = listOf("ویروس آنفولانزا تیپ A یا B"),
            selfCareTips = listOf("استراحت مطلق در ۴۸ تا ۷۲ ساعت اول", "نوشیدن مداوم آب، سوپ و مایعات حاوی الکترولیت", "پرهیز از مصرف خودسرانه آنتی‌بیوتیک"),
            redFlags = listOf("تنگی نفس یا تنفس سریع و سطحی", "کبودی لب‌ها یا گیجی و خواب‌آلودگی شدید", "بازگشت مجدد تب و سرفه چرکی پس از بهبود موقت"),
            recommendedSpecialistFa = "پزشک عمومی یا متخصص عفونی",
            relatedDrugIds = listOf("acetaminophen", "ibuprofen")
        ),
        DiseaseCondition(
            id = "asthma_bronchitis",
            nameFa = "آسم و برونشیت حاد",
            latinName = "Asthma / Acute Bronchitis",
            system = BodySystem.RESPIRATORY,
            shortSummaryFa = "التهاب و تنگی راه‌های هوایی که با خس‌خس سینه و سرفه‌های حمله‌ای بروز می‌کند.",
            commonSymptoms = listOf("خس‌خس سینه به‌ویژه شب‌ها", "تنگی نفس و احساس فشار در سینه", "سرفه‌های خشک یا خلط‌دار طولانی"),
            possibleCauses = listOf("حساسیت به گردوغبار، دود، هوای سرد یا ورزش", "عفونت ویروسی برونش‌ها"),
            selfCareTips = listOf("دوری از دود سیگار، عطرهای تند و آلودگی هوا", "استفاده منظم از اسپری‌های تجویز شده توسط پزشک", "پرهیز از قرار گرفتن ناگهانی در هوای بسیار سرد"),
            redFlags = listOf("ناتوانی در کامل کردن جملات به‌علت تنگی نفس", "استفاده شدید از عضلات گردن و دنده برای نفس کشیدن", "عدم بهبود با اسپری نجات‌دهنده (سالبوتامول)"),
            recommendedSpecialistFa = "متخصص ریه یا آلرژی و ایمونولوژی",
            relatedDrugIds = listOf("montelukast", "cetirizine")
        ),
        DiseaseCondition(
            id = "acute_sinusitis",
            nameFa = "سینوزیت حاد",
            latinName = "Acute Rhinosinusitis",
            system = BodySystem.RESPIRATORY,
            shortSummaryFa = "التهاب حفره‌های سینوسی صورت همراه با درد پیشانی، گونه و ترشحات غلیظ بینی.",
            commonSymptoms = listOf("احساس فشار و درد در پیشانی یا زیر چشم‌ها", "گرفتگی بینی و کاهش حس بویایی", "ترشح پشت حلق و سردرد تشدیدشونده هنگام خم شدن"),
            possibleCauses = listOf("تورم مخاط پس از سرماخوردگی یا آلرژی", "عفونت باکتریایی ثانویه در موارد طولانی‌تر از ۱۰ روز"),
            selfCareTips = listOf("شستشوی روزانه بینی با سرم شستشو", "استنشاق بخار آب گرم و کمپرس گرم روی صورت", "نوشیدن آب فراوان برای رقیق شدن ترشحات"),
            redFlags = listOf("تورم یا قرمزی اطراف چشم و اختلال بینایی", "سردرد بسیار شدید همراه با سفتی گردن", "تب بالا و تداوم علایم بیش از ۱۰ روز بدون بهبود"),
            recommendedSpecialistFa = "متخصص گوش، حلق و بینی (ENT)",
            relatedDrugIds = listOf("acetaminophen", "amoxicillin", "cetirizine")
        ),
        DiseaseCondition(
            id = "gerd",
            nameFa = "رفلاکس معده و سوزش سر دل",
            latinName = "Gastroesophageal Reflux Disease (GERD)",
            system = BodySystem.DIGESTIVE,
            shortSummaryFa = "برگشت اسید معده به مری که باعث سوزش پشت جناغ سینه و طعم ترش در گلو می‌شود.",
            commonSymptoms = listOf("سوزش سر دل پس از غذا یا هنگام دراز کشیدن", "برگشت مایع ترش یا تلخ به گلو", "احساس گیر کردن لقمه یا سرفه خشک شبانه"),
            possibleCauses = listOf("ضعف دریچه تحتانی مری", "وعده‌های حجیم، غذاهای چرب، کافئین یا دراز کشیدن بلافاصله بعد از غذا"),
            selfCareTips = listOf("فاصله حداقل ۳ ساعته بین شام و خواب", "بالا آوردن شیب زیر سر هنگام خواب", "پرهیز از غذاهای تند، سرخ‌کردنی، نوشابه و مصرف دخانیات"),
            redFlags = listOf("درد قفسه سینه همراه با تعریق، تنگی نفس یا انتشار به بازو و فک", "بلع دردناک، گیر کردن غذا یا استفراغ خونی و مدفوع سیاه‌رنگ", "کاهش وزن بی‌دلیل یا کم‌خونی"),
            recommendedSpecialistFa = "فوق تخصص گوارش و کبد",
            relatedDrugIds = listOf("omeprazole", "pantoprazole")
        ),
        DiseaseCondition(
            id = "gastroenteritis",
            nameFa = "گاستروانتریت حاد (عفونت معده و روده)",
            latinName = "Acute Gastroenteritis",
            system = BodySystem.DIGESTIVE,
            shortSummaryFa = "التهاب حاد دستگاه گوارش با اسهال، تهوع، استفراغ و دل‌پیچه.",
            commonSymptoms = listOf("اسهال آبکی", "تهوع و استفراغ", "کرامپ و دل‌پیچه شکمی", "تب خفیف و بی‌اشتهایی"),
            possibleCauses = listOf("مسمومیت غذایی یا آب آلوده", "عفونت ویروسی (مانند نوروویروس) یا باکتریایی"),
            selfCareTips = listOf("جبران آب و املاح با محلول ORS به‌صورت جرعه‌جرعه", "مصرف غذاهای سبک مثل برنج ساده، موز و نان تست پس از توقف استفراغ", "پرهیز موقت از لبنیات پرچرب، شیرینی و کافئین"),
            redFlags = listOf("علایم کم‌آبی شدید: خشکی شدید دهان، سرگیجه هنگام ایستادن یا قطع ادرار", "وجود خون یا مخاط در مدفوع یا اسهال سیاه", "تب بالای ۳۸.۵ درجه یا درد شدید و متمرکز در پایین راست شکم"),
            recommendedSpecialistFa = "متخصص داخلی یا گوارش",
            relatedDrugIds = listOf("azithromycin", "ciprofloxacin")
        ),
        DiseaseCondition(
            id = "hypertension",
            nameFa = "فشار خون بالا",
            latinName = "Essential Hypertension",
            system = BodySystem.CARDIOVASCULAR,
            shortSummaryFa = "افزایش پایدار فشار خون شریانی که اغلب بی‌علامت است و نیازمند پایش منظم دارد.",
            commonSymptoms = listOf("معمولاً بدون علامت واضح در مراحل اولیه", "سردرد پس‌سری به‌ویژه صبح‌ها", "سرگیجه خفیف، وزوز گوش یا خون‌دماغ گاه‌به‌گاه"),
            possibleCauses = listOf("ژنتیک، رژیم پرنمک و کم‌تحرکی", "استرس مزمن، اضافه‌وزن یا بیماری‌های کلیوی"),
            selfCareTips = listOf("کاهش مصرف نمک به کمتر از ۵ گرم در روز", "پیاده‌روی منظم و حفظ وزن متعادل", "ثبت دقیق فشار خون در حالت نشسته پس از ۵ دقیقه استراحت"),
            redFlags = listOf("فشار خون بالاتر از ۱۸۰/۱۲۰ میلی‌متر جیوه", "درد قفسه سینه، تنگی نفس یا تپش قلب شدید", "ضعف ناگهانی یک سمت بدن، اختلال تکلم یا تاری دید ناگهانی"),
            recommendedSpecialistFa = "متخصص قلب و عروق یا داخلی",
            relatedDrugIds = listOf("losartan", "amlodipine")
        ),
        DiseaseCondition(
            id = "angina_chest_pain",
            nameFa = "درد قفسه سینه و هشدارهای قلبی",
            latinName = "Chest Pain / Angina Warning",
            system = BodySystem.CARDIOVASCULAR,
            shortSummaryFa = "احساس فشار، سنگینی یا درد در مرکز قفسه سینه که نیازمند ارزیابی دقیق قلبی است.",
            commonSymptoms = listOf("فشار یا سنگینی پشت جناغ سینه", "انتشار درد به شانه چپ، بازو، گردن یا فک", "تنگی نفس هنگام فعالیت یا استرس"),
            possibleCauses = listOf("تنگی عروق کرونر قلب (آنژین صدری)", "اسپاسم مری، اضطراب شدید یا التهاب دیواره سینه"),
            selfCareTips = listOf("توقف فوری فعالیت بدنی هنگام بروز درد", "پرهیز از رانندگی توسط خود فرد در زمان درد فعال قفسه سینه"),
            redFlags = listOf("درد فشاری قفسه سینه بیش از ۵ دقیقه همراه با تعریق سرد یا تهوع", "تنگی نفس ناگهانی، سرگیجه یا احساس غش", "تماس فوری با اورژانس ۱۱۵ بدون اتلاف وقت"),
            recommendedSpecialistFa = "اورژانس و متخصص قلب و عروق",
            relatedDrugIds = listOf("aspirin", "atorvastatin")
        ),
        DiseaseCondition(
            id = "migraine",
            nameFa = "سردرد میگرنی",
            latinName = "Migraine Headache",
            system = BodySystem.NEUROLOGICAL,
            shortSummaryFa = "سردرد ضربان‌دار معمولاً یک‌طرفه همراه با حساسیت به نور، صدا و گاهی تهوع.",
            commonSymptoms = listOf("درد ضربان‌دار متوسط تا شدید در یک سمت سر", "حساسیت به نور و صدا", "تهوع و گاهی دیدن جرقه‌های نوری (اورا) پیش از شروع درد"),
            possibleCauses = listOf("زمینه ژنتیکی و تغییرات عروقی-عصبی مغز", "محرک‌هایی مانند کم‌خوابی، گرسنگی، استرس یا برخی غذاها"),
            selfCareTips = listOf("استراحت در اتاق تاریک و ساکت در شروع حمله", "قرار دادن کمپرس سرد روی پیشانی یا شقیقه", "تنظیم ساعت خواب و نوشیدن آب کافی"),
            redFlags = listOf("شدیدترین و ناگهانی‌ترین سردرد عمر (رعدآسا) در چند ثانیه", "سردرد همراه با تب، سفتی گردن، تشنج یا اختلال تکلم و بینایی", "سردرد جدید پس از ۵۰ سالگی یا بعد از ضربه به سر"),
            recommendedSpecialistFa = "متخصص مغز و اعصاب (نورولوژی)",
            relatedDrugIds = listOf("ibuprofen", "naproxen", "acetaminophen")
        ),
        DiseaseCondition(
            id = "allergic_rhinitis",
            nameFa = "آلرژی فصلی و رینیت آلرژیک",
            latinName = "Allergic Rhinitis",
            system = BodySystem.DERMATOLOGY,
            shortSummaryFa = "واکنش سیستم ایمنی به گرده گیاهان، گردوغبار یا موی حیوانات با عطسه و خارش چشم.",
            commonSymptoms = listOf("عطسه‌های پی‌درپی صبحگاهی", "خارش و اشک‌ریزش چشم‌ها", "آبریزش شفاف و خارش گلو یا بینی"),
            possibleCauses = listOf("گرده درختان و گیاهان، مایت گردوغبار خانگی یا شوره حیوانات"),
            selfCareTips = listOf("بستن پنجره‌ها در ساعات اوج گرده‌افشانی", "تعویض لباس و شستشوی صورت پس از بازگشت از فضای باز", "استفاده منظم از اسپری شستشوی بینی"),
            redFlags = listOf("تورم ناگهانی لب‌ها، زبان یا گلو (آنژیوادم)", "تنگی نفس یا خس‌خس شدید سینه و افت فشار (آنافیلاکسی)"),
            recommendedSpecialistFa = "متخصص آلرژی یا گوش، حلق و بینی",
            relatedDrugIds = listOf("cetirizine", "montelukast")
        ),
        DiseaseCondition(
            id = "eczema_dermatitis",
            nameFa = "اگزما و درماتیت پوستی",
            latinName = "Atopic / Contact Dermatitis",
            system = BodySystem.DERMATOLOGY,
            shortSummaryFa = "التهاب، خشکی و خارش پوست به‌صورت لکه‌های قرمز یا پوسته‌دار.",
            commonSymptoms = listOf("خشکی و زبری پوست", "خارش شدید به‌ویژه در شب", "قرمزی، التهاب و گاهی ترک‌های ظریف پوستی"),
            possibleCauses = listOf("ضعف سد دفاعی پوست و زمینه آلرژیک", "تماس با شوینده‌های قوی، فلزات یا عطرهای حساسیت‌زا"),
            selfCareTips = listOf("مرطوب‌سازی مکرر با کرم‌های بدون عطر بلافاصله پس از حمام", "استفاده از آب ولرم به جای آب داغ", "پوشیدن لباس‌های نخی و آزاد"),
            redFlags = listOf("ترشح چرک زردرنگ، پوسته‌های عسلی یا گرمای موضعی پوست (عفونت ثانویه)", "تب همراه با تاول‌های گسترده پوستی"),
            recommendedSpecialistFa = "متخصص پوست و مو (درماتولوژی)",
            relatedDrugIds = listOf("cetirizine")
        ),
        DiseaseCondition(
            id = "uti",
            nameFa = "عفونت مجاری ادراری",
            latinName = "Urinary Tract Infection (UTI)",
            system = BodySystem.GENERAL_INFECTIOUS,
            shortSummaryFa = "عفونت باکتریایی مثانه یا مجاری ادراری با سوزش و تکرر ادرار.",
            commonSymptoms = listOf("سوزش و درد هنگام ادرار", "تکرر و فوریت ادرار", "کدورت یا بوی تند ادرار و درد خفیف زیر شکم"),
            possibleCauses = listOf("ورود باکتری‌های روده‌ای (شایع‌ترین: E. coli) به مجرای ادرار", "کم‌آبی بدن و نگه‌داشتن طولانی ادرار"),
            selfCareTips = listOf("نوشیدن آب فراوان در طول روز", "تخلیه منظم مثانه و عدم حبس ادرار", "انجام آزمایش و کشت ادرار پیش از شروع آنتی‌بیوتیک با نظر پزشک"),
            redFlags = listOf("تب و لرز همراه با درد پهلو یا کمر (احتمال درگیری کلیه)", "تهوع و استفراغ شدید یا وجود خون واضح در ادرار", "بروز علایم در دوران بارداری"),
            recommendedSpecialistFa = "متخصص اورولوژی، داخلی یا زنان",
            relatedDrugIds = listOf("ciprofloxacin", "acetaminophen")
        ),
        DiseaseCondition(
            id = "type2_diabetes",
            nameFa = "دیابت نوع ۲ و پایش قند خون",
            latinName = "Type 2 Diabetes Mellitus",
            system = BodySystem.GENERAL_INFECTIOUS,
            shortSummaryFa = "اختلال مزمن متابولیسم گلوکز همراه با مقاومت به انسولین و افزایش قند خون.",
            commonSymptoms = listOf("پرنوشی و تشنگی مداوم", "تکرر ادرار به‌ویژه شب‌ها", "خستگی، تاری دید گاه‌به‌گاه و تاخیر در بهبود زخم‌ها"),
            possibleCauses = listOf("زمینه ژنتیکی، اضافه‌وزن، کم‌تحرکی و مقاومت به انسولین"),
            selfCareTips = listOf("پایش منظم قند ناشتا و هموگلوبین A1c", "تغذیه متعادل با فیبر بالا و کاهش قندهای ساده", "معاینه روزانه پاها از نظر زخم یا تغییر رنگ"),
            redFlags = listOf("افت قند خون زیر ۷۰ همراه با لرزش، تعریق سرد و گیجی", "قند خون بسیار بالا همراه با تنفس سریع، درد شکم و بوی استون (کتواسیدوز)"),
            recommendedSpecialistFa = "فوق تخصص غدد و متابولیسم",
            relatedDrugIds = listOf("metformin", "atorvastatin")
        ),
        DiseaseCondition(
            id = "iron_deficiency_anemia",
            nameFa = "کم‌خونی فقر آهن",
            latinName = "Iron Deficiency Anemia",
            system = BodySystem.GENERAL_INFECTIOUS,
            shortSummaryFa = "کاهش هموگلوبین خون به‌علت کمبود ذخایر آهن بدن که باعث خستگی و رنگ‌پریدگی می‌شود.",
            commonSymptoms = listOf("خستگی زودرس و ضعف عمومی", "رنگ‌پریدگی پوست و داخل پلک", "تپش قلب یا تنگی نفس هنگام بالا رفتن از پله", "سرگیجه و ریزش مو"),
            possibleCauses = listOf("دیافت ناکافی آهن در رژیم غذایی یا اختلال جذب", "از دست رفتن خون (قاعدگی سنگین یا خونریزی گوارشی)"),
            selfCareTips = listOf("مصرف منابع آهن همراه با ویتامین C برای جذب بهتر", "فاصله زمانی بین مصرف مکمل آهن و چای، قهوه یا لبنیات", "بررسی علت زمینه‌ای از طریق آزمایش CBC و فریتین"),
            redFlags = listOf("درد قفسه سینه، غش یا تنگی نفس در حالت استراحت", "وجود خون در مدفوع یا مدفوع سیاه قیری‌رنگ"),
            recommendedSpecialistFa = "متخصص داخلی یا فوق تخصص خون (هماتولوژی)",
            relatedDrugIds = listOf()
        )
    )
}
