package com.example.data.conditions

import com.example.model.BodySystem
import com.example.model.DiseaseCondition

internal val musculoskeletalConditions: List<DiseaseCondition> = listOf(
    DiseaseCondition(
        id = "osteoarthritis",
        nameFa = "آرتروز (استئوآرتریت)",
        latinName = "Osteoarthritis",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "ساییدگی تدریجی غضروف مفاصل به‌ویژه زانو، لگن و دست‌ها با درد هنگام حرکت.",
        commonSymptoms = listOf("درد مفصل هنگام راه‌رفتن یا بالا رفتن از پله", "خشکی کوتاه‌مدت صبحگاهی (کمتر از ۳۰ دقیقه)", "صدای تق‌تق یا تورم خفیف مفصل"),
        possibleCauses = listOf("افزایش سن، اضافه‌وزن و فشار مکانیکی طولانی", "آسیب ورزشی یا سابقه شکستگی قبلی مفصل"),
        selfCareTips = listOf("کاهش وزن برای کم کردن فشار از روی زانوها", "تقویت عضله چهارسر ران با تمرینات بدون ضربه مثل شنا", "کمپرس گرم پیش از فعالیت و سرد پس از درد حاد"),
        redFlags = listOf("قرمزی، گرما و تورم ناگهانی مفصل همراه با تب", "قفل شدن مفصل یا ناتوانی کامل در وزن‌گذاری"),
        recommendedSpecialistFa = "متخصص ارتوپدی، طب فیزیکی یا روماتولوژی",
        relatedDrugIds = listOf("acetaminophen", "ibuprofen", "meloxicam", "celecoxib", "diclofenac")
    ),
    DiseaseCondition(
        id = "low_back_pain",
        nameFa = "کمردرد مکانیکی و سیاتیک",
        latinName = "Mechanical Low Back Pain / Sciatica",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "درد ناحیه پایین کمر ناشی از گرفتگی عضلات یا فشار دیسک بر ریشه عصب سیاتیک.",
        commonSymptoms = listOf("درد و سفتی پایین کمر", "انتشار درد تیرکشنده به باسن و پشت پا در سیاتیک", "تشدید درد با نشستن طولانی یا خم‌شدن"),
        possibleCauses = listOf("بلند کردن جسم سنگین با وضعیت غلط", "فتق دیسک کمری، بی‌تحرکی و ضعف عضلات مرکزی بدن"),
        selfCareTips = listOf("پرهیز از استراحت مطلق طولانی؛ ادامه فعالیت سبک و پیاده‌روی", "قرار دادن بالش کوچک زیر زانوها هنگام خواب به پشت", "اصلاح وضعیت نشستن و تمرینات کششی ملایم"),
        redFlags = listOf("بی‌اختیاری ادرار یا مدفوع و بی‌حسی ناحیه زینی (سندرم دم‌اسب — اورژانسی)", "ضعف پیشرونده پا یا افتادگی مچ پا", "کمردرد همراه با تب یا کاهش وزن بی‌دلیل"),
        recommendedSpecialistFa = "متخصص ارتوپدی، طب فیزیکی یا جراح مغز و اعصاب",
        relatedDrugIds = listOf("naproxen", "diclofenac", "methocarbamol", "baclofen", "gabapentin")
    ),
    DiseaseCondition(
        id = "cervical_spondylosis",
        nameFa = "آرتروز و دیسک گردن",
        latinName = "Cervical Spondylosis",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "ساییدگی مهره‌ها یا دیسک‌های گردنی که می‌تواند باعث گردن‌درد و گزگز دست‌ها شود.",
        commonSymptoms = listOf("درد و خشکی گردن هنگام چرخش سر", "انتشار درد به شانه و بازو", "سردرد پس‌سری و گاهی گزگز انگشتان"),
        possibleCauses = listOf("خم کردن طولانی گردن روی گوشی و رایانه", "افزایش سن و تغییرات دژنراتیو مهره‌های گردنی"),
        selfCareTips = listOf("قرار دادن صفحه‌نمایش هم‌سطح چشم‌ها", "انجام استراحت‌های کوتاه و کشش آرام گردن هر ۳۰ دقیقه", "استفاده از بالش طبی با ارتفاع مناسب"),
        redFlags = listOf("ضعف واضح دست یا انداختن اشیا", "عدم تعادل هنگام راه‌رفتن یا بی‌حسی گسترده دست و پا"),
        recommendedSpecialistFa = "متخصص طب فیزیکی، ارتوپدی یا نورولوژی",
        relatedDrugIds = listOf("ibuprofen", "celecoxib", "methocarbamol", "pregabalin")
    ),
    DiseaseCondition(
        id = "rheumatoid_arthritis",
        nameFa = "آرتریت روماتوئید (روماتیسم مفصلی)",
        latinName = "Rheumatoid Arthritis",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "بیماری خودایمنی التهابی مفاصل با درد متقارن و خشکی صبحگاهی طولانی.",
        commonSymptoms = listOf("تورم و درد متقارن مفاصل کوچک دست و پا", "خشکی صبحگاهی بیش از ۴۵ تا ۶۰ دقیقه", "خستگی مفرط و گاهی تب خفیف"),
        possibleCauses = listOf("واکنش خودایمنی علیه غشای سینوویال مفاصل با زمینه ژنتیکی"),
        selfCareTips = listOf("تشخیص و شروع زودهنگام درمان برای پیشگیری از آسیب دائمی مفصل", "فعالیت بدنی منظم سبک و فیزیوتراپی", "پرهیز از مصرف دخانیات که التهاب را تشدید می‌کند"),
        redFlags = listOf("تورم گرم و قرمز تک‌مفصل همراه با تب بالا", "درد قفسه سینه، تنگی نفس یا قرمزی دردناک چشم"),
        recommendedSpecialistFa = "فوق تخصص روماتولوژی",
        relatedDrugIds = listOf("prednisolone", "meloxicam", "naproxen", "folic_acid")
    ),
    DiseaseCondition(
        id = "muscle_strain",
        nameFa = "کشیدگی و گرفتگی عضلانی",
        latinName = "Muscle Strain / Spasm",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "آسیب خفیف تا متوسط فیبرهای عضلانی ناشی از حرکت ناگهانی یا ورزش سنگین.",
        commonSymptoms = listOf("درد موضعی و سفتی عضله", "تشدید درد هنگام انقباض یا کشش", "گاهی کبودی یا تورم خفیف"),
        possibleCauses = listOf("شروع ناگهانی ورزش بدون گرم‌کردن", "کم‌آبی بدن و کمبود منیزیم در گرفتگی‌های مکرر"),
        selfCareTips = listOf("اصل RICE: استراحت، یخ در ۴۸ ساعت اول، بستن ملایم و بالا نگه‌داشتن عضو", "مصرف آب کافی و گرم‌کردن تدریجی پیش از ورزش", "پس از ۴۸ ساعت اول می‌توان از گرمای ملایم استفاده کرد"),
        redFlags = listOf("تغییر شکل واضح عضو یا ناتوانی کامل در حرکت", "تورم بسیار شدید و سریع همراه با بی‌حسی انگشتان"),
        recommendedSpecialistFa = "متخصص پزشکی ورزشی یا ارتوپدی",
        relatedDrugIds = listOf("methocarbamol", "ibuprofen", "naproxen", "magnesium")
    ),
    DiseaseCondition(
        id = "carpal_tunnel",
        nameFa = "سندرم تونل کارپال (گیرافتادگی عصب مچ)",
        latinName = "Carpal Tunnel Syndrome",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "فشار بر عصب مدین در مچ دست که باعث خواب‌رفتگی و گزگز انگشتان شست، اشاره و میانی می‌شود.",
        commonSymptoms = listOf("گزگز، مورمور و بی‌حسی انگشتان به‌ویژه شب‌ها", "بیدار شدن از خواب با نیاز به تکان دادن دست", "ضعف در گرفتن اجسام در مراحل پیشرفته‌تر"),
        possibleCauses = listOf("حرکات تکراری مچ دست (تایپ، خیاطی)", "بارداری، دیابت یا کم‌کاری تیروئید"),
        selfCareTips = listOf("استفاده از مچ‌بند طبی آتل‌دار هنگام خواب شبانه", "نگه‌داشتن مچ در وضعیت خنثی حین کار با ماوس و کیبورد", "بررسی دیابت و تیروئید در موارد دوطرفه"),
        redFlags = listOf("لاغر شدن عضله قاعده شست دست", "بی‌حسی دائمی و از بین رفتن قدرت گرفتن اشیا"),
        recommendedSpecialistFa = "متخصص ارتوپدی، طب فیزیکی یا نورولوژی",
        relatedDrugIds = listOf("ibuprofen", "naproxen", "vitamin_b12", "gabapentin")
    ),
    DiseaseCondition(
        id = "plantar_fasciitis",
        nameFa = "خار پاشنه و التهاب فاشیای کف پا",
        latinName = "Plantar Fasciitis",
        system = BodySystem.MUSCULOSKELETAL,
        shortSummaryFa = "التهاب بافت همبند کف پا که با درد تیز پاشنه در اولین قدم‌های صبح بروز می‌کند.",
        commonSymptoms = listOf("درد تیز زیر پاشنه در ابتدای صبح یا پس از نشستن طولانی", "بهبود نسبی درد پس از چند دقیقه راه‌رفتن", "بازگشت درد در پایان روز یا پس از ایستادن طولانی"),
        possibleCauses = listOf("استفاده از کفش نامناسب و تخت", "اضافه‌وزن، ایستادن طولانی یا کف پای صاف/قوس زیاد"),
        selfCareTips = listOf("پرهیز از پابرهنه راه‌رفتن روی سطوح سفت", "غلتاندن بطری آب یخ‌زده زیر کف پا به مدت ۱۰ دقیقه", "استفاده از کفی طبی نرم و کشش ساق پا"),
        redFlags = listOf("درد شدید پس از ضربه یا پرش (احتمال شکستگی پاشنه)", "بی‌حسی و گزگز کف پا یا تورم و قرمزی شدید"),
        recommendedSpecialistFa = "متخصص ارتوپدی یا طب فیزیکی",
        relatedDrugIds = listOf("ibuprofen", "diclofenac", "meloxicam")
    )
)

