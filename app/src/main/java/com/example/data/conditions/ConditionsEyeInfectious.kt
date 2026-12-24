package com.example.data.conditions

import com.example.model.BodySystem
import com.example.model.DiseaseCondition

internal val eyeAndOralConditions: List<DiseaseCondition> = listOf(
    DiseaseCondition(
        id = "bacterial_conjunctivitis",
        nameFa = "ورم ملتحمه (عفونت چشم)",
        latinName = "Acute Conjunctivitis (Pink Eye)",
        system = BodySystem.EYE_ORAL,
        shortSummaryFa = "التهاب پرده شفاف چشم همراه با قرمزی، سوزش و ترشحات زردرنگ یا چسبندگی پلک‌ها.",
        commonSymptoms = listOf("قرمزی سفیدی چشم", "ترشح چسبناک زرد یا سبز به‌ویژه پس از بیداری", "خارش یا احساس جسم خارجی در چشم"),
        possibleCauses = listOf("عفونت باکتریایی یا ویروسی بسیار مسری", "آلرژی فصلی در موارد دارای خارش دوطرفه بدون چرک"),
        selfCareTips = listOf("شستشوی مداوم دست‌ها و عدم استفاده مشترک از حوله", "پاک‌کردن آرام ترشحات با گاز استریل و آب جوشیده سردشده", "توقف استفاده از لنز تماسی تا بهبود کامل"),
        redFlags = listOf("درد شدید چشم، کاهش یا تاری دید و حساسیت شدید به نور", "عدم بهبود پس از ۲ تا ۳ روز یا سابقه ضربه به چشم"),
        recommendedSpecialistFa = "متخصص چشم‌پزشکی",
        relatedDrugIds = listOf("ciprofloxacin_eye", "artificial_tears", "cetirizine")
    ),
    DiseaseCondition(
        id = "dry_eye_syndrome",
        nameFa = "خشکی چشم",
        latinName = "Dry Eye Syndrome",
        system = BodySystem.EYE_ORAL,
        shortSummaryFa = "کاهش تولید یا کیفیت اشک که باعث سوزش، خستگی چشم و احساس شن‌ریزه می‌شود.",
        commonSymptoms = listOf("سوزش، خارش و احساس وجود گردوخاک در چشم", "خستگی سریع چشم حین کار با موبایل و رایانه", "اشک‌ریزش واکنشی در هوای خشک یا باد"),
        possibleCauses = listOf("نگاه طولانی به صفحه‌نمایش و کاهش پلک‌زدن", "هوای خشک، باد، افزایش سن یا مصرف برخی داروها"),
        selfCareTips = listOf("قانون ۲۰-۲۰-۲۰: هر ۲۰ دقیقه نگاه به فاصله ۶ متری برای ۲۰ ثانیه", "استفاده از قطره اشک مصنوعی بدون نگه‌دارنده در مصرف مکرر", "نوشیدن آب کافی و استفاده از دستگاه بخور در اتاق خشک"),
        redFlags = listOf("درد شدید چشم، کاهش دید ناگهانی یا قرمزی یک‌طرفه شدید"),
        recommendedSpecialistFa = "متخصص چشم‌پزشکی",
        relatedDrugIds = listOf("artificial_tears", "omega_3")
    ),
    DiseaseCondition(
        id = "stye_hordeolum",
        nameFa = "گل‌مژه پلک",
        latinName = "Hordeolum (Stye)",
        system = BodySystem.EYE_ORAL,
        shortSummaryFa = "التهاب و عفونت موضعی غدد چربی لبه پلک به‌شکل برجستگی قرمز و دردناک.",
        commonSymptoms = listOf("توده کوچک، قرمز و دردناک روی لبه پلک", "تورم موضعی پلک و اشک‌ریزش خفیف"),
        possibleCauses = listOf("انسداد و عفونت باکتریایی فولیکول مژه یا غدد پلک"),
        selfCareTips = listOf("کمپرس گرم مرطوب روزی ۳ تا ۴ بار به‌مدت ۱۰ دقیقه", "هرگز گل‌مژه را فشار ندهید یا نترکانید", "پرهیز از آرایش چشم و لنز تماسی تا بهبود کامل"),
        redFlags = listOf("تورم و قرمزی گسترده کل پلک و اطراف چشم همراه با تب", "اختلال در حرکت چشم یا تاری دید"),
        recommendedSpecialistFa = "متخصص چشم‌پزشکی",
        relatedDrugIds = listOf("ciprofloxacin_eye", "acetaminophen")
    ),
    DiseaseCondition(
        id = "dental_caries_toothache",
        nameFa = "پوسیدگی و عفونت دندان (آبسه)",
        latinName = "Dental Caries / Periapical Abscess",
        system = BodySystem.EYE_ORAL,
        shortSummaryFa = "درد ضربان‌دار دندان ناشی از پوسیدگی عمیق، التهاب عصب یا عفونت ریشه.",
        commonSymptoms = listOf("درد تیرکشنده با گرما، سرما یا شیرینی", "درد ضربان‌دار مداوم و تورم لثه یا گونه در آبسه", "بوی بد دهان یا طعم ناخوشایند در دهان"),
        possibleCauses = listOf("تجمع پلاک میکروبی و پوسیدگی کنترل‌نشده دندان"),
        selfCareTips = listOf("مسکن فقط به‌صورت موقت است و درمان اصلی ترمیم یا عصب‌کشی توسط دندان‌پزشک است", "شستشوی ملایم دهان با آب نمک ولرم", "قرار دادن کمپرس سرد روی گونه در صورت تورم"),
        redFlags = listOf("تورم سریع صورت، گردن یا زیر زبان و مشکل در بلع و تنفس (اورژانسی)", "تب بالا و ناتوانی در باز کردن کامل دهان"),
        recommendedSpecialistFa = "دندان‌پزشک عمومی یا متخصص ریشه/جراح فک",
        relatedDrugIds = listOf("ibuprofen", "acetaminophen", "amoxicillin", "amoxiclav", "metronidazole")
    ),
    DiseaseCondition(
        id = "gingivitis_periodontitis",
        nameFa = "التهاب و خونریزی لثه",
        latinName = "Gingivitis / Periodontitis",
        system = BodySystem.EYE_ORAL,
        shortSummaryFa = "قرمزی، تورم و خونریزی لثه هنگام مسواک زدن در اثر تجمع جرم و پلاک.",
        commonSymptoms = listOf("خونریزی لثه هنگام مسواک یا نخ دندان", "قرمزی، تورم و حساسیت حاشیه لثه", "بوی بد پایدار دهان و تحلیل لثه در مراحل مزمن"),
        possibleCauses = listOf("بهداشت دهانی ناکافی و تجمع جرم دندان", "سیگار کشیدن، دیابت یا تغییرات هورمونی"),
        selfCareTips = listOf("مسواک زدن نرم روزی دو بار و استفاده روزانه از نخ دندان", "جرم‌گیری منظم توسط دندان‌پزشک هر ۶ تا ۱۲ ماه", "قطع دخانیات و کنترل قند خون"),
        redFlags = listOf("لق شدن دندان‌ها، ترشح چرک از لثه یا تب و تورم صورت"),
        recommendedSpecialistFa = "دندان‌پزشک یا متخصص لثه (پریودنتیست)",
        relatedDrugIds = listOf("vitamin_c", "metronidazole", "amoxicillin")
    ),
    DiseaseCondition(
        id = "oral_thrush",
        nameFa = "برفک دهان (کاندیدیازیس دهانی)",
        latinName = "Oral Candidiasis (Thrush)",
        system = BodySystem.EYE_ORAL,
        shortSummaryFa = "عفونت قارچی سطحی مخاط دهان و زبان به‌شکل لکه‌های سفید شبیه شیربریده.",
        commonSymptoms = listOf("لکه‌های سفید برجسته روی زبان و داخل گونه", "سوزش دهان یا طعم ناخوشایند", "درد خفیف هنگام بلع در موارد گسترده‌تر"),
        possibleCauses = listOf("استفاده از اسپری‌های کورتونی بدون شستشوی دهان", "مصرف آنتی‌بیوتیک، دیابت کنترل‌نشده یا ضعف ایمنی"),
        selfCareTips = listOf("پس از هر بار استفاده از اسپری‌های کورتونی دهان را کامل بشویید", "بهداشت دقیق دندان مصنوعی و تعویض مسواک", "بررسی قند خون در موارد عودکننده"),
        redFlags = listOf("درد یا گیر کردن غذا هنگام بلع (درگیری مری)", "تب یا گسترش در افراد دارای ضعف ایمنی"),
        recommendedSpecialistFa = "پزشک عمومی، متخصص داخلی یا دندان‌پزشک",
        relatedDrugIds = listOf("fluconazole", "clotrimazole_topical")
    )
)

