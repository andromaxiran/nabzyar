package com.example.data

import com.example.model.DrugCategory
import com.example.model.DrugInfo
import com.example.model.DrugInteractionRecord
import com.example.model.InteractionSeverity

internal object DrugsCatalogData {
    val drugs: List<DrugInfo> = listOf(
        DrugInfo(
            id = "acetaminophen",
            nameFa = "استامینوفن",
            latinName = "Acetaminophen (Paracetamol)",
            brandExamplesFa = "تیلنول، پانادول، استامینوفن ۵۰۰",
            category = DrugCategory.ANALGESIC,
            indicationsFa = "کاهش تب و تسکین دردهای خفیف تا متوسط مانند سردرد، دندان‌درد و بدن‌درد.",
            dosageFa = "بزرگسالان: معمول ۵۰۰ تا ۱۰۰۰ میلی‌گرم هر ۶ ساعت (حداکثر ۳۰۰۰ تا ۴۰۰۰ میلی‌گرم در ۲۴ ساعت در افراد سالم).",
            commonSideEffects = listOf("تهوع خفیف (نادر)", "ناراحتی خفیف گوارشی"),
            seriousSideEffects = listOf("مسمومیت کبدی با مصرف بیش از حد مجاز", "واکنش‌های پوستی شدید و نادر"),
            contraindicationsFa = "نارسایی شدید کبدی، حساسیت دارویی یا مصرف هم‌زمان چند داروی حاوی استامینوفن.",
            pregnancyCategoryFa = "در بارداری و شیردهی با دوز معمول و کوتاه‌مدت در صورت نیاز ایمن‌تر از NSAIDها محسوب می‌شود.",
            keyInteractionsFa = listOf("Warfarin (افزایش ریسک خونریزی در مصرف طولانی و دوز بالا)", "الکل و داروهای کبدی")
        ),
        DrugInfo(
            id = "ibuprofen",
            nameFa = "ایبوپروفن",
            latinName = "Ibuprofen",
            brandExamplesFa = "بروفن، ادویل، ژلوفن",
            category = DrugCategory.ANALGESIC,
            indicationsFa = "ضدالتهاب غیراستروئیدی (NSAID) برای تب، میگرن، درد مفاصل، کمردرد و درد قاعدگی.",
            dosageFa = "بزرگسالان: ۲۰۰ تا ۴۰۰ میلی‌گرم هر ۶ تا ۸ ساعت همراه با غذا (حداکثر ۱۲۰۰ میلی‌گرم OTC در روز).",
            commonSideEffects = listOf("سوزش معده و سوءهاضمه", "تهوع", "سرگیجه خفیف"),
            seriousSideEffects = listOf("زخم و خونریزی گوارشی", "آسیب کلیوی در کم‌آبی", "افزایش فشار خون و ریسک قلبی در مصرف طولانی"),
            contraindicationsFa = "زخم معده فعال، نارسایی کلیوی یا قلبی شدید، سه‌ماهه سوم بارداری و حساسیت به آسپرین.",
            pregnancyCategoryFa = "پرهیز در سه‌ماهه سوم بارداری (خطر بسته شدن زودرس مجرای شریانی جنین).",
            keyInteractionsFa = listOf("Warfarin و رقیق‌کننده‌ها", "Aspirin", "Losartan و داروهای فشار خون", "Sertraline")
        ),
        DrugInfo(
            id = "naproxen",
            nameFa = "ناپروکسن",
            latinName = "Naproxen",
            brandExamplesFa = "آلیو، ناپروکسن ۲۵۰ و ۵۰۰",
            category = DrugCategory.ANALGESIC,
            indicationsFa = "ضدالتهاب و مسکن طولانی‌اثر برای آرتروز، التهاب تاندون، میگرن و دردهای اسکلتی-عضلانی.",
            dosageFa = "بزرگسالان: ۲۵۰ تا ۵۰۰ میلی‌گرم هر ۱۲ ساعت پس از غذا و با یک لیوان آب.",
            commonSideEffects = listOf("درد یا سوزش معده", "نفخ", "خواب‌آلودگی خفیف"),
            seriousSideEffects = listOf("خونریزی گوارشی", "احتباس مایعات و افزایش فشار خون", "اختلال عملکرد کلیه"),
            contraindicationsFa = "زخم گوارشی فعال، سابقه خونریزی معده، نارسایی شدید کلیوی و سه‌ماهه سوم بارداری.",
            pregnancyCategoryFa = "در سه‌ماهه سوم بارداری ممنوع است؛ پیش از مصرف با پزشک مشورت شود.",
            keyInteractionsFa = listOf("Warfarin", "Aspirin", "Losartan", "Sertraline")
        ),
        DrugInfo(
            id = "amoxicillin",
            nameFa = "آموکسی‌سیلین",
            latinName = "Amoxicillin",
            brandExamplesFa = "کپسول آموکسی‌سیلین ۵۰۰، فاراموکس",
            category = DrugCategory.ANTIBIOTIC,
            indicationsFa = "آنتی‌بیوتیک خانواده پنی‌سیلین برای عفونت‌های باکتریایی گوش میانی، سینوزیت باکتریایی، گلودرد استرپتوکوکی و عفونت دندان.",
            dosageFa = "بزرگسالان: معمولاً ۵۰۰ میلی‌گرم هر ۸ ساعت برای دوره کامل تجویزشده توسط پزشک.",
            commonSideEffects = listOf("اسهال خفیف", "تهوع", "بثورات پوستی خفیف"),
            seriousSideEffects = listOf("واکنش حساسیتی شدید (آنافیلاکسی) به پنی‌سیلین", "اسهال شدید ناشی از کلستریدیوئیدس دیفیسیل"),
            contraindicationsFa = "سابقه آلرژی به پنی‌سیلین‌ها یا سفالوسپورین‌ها؛ در عفونت‌های ویروسی بی‌اثر است.",
            pregnancyCategoryFa = "معمولاً در بارداری در صورت تجویز پزشک مجاز است.",
            keyInteractionsFa = listOf("Warfarin (نیاز به پایش INR)", "قرص‌های ضدبارداری (احتیاط در صورت اسهال شدید)")
        ),
        DrugInfo(
            id = "azithromycin",
            nameFa = "آزیترومایسین",
            latinName = "Azithromycin",
            brandExamplesFa = "زیترومکس، آزیترومایسین ۲۵۰ و ۵۰۰",
            category = DrugCategory.ANTIBIOTIC,
            indicationsFa = "آنتی‌بیوتیک ماکرولیدی برای عفونت‌های باکتریایی تنفسی، برخی عفونت‌های پوستی و گوارشی.",
            dosageFa = "بزرگسالان: اغلب ۵۰۰ میلی‌گرم روز اول و سپس ۲۵۰ میلی‌گرم روزانه یا ۵۰۰ میلی‌گرم روزانه برای ۳ تا ۵ روز طبق نسخه.",
            commonSideEffects = listOf("دل‌پیچه و اسهال", "تهوع", "سردرد خفیف"),
            seriousSideEffects = listOf("طولانی شدن فاصله QT قلب و آریتمی در افراد مستعد", "اختلال آنزیم‌های کبدی"),
            contraindicationsFa = "سابقه یرقان کلستاتیک با آزیترومایسین، آریتمی قلبی شناخته‌شده یا هیپوکالمی شدید.",
            pregnancyCategoryFa = "در بارداری تنها با صلاحدید پزشک تجویز می‌شود.",
            keyInteractionsFa = listOf("Atorvastatin (افزایش خفیف عارضه عضلانی)", "Warfarin", "داروهای طولانی‌کننده QT")
        ),
        DrugInfo(
            id = "ciprofloxacin",
            nameFa = "سیپروفلوکساسین",
            latinName = "Ciprofloxacin",
            brandExamplesFa = "سیپرو ۵۰۰، سیپروفارم",
            category = DrugCategory.ANTIBIOTIC,
            indicationsFa = "آنتی‌بیوتیک فلوروکینولون برای عفونت‌های مجاری ادراری پیچیده، پروستاتیت و برخی عفونت‌های گوارشی باکتریایی.",
            dosageFa = "بزرگسالان: معمولاً ۲۵۰ تا ۵۰۰ میلی‌گرم هر ۱۲ ساعت با آب فراوان و با فاصله ۲ ساعته از لبنیات و مکمل آهن/کلسیم.",
            commonSideEffects = listOf("تهوع", "اسهال", "حساسیت پوست به نور آفتاب", "سرگیجه"),
            seriousSideEffects = listOf("التهاب یا پارگی تاندون آشیل", "نوروپاتی محیطی", "افت یا افزایش قند خون در دیابتی‌ها"),
            contraindicationsFa = "سابقه تاندونیت با کینولون‌ها، میاستنی گراویس، کودکان و زنان باردار.",
            pregnancyCategoryFa = "در بارداری و شیردهی توصیه نمی‌شود مگر در شرایط خاص با نظر متخصص.",
            keyInteractionsFa = listOf("Warfarin (افزایش شدید ریسک خونریزی)", "Metformin (نوسان قند خون)", "مکمل‌های آهن، روی، کلسیم و آنتی‌اسیدها")
        ),
        DrugInfo(
            id = "omeprazole",
            nameFa = "اومپرازول",
            latinName = "Omeprazole",
            brandExamplesFa = "لوسک، اومپرازول ۲۰",
            category = DrugCategory.GASTRO,
            indicationsFa = "مهارکننده پمپ پروتون (PPI) برای درمان رفلاکس معده، زخم معده و دوازدهه و محافظت معده.",
            dosageFa = "بزرگسالان: ۲۰ میلی‌گرم روزی یک بار، ۳۰ تا ۶۰ دقیقه پیش از صبحانه.",
            commonSideEffects = listOf("سردرد", "نفخ یا یبوست خفیف", "تهوع"),
            seriousSideEffects = listOf("کاهش منیزیم و ویتامین B12 در مصرف طولانی‌مدت چندساله", "افزایش ریسک پوکی استخوان در مصرف مزمن"),
            contraindicationsFa = "حساسیت به PPIها؛ پیش از مصرف طولانی در علایم هشدار گوارشی بررسی آندوسکوپی لازم است.",
            pregnancyCategoryFa = "در بارداری در صورت ضرورت با نظر پزشک استفاده می‌شود.",
            keyInteractionsFa = listOf("Levothyroxine (کاهش جذب لووتیروکسین)", "Clopidogrel (کاهش اثر ضدپلاکتی کلوپیدوگرل)")
        ),
        DrugInfo(
            id = "pantoprazole",
            nameFa = "پنتوپرازول",
            latinName = "Pantoprazole",
            brandExamplesFa = "پنتوزول، نولپازا ۲۰ و ۴۰",
            category = DrugCategory.GASTRO,
            indicationsFa = "کاهش ترشح اسید معده در رفلاکس شدید، ازوفاژیت و پیشگیری از زخم معده ناشی از مسکن‌ها.",
            dosageFa = "بزرگسالان: ۴۰ میلی‌گرم روزی یک بار، ۳۰ دقیقه پیش از صبحانه.",
            commonSideEffects = listOf("سردرد", "اسهال خفیف", "درد شکم"),
            seriousSideEffects = listOf("کمبود منیزیم در مصرف طولانی", "نفریت بینابینی نادر"),
            contraindicationsFa = "حساسیت به بنزیمیدازول‌های جایگزین‌شده.",
            pregnancyCategoryFa = "در بارداری فقط در صورت نیاز بالینی و تجویز پزشک.",
            keyInteractionsFa = listOf("Levothyroxine (تداخل جذبی)", "Warfarin (پایش دوره‌ای INR)")
        ),
        DrugInfo(
            id = "metformin",
            nameFa = "متفورمین",
            latinName = "Metformin",
            brandExamplesFa = "گلوکوفاژ، متفورمین ۵۰۰ و ۱۰۰۰",
            category = DrugCategory.METABOLIC,
            indicationsFa = "درمان خط اول دیابت نوع ۲ برای کاهش قند خون و بهبود حساسیت به انسولین.",
            dosageFa = "بزرگسالان: شروع با ۵۰۰ میلی‌گرم همراه غذا و افزایش تدریجی طبق نظر پزشک.",
            commonSideEffects = listOf("نفخ و دل‌پیچه در هفته‌های اول", "اسهال خفیف", "طعم فلزی در دهان"),
            seriousSideEffects = listOf("اسیدوز لاکتیک بسیار نادر در نارسایی شدید کلیوی", "کاهش ویتامین B12 در مصرف طولانی"),
            contraindicationsFa = "نارسایی شدید کلیوی (eGFR زیر ۳۰)، اسیدوز متابولیک و قطع موقت پیش از تزریق ماده حاجب رادیولوژی.",
            pregnancyCategoryFa = "در دیابت بارداری گاهی زیر نظر متخصص غدد تجویز می‌شود.",
            keyInteractionsFa = listOf("Ciprofloxacin (نوسان قند خون)", "الکل و داروهای حاجب رادیولوژی")
        ),
        DrugInfo(
            id = "levothyroxine",
            nameFa = "لووتیروکسین",
            latinName = "Levothyroxine",
            brandExamplesFa = "لووکسین، قرص تیروئید ۵۰ و ۱۰۰ میکروگرم",
            category = DrugCategory.METABOLIC,
            indicationsFa = "جایگزین هورمون تیروئید برای درمان کم‌کاری تیروئید (هیپوتیروئیدی).",
            dosageFa = "روزی یک بار ناشتا، ۳۰ تا ۶۰ دقیقه پیش از صبحانه فقط با آب ساده.",
            commonSideEffects = listOf("در دوز صحیح بدون عارضه است", "تپش قلب یا بی‌خوابی در دوز بیش از نیاز"),
            seriousSideEffects = listOf("آریتمی قلبی یا کاهش تراکم استخوان در مصرف دوز اضافی"),
            contraindicationsFa = "پرکاری تیروئید درمان‌نشده یا نارسایی آدرنال اصلاح‌نشده.",
            pregnancyCategoryFa = "در بارداری حیاتی است و اغلب نیاز به تنظیم دقیق دوز توسط متخصص غدد دارد.",
            keyInteractionsFa = listOf("Omeprazole و Pantoprazole (کاهش جذب)", "مکمل آهن، کلسیم و سویا (باید حداقل ۴ ساعت فاصله داشته باشد)")
        ),
        DrugInfo(
            id = "losartan",
            nameFa = "لوزارتان",
            latinName = "Losartan",
            brandExamplesFa = "لوزار ۲۵ و ۵۰، کوزار",
            category = DrugCategory.CARDIO,
            indicationsFa = "داروی مسدودکننده گیرنده آنژیوتانسین (ARB) برای کنترل فشار خون بالا و محافظت از کلیه در دیابت.",
            dosageFa = "بزرگسالان: ۲۵ تا ۱۰۰ میلی‌گرم روزی یک یا دو بار طبق تنظیم پزشک.",
            commonSideEffects = listOf("سرگیجه خفیف به‌خصوص در شروع درمان", "خستگی", "گرفتگی بینی"),
            seriousSideEffects = listOf("افزایش پتاسیم خون (هیپرکالمی)", "افت فشار خون وضعیتی", "تورم صورت و گلو (نادر)"),
            contraindicationsFa = "بارداری (ممنوعیت مطلق)، تنگی دوطرفه شریان کلیوی و حساسیت دارویی.",
            pregnancyCategoryFa = "در تمام طول بارداری ممنوع است (سمیت جنینی).",
            keyInteractionsFa = listOf("Ibuprofen و Naproxen (کاهش اثر فشارشکن و آسیب کلیوی)", "Aspirin دوز بالا", "مکمل‌های پتاسیم")
        ),
        DrugInfo(
            id = "amlodipine",
            nameFa = "آملودیپین",
            latinName = "Amlodipine",
            brandExamplesFa = "نورواسک، آملو ۵ و ۱۰",
            category = DrugCategory.CARDIO,
            indicationsFa = "مسدودکننده کانال کلسیم برای درمان فشار خون بالا و آنژین صدری پایدار.",
            dosageFa = "بزرگسالان: ۵ تا ۱۰ میلی‌گرم روزی یک بار در ساعت مشخص.",
            commonSideEffects = listOf("ورم مچ پا و ساق", "گرگرفتگی صورت", "تپش قلب خفیف یا سردرد"),
            seriousSideEffects = listOf("افت شدید فشار خون (نادر)", "تشدید درد قفسه سینه در ابتدای مصرف در بیماران تنگی شدید کرونر"),
            contraindicationsFa = "شوک کاردیوژنیک و تنگی بسیار شدید دریچه آئورت.",
            pregnancyCategoryFa = "در بارداری تنها با تجویز مستقیم متخصص قلب یا زنان.",
            keyInteractionsFa = listOf("Atorvastatin (افزایش جزئی سطح برخی استاتین‌ها)", "سایر داروهای کاهنده فشار خون")
        ),
        DrugInfo(
            id = "atorvastatin",
            nameFa = "آتورواستاتین",
            latinName = "Atorvastatin",
            brandExamplesFa = "لیپیتور، آتوروا ۱۰، ۲۰ و ۴۰",
            category = DrugCategory.CARDIO,
            indicationsFa = "کاهش کلسترول LDL و تری‌گلیسیرید و پیشگیری از سکته قلبی و مغزی.",
            dosageFa = "بزرگسالان: ۱۰ تا ۸۰ میلی‌گرم روزی یک بار در هر ساعت از شبانه‌روز.",
            commonSideEffects = listOf("درد عضلانی خفیف", "ناراحتی خفیف گوارشی", "سردرد"),
            seriousSideEffects = listOf("میوپاتی یا رابدومیولیز نادر (درد و ضعف شدید عضلانی همراه ادرار تیره)", "افزایش آنزیم‌های کبدی"),
            contraindicationsFa = "بیماری فعال کبدی، بارداری و شیردهی.",
            pregnancyCategoryFa = "در بارداری و شیردهی ممنوع است.",
            keyInteractionsFa = listOf("Azithromycin (افزایش جزئی خطر عوارض عضلانی)", "گریپ‌فروت در مقادیر زیاد", "Amlodipine")
        ),
        DrugInfo(
            id = "aspirin",
            nameFa = "آسپرین (ASA)",
            latinName = "Acetylsalicylic Acid (Aspirin)",
            brandExamplesFa = "آسپرین ۸۰ و ۱۰۰، کاردیوآسپیرین",
            category = DrugCategory.CARDIO,
            indicationsFa = "دوز پایین (۸۰-۱۰۰ میلی‌گرم): پیشگیری از لخته خون و حوادث قلبی؛ دوز بالا: مسکن و ضدالتهاب.",
            dosageFa = "پیشگیری قلبی: ۸۰ تا ۱۰۰ میلی‌گرم روزی یک بار همراه یا پس از غذا طبق نظر پزشک.",
            commonSideEffects = listOf("سوزش معده", "کبودی آسان پوست"),
            seriousSideEffects = listOf("خونریزی گوارشی یا مغزی", "سندرم ری در کودکان و نوجوانان زیر ۱۸ سال مبتلا به بیماری ویروسی"),
            contraindicationsFa = "زخم معده فعال، اختلالات خونریزی‌دهنده، کودکان زیر ۱۸ سال در تب ویروسی.",
            pregnancyCategoryFa = "دوز پایین گاهی در شرایط خاص با تجویز متخصص زنان؛ دوز بالا در سه‌ماهه سوم ممنوع است.",
            keyInteractionsFa = listOf("Warfarin (افزایش شدید ریسک خونریزی)", "Ibuprofen (تداخل در اثر ضدپلاکتی آسپرین)", "Sertraline", "Losartan")
        ),
        DrugInfo(
            id = "warfarin",
            nameFa = "وارفارین",
            latinName = "Warfarin",
            brandExamplesFa = "کومادین، وارفارین ۵",
            category = DrugCategory.CARDIO,
            indicationsFa = "ضدانعقاد خوراکی برای پیشگیری و درمان لخته خون (ترومبوز وریدی، فیبریلاسیون دهلیزی، دریچه مصنوعی قلب).",
            dosageFa = "دوز دقیقاً بر اساس آزمایش دوره‌ای PT/INR توسط پزشک تعیین می‌شود و هر روز در یک ساعت ثابت مصرف می‌گردد.",
            commonSideEffects = listOf("کبودی خفیف", "خونریزی لثه هنگام مسواک زدن"),
            seriousSideEffects = listOf("خونریزی شدید گوارشی، ادراری یا مغزی", "نیاز به مراجعه فوری در صورت مدفوع سیاه یا خون‌دماغ متوقف‌نشونده"),
            contraindicationsFa = "خونریزی فعال، بارداری و جراحی‌های پرخطر بدون نظارت پزشک.",
            pregnancyCategoryFa = "در بارداری می‌تواند باعث ناهنجاری جنینی و خونریزی شود.",
            keyInteractionsFa = listOf("Ibuprofen / Naproxen (خطر شدید خونریزی)", "Aspirin", "Ciprofloxacin", "Acetaminophen در دوز بالا", "سبزیجات با ویتامین K متغیر")
        ),
        DrugInfo(
            id = "cetirizine",
            nameFa = "سیتریزین",
            latinName = "Cetirizine",
            brandExamplesFa = "زیرتک، سیتریزین ۱۰",
            category = DrugCategory.ALLERGY_RESP,
            indicationsFa = "آنتی‌هیستامین نسل دوم برای آبریزش بینی آلرژیک، عطسه، کهیر و خارش پوستی.",
            dosageFa = "بزرگسالان و بالای ۶ سال: ۱۰ میلی‌گرم روزی یک بار (ترجیحاً عصر یا شب).",
            commonSideEffects = listOf("خواب‌آلودگی خفیف در برخی افراد", "خشکی دهان", "خستگی خفیف"),
            seriousSideEffects = listOf("واکنش حساسیتی بسیار نادر", "احتباس ادرار نادر"),
            contraindicationsFa = "نارسایی شدید کلیوی نیازمند کاهش دوز است؛ حساسیت به هیدروکسی‌زین.",
            pregnancyCategoryFa = "در بارداری در صورت نیاز و با مشورت پزشک جزو گزینه‌های کم‌خطرتر است.",
            keyInteractionsFa = listOf("الکل و داروهای آرام‌بخش (افزایش خواب‌آلودگی)")
        ),
        DrugInfo(
            id = "montelukast",
            nameFa = "مونته‌لوکاست",
            latinName = "Montelukast",
            brandExamplesFa = "سینگولر، آیروکاست ۱۰",
            category = DrugCategory.ALLERGY_RESP,
            indicationsFa = "پیشگیری از حملات آسم و کنترل رینیت آلرژیک (نه برای حمله حاد تنگی نفس).",
            dosageFa = "بزرگسالان: ۱۰ میلی‌گرم روزی یک بار در عصر.",
            commonSideEffects = listOf("سردرد", "درد خفیف شکم", "سرفه یا علایم خفیف تنفسی"),
            seriousSideEffects = listOf("تغییرات خلقی، بی‌قراری، کابوس یا اضطراب (در صورت بروز باید به پزشک اطلاع داده شود)"),
            contraindicationsFa = "حساسیت دارویی؛ جایگزین اسپری اورژانسی در حمله حاد آسم نیست.",
            pregnancyCategoryFa = "در بارداری تنها در صورت ضرورت بالینی با نظر پزشک.",
            keyInteractionsFa = listOf("فنوباربیتال و ریفامپین (کاهش اثر مونته‌لوکاست)")
        ),
        DrugInfo(
            id = "sertraline",
            nameFa = "سرترالین",
            latinName = "Sertraline",
            brandExamplesFa = "زولوفت، آسنترا ۵۰ و ۱۰۰",
            category = DrugCategory.NEURO_PSYCH,
            indicationsFa = "مهارکننده انتخابی بازجذب سروتونین (SSRI) برای درمان افسردگی، اضطراب فراگیر، وسواس و پانیک.",
            dosageFa = "بزرگسالان: شروع معمولاً ۲۵ تا ۵۰ میلی‌گرم روزی یک بار و تنظیم تدریجی توسط روان‌پزشک.",
            commonSideEffects = listOf("تهوع خفیف در هفته اول", "تغییر خواب", "تعریق", "خشکی دهان"),
            seriousSideEffects = listOf("سندرم سروتونین در ترکیب با داروهای هم‌گروه", "افزایش ریسک خونریزی گوارشی در ترکیب با مسکن‌های NSAID"),
            contraindicationsFa = "مصرف هم‌زمان با مهارکننده‌های MAO؛ هرگز به‌طور ناگهانی قطع نشود.",
            pregnancyCategoryFa = "در بارداری نیازمند ارزیابی سود و خطر توسط روان‌پزشک و متخصص زنان.",
            keyInteractionsFa = listOf("Ibuprofen و Aspirin (افزایش احتمال خونریزی گوارشی)", "Warfarin", "داروهای میگرنی تریپتان")
        )
    )