internal val dermatologyConditions: List<DiseaseCondition> = listOf(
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
        relatedDrugIds = listOf("cetirizine", "loratadine", "fexofenadine", "fluticasone_nasal", "montelukast")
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
        relatedDrugIds = listOf("hydrocortisone_topical", "betamethasone_topical", "cetirizine")
    ),
    DiseaseCondition(
        id = "urticaria",
        nameFa = "کهیر (اورتیکاریا)",
        latinName = "Acute Urticaria (Hives)",
        system = BodySystem.DERMATOLOGY,
        shortSummaryFa = "ظهور برجستگی‌های قرمز و به‌شدت خارش‌دار روی پوست که معمولاً طی چند ساعت جابه‌جا می‌شوند.",
        commonSymptoms = listOf("لکه‌های برجسته صورتی یا سفید با خارش شدید", "ظاهر و ناپدید شدن ضایعات در نقاط مختلف بدن", "گاهی تورم خفیف اطراف پلک‌ها یا لب"),
        possibleCauses = listOf("آلرژی غذایی یا دارویی", "عفونت ویروسی، استرس، گرما یا فشار فیزیکی"),
        selfCareTips = listOf("کمپرس سرد برای کاهش خارش و پرهیز از خاراندن", "دوری از دوش داغ و لباس‌های تنگ و پشمی", "ثبت خوراکی‌ها یا داروهای مصرفی قبل از بروز کهیر"),
        redFlags = listOf("تورم لب، زبان یا گلو، گرفتگی صدا یا تنگی نفس (آنافیلاکسی — تماس فوری با ۱۱۵)", "سرگیجه، افت فشار خون یا دل‌درد شدید"),
        recommendedSpecialistFa = "متخصص آلرژی یا پوست و مو",
        relatedDrugIds = listOf("cetirizine", "fexofenadine", "loratadine", "diphenhydramine", "prednisolone")
    ),
    DiseaseCondition(
        id = "acne_vulgaris",
        nameFa = "جوش صورت و آکنه",
        latinName = "Acne Vulgaris",
        system = BodySystem.DERMATOLOGY,
        shortSummaryFa = "التهاب غدد چربی و فولیکول‌های مو با جوش‌های سرسیاه، سرسفید یا چرکی.",
        commonSymptoms = listOf("جوش‌های سرسیاه و سرسفید (کومدون)", "جوش‌های قرمز التهابی یا کیستی عمیق", "درگیری صورت، سینه یا پشت"),
        possibleCauses = listOf("افزایش چربی پوست و تغییرات هورمونی", "تجمع باکتری و انسداد منافذ پوست"),
        selfCareTips = listOf("شستشوی ملایم صورت روزی دو بار با شوینده غیرصابونی", "پرهیز جدی از دستکاری یا فشار دادن جوش‌ها", "استفاده از محصولات غیرکومدوژنیک و ضدآفتاب فاقد چربی"),
        redFlags = listOf("آکنه‌های کیستی بسیار عمیق و دردناک با ریسک اسکار", "علایم هورمونی مثل قاعدگی نامنظم و پرمویی در زنان"),
        recommendedSpecialistFa = "متخصص پوست و مو (درماتولوژی)",
        relatedDrugIds = listOf("doxycycline", "clindamycin", "zinc")
    ),
    DiseaseCondition(
        id = "fungal_tinea",
        nameFa = "عفونت قارچی پوست (تینه آ و پای ورزشکار)",
        latinName = "Dermatophytosis / Tinea",
        system = BodySystem.DERMATOLOGY,
        shortSummaryFa = "عفونت سطحی قارچی پوست، کشاله ران یا بین انگشتان پا با خارش و پوسته‌ریزی.",
        commonSymptoms = listOf("لکه‌های حلقوی قرمز با حاشیه برجسته و مرکز روشن", "خارش و پوسته‌ریزی بین انگشتان پا", "ترک پوستی در نواحی گرم و مرطوب"),
        possibleCauses = listOf("رشد قارچ‌های درماتوفیت در محیط گرم و مرطوب", "استفاده مشترک از حوله، دمپایی یا کفش تنگ"),
        selfCareTips = listOf("خشک نگه‌داشتن کامل پوست به‌ویژه بین انگشتان پا پس از شستشو", "تعویض روزانه جوراب‌های نخی و عدم استفاده مشترک از حوله", "ادامه پماد ضدقارچ تا ۱ تا ۲ هفته پس از محو ظاهر ضایعه"),
        redFlags = listOf("قرمزی پیشرونده، گرما و ترشح چرک (عفونت باکتریایی)", "درگیری وسیع در افراد دیابتی یا دارای ضعف ایمنی"),
        recommendedSpecialistFa = "متخصص پوست و مو (درماتولوژی)",
        relatedDrugIds = listOf("clotrimazole_topical", "fluconazole")
    ),
    DiseaseCondition(
        id = "psoriasis",
        nameFa = "پسوریازیس (صدف پوستی)",
        latinName = "Psoriasis",
        system = BodySystem.DERMATOLOGY,
        shortSummaryFa = "بیماری مزمن التهابی خودایمنی با پلاک‌های قرمز و پوسته‌های نقره‌ای ضخیم روی پوست.",
        commonSymptoms = listOf("لکه‌های قرمز پوشیده از پوسته‌های سفید نقره‌ای", "شایع روی آرنج، زانو، پوست سر و پایین کمر", "خارش، خشکی و ترک پوستی"),
        possibleCauses = listOf("زمینه ژنتیکی و تسریع نوسازی سلول‌های پوست", "تشدید با استرس، عفونت گلو، آسیب پوستی یا برخی داروها"),
        selfCareTips = listOf("مرطوب‌سازی مداوم پوست با پمادهای غلیظ", "پرهیز از کندن پوسته‌ها و خراشیدن ضایعات", "مدیریت استرس و پیگیری منظم پزشک پوست"),
        redFlags = listOf("درد و تورم مفاصل همراه با خشکی صبحگاهی (آرتریت پسوریاتیک)", "درگیری ناگهانی و گسترده تمام سطح بدن با تب"),
        recommendedSpecialistFa = "متخصص پوست و مو (درماتولوژی)",
        relatedDrugIds = listOf("betamethasone_topical", "hydrocortisone_topical", "vitamin_d3")
    ),
    DiseaseCondition(
        id = "shingles_zoster",
        nameFa = "زونا (هرپس زوستر)",
        latinName = "Herpes Zoster (Shingles)",
        system = BodySystem.DERMATOLOGY,
        shortSummaryFa = "فعال‌شدن مجدد ویروس آبله‌مرغان در یک مسیر عصبی با درد سوزشی و تاول‌های یک‌طرفه.",
        commonSymptoms = listOf("درد، سوزش یا گزگز یک‌طرفه پوست پیش از ظهور دانه‌ها", "تاول‌های خوشه‌ای روی زمینه قرمز در یک نوار یک‌طرفه", "تب خفیف و خستگی عمومی"),
        possibleCauses = listOf("ویروس واریسلا زوستر نهفته در عقده‌های عصبی", "کاهش ایمنی بدن، استرس شدید یا افزایش سن"),
        selfCareTips = listOf("شروع داروی ضدویروس ظرف ۷۲ ساعت اول بهترین اثر را دارد", "تمیز و خشک نگه‌داشتن تاول‌ها و عدم تماس با نوزادان و زنان باردار", "پرهیز از استفاده خودسرانه پماد کورتون روی تاول"),
        redFlags = listOf("درگیری اطراف چشم، پیشانی یا نوک بینی (خطر آسیب قرنیه)", "درد بسیار شدید یا ضعف عضلانی صورت", "تب بالا یا گسترش تاول در کل بدن"),
        recommendedSpecialistFa = "متخصص پوست، عفونی یا مغز و اعصاب",
        relatedDrugIds = listOf("acyclovir", "acetaminophen", "gabapentin", "pregabalin")
    ),
    DiseaseCondition(
        id = "impetigo_skin_infection",
        nameFa = "عفونت سطحی باکتریایی پوست (زردزخم)",
        latinName = "Impetigo / Minor Skin Infection",
        system = BodySystem.DERMATOLOGY,
        shortSummaryFa = "عفونت باکتریایی مسری و سطحی پوست به‌صورت زخم‌های دارای پوسته عسلی‌رنگ.",
        commonSymptoms = listOf("تاول‌های کوچک که ترکیده و پوسته زرد عسلی می‌سازند", "شایع اطراف بینی و دهان یا روی خراش‌های پوستی", "خارش و قرمزی خفیف اطراف ضایعه"),
        possibleCauses = listOf("باکتری استافیلوکوک یا استرپتوکوک از طریق خراش یا نیش حشره"),
        selfCareTips = listOf("شستشوی ملایم با آب و صابون و شستن مکرر دست‌ها", "جدا نگه‌داشتن حوله و روبالشی برای جلوگیری از سرایت", "پرهیز از کندن پوسته‌ها"),
        redFlags = listOf("تب، گسترش سریع قرمزی، گرما و تورم عمقی (سلولیت)", "خطوط قرمز در حال انتشار روی اندام یا درد شدید"),
        recommendedSpecialistFa = "متخصص پوست یا پزشک عمومی",
        relatedDrugIds = listOf("mupirocin", "cephalexin", "clindamycin")
    )
)