internal val generalInfectiousConditions: List<DiseaseCondition> = listOf(
    DiseaseCondition(
        id = "iron_deficiency_anemia",
        nameFa = "کم‌خونی فقر آهن",
        latinName = "Iron Deficiency Anemia",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "کاهش هموگلوبین خون به‌علت کمبود ذخایر آهن بدن که باعث خستگی و رنگ‌پریدگی می‌شود.",
        commonSymptoms = listOf("خستگی زودرس و ضعف عمومی", "رنگ‌پریدگی پوست و داخل پلک", "تپش قلب یا تنگی نفس هنگام بالا رفتن از پله", "سرگیجه و ریزش مو"),
        possibleCauses = listOf("دریافت ناکافی آهن در رژیم غذایی یا اختلال جذب", "از دست رفتن خون (قاعدگی سنگین یا خونریزی گوارشی)"),
        selfCareTips = listOf("مصرف منابع آهن همراه با ویتامین C برای جذب بهتر", "فاصله زمانی بین مصرف مکمل آهن و چای، قهوه یا لبنیات", "بررسی علت زمینه‌ای از طریق آزمایش CBC و فریتین"),
        redFlags = listOf("درد قفسه سینه، غش یا تنگی نفس در حالت استراحت", "وجود خون در مدفوع یا مدفوع سیاه قیری‌رنگ"),
        recommendedSpecialistFa = "متخصص داخلی یا فوق تخصص خون (هماتولوژی)",
        relatedDrugIds = listOf("ferrous_sulfate", "folic_acid", "vitamin_c", "vitamin_b12")
    ),
    DiseaseCondition(
        id = "b12_deficiency_anemia",
        nameFa = "کمبود ویتامین B12 و اسید فولیک",
        latinName = "Vitamin B12 / Folate Deficiency",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "کمبود ویتامین B12 یا فولات که باعث کم‌خونی، خستگی و گزگز دست و پا می‌شود.",
        commonSymptoms = listOf("خستگی، رنگ‌پریدگی و ضعف", "گزگز، مورمور و بی‌حسی انگشتان دست و پا", "کاهش تمرکز، حافظه یا سوزش زبان"),
        possibleCauses = listOf("رژیم گیاه‌خواری بدون مکمل یا سوءجذب معده", "مصرف طولانی متفورمین یا داروهای ضداسید معده (PPI)"),
        selfCareTips = listOf("بررسی آزمایش خون پیش از شروع مکمل‌های ترکیبی", "مصرف منظم مکمل با دوز تجویزشده توسط پزشک", "پایش دوره‌ای در مصرف‌کنندگان طولانی‌مدت متفورمین و اومپرازول"),
        redFlags = listOf("عدم تعادل در راه‌رفتن یا ضعف پیشرونده اندام‌ها", "گیجی شدید یا تنگی نفس در استراحت"),
        recommendedSpecialistFa = "متخصص داخلی یا هماتولوژی",
        relatedDrugIds = listOf("vitamin_b12", "folic_acid", "multivitamin")
    ),
    DiseaseCondition(
        id = "dehydration",
        nameFa = "کم‌آبی بدن (دهیدراسیون)",
        latinName = "Dehydration",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "از دست دادن آب و املاح بیش از دریافت بدن در اثر اسهال، استفراغ، تب یا گرما.",
        commonSymptoms = listOf("تشنگی شدید و خشکی دهان و زبان", "ادرار زرد تیره و کاهش حجم ادرار", "سرگیجه، سردرد و ضعف عمومی"),
        possibleCauses = listOf("اسهال و استفراغ شدید", "تعریق زیاد در هوای گرم یا مصرف ناکافی مایعات"),
        selfCareTips = listOf("نوشیدن محلول ORS به‌صورت جرعه‌جرعه و منظم", "پرهیز از نوشیدنی‌های بسیار شیرین یا کافئین‌دار", "استراحت در محیط خنک"),
        redFlags = listOf("قطع ادرار بیش از ۸ ساعت، گیجی یا غش کردن", "ضربان قلب بسیار سریع یا ناتوانی در نگه‌داشتن مایعات"),
        recommendedSpecialistFa = "پزشک عمومی یا اورژانس",
        relatedDrugIds = listOf("ors", "ondansetron")
    ),
    DiseaseCondition(
        id = "heat_exhaustion",
        nameFa = "گرمازدگی و خستگی گرمایی",
        latinName = "Heat Exhaustion / Heatstroke Risk",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "افزایش دمای بدن و افت مایعات در اثر فعالیت یا قرارگیری طولانی در گرمای شدید.",
        commonSymptoms = listOf("تعریق شدید، پوست سرد و مرطوب", "سردرد، تهوع و گرفتگی عضلات", "سرگیجه، ضعف و افزایش نبض"),
        possibleCauses = listOf("فعالیت بدنی در دمای بالا و رطوبت زیاد بدون جبران آب و نمک"),
        selfCareTips = listOf("انتقال فوری فرد به محیط سایه و خنک", "شل کردن لباس‌ها و خنک‌کردن بدن با دستمال مرطوب و بادزدن", "دادن آب خنک یا محلول ORS در صورت هوشیاری کامل"),
        redFlags = listOf("دمای بدن بالای ۴۰ درجه، پوست داغ و خشک یا گیجی و هذیان (شوک گرمایی — تماس فوری با ۱۱۵)", "از دست دادن هوشیاری یا تشنج"),
        recommendedSpecialistFa = "اورژانس ۱۱۵",
        relatedDrugIds = listOf("ors", "magnesium")
    ),
    DiseaseCondition(
        id = "food_poisoning",
        nameFa = "مسمومیت غذایی",
        latinName = "Acute Foodborne Illness",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "بیماری گوارشی حاد پس از مصرف غذا یا آب آلوده با تهوع، استفراغ، اسهال و دل‌پیچه.",
        commonSymptoms = listOf("تهوع و استفراغ چند ساعت پس از صرف غذا", "دل‌پیچه و اسهال ناگهانی", "ضعف، لرز خفیف یا تب"),
        possibleCauses = listOf("باکتری‌ها، سموم غذایی یا ویروس‌ها در غذای مانده یا نیم‌پز"),
        selfCareTips = listOf("اولویت اول جبران مایعات و املاح با محلول ORS است", "از مصرف خودسرانه ضداسهال در تب بالا یا اسهال خونی خودداری کنید", "پس از کنترل تهوع با غذاهای سبک و ساده شروع نمایید"),
        redFlags = listOf("وجود خون در مدفوع یا استفراغ، تب بالای ۳۸.۵ درجه", "علایم کم‌آبی شدید، تاری دید، دوبینی یا سختی در بلع (احتمال بوتولیسم — اورژانسی)"),
        recommendedSpecialistFa = "متخصص داخلی، عفونی یا اورژانس",
        relatedDrugIds = listOf("ors", "ondansetron", "bismuth_subsalicylate", "ciprofloxacin")
    ),
    DiseaseCondition(
        id = "brucellosis",
        nameFa = "تب مالت (بروسلوز)",
        latinName = "Brucellosis",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "عفونت باکتریایی منتقل‌شده از لبنیات غیرپاستوریزه با تب مواج، تعریق شبانه و درد مفاصل.",
        commonSymptoms = listOf("تب متناوب و تعریق شدید شبانه با بوی خاص", "درد شدید کمر، مفاصل و عضلات", "بی‌اشتهایی، خستگی مفرط و کاهش وزن"),
        possibleCauses = listOf("مصرف شیر، پنیر یا خامه محلی غیرپاستوریزه", "تماس مستقیم با دام آلوده"),
        selfCareTips = listOf("فقط از لبنیات پاستوریزه یا کاملاً جوشیده استفاده کنید", "تشخیص قطعی با آزمایش خون (رایت و کومبس‌رایت) انجام می‌شود", "دوره طولانی آنتی‌بیوتیک ترکیبی را کامل و بدون قطع خودسرانه ادامه دهید"),
        redFlags = listOf("درد شدید ستون فقرات و ضعف پاها", "تب پایدار، سردرد شدید یا سفتی گردن"),
        recommendedSpecialistFa = "متخصص بیماری‌های عفونی",
        relatedDrugIds = listOf("doxycycline", "trimethoprim_smx", "acetaminophen")
    ),
    DiseaseCondition(
        id = "chickenpox_varicella",
        nameFa = "آبله‌مرغان (واریسلا)",
        latinName = "Varicella (Chickenpox)",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "عفونت ویروسی بسیار مسری همراه با تب خفیف و دانه‌های آبدار خارش‌دار در سراسر بدن.",
        commonSymptoms = listOf("تب خفیف، بی‌حالی و سردرد قبل از دانه‌ها", "دانه‌های قرمز، تاول‌های شفاف و سپس دلمه‌های خارش‌دار در چند موج", "درگیری تنه، صورت و پوست سر"),
        possibleCauses = listOf("ویروس واریسلا زوستر از راه هوا یا تماس با مایع تاول‌ها"),
        selfCareTips = listOf("پرهیز از خاراندن تاول‌ها و کوتاه نگه‌داشتن ناخن‌ها", "عدم مصرف آسپرین در کودکان و نوجوانان (خطر سندرم ری)", "دوری از زنان باردار و افراد با ضعف ایمنی تا خشک شدن کامل همه تاول‌ها"),
        redFlags = listOf("تنگی نفس، سرفه شدید یا خواب‌آلودگی و عدم تعادل", "قرمزی داغ، چرکی شدن ضایعات و تب بالای ۳۹ درجه"),
        recommendedSpecialistFa = "متخصص عفونی یا اطفال",
        relatedDrugIds = listOf("acetaminophen", "cetirizine", "acyclovir")
    ),
    DiseaseCondition(
        id = "herpes_labialis",
        nameFa = "تبخال لب (هرپس سیمپلکس)",
        latinName = "Herpes Labialis (Cold Sore)",
        system = BodySystem.GENERAL_INFECTIOUS,
        shortSummaryFa = "ضایعات تاولی کوچک و دردناک روی یا اطراف لب که با استرس یا تب عود می‌کنند.",
        commonSymptoms = listOf("گزگز، خارش یا سوزش لبه لب پیش از ظهور تاول", "تاول‌های کوچک آبدار و سپس زخم پوسته‌دار", "بهبود معمول طی ۷ تا ۱۰ روز"),
        possibleCauses = listOf("ویروس هرپس سیمپلکس تیپ ۱ (HSV-1)", "عود بر اثر تب، استرس، آفتاب شدید یا خستگی"),
        selfCareTips = listOf("پرهیز از بوسیدن، استفاده مشترک از قاشق، لیوان و حوله تا بهبود کامل", "استفاده از ضدآفتاب لب برای پیشگیری از عود ناشی از نور خورشید", "شروع درمان ضدویروس در همان ساعات اولیه احساس گزگز"),
        redFlags = listOf("گسترش زخم‌ها به نزدیک چشم یا داخل دهان همراه تب شدید", "تداوم ضایعه بیش از ۲ هفته بدون بهبود"),
        recommendedSpecialistFa = "پزشک عمومی یا متخصص پوست و مو",
        relatedDrugIds = listOf("acyclovir", "acetaminophen")
    )
)
