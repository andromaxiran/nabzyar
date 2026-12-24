package com.example.data.drugs

import com.example.model.DrugInteractionRecord
import com.example.model.InteractionSeverity

internal val drugInteractionsList: List<DrugInteractionRecord> = listOf(
    // --- رقیق‌کننده‌ها و ضدپلاکت‌ها ---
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
        drugIdA = "diclofenac",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "دیکلوفناک همراه وارفارین خطر زخم و خونریزی شدید گوارشی را به‌طور چشمگیری افزایش می‌دهد.",
        recommendationFa = "از مصرف هم‌زمان پرهیز کنید و مسکن جایگزین ایمن را با نظر پزشک انتخاب نمایید."
    ),
    DrugInteractionRecord(
        drugIdA = "meloxicam",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "ملوکسیکام می‌تواند INR و خطر خونریزی گوارشی را در مصرف‌کنندگان وارفارین بالا ببرد.",
        recommendationFa = "هم‌زمانی توصیه نمی‌شود؛ در صورت ضرورت مطلق پایش دقیق INR الزامی است."
    ),
    DrugInteractionRecord(
        drugIdA = "celecoxib",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "سلکوکسیب حتی با عارضه معده کمتر، همچنان خطر خونریزی و افزایش INR با وارفارین دارد.",
        recommendationFa = "با پزشک درباره جایگزین کم‌خطرتر مشورت کرده و در صورت مصرف هم‌زمان INR را کنترل کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "aspirin",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "ترکیب ضدپلاکت و ضدانعقاد ریسک خونریزی جدی گوارشی و مغزی را به‌شدت بالا می‌برد.",
        recommendationFa = "فقط در اندیکاسیون‌های خاص قلبی با دستور مستقیم متخصص قلب و پایش دقیق INR مصرف شود."
    ),
    DrugInteractionRecord(
        drugIdA = "clopidogrel",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلوپیدوگرل همراه وارفارین خطر خونریزی شدید را به‌طور قابل‌توجهی افزایش می‌دهد.",
        recommendationFa = "تنها در شرایط ویژه (مثل استنت قلبی) و با پایش دقیق متخصص قلب مجاز است."
    ),
    DrugInteractionRecord(
        drugIdA = "ibuprofen",
        drugIdB = "apixaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "مصرف NSAIDها مانند ایبوپروفن با آپیکسابان خطر خونریزی گوارشی و داخلی را تشدید می‌کند.",
        recommendationFa = "از مصرف خودسرانه مسکن‌های ضدالتهاب با آپیکسابان پرهیز کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "naproxen",
        drugIdB = "rivaroxaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "ناپروکسن همراه ریواروکسابان ریسک خونریزی جدی گوارشی را افزایش می‌دهد.",
        recommendationFa = "از مصرف هم‌زمان خودداری کرده و درباره مسکن ایمن با پزشک مشورت نمایید."
    ),
    DrugInteractionRecord(
        drugIdA = "diclofenac",
        drugIdB = "rivaroxaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "هم‌زمانی دیکلوفناک و ریواروکسابان احتمال خونریزی گوارشی را به‌طور جدی بالا می‌برد.",
        recommendationFa = "جایگزینی با روش‌های غیردارویی یا مسکن ایمن‌تر تحت نظر پزشک توصیه می‌شود."
    ),
    DrugInteractionRecord(
        drugIdA = "aspirin",
        drugIdB = "apixaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "مصرف هم‌زمان آسپرین و آپیکسابان خطر خونریزی جدی را افزایش می‌دهد.",
        recommendationFa = "بدون دستور مستقیم متخصص قلب یا هماتولوژی هم‌زمان مصرف نشود."
    ),
    DrugInteractionRecord(
        drugIdA = "aspirin",
        drugIdB = "rivaroxaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "ترکیب آسپرین و ریواروکسابان احتمال خونریزی گوارشی و سیستمیک را تشدید می‌کند.",
        recommendationFa = "تنها با تجویز دقیق پزشک متخصص قلب و اغلب همراه محافظ معده مصرف گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "ciprofloxacin",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "سیپروفلوکساسین متابولیسم وارفارین را مهار کرده و باعث بالا رفتن خطرناک INR و خونریزی می‌شود.",
        recommendationFa = "در صورت نیاز به آنتی‌بیوتیک، گزینه جایگزین انتخاب شود یا INR به‌صورت مکرر پایش گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "metronidazole",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "مترونیدازول تجزیه کبدی وارفارین را مهار کرده و خطر خونریزی شدید ایجاد می‌کند.",
        recommendationFa = "هم‌زمانی نیازمند پایش سریع INR و کاهش احتمالی دوز وارفارین توسط پزشک است."
    ),
    DrugInteractionRecord(
        drugIdA = "trimethoprim_smx",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کوتریموکسازول به‌شدت اثر وارفارین را تقویت کرده و ریسک خونریزی را بالا می‌برد.",
        recommendationFa = "در صورت امکان آنتی‌بیوتیک جایگزین انتخاب شود وگرنه INR دقیق پایش گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "fluconazole",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "فلوکونازول یکی از مهارکننده‌های قوی تجزیه وارفارین است و می‌تواند باعث افزایش شدید INR شود.",
        recommendationFa = "پرهیز یا پایش بسیار دقیق و سریع INR توسط پزشک الزامی است."
    ),
    DrugInteractionRecord(
        drugIdA = "clarithromycin",
        drugIdB = "apixaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلاریترومایسین دفع و متابولیسم آپیکسابان را مهار کرده و خطر خونریزی را بالا می‌برد.",
        recommendationFa = "در صورت نیاز به ماکرولید، معمولاً آزیترومایسین گزینه ایمن‌تری با نظر پزشک است."
    ),
    DrugInteractionRecord(
        drugIdA = "clarithromycin",
        drugIdB = "rivaroxaban",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلاریترومایسین غلظت خونی ریواروکسابان را افزایش داده و احتمال خونریزی را تشدید می‌کند.",
        recommendationFa = "از مصرف هم‌زمان خودداری کرده و درباره آنتی‌بیوتیک جایگزین با پزشک مشورت کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "fluconazole",
        drugIdB = "rivaroxaban",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "فلوکونازول ممکن است سطح خونی ریواروکسابان و ریسک خونریزی را افزایش دهد.",
        recommendationFa = "به‌ویژه در بیماران با کاهش عملکرد کلیه نیازمند احتیاط و ارزیابی پزشک است."
    ),
    DrugInteractionRecord(
        drugIdA = "acetaminophen",
        drugIdB = "warfarin",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مصرف منظم و دوز بالای استامینوفن (بیش از ۲ گرم در روز برای چند روز) می‌تواند INR را بالا ببرد.",
        recommendationFa = "در مصرف کوتاه‌مدت دوز کم معمولاً ایمن است؛ در مصرف چندروزه آزمایش INR کنترل شود."
    ),
    DrugInteractionRecord(
        drugIdA = "amoxicillin",
        drugIdB = "warfarin",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "آموکسی‌سیلین با تغییر فلور روده می‌تواند اثر وارفارین را تقویت و INR را افزایش دهد.",
        recommendationFa = "در طول دوره آنتی‌بیوتیک، علایم خونریزی و مقدار INR را زیر نظر پزشک پایش کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "azithromycin",
        drugIdB = "warfarin",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "آزیترومایسین در برخی بیماران باعث افزایش INR و ریسک خونریزی با وارفارین می‌شود.",
        recommendationFa = "در طول و پس از دوره درمان، آزمایش INR طبق نظر پزشک کنترل گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "omeprazole",
        drugIdB = "clopidogrel",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "اومپرازول با مهار آنزیم CYP2C19 می‌تواند تبدیل کلوپیدوگرل به شکل فعال را کاهش دهد و اثر ضدپلاکتی آن را کم کند.",
        recommendationFa = "برای محافظت معده همراه کلوپیدوگرل، معمولاً پنتوپرازول گزینه ایمن‌تری با نظر پزشک است."
    ),
    DrugInteractionRecord(
        drugIdA = "esomeprazole",
        drugIdB = "clopidogrel",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "اس‌اومپرازول مانند اومپرازول می‌تواند اثر محافظتی و ضدپلاکتی کلوپیدوگرل را کاهش دهد.",
        recommendationFa = "با پزشک درباره جایگزینی با پنتوپرازول یا فاموتیدین مشورت کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "aspirin",
        drugIdB = "ibuprofen",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ایبوپروفن می‌تواند اثر محافظتی و ضدپلاکتی آسپرین دوز پایین قلبی را خنثی کند و عارضه معده را افزایش دهد.",
        recommendationFa = "در بیماران مصرف‌کننده آسپرین قلبی، از مصرف مکرر ایبوپروفن پرهیز یا فاصله زمانی مناسب رعایت شود."
    ),
    DrugInteractionRecord(
        drugIdA = "aspirin",
        drugIdB = "naproxen",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مصرف هم‌زمان آسپرین و ناپروکسن ریسک زخم و خونریزی گوارشی را بالا می‌برد.",
        recommendationFa = "از ترکیب مکرر دو مسکن ضدالتهاب خودداری کنید و با پزشک درباره محافظ معده مشورت نمایید."
    ),
    DrugInteractionRecord(
        drugIdA = "ibuprofen",
        drugIdB = "prednisolone",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ترکیب کورتون خوراکی (پردنیزولون) با مسکن ضدالتهاب (ایبوپروفن) خطر زخم و خونریزی معده را بسیار بالا می‌برد.",
        recommendationFa = "تا حد امکان از هم‌زمانی پرهیز شود؛ در صورت نیاز با تجویز پزشک داروی محافظ معده اضافه گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "diclofenac",
        drugIdB = "prednisolone",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "هم‌زمانی دیکلوفناک و پردنیزولون آسیب مخاط معده و خطر خونریزی گوارشی را تشدید می‌کند.",
        recommendationFa = "پرهیز از ترکیب خودسرانه و استفاده از محافظ معده تحت نظر پزشک توصیه می‌شود."
    ),

    // --- قلب، فشار خون، دیورتیک‌ها و چربی خون ---
    DrugInteractionRecord(
        drugIdA = "sildenafil",
        drugIdB = "nitroglycerin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "مصرف هم‌زمان سیلدنافیل و نیتروگلیسیرین باعث افت بسیار شدید و تهدیدکننده حیات در فشار خون می‌شود.",
        recommendationFa = "مصرف هم‌زمان مطلقاً ممنوع است؛ حداقل ۲۴ ساعت فاصله از آخرین دوز سیلدنافیل الزامی است."
    ),
    DrugInteractionRecord(
        drugIdA = "clarithromycin",
        drugIdB = "colchicine",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلاریترومایسین متابولیسم کلشی‌سین را مهار کرده و خطر مسمومیت شدید و مرگبار کلشی‌سین ایجاد می‌کند.",
        recommendationFa = "در بیماران مصرف‌کننده کلشی‌سین به‌خصوص با نارسایی کلیه یا کبد از کلاریترومایسین پرهیز شود."
    ),
    DrugInteractionRecord(
        drugIdA = "clarithromycin",
        drugIdB = "atorvastatin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلاریترومایسین غلظت آتورواستاتین را افزایش داده و خطر آسیب شدید عضلانی (رابدومیولیز) را بالا می‌برد.",
        recommendationFa = "در طول دوره کلاریترومایسین، ممکن است پزشک آتورواستاتین را موقتاً قطع یا آنتی‌بیوتیک را تغییر دهد."
    ),
    DrugInteractionRecord(
        drugIdA = "losartan",
        drugIdB = "spironolactone",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "هر دو دارو می‌توانند سطح پتاسیم خون را بالا ببرند و خطر هیپرکالمی و اختلال ریتم قلب ایجاد کنند.",
        recommendationFa = "نیازمند پایش دوره‌ای پتاسیم و کراتینین خون و پرهیز از مکمل یا نمک‌های حاوی پتاسیم است."
    ),
    DrugInteractionRecord(
        drugIdA = "enalapril",
        drugIdB = "spironolactone",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "انالاپریل همراه اسپیرونولاکتون ریسک افزایش خطرناک پتاسیم خون را بالا می‌برد.",
        recommendationFa = "پایش منظم الکترولیت‌های خون و عملکرد کلیه طبق نظر پزشک ضروری است."
    ),
    DrugInteractionRecord(
        drugIdA = "valsartan",
        drugIdB = "spironolactone",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ترکیب والزارتان و اسپیرونولاکتون می‌تواند منجر به افزایش پتاسیم خون شود.",
        recommendationFa = "در بیماران قلبی و کلیوی آزمایش پتاسیم و کراتینین باید به‌طور منظم چک شود."
    ),
    DrugInteractionRecord(
        drugIdA = "trimethoprim_smx",
        drugIdB = "spironolactone",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کوتریموکسازول همراه اسپیرونولاکتون می‌تواند باعث افزایش شدید و خطرناک پتاسیم خون (هیپرکالمی) شود.",
        recommendationFa = "به‌خصوص در سالمندان و بیماران کلیوی پرهیز یا جایگزینی آنتی‌بیوتیک توصیه می‌شود."
    ),
    DrugInteractionRecord(
        drugIdA = "trimethoprim_smx",
        drugIdB = "enalapril",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مصرف هم‌زمان کوتریموکسازول و انالاپریل ریسک افزایش پتاسیم خون را بالا می‌برد.",
        recommendationFa = "در طول درمان، عملکرد کلیه و پتاسیم خون به‌ویژه در افراد مسن کنترل شود."
    ),
    DrugInteractionRecord(
        drugIdA = "losartan",
        drugIdB = "ibuprofen",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ایبوپروفن اثر کاهنده فشار خون لوزارتان را کم می‌کند و در افراد مستعد به کلیه آسیب می‌زند.",
        recommendationFa = "از مصرف طولانی مسکن‌های ضدالتهاب همراه لوزارتان بپرهیزید و فشار خون را کنترل کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "losartan",
        drugIdB = "naproxen",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ناپروکسن ممکن است اثر کنترلی لوزارتان بر فشار خون را کاهش داده و عملکرد کلیه را تحت تاثیر قرار دهد.",
        recommendationFa = "با نظر پزشک از مسکن جایگزین در دوره‌های کوتاه استفاده شود."
    ),
    DrugInteractionRecord(
        drugIdA = "enalapril",
        drugIdB = "diclofenac",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "دیکلوفناک اثر فشارشکن انالاپریل را کم کرده و خطر آسیب حاد کلیوی را افزایش می‌دهد.",
        recommendationFa = "مصرف هم‌زمان مکرر توصیه نمی‌شود؛ مایعات کافی مصرف کرده و فشار خون را پایش نمایید."
    ),
    DrugInteractionRecord(
        drugIdA = "furosemide",
        drugIdB = "ibuprofen",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ایبوپروفن می‌تواند اثر ادرارآور فوروزماید را کاهش دهد و فشار کلیوی و احتباس مایعات را تشدید کند.",
        recommendationFa = "در نارسایی قلبی و فشار خون بالا از مصرف هم‌زمان خودداری شود."
    ),
    DrugInteractionRecord(
        drugIdA = "furosemide",
        drugIdB = "digoxin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کاهش پتاسیم و منیزیم ناشی از فوروزماید حساسیت قلب به دیگوکسین را زیاد کرده و خطر مسمومیت و آریتمی ایجاد می‌کند.",
        recommendationFa = "پایش منظم پتاسیم، منیزیم و سطح دیگوکسین خون تحت نظر متخصص قلب الزامی است."
    ),
    DrugInteractionRecord(
        drugIdA = "hydrochlorothiazide",
        drugIdB = "digoxin",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "هیدروکلروتیازید با کاهش پتاسیم خون می‌تواند احتمال مسمومیت و تپش نامنظم قلب با دیگوکسین را افزایش دهد.",
        recommendationFa = "الکترولیت‌های خون به‌صورت دوره‌ای کنترل شوند و علایم تهوع یا تاری دید زردرنگ گزارش شود."
    ),
    DrugInteractionRecord(
        drugIdA = "clarithromycin",
        drugIdB = "digoxin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلاریترومایسین سطح خونی دیگوکسین را به‌طور چشمگیری افزایش داده و خطر مسمومیت شدید قلبی دارد.",
        recommendationFa = "ترجیحاً آنتی‌بیوتیک جایگزین انتخاب شود یا سطح دیگوکسین با دقت پایش گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "propranolol",
        drugIdB = "salbutamol",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "پروپرانولول یک بتابلوکر غیرانتخابی است که می‌تواند اثر گشادکننده برونش سالبوتامول را خنثی کرده و تنگی نفس ایجاد کند.",
        recommendationFa = "در بیماران آسمی از مصرف پروپرانولول پرهیز کرده و با نظر پزشک از گزینه‌های انتخابی قلبی استفاده شود."
    ),
    DrugInteractionRecord(
        drugIdA = "propranolol",
        drugIdB = "insulin_glargine",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "پروپرانولول می‌تواند علایم هشدار افت قند خون (مانند تپش قلب و لرزش) را پنهان کند.",
        recommendationFa = "افراد دیابتی باید توجه ویژه‌ای به تعریق به‌عنوان نشانه افت قند داشته باشند و قند خون را بیشتر چک کنند."
    ),
    DrugInteractionRecord(
        drugIdA = "metoprolol",
        drugIdB = "glibenclamide",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "متوپرولول ممکن است علایم هشدار افت قند خون ناشی از گلی‌بنکلامید را تا حدی بپوشاند.",
        recommendationFa = "پایش منظم قند خون و آگاهی از علایم غیراز تپش قلب (مثل تعریق سرد و گیجی) ضروری است."
    ),
    DrugInteractionRecord(
        drugIdA = "amlodipine",
        drugIdB = "atorvastatin",
        severity = InteractionSeverity.MILD,
        summaryFa = "آملودیپین می‌تواند افزایش جزئی در سطح خونی آتورواستاتین ایجاد کند که در دوزهای معمول اغلب بی‌خطر است.",
        recommendationFa = "این ترکیب در بیماران قلبی بسیار رایج است؛ صرفاً درد یا ضعف عضلانی غیرمعمول را گزارش دهید."
    ),
    DrugInteractionRecord(
        drugIdA = "atorvastatin",
        drugIdB = "azithromycin",
        severity = InteractionSeverity.MILD,
        summaryFa = "آزیترومایسین ممکن است به‌صورت خفیف سطح آتورواستاتین یا احتمال درد عضلانی را افزایش دهد.",
        recommendationFa = "در صورت بروز درد یا ضعف غیرعادی عضلانی یا ادرار تیره به پزشک اطلاع دهید."
    ),
    DrugInteractionRecord(
        drugIdA = "tamsulosin",
        drugIdB = "sildenafil",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ترکیب تامسولوسین و سیلدنافیل می‌تواند باعث افت فشار خون وضعیتی و سرگیجه هنگام ایستادن شود.",
        recommendationFa = "با دوز پایین شروع شود و حداقل ۴ ساعت بین مصرف دو دارو فاصله در نظر گرفته شود."
    ),

    // --- اعصاب، روان، مسکن‌های مرکزی و آریتمی QT ---
    DrugInteractionRecord(
        drugIdA = "tramadol",
        drugIdB = "sertraline",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "ترکیب ترامادول و سرترالین خطر سندرم سروتونین (تب، لرزش، تعریق، تپش قلب و بی‌قراری) و تشنج را بالا می‌برد.",
        recommendationFa = "از مصرف هم‌زمان خودداری کرده و درباره مسکن جایگزین ایمن با پزشک مشورت کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "tramadol",
        drugIdB = "fluoxetine",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "فلوکستین هم اثر تسکین‌دهنده ترامادول را کاهش می‌دهد و هم خطر تشنج و سندرم سروتونین را به‌شدت افزایش می‌دهد.",
        recommendationFa = "مصرف هم‌زمان توصیه نمی‌شود و نیازمند تغییر مسکن یا تنظیم درمان توسط پزشک است."
    ),
    DrugInteractionRecord(
        drugIdA = "tramadol",
        drugIdB = "bupropion",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "هر دو دارو آستانه تشنج را پایین می‌آورند و هم‌زمانی آن‌ها خطر بروز تشنج را افزایش می‌دهد.",
        recommendationFa = "از مصرف هم‌زمان پرهیز کنید؛ در صورت سابقه تشنج خطر بسیار بالاتر است."
    ),
    DrugInteractionRecord(
        drugIdA = "tramadol",
        drugIdB = "alprazolam",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "ترکیب مخدر ترامادول و بنزودیازپین آلپرازولام می‌تواند باعث خواب‌آلودگی عمیق، تضعیف شدید تنفس و خطر اوردوز شود.",
        recommendationFa = "مگر با تجویز و پایش بسیار دقیق متخصص از مصرف هم‌زمان خودداری شود."
    ),
    DrugInteractionRecord(
        drugIdA = "tramadol",
        drugIdB = "clonazepam",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "هم‌زمانی ترامادول و کلونازپام خطر سرکوب تنفسی، گیجی شدید و سقوط را به‌شدت بالا می‌برد.",
        recommendationFa = "بدون نظر مستقیم پزشک ترکیب نشود و از رانندگی در طول مصرف پرهیز گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "alprazolam",
        drugIdB = "zolpidem",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "مصرف هم‌زمان دو داروی آرام‌بخش و خواب‌آور ریسک خواب‌آلودگی شدید، افت تنفس و اختلال حافظه را بالا می‌برد.",
        recommendationFa = "از مصرف هم‌زمان بدون تجویز صریح متخصص روان‌پزشکی خودداری کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "pregabalin",
        drugIdB = "alprazolam",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "هر دو دارو سیستم عصبی مرکزی را مهار می‌کنند و باعث افزایش خواب‌آلودگی، سرگیجه و خطر تضعیف تنفس می‌شوند.",
        recommendationFa = "نیازمند احتیاط، شروع با دوز پایین و پرهیز از رانندگی تا شناخت اثر داروها است."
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
        drugIdA = "fluoxetine",
        drugIdB = "sumatriptan",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ترکیب فلوکستین و سوماتریپتان می‌تواند خطر نادر سندرم سروتونین را افزایش دهد.",
        recommendationFa = "در صورت بروز بی‌قراری، لرزش عضلانی یا تپش قلب غیرمعمول فوراً به پزشک مراجعه کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "valproic_acid",
        drugIdB = "lamotrigine",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "والپروئیک اسید غلظت لاموتریژین را بیش از دو برابر کرده و خطر واکنش پوستی بسیار شدید (سندرم استیونز-جانسون) ایجاد می‌کند.",
        recommendationFa = "مصرف هم‌زمان تنها با دوزبندی بسیار آرام و دقیق توسط متخصص مغز و اعصاب مجاز است."
    ),
    DrugInteractionRecord(
        drugIdA = "carbamazepine",
        drugIdB = "combined_ocp",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کاربامازپین آنزیم‌های کبدی را فعال کرده و اثر پیشگیری از بارداری قرص‌های ترکیبی را به‌شدت کاهش می‌دهد.",
        recommendationFa = "برای جلوگیری از بارداری ناخواسته، استفاده از روش جایگزین یا کمکی با نظر پزشک ضروری است."
    ),
    DrugInteractionRecord(
        drugIdA = "carbamazepine",
        drugIdB = "levonorgestrel",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کاربامازپین باعث افت شدید غلظت و اثربخشی قرص اورژانسی لوونورژسترل می‌شود.",
        recommendationFa = "در مصرف‌کنندگان کاربامازپین، باید با پزشک درباره روش اورژانسی جایگزین مشورت شود."
    ),
    DrugInteractionRecord(
        drugIdA = "carbamazepine",
        drugIdB = "warfarin",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کاربامازپین تجزیه وارفارین را تسریع کرده و می‌تواند INR را کاهش و خطر لخته شدن خون را افزایش دهد.",
        recommendationFa = "در شروع یا قطع کاربامازپین پایش دقیق و مکرر INR ضروری است."
    ),
    DrugInteractionRecord(
        drugIdA = "metoclopramide",
        drugIdB = "levodopa_carbidopa",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "متوکلوپرامید گیرنده‌های دوپامین را مسدود کرده و می‌تواند اثر داروی پارکینسون (لوودوپا) را خنثی و علایم را تشدید کند.",
        recommendationFa = "در بیماران پارکینسون از متوکلوپرامید پرهیز شود؛ درباره گزینه جایگزین با نورولوژیست مشورت کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "citalopram",
        drugIdB = "ondansetron",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "هر دو دارو می‌توانند فاصله QT قلب را طولانی کرده و ریسک آریتمی قلبی را در افراد مستعد افزایش دهند.",
        recommendationFa = "در بیماران قلبی یا سالمند با احتیاط و در صورت لزوم با پایش نوار قلب مصرف شود."
    ),
    DrugInteractionRecord(
        drugIdA = "escitalopram",
        drugIdB = "azithromycin",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "ترکیب اس‌سیتالوپرام و آزیترومایسین ممکن است ریسک طولانی شدن QT و تپش نامنظم قلب را بالا ببرد.",
        recommendationFa = "در افراد با سابقه آریتمی یا کمبود پتاسیم/منیزیم از آنتی‌بیوتیک جایگزین با نظر پزشک استفاده شود."
    ),
    DrugInteractionRecord(
        drugIdA = "clarithromycin",
        drugIdB = "domperidone",
        severity = InteractionSeverity.SEVERE,
        summaryFa = "کلاریترومایسین سطح خونی دومپریدون را بالا برده و خطر طولانی شدن شدید QT و آریتمی خطرناک ایجاد می‌کند.",
        recommendationFa = "از مصرف هم‌زمان خودداری کرده و یکی از داروها را با نظر پزشک جایگزین نمایید."
    ),

    // --- گوارش، تیروئید، دیابت و مکمل‌ها ---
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
        recommendationFa = "هر دو دارو ناشتا مصرف می‌شوند اما بهتر است با فاصله زمانی و پایش TSH طبق نظر پزشک هماهنگ شوند."
    ),
    DrugInteractionRecord(
        drugIdA = "pantoprazole",
        drugIdB = "levothyroxine",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "پنتوپرازول با تغییر pH معده می‌تواند جذب لووتیروکسین را اندکی کاهش دهد.",
        recommendationFa = "فاصله مناسب رعایت شود و در مصرف هم‌زمان طولانی، سطح TSH پایش گردد."
    ),
    DrugInteractionRecord(
        drugIdA = "levothyroxine",
        drugIdB = "ferrous_sulfate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مکمل آهن با لووتیروکسین ترکیب نامحلول می‌سازد و جذب هورمون تیروئید را به‌شدت کاهش می‌دهد.",
        recommendationFa = "حداقل ۴ ساعت بین مصرف لووتیروکسین (ناشتا صبح) و قرص آهن فاصله بگذارید."
    ),
    DrugInteractionRecord(
        drugIdA = "levothyroxine",
        drugIdB = "calcium_carbonate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "کلسیم کربنات جذب خوراکی لووتیروکسین را مختل کرده و می‌تواند کنترل تیروئید را برهم بزند.",
        recommendationFa = "مکمل کلسیم را حداقل ۴ ساعت پس از لووتیروکسین مصرف کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "ciprofloxacin",
        drugIdB = "ferrous_sulfate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "یون آهن به سیپروفلوکساسین متصل شده و جذب آنتی‌بیوتیک را تا حد زیادی کاهش می‌دهد.",
        recommendationFa = "سیپروفلوکساسین را ۲ ساعت پیش یا ۶ ساعت پس از مکمل آهن مصرف کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "ciprofloxacin",
        drugIdB = "aluminum_mg_antacid",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "شربت‌های آنتی‌اسید حاوی آلومینیوم و منیزیم جذب سیپروفلوکساسین را به‌شدت کم می‌کنند.",
        recommendationFa = "بین مصرف آنتی‌اسید و سیپروفلوکساسین حداقل ۲ تا ۶ ساعت فاصله رعایت شود."
    ),
    DrugInteractionRecord(
        drugIdA = "ciprofloxacin",
        drugIdB = "calcium_carbonate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مکمل کلسیم و لبنیات پرکلسیم جذب خوراکی سیپروفلوکساسین را کاهش می‌دهند.",
        recommendationFa = "قرص سیپروفلوکساسین را با فاصله حداقل ۲ ساعت از کلسیم مصرف نمایید."
    ),
    DrugInteractionRecord(
        drugIdA = "doxycycline",
        drugIdB = "ferrous_sulfate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مکمل آهن می‌تواند جذب داکسی‌سایکلین را کم کرده و باعث شکست درمان عفونت شود.",
        recommendationFa = "داکسی‌سایکلین را حداقل ۲ تا ۳ ساعت جدا از مکمل آهن مصرف کنید."
    ),
    DrugInteractionRecord(
        drugIdA = "doxycycline",
        drugIdB = "calcium_carbonate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "کلسیم به داکسی‌سایکلین متصل شده و جذب آن را به‌طور چشمگیری کاهش می‌دهد.",
        recommendationFa = "بین مصرف داکسی‌سایکلین و مکمل کلسیم یا آنتی‌اسید حداقل ۲ ساعت فاصله بگذارید."
    ),
    DrugInteractionRecord(
        drugIdA = "alendronate",
        drugIdB = "calcium_carbonate",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "مصرف هم‌زمان کلسیم با آلندرونات تقریباً به‌طور کامل جذب آلندرونات را متوقف می‌کند.",
        recommendationFa = "آلندرونات را ناشتا با آب ساده بخورید و مکمل کلسیم را حداقل ۳۰ تا ۶۰ دقیقه (ترجیحاً ظهر) جداگانه مصرف نمایید."
    ),
    DrugInteractionRecord(
        drugIdA = "bismuth_subsalicylate",
        drugIdB = "warfarin",
        severity = InteractionSeverity.MODERATE,
        summaryFa = "بیسموت ساب‌سالیسیلات حاوی سالیسیلات مشابه آسپرین است و می‌تواند خطر خونریزی با وارفارین را بالا ببرد.",
        recommendationFa = "از مصرف طولانی یا دوز بالای بیسموت همراه وارفارین پرهیز شود."
    ),
    DrugInteractionRecord(
        drugIdA = "allopurinol",
        drugIdB = "amoxicillin",
        severity = InteractionSeverity.MILD,
        summaryFa = "مصرف هم‌زمان آلوپورینول و آموکسی‌سیلین احتمال بروز بثورات پوستی (راش دارویی) را افزایش می‌دهد.",
        recommendationFa = "در صورت بروز جوش یا خارش پوستی، مصرف دارو را با پزشک خود بررسی کنید."
    )
)