    val interactions: List<DrugInteractionRecord> = listOf(
        DrugInteractionRecord(
            drugIdA = "ibuprofen",
            drugIdB = "warfarin",
            severity = InteractionSeverity.SEVERE,
            summaryFa = "مصرف هم‌زمان ایبوپروفن و وارفارین خطر خونریزی گوارشی و سیستمیک شدید را چند برابر می‌کند.",
            recommendationFa = "از مصرف هم‌زمان خودداری کنید؛ برای تب یا درد خفیف با پزشک درباره استامینوفن دوز پایین مشورت نمایید."
        ),
        DrugInteractionRecord(
            drugIdA = "naproxen",
            drugIdB = "warfarin",
            severity = InteractionSeverity.SEVERE,
            summaryFa = "ناپروکسن اثر ضدانعقادی وارفارین را تشدید کرده و ریسک خونریزی معده را به‌شدت بالا می‌برد.",
            recommendationFa = "ترکیب پرهیزشونده است و نیازمند جایگزینی ایمن با نظر پزشک معالج می‌باشد."
        ),
        DrugInteractionRecord(
            drugIdA = "aspirin",
            drugIdB = "warfarin",
            severity = InteractionSeverity.SEVERE,
            summaryFa = "ترکیب دو داروی ضدپلاکت و ضدانعقاد ریسک خونریزی جدی را به‌طور چشمگیری افزایش می‌دهد.",
            recommendationFa = "فقط در اندیکاسیون‌های خاص قلبی با دستور مستقیم متخصص قلب و پایش دقیق INR مصرف شود."
        ),
        DrugInteractionRecord(
            drugIdA = "ciprofloxacin",
            drugIdB = "warfarin",
            severity = InteractionSeverity.SEVERE,
            summaryFa = "سیپروفلوکساسین متابولیسم وارفارین را مهار کرده و می‌تواند باعث بالا رفتن خطرناک INR و خونریزی شود.",
            recommendationFa = "در صورت نیاز به آنتی‌بیوتیک، گزینه جایگزین انتخاب شود یا INR به‌صورت مکرر پایش گردد."
        ),
        DrugInteractionRecord(
            drugIdA = "aspirin",
            drugIdB = "ibuprofen",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "ایبوپروفن می‌تواند اثر محافظتی و ضدپلاکتی آسپرین دوز پایین قلبی را خنثی کند و عارضه معده را افزایش دهد.",
            recommendationFa = "در بیماران مصرف‌کننده آسپرین قلبی، از مصرف مکرر ایبوپروفن پرهیز یا فاصله زمانی مناسب رعایت شود."
        ),
        DrugInteractionRecord(
            drugIdA = "losartan",
            drugIdB = "ibuprofen",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "ایبوپروفن اثر کاهنده فشار خون لوزارتان را کم می‌کند و در افراد مستعد می‌تواند به کلیه فشار وارد کند.",
            recommendationFa = "از مصرف طولانی‌مدت مسکن‌های ضدالتهاب همراه لوزارتان بپرهیزید و فشار خون را کنترل کنید."
        ),
        DrugInteractionRecord(
            drugIdA = "losartan",
            drugIdB = "naproxen",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "ناپروکسن ممکن است اثر کنترلی لوزارتان بر فشار خون را کاهش داده و عملکرد کلیه را تحت تاثیر قرار دهد.",
            recommendationFa = "با نظر پزشک یا داروساز از مسکن جایگزین در دوره‌های کوتاه استفاده شود."
        ),
        DrugInteractionRecord(
            drugIdA = "metformin",
            drugIdB = "ciprofloxacin",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "سیپروفلوکساسین می‌تواند باعث نوسان غیرقابل‌پیش‌بینی قند خون (افت یا افزایش قند) در مصرف‌کنندگان متفورمین شود.",
            recommendationFa = "در طول دوره آنتی‌بیوتیک، قند خون را به‌دفعات بیشتری اندازه بگیرید."
        ),
        DrugInteractionRecord(
            drugIdA = "omeprazole",
            drugIdB = "levothyroxine",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "اومپرازول با کاهش اسید معده ممکن است جذب خوراکی لووتیروکسین را کاهش دهد.",
            recommendationFa = "هر دو دارو ناشتا مصرف می‌شوند اما بهتر است با فاصله زمانی یا پایش TSH طبق نظر پزشک هماهنگ شوند."
        ),
        DrugInteractionRecord(
            drugIdA = "pantoprazole",
            drugIdB = "levothyroxine",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "پنتوپرازول با تغییر pH معده می‌تواند جذب لووتیروکسین را اندکی کاهش دهد.",
            recommendationFa = "فاصله مناسب رعایت شود و در مصرف هم‌زمان طولانی، سطح TSH پایش گردد."
        ),
        DrugInteractionRecord(
            drugIdA = "sertraline",
            drugIdB = "ibuprofen",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "ترکیب SSRIها مانند سرترالین با NSAIDها خطر خونریزی مخاط معده و گوارش را افزایش می‌دهد.",
            recommendationFa = "در صورت نیاز به مصرف هم‌زمان، درباره محافظ معده یا مسکن جایگزین با پزشک مشورت کنید."
        ),
        DrugInteractionRecord(
            drugIdA = "sertraline",
            drugIdB = "aspirin",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "هم‌زمانی سرترالین و آسپرین ریسک کبودی و خونریزی گوارشی را بالا می‌برد.",
            recommendationFa = "علایم گوارشی مانند سوزش معده یا مدفوع تیره را جدی بگیرید و با پزشک هماهنگ کنید."
        ),
        DrugInteractionRecord(
            drugIdA = "acetaminophen",
            drugIdB = "warfarin",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "مصرف منظم و دوز بالای استامینوفن (بیش از ۲ گرم در روز برای چند روز) می‌تواند INR را در مصرف‌کنندگان وارفارین بالا ببرد.",
            recommendationFa = "در مصرف کوتاه‌مدت دوز کم معمولاً ایمن است؛ در مصرف چندروزه آزمایش INR کنترل شود."
        ),
        DrugInteractionRecord(
            drugIdA = "amoxicillin",
            drugIdB = "warfarin",
            severity = InteractionSeverity.MODERATE,
            summaryFa = "آموکسی‌سیلین با تغییر فلور میکروبی روده می‌تواند اثر وارفارین را تقویت و INR را افزایش دهد.",
            recommendationFa = "در طول دوره آنتی‌بیوتیک، احتمال خونریزی و میزان INR را زیر نظر پزشک پایش کنید."
        ),
        DrugInteractionRecord(
            drugIdA = "atorvastatin",
            drugIdB = "azithromycin",
            severity = InteractionSeverity.MILD,
            summaryFa = "آزیترومایسین ممکن است به‌صورت خفیف سطح آتورواستاتین یا احتمال درد عضلانی را افزایش دهد.",
            recommendationFa = "در صورت بروز درد یا ضعف غیرعادی عضلانی به پزشک اطلاع دهید."
        ),
        DrugInteractionRecord(
            drugIdA = "amlodipine",
            drugIdB = "atorvastatin",
            severity = InteractionSeverity.MILD,
            summaryFa = "آملودیپین می‌تواند افزایش جزئی در سطح خونی آتورواستاتین ایجاد کند که در دوزهای معمول اغلب بی‌خطر است.",
            recommendationFa = "این ترکیب در بیماران قلبی بسیار رایج و مجاز است؛ صرفاً درد عضلانی غیرمعمول را گزارش دهید."
        )
    )
}