internal val uroGynConditions: List<DiseaseCondition> = listOf(
    DiseaseCondition(
        id = "uti",
        nameFa = "عفونت مجاری ادراری",
        latinName = "Urinary Tract Infection (UTI)",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "عفونت باکتریایی مثانه یا مجاری ادراری با سوزش و تکرر ادرار.",
        commonSymptoms = listOf("سوزش و درد هنگام ادرار", "تکرر و فوریت ادرار", "کدورت یا بوی تند ادرار و درد خفیف زیر شکم"),
        possibleCauses = listOf("ورود باکتری‌های روده‌ای (شایع‌ترین: E. coli) به مجرای ادرار", "کم‌آبی بدن و نگه‌داشتن طولانی ادرار"),
        selfCareTips = listOf("نوشیدن آب فراوان در طول روز", "تخلیه منظم مثانه و عدم حبس ادرار", "انجام آزمایش و کشت ادرار پیش از شروع آنتی‌بیوتیک با نظر پزشک"),
        redFlags = listOf("تب و لرز همراه با درد پهلو یا کمر (احتمال درگیری کلیه)", "تهوع و استفراغ شدید یا وجود خون واضح در ادرار", "بروز علایم در دوران بارداری"),
        recommendedSpecialistFa = "متخصص اورولوژی، داخلی یا زنان",
        relatedDrugIds = listOf("nitrofurantoin", "cefixime", "phenazopyridine", "ciprofloxacin", "trimethoprim_smx")
    ),
    DiseaseCondition(
        id = "kidney_stones",
        nameFa = "سنگ کلیه و کولیک کلیوی",
        latinName = "Nephrolithiasis (Kidney Stones)",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "تجمع رسوبات معدنی در کلیه که هنگام حرکت در حالب درد شدید موجی ایجاد می‌کند.",
        commonSymptoms = listOf("درد بسیار شدید و موجی پهلو با انتشار به کشاله ران", "بی‌قراری و ناتوانی در یافتن وضعیت راحت", "تهوع، استفراغ و تغییر رنگ یا خونی شدن ادرار"),
        possibleCauses = listOf("کم‌آبی بدن و غلیظ شدن ادرار", "رژیم پرنمک یا پراگزالات، زمینه ژنتیکی و اسید اوریک بالا"),
        selfCareTips = listOf("نوشیدن مداوم آب در طول روز برای پیشگیری از عود سنگ", "کاهش مصرف نمک و نوشابه‌های تیره", "انجام سونوگرافی یا سی‌تی برای بررسی اندازه سنگ"),
        redFlags = listOf("تب و لرز همراه با درد سنگ کلیه (عفونت انسدادی — اورژانسی)", "قطع کامل ادرار یا استفراغ مداوم", "درد غیرقابل‌کنترل در خانه"),
        recommendedSpecialistFa = "متخصص اورولوژی",
        relatedDrugIds = listOf("diclofenac", "indomethacin", "tamsulosin", "hyoscine", "allopurinol")
    ),
    DiseaseCondition(
        id = "bph_prostate",
        nameFa = "بزرگی خوش‌خیم پروستات (BPH)",
        latinName = "Benign Prostatic Hyperplasia",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "بزرگ شدن تدریجی غده پروستات در مردان میانسال و سالمند که جریان ادرار را کند می‌کند.",
        commonSymptoms = listOf("تکرر ادرار به‌ویژه شب‌ها (شب‌ادراری)", "ضعیف شدن یا قطع و وصل شدن جریان ادرار", "احساس تخلیه ناکامل مثانه"),
        possibleCauses = listOf("تغییرات طبیعی هورمونی مرتبط با افزایش سن در مردان"),
        selfCareTips = listOf("کاهش مصرف مایعات، چای و قهوه نزدیک به ساعت خواب", "پرهیز از مصرف خودسرانه داروهای سرماخوردگی حاوی آنتی‌هیستامین آرام‌بخش", "انجام معاینه و آزمایش PSA طبق نظر اورولوژیست"),
        redFlags = listOf("ناتوانی ناگهانی در دفع ادرار (احتباس حاد ادراری — اورژانس)", "وجود خون واضح در ادرار یا تب و درد پهلو"),
        recommendedSpecialistFa = "متخصص اورولوژی",
        relatedDrugIds = listOf("tamsulosin", "finasteride")
    ),
    DiseaseCondition(
        id = "dysmenorrhea",
        nameFa = "درد شدید قاعدگی (دیسمنوره)",
        latinName = "Primary Dysmenorrhea",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "انقباضات دردناک زیر شکم در آغاز قاعدگی ناشی از ترشح پروستاگلاندین‌ها.",
        commonSymptoms = listOf("درد کرامپی زیر شکم با انتشار به کمر یا ران‌ها", "تهوع خفیف، سردرد یا خستگی", "شروع کمی قبل از خونریزی و بهبود طی ۲ تا ۳ روز"),
        possibleCauses = listOf("انقباض طبیعی رحم در دیسمنوره اولیه", "در موارد شدید و مقاوم: اندومتریوز یا فیبروم رحم"),
        selfCareTips = listOf("قرار دادن کیسه آب گرم روی زیر شکم", "فعالیت بدنی سبک و مصرف مایعات گرم", "شروع مسکن ضدالتهاب طبق نظر پزشک در ابتدای درد"),
        redFlags = listOf("خونریزی بسیار سنگین همراه با ضعف یا سرگیجه", "تب، ترشحات بدبو یا احتمال بارداری همراه درد یک‌طرفه شکم", "درد پیشرونده خارج از روزهای قاعدگی"),
        recommendedSpecialistFa = "متخصص زنان و زایمان",
        relatedDrugIds = listOf("mefenamic_acid", "ibuprofen", "naproxen", "hyoscine", "combined_ocp")
    ),
    DiseaseCondition(
        id = "vaginal_candidiasis",
        nameFa = "عفونت قارچی واژن (کاندیدیازیس)",
        latinName = "Vulvovaginal Candidiasis",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "رشد بیش از حد قارچ کاندیدا در واژن همراه با خارش شدید و ترشح سفید غلیظ.",
        commonSymptoms = listOf("خارش و سوزش شدید ناحیه تناسلی", "ترشحات سفید و غلیظ پنیری بدون بوی تند", "قرمزی و سوزش ادرار خارجی"),
        possibleCauses = listOf("مصرف اخیر آنتی‌بیوتیک، رطوبت مداوم و لباس تنگ", "قند خون بالا در دیابت یا تغییرات هورمونی بارداری"),
        selfCareTips = listOf("استفاده از لباس زیر نخی و خشک نگه‌داشتن ناحیه", "پرهیز از دوش واژینال و شوینده‌های معطر", "در صورت عود مکرر، بررسی قند خون و معاینه دقیق"),
        redFlags = listOf("تب، درد شدید لگن یا ترشحات سبز و بدبو", "وقوع علایم در بارداری (نیازمند تجویز ایمن پزشک)"),
        recommendedSpecialistFa = "متخصص زنان و زایمان",
        relatedDrugIds = listOf("fluconazole", "clotrimazole_topical")
    ),
    DiseaseCondition(
        id = "pcos",
        nameFa = "سندرم تخمدان پلی‌کیستیک (PCOS)",
        latinName = "Polycystic Ovary Syndrome",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "اختلال هورمونی شایع در زنان سن باروری با قاعدگی نامنظم، آکنه و مقاومت به انسولین.",
        commonSymptoms = listOf("نامنظمی یا تاخیرهای طولانی در سیکل قاعدگی", "افزایش موهای زائد صورت/بدن یا ریزش موی سر", "جوش‌های مقاوم و تمایل به اضافه‌وزن"),
        possibleCauses = listOf("عدم تعادل هورمون‌های آندروژن و مقاومت به انسولین"),
        selfCareTips = listOf("کاهش ۵ تا ۱۰ درصد وزن در صورت اضافه‌وزن برای تنظیم تخمک‌گذاری", "کاهش کربوهیدرات‌های ساده و ورزش منظم", "پایش دوره‌ای قند و چربی خون"),
        redFlags = listOf("خونریزی‌های بسیار طولانی یا نامنظم و کم‌خونی", "توقف طولانی قاعدگی (بیش از ۳ ماه) بدون بارداری"),
        recommendedSpecialistFa = "متخصص زنان و زایمان یا غدد",
        relatedDrugIds = listOf("metformin", "combined_ocp", "spironolactone", "folic_acid")
    ),
    DiseaseCondition(
        id = "pyelonephritis",
        nameFa = "عفونت کلیه (پیلونفریت)",
        latinName = "Acute Pyelonephritis",
        system = BodySystem.URO_GYN,
        shortSummaryFa = "عفونت جدی باکتریایی بافت کلیه که معمولاً با تب بالا، لرز و درد پهلو بروز می‌کند.",
        commonSymptoms = listOf("تب بالا و لرز شدید", "درد ضربان‌دار در پهلو یا کمر", "تهوع، استفراغ همراه با سوزش یا تکرر ادرار"),
        possibleCauses = listOf("گسترش عفونت درمان‌نشده مثانه به سمت کلیه‌ها", "سنگ کلیه انسدادی یا بارداری"),
        selfCareTips = listOf("این عفونت نیازمند ارزیابی فوری پزشکی و آنتی‌بیوتیک مناسب است", "مصرف مایعات در صورت نبود استفراغ و پرهیز از تاخیر در درمان", "تکمیل دقیق کشت ادرار و دوره درمان"),
        redFlags = listOf("استفراغ مداوم، افت فشار، گیجی یا ضربان قلب بسیار تند", "وقوع علایم در بارداری، دیابت یا سنین بالا"),
        recommendedSpecialistFa = "اورژانس، متخصص اورولوژی یا عفونی",
        relatedDrugIds = listOf("ciprofloxacin", "levofloxacin", "cefixime", "acetaminophen")
    )
)
