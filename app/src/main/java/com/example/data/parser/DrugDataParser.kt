package com.example.data.parser

import com.example.data.model.Drug
import org.json.JSONArray
import org.json.JSONObject

object DrugDataParser {

    fun getDefaultSeedDrugs(): List<Drug> {
        val lastUpdated = "2026-08-15"
        val verifier = ""
        val appDate = "2026-08-15"
        val sourceRef = "کتاب مرجع داروهای ژنریک (۱۰۰۷ صفحه)"

        val vancRenalJson = """[{"crcl_min":50.0,"crcl_max":999.0,"dose_percentage":100.0},{"crcl_min":30.0,"crcl_max":49.9,"dose_percentage":75.0},{"crcl_min":10.0,"crcl_max":29.9,"dose_percentage":50.0},{"crcl_min":0.0,"crcl_max":9.9,"dose_percentage":25.0}]"""
        val meroRenalJson = """[{"crcl_min":51.0,"crcl_max":999.0,"dose_percentage":100.0},{"crcl_min":26.0,"crcl_max":50.0,"dose_percentage":75.0},{"crcl_min":10.0,"crcl_max":25.0,"dose_percentage":50.0},{"crcl_min":0.0,"crcl_max":9.9,"dose_percentage":25.0}]"""
        val enoxRenalJson = """[{"crcl_min":30.0,"crcl_max":999.0,"dose_percentage":100.0},{"crcl_min":0.0,"crcl_max":29.9,"dose_percentage":50.0}]"""

        return listOf(
            // 1. Acetaminophen
            Drug(
                drugName = "استامینوفن (پاراستامول)",
                genericNameEn = "Acetaminophen (Paracetamol)",
                tradeNames = "Tylenol, Panadol, Acephen",
                pharmClass = "مشتق پاراآمینوفنل",
                therapeuticClass = "ضد درد غیرمخدر، ضد تب",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قطره خوراکی 100mg/ml، شربت 120mg/5ml، شیاف 125/325mg، قرص 325/500mg",
                indications = "درد خفیف و تب در بالغین و کودکان",
                adultDoseDisplay = "بالغین: 325-650mg خوراکی/رکتال هر 4-6 ساعت، حداکثر 4g روزانه (2.6g در مصرف طولانی‌مدت). کودکان: 10-15mg/kg هر 4-6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف شناختهشدهای ندارد",
                precautions = "بیماران الکلی، کبدی، قلبی-عروقی، اختلال کلیوی، عفونت ویروسی",
                sideEffects = "کبد: آسیب شدید در مصرف زیاد. خون: آنمی همولیتیک، نوتروپنی نادر. پوست: کهیر، خارش",
                antidote = "N-acetylcysteine در مسمومیت",
                drugInteractions = "آنتی‌اسیدها جذب را کم می‌کنند؛ با ایزونیازید خطر سمیت کبدی؛ کافئین اثر را تقویت می‌کند",
                nursingConsiderations = "حداکثر روزانه بهتر است از 2g بیشتر نشود؛ در مصرف مداوم PT/INR پایش شود؛ تب بالای 39 یا بیش از 3 روز → مراجعه پزشک",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 4000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 2. Ceftriaxone
            Drug(
                drugName = "سفتریاکسون",
                genericNameEn = "Ceftriaxone",
                tradeNames = "Rocephin",
                pharmClass = "سفالوسپورین نسل سوم",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "تزریقی 250mg، 500mg، 1g (به‌صورت سدیم)",
                indications = "باکتریمی، سپتیسمی، عفونت‌های شدید تنفسی/استخوان/مفصل/ادراری/شکمی/پوستی، مننژیت، پروفیلاکسی قبل از جراحی",
                adultDoseDisplay = "بالغین: 1-2g عضلانی/وریدی یک یا دو بار در روز (حداکثر 4g/روز). کودکان زیر 12 سال: 50-75mg/kg در دو دوز (حداکثر 2g/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سفتریاکسون یا سایر سفالوسپورین‌ها",
                precautions = "دوران شیردهی، حساسیت به پنیسیلین",
                sideEffects = "گوارش: اسهال، کولیت. خون: ائوزینوفیلی، لکوپنی. پوست: راش",
                antidote = "ندارد؛ درمان حمایتی",
                drugInteractions = "با آمینوگلیکوزیدها اثر تقویتی علیه سودوموناس؛ پروبنسید کلیرانس را افزایش می‌دهد؛ با محلول‌های حاوی کلسیم ناسازگاری دارد",
                nursingConsiderations = "هر گرم دارو حاوی 3.6mEq سدیم است؛ در نارسایی کلیوی/کبدی مراقب سطح دارو باشید",
                calculationMethod = "weight_mg_kg",
                doseValue = 50.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 4000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 3. Epinephrine
            Drug(
                drugName = "اپینفرین (آدرنالین)",
                genericNameEn = "Epinephrine",
                tradeNames = "Adrenalin",
                pharmClass = "آدرنرژیک",
                therapeuticClass = "گشادکننده برونش، وازوپرسور، محرک قلب در احیا",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 1mg/ml (1:1000)، قطره چشمی 1%",
                indications = "برونکواسپاسم، آنافیلاکسی، ایست قلبی (احیا)، هموستاز موضعی",
                adultDoseDisplay = "آنافیلاکسی: 0.1-0.5mg زیرجلدی/عضلانی از محلول 1:10,000، تکرار هر 10-15 دقیقه در صورت نیاز. ایست قلبی: 0.5-1mg بولوس وریدی هر 3-5 دقیقه. نیاز به تأیید پزشک.",
                contraindications = "بیهوشی با هیدروکربنهای هالوژنه، گلوکوم زاویه بسته، شوک (بهجز آنافیلاکسی)",
                precautions = "آسم برونشیال طولانی‌مدت، هیپرتیروئیدی، بیماری قلبی، سالمندان",
                sideEffects = "قلبی: آریتمی، هیپرتانسیون، طپش قلب. CNS: اضطراب، سردرد، ترمور. متابولیک: هیپرگلیسمی",
                antidote = "ندارد؛ درمان علامتی",
                drugInteractions = "با آنتی‌هیستامین‌ها و ضدافسردگی سه‌حلقه‌ای خطر تشدید واکنش قلبی؛ بتابلوکرها اثر آن را آنتاگونیزه می‌کنند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ دوز و رقت را دو بار چک کنید",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 4. Furosemide
            Drug(
                drugName = "فوروزماید",
                genericNameEn = "Furosemide",
                tradeNames = "Lasix",
                pharmClass = "دیورتیک",
                therapeuticClass = "دیورتیک، ضد هیپرتانسیون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 40mg، تزریقی 10mg/ml، انفوزیون 250mg/25ml",
                indications = "ادم حاد ریه، ادم، هیپرتانسیون، هیپرکلسمی، نارسایی کلیوی",
                adultDoseDisplay = "ادم حاد ریه: ابتدا 40mg وریدی آهسته، سپس در صورت نیاز 80mg طی یک ساعت. ادم: 20-80mg خوراکی صبح. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، کومای هپاتیک، آنوری",
                precautions = "حساسیت به سولفونامیدها، سیروز کبدی و آسیت",
                sideEffects = "قلبی-عروقی: هیپوتانسیون ارتوستاتیک، کاهش حجم. متابولیک: هیپوکالمی، هیپوناترمی. شنوایی: کری گذرا با تزریق سریع",
                antidote = "ندارد؛ جبران مایع/الکترولیت",
                drugInteractions = "اثر ضدانعقادهای خوراکی را افزایش می‌دهد؛ با آمینوگلیکوزیدها خطر اتوتوکسیسیتی؛ هیپوکالمی ناشی از آن خطر مسمومیت با دیگوکسین را بالا می‌برد",
                nursingConsiderations = "تزریق وریدی باید آهسته (طی 1-2 دقیقه) باشد تا از کری گذرا جلوگیری شود؛ در صورت دهیدراتاسیون یا افزایش BUN/کراتینین قطع شود",
                calculationMethod = "fixed",
                doseValue = 40.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 120.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 5. Heparin
            Drug(
                drugName = "هپارین سدیم",
                genericNameEn = "Heparin Sodium",
                tradeNames = "Hep-Lock, Liquaemin",
                pharmClass = "ضد انعقاد",
                therapeuticClass = "ضد انعقاد",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 5000-10000 U/ml",
                indications = "پروفیلاکسی و درمان ترومبوز وریدی، DIC، ضد انعقاد در دیالیز و ترانسفوزیون",
                adultDoseDisplay = "ترومبوآمبولی: بولوس 5000U وریدی، سپس انفوزیون 20000-40000U طی 24 ساعت (بر اساس PTT تنظیم می‌شود). نیاز به تأیید پزشک.",
                contraindications = "خونریزی فعال، هموفیلی، ترومبوسیتوپنی، زخم باز، جراحی اخیر چشم/مغز/نخاع",
                precautions = "الکلیسم، سابقه آلرژی، حاملگی (به‌ویژه سهماهه آخر)",
                sideEffects = "خونریزی خودبهخودی، ترومبوسیتوپنی، واکنش‌های محل تزریق",
                antidote = "پروتامین سولفات",
                drugInteractions = "آسپرین و NSAIDs خطر خونریزی را افزایش می‌دهند؛ نیتروگلیسیرین وریدی ممکن است اثر ضدانعقادی را کاهش دهد",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ قبل از تجویز آزمون انعقادی چک شود؛ عضلانی تزریق نشود؛ قطع ناگهانی خطرناک است",
                calculationMethod = "units",
                doseValue = 5000.0,
                concentrationMgMl = null,
                maxSafeDose = 40000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 6. Regular Insulin
            Drug(
                drugName = "انسولین رگولار (کریستال)",
                genericNameEn = "Regular Insulin (Human)",
                tradeNames = "Humulin R, Novolin R",
                pharmClass = "هورمون پانکراس",
                therapeuticClass = "ضد دیابت",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "تزریقی 100 IU/ml",
                indications = "کتواسیدوز دیابتی، دیابت وابسته به انسولین",
                adultDoseDisplay = "دیابت ملیتوس: 5-10U زیرجلدی 30-15 دقیقه قبل غذا و خواب (بر اساس گلوکز خون تنظیم می‌شود). کتواسیدوز: بولوس اولیه سپس انفوزیون وریدی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به پروتئین انسولین",
                precautions = "-",
                sideEffects = "هیپوگلیسمی: تعریق، گرسنگی، لرزش، تاکی‌کاردی، اغتشاش شعور، تشنج. حساسیت موضعی در محل تزریق",
                antidote = "گلوکز/گلوکاگون در هیپوگلیسمی",
                drugInteractions = "الکل، استروئیدهای آنابولیک اثر هیپوگلیسمیک را تشدید می‌کنند؛ کورتیکواستروئیدها و اپینفرین آن را خنثی می‌کنند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ انسولین رگولار انسانی نباید با انسولین دیگری مخلوط شود",
                calculationMethod = "units",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 50.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 7. Metoclopramide
            Drug(
                drugName = "متوکلوپرامید",
                genericNameEn = "Metoclopramide HCl",
                tradeNames = "Reglan, Plasil",
                pharmClass = "آنتاگونیست دوپامین",
                therapeuticClass = "ضد استفراغ، محرک گوارشی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 10mg، قطره 60mg/15ml، تزریقی 10mg/2ml",
                indications = "تهوع و استفراغ ناشی از شیمی‌درمانی یا جراحی، ریفلاکس معده-مری",
                adultDoseDisplay = "تهوع بعد از جراحی: 10-20mg عضلانی، تکرار هر 4-6 ساعت در صورت نیاز. ریفلاکس: 10-15mg خوراکی چهار بار در روز. نیاز به تأیید پزشک.",
                contraindications = "خونریزی گوارشی، انسداد مکانیکی، فئوکروموسیتوم، صرع",
                precautions = "سابقه افسردگی، پارکینسون، هیپرتانسیون",
                sideEffects = "CNS: اکاتیزی، بی‌قراری، واکنش دیستونیک، علائم خارج‌هرمی. قلبی: برادی/تاکی‌کاردی",
                antidote = "دیفن‌هیدرامین برای واکنش‌های خارج‌هرمی",
                drugInteractions = "با دیازپام، لیتیوم جذب افزایش می‌یابد؛ با فنوتیازین‌ها خطر واکنش خارج‌هرمی تشدید می‌شود",
                nursingConsiderations = "بیش از 12 هفته مصرف نشود؛ تزریق وریدی رقیق‌شده و طی 1-2 دقیقه انجام شود؛ دارو در برابر نور تخریب می‌شود",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 8. Morphine Sulfate
            Drug(
                drugName = "مورفین سولفات",
                genericNameEn = "Morphine Sulfate",
                tradeNames = "Avinza",
                pharmClass = "مخدر",
                therapeuticClass = "ضد درد مخدر",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 10mg/ml، قرص 10mg",
                indications = "درد شدید، درد مزمن سرطانی، ادم حاد ریوی (کمکی)، درد آنژین مقاوم",
                adultDoseDisplay = "درد شدید: 10mg زیرجلدی/عضلانی هر 4 ساعت یا 2.5-15mg تزریق آهسته وریدی طی 4-5 دقیقه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، تزریق وریدی در آسم حاد برونشیال یا انسداد راه هوایی فوقانی",
                precautions = "سالمندان، صدمه به سر، افزایش فشار داخل جمجمه، بیماری تنفسی، هیپرپلازی پروستات",
                sideEffects = "تنفسی: تضعیف تنفسی، آپنه (خطرناکترین عارضه). CNS: خواب‌آلودگی، سرخوشی. گوارش: یبوست، تهوع",
                antidote = "نالوکسان",
                drugInteractions = "با بنزودیازپینها، آرامبخشها، آنتی‌هیستامین‌ها تشدید تضعیف تنفسی و CNS",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ وضعیت تنفسی مرتب پایش شود؛ نالوکسان آماده در دسترس باشد",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                drugClass = "opioid",
                mmeFactor = 1.0,
                source = sourceRef
            ),

            // 9. Ondansetron
            Drug(
                drugName = "اندانسترون",
                genericNameEn = "Ondansetron HCl",
                tradeNames = "Zofran",
                pharmClass = "آنتاگونیست گیرنده 5-HT3 سروتونین",
                therapeuticClass = "ضد استفراغ",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 4mg، تزریقی 2mg/cc، شربت 4mg/5ml",
                indications = "پیشگیری تهوع/استفراغ ناشی از شیمی‌درمانی و جراحی",
                adultDoseDisplay = "تهوع/استفراغ: 8mg خوراکی 30 دقیقه قبل شیمی‌درمانی، سپس هر 8 ساعت تا دو دوز دیگر؛ یا 4mg وریدی هر 8 ساعت در صورت نیاز بعد از جراحی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به اندانسترون",
                precautions = "حاملگی، مادران شیرده، کودکان زیر 3 سال",
                sideEffects = "سردرد، سرگیجه، یبوست، خشکی دهان؛ افزایش نادر آنزیمهای کبدی",
                antidote = "ندارد؛ درمان حمایتی",
                drugInteractions = "با ترکیبات گیاهی حاوی Horehound احتمال تشدید اثرات سروتونرژیک",
                nursingConsiderations = "وضعیت قلبی-عروقی را خصوصاً در بیماران با سابقه بیماری کرونر کنترل کنید؛ محلول تزریقی رقیق‌شده تا 48 ساعت پایدار است",
                calculationMethod = "fixed",
                doseValue = 4.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 16.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // --- BATCH 2 DRUGS FROM GENERIC REFERENCE ---
            // 10. Adenosine
            Drug(
                drugName = "آدنوزین",
                genericNameEn = "Adenosine",
                tradeNames = "Adenocard",
                pharmClass = "نوکلئوزید",
                therapeuticClass = "ضد آریتمی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 3mg/mL",
                indications = "تاکی‌کاردی حملهای فوقبطنی (PSVT)، سندرم WPW",
                adultDoseDisplay = "6mg تزریق سریع وریدی طی 1-2 ثانیه؛ در صورت نیاز 12mg تکرار شود. نیاز به تأیید پزشک.",
                contraindications = "بلوک قلبی درجه II/III، سندرم سینوس بیمار، فیبریلاسیون/فلوتر دهلیزی",
                precautions = "آسم",
                sideEffects = "قلبی: درد قفسه سینه، افت فشار. تنفسی: تنگی نفس",
                antidote = "ندارد؛ نیمهعمر زیر 10 ثانیه",
                drugInteractions = "دیپیریدامول اثر را تشدید می‌کند؛ تئوفیلین اثر را کاهش می‌دهد",
                nursingConsiderations = "باید گرم تزریق شود؛ سریع تزریق شود؛ EKG مانیتور شود",
                calculationMethod = "fixed",
                doseValue = 6.0,
                concentrationMgMl = 3.0,
                maxSafeDose = 12.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 11. Amikacin
            Drug(
                drugName = "آمیکاسین",
                genericNameEn = "Amikacin",
                tradeNames = "Amikin",
                pharmClass = "آمینوگلیکوزید",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "C/D",
                isHighRisk = false,
                availableForms = "تزریقی 250mg/mL، 50mg/mL",
                indications = "عفونت‌های شدید، مننژیت، سل",
                adultDoseDisplay = "15mg/kg روزانه عضلانی یا انفوزیون وریدی هر 8-12 ساعت (حداکثر 1.5g/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت به آمینوگلیکوزیدها",
                precautions = "اختلال کلیوی، کاهش شنوایی، سالمندان، نوزادان",
                sideEffects = "شنوایی: وزوز گوش، کاهش شنوایی. کلیوی: سمیت کلیه",
                antidote = "ندارد",
                drugInteractions = "خطر فلج تنفسی با بیحسکنندههای عمومی",
                nursingConsiderations = "وزن بیمار قبل از درمان اندازهگیری شود؛ بیمار باید کاملاً هیدراته باشد",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 12. Aminophylline
            Drug(
                drugName = "آمینوفیلین",
                genericNameEn = "Aminophylline",
                tradeNames = "Phyllocontin",
                pharmClass = "مشتق گزانتین",
                therapeuticClass = "گشادکننده برونش",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 25mg/mL",
                indications = "برونکواسپاسم حاد، آپنه",
                adultDoseDisplay = "دوز اولیه 6mg/kg تزریق آهسته وریدی، سپس انفوزیون نگهدارنده 0.5-0.7mg/kg/ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به گزانتینها، زخم فعال گوارشی",
                precautions = "نارسایی قلبی، COPD، دیابت، هیپوکسی",
                sideEffects = "CNS: تشنج، بی‌خوابی. قلبی: آریتمی. تنفسی: ایست تنفسی در مسمومیت",
                antidote = "ندارد؛ بنزودیازپین برای تشنج",
                drugInteractions = "سایمتیدین، اریترومایسین سطح دارو را بالا میبرند",
                nursingConsiderations = "سطح درمانی 20mg/mL؛ کلیرانس در نارسایی قلبی/کبدی کاهش می‌یابد",
                calculationMethod = "weight_mg_kg",
                doseValue = 6.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 13. Amiodarone
            Drug(
                drugName = "آمیودارون",
                genericNameEn = "Amiodarone HCl",
                tradeNames = "Cordarone",
                pharmClass = "مشتق بنزوفوران",
                therapeuticClass = "ضد آریتمی بطنی و فوقبطنی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 200mg، تزریقی 50mg/mL",
                indications = "آریتمی بطنی/فوقبطنی مقاوم، فیبریلاسیون بطنی",
                adultDoseDisplay = "خوراکی: 600-800mg/روز اولیه، نگهدارنده 200-600mg/روز. نیاز به تأیید پزشک.",
                contraindications = "برادی‌کاردی شدید، بلوک AV درجه 2-3",
                precautions = "مصرف همزمان با بتابلوکر یا بلوککننده کانال کلسیم",
                sideEffects = "ریوی: پنومونی، فیبروز. کبدی: نارسایی کبد. تیروئید: هیپر/هیپوتیروئیدی. چشمی: رسوب قرنیه",
                antidote = "ندارد؛ حمایتی",
                drugInteractions = "دیگوکسین، وارفارین، فنیتوئین سطحشان افزایش می‌یابد",
                nursingConsiderations = "طولانیترین نیمهعمر بین ضدآریتمیها؛ تست کبد/تیروئید/چشم دورهای لازم است",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 800.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 14. Amoxicillin
            Drug(
                drugName = "آموکسیسیلین",
                genericNameEn = "Amoxicillin",
                tradeNames = "Amoxil",
                pharmClass = "آمینوپنیسیلین",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 250/500mg، کپسول، شربت 125mg/5ml",
                indications = "عفونت تنفسی، گوش/حلق/بینی، ادراری-تناسلی، پوست",
                adultDoseDisplay = "500mg خوراکی هر 8 ساعت یا 875mg هر 12 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به پنیسیلینها",
                precautions = "منونوکلئوز عفونی",
                sideEffects = "گوارش: اسهال، تهوع. خون: آگرانولوسیتوز نادر",
                antidote = "ندارد",
                drugInteractions = "با OCP اثر آن را کاهش می‌دهد؛ پروبنسید سطح سرمی را بالا میبرد",
                nursingConsiderations = "دوره درمان باید کامل شود حتی با بهبودی",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 1750.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 15. Ampicillin
            Drug(
                drugName = "آمپیسیلین",
                genericNameEn = "Ampicillin",
                tradeNames = "Omnipen",
                pharmClass = "آمینوپنیسیلین",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "تزریقی 250/500mg/1g، کپسول، سوسپانسیون",
                indications = "مننژیت، عفونت سیستمیک، آندوکاردیت",
                adultDoseDisplay = "250-500mg خوراکی هر 6 ساعت؛ مننژیت: 8-14g وریدی روزانه منقسم. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به پنیسیلینها",
                precautions = "منونوکلئوز عفونی",
                sideEffects = "گوارش: اسهال، کولیت. خون: آگرانولوسیتوز",
                antidote = "ندارد",
                drugInteractions = "با آلوپورینول خطر راش افزایش می‌یابد",
                nursingConsiderations = "سابقه آلرژی قبل از تجویز پرسیده شود",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 14000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 16. Atenolol
            Drug(
                drugName = "آتنولول",
                genericNameEn = "Atenolol",
                tradeNames = "Tenormin",
                pharmClass = "بتابلوکر",
                therapeuticClass = "ضد آنژین، ضد هیپرتانسیون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 50/100mg",
                indications = "آنژین صدری، هیپرتانسیون",
                adultDoseDisplay = "شروع 25-50mg خوراکی روزانه، تا 100mg قابل افزایش. نیاز به تأیید پزشک.",
                contraindications = "بلوک قلبی، نارسایی قلبی، شوک کاردیوژنیک، برادی‌کاردی سینوسی",
                precautions = "برونکواسپاسم، دیابت، پرکاری تیروئید",
                sideEffects = "قلبی: برادی‌کاردی، نارسایی قلبی. تنفسی: برونکواسپاسم",
                antidote = "ندارد",
                drugInteractions = "با داروهای ضد دیابت نیاز به تنظیم دوز دارند",
                nursingConsiderations = "قطع ناگهانی می‌تواند آنژین را تشدید کند",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 17. Azithromycin
            Drug(
                drugName = "آزیترومایسین",
                genericNameEn = "Azithromycin",
                tradeNames = "Zithromax",
                pharmClass = "ماکرولید آزالید",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "کپسول/قرص 250mg، سوسپانسیون",
                indications = "پنومونی، عفونت پوستی، فارنژیت، عفونت کلامیدیایی",
                adultDoseDisplay = "500mg خوراکی روز اول، سپس 250mg روزانه برای 4 روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به ماکرولیدها",
                precautions = "بیماری کبدی",
                sideEffects = "گوارش: درد شکم، اسهال. قلبی: تپش قلب",
                antidote = "ندارد",
                drugInteractions = "آنتیاسیدهای آلومینیوم/منیزیم جذب را کاهش می‌دهند",
                nursingConsiderations = "برای سیفلیس/گنوره مؤثر نیست",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 18. Calcium Gluconate
            Drug(
                drugName = "کلسیم گلوکونات",
                genericNameEn = "Calcium Gluconate",
                tradeNames = "Kalcinate",
                pharmClass = "جانشین کلسیم",
                therapeuticClass = "تعادل الکترولیت",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی کلسیم 10%",
                indications = "هیپوکلسمی، هیپرکالمی، احیای قلبی-ریوی، آنتیدوت سولفات منیزیم",
                adultDoseDisplay = "هیپوکلسمی حاد: 970mg وریدی آهسته (حداکثر 5cc/min). نیاز به تأیید پزشک.",
                contraindications = "فیبریلاسیون بطنی، هیپرکلسمی، تزریق عضلانی ممنوع",
                precautions = "بیماران دیژیتالیزه، نارسایی کلیوی",
                sideEffects = "قلبی: برادی‌کاردی، آریتمی با تزریق سریع. موضعی: نکروز بافتی",
                antidote = "-",
                drugInteractions = "اثرات دیگوکسین را تشدید می‌کند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تزریق سریع خطرناک است",
                calculationMethod = "fixed",
                doseValue = 970.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 19. Ciprofloxacin
            Drug(
                drugName = "سیپروفلوکساسین",
                genericNameEn = "Ciprofloxacin",
                tradeNames = "Cipro",
                pharmClass = "فلوروکینولون",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 250/500mg، تزریقی 2mg/mL",
                indications = "عفونت ادراری، تنفسی، گوارشی، استخوان/مفصل",
                adultDoseDisplay = "250-750mg خوراکی هر 12 ساعت یا 200-400mg وریدی هر 12 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به فلوروکینولونها",
                precautions = "اختلالات CNS، صرع",
                sideEffects = "CNS: سردرد، بی‌خوابی، تشنج. گوارش: تهوع، اسهال",
                antidote = "ندارد",
                drugInteractions = "آنتیاسیدها و لبنیات جذب را کاهش می‌دهند",
                nursingConsiderations = "مایعات کافی مصرف شود تا از کریستالوری جلوگیری گردد",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 20. Digoxin
            Drug(
                drugName = "دیگوکسین",
                genericNameEn = "Digoxin",
                tradeNames = "Lanoxin",
                pharmClass = "گلیکوزید قلبی",
                therapeuticClass = "ضد آریتمی، اینوتروپیک",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 0.25mg، شربت، قطره، تزریقی 0.5mg/mL",
                indications = "نارسایی قلبی، فیبریلاسیون/فلوتر دهلیزی",
                adultDoseDisplay = "دیژیتالیزاسیون سریع: 0.75-1.2mg خوراکی طی 24 ساعت؛ نگهدارنده 0.125-0.5mg روزانه. نیاز به تأیید پزشک.",
                contraindications = "فیبریلاسیون بطنی، مسمومیت با دیگوکسین",
                precautions = "هیپوکالمی، بلوک AV ناقص، سالمندان",
                sideEffects = "CNS: گیجی، توهم. گوارش: بی‌اشتهایی. چشم: هاله زرد-سبز (علامت مسمومیت)",
                antidote = "Digoxin Immune FAB در مسمومیت شدید",
                drugInteractions = "آمیودارون، دیلتیازم، کینیدین سطح دارو را افزایش می‌دهند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ نبض قبل از تجویز چک شود؛ سطح پتاسیم پایش شود",
                calculationMethod = "fixed",
                doseValue = 0.25,
                concentrationMgMl = 0.25,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 21. Dobutamine
            Drug(
                drugName = "دوبوتامین",
                genericNameEn = "Dobutamine HCl",
                tradeNames = "Dobutrex",
                pharmClass = "آگونیست بتا-آدرنرژیک",
                therapeuticClass = "اینوتروپیک",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "تزریقی 12.5mg/mL",
                indications = "نارسایی جبرانی قلب کوتاه‌مدت",
                adultDoseDisplay = "2-20mcg/kg/دقیقه انفوزیون وریدی. نیاز به تأیید پزشک.",
                contraindications = "تنگی تحت‌آئورتی هیپرتروفیک",
                precautions = "MI اخیر، حساسیت به سولفیت",
                sideEffects = "قلبی: آنژین، آریتمی، تپش قلب. تنفسی: حمله آسم",
                antidote = "ندارد؛ کاهش دوز در مسمومیت",
                drugInteractions = "بتابلوکرها اثر را آنتاگونیزه می‌کنند؛ با هپارین/بیکربنات ناسازگار است",
                nursingConsiderations = "قبل از تجویز هیپوولمی اصلاح شود",
                calculationMethod = "infusion_mcg_kg_min",
                doseValue = 5.0,
                concentrationMgMl = 12.5,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 22. Gentamicin
            Drug(
                drugName = "جنتامایسین",
                genericNameEn = "Gentamicin Sulfate",
                tradeNames = "Garamycin",
                pharmClass = "آمینوگلیکوزید",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "تزریقی 20-80mg، قطره/پماد چشمی",
                indications = "عفونت‌های شدید گرممنفی، پروفیلاکسی آندوکاردیت",
                adultDoseDisplay = "3mg/kg روزانه عضلانی/وریدی منقسم هر 8 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به آمینوگلیکوزیدها",
                precautions = "نوزادان، سالمندان، بیماری کلیوی",
                sideEffects = "شنوایی: کاهش شنوایی. کلیوی: سمیت کلیه",
                antidote = "ندارد",
                drugInteractions = "با سایر داروهای اتوتوکسیک/نفروتوکسیک خطر تشدید می‌شود",
                nursingConsiderations = "سطح دارو، عملکرد کلیه و شنوایی پایش شود",
                calculationMethod = "weight_mg_kg",
                doseValue = 3.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 23. Haloperidol
            Drug(
                drugName = "هالوپریدول",
                genericNameEn = "Haloperidol",
                tradeNames = "Haldol",
                pharmClass = "بوتیروفنون",
                therapeuticClass = "ضد سایکوز",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 0.5/5/10mg، تزریقی 5mg/mL",
                indications = "سایکوز حاد/مزمن، آشفتگی شدید",
                adultDoseDisplay = "0.5-5mg خوراکی 2-3 بار در روز یا 2-5mg عضلانی هر 4 ساعت در صورت نیاز. نیاز به تأیید پزشک.",
                contraindications = "پارکینسون، اغما، افسردگی شدید CNS، الکلیسم",
                precautions = "بیماری قلبی-عروقی شدید، گلوکوم",
                sideEffects = "CNS: علائم خارج‌هرمی، دیستونی. قلبی: طولانی شدن QT",
                antidote = "ندارد؛ دیفن‌هیدرامین برای واکنش خارج‌هرمی",
                drugInteractions = "با ضد تشنج، ضد انعقاد، لیتیوم احتیاط لازم است",
                nursingConsiderations = "پایش قلبی (QT) خصوصاً در تزریق وریدی توصیه می‌شود",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 24. Ipratropium
            Drug(
                drugName = "ایپراتروپیوم",
                genericNameEn = "Ipratropium Bromide",
                tradeNames = "Atrovent",
                pharmClass = "آنتیکولینرژیک",
                therapeuticClass = "برونکودیلاتور",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "استنشاقی 20-40mcg/dose",
                indications = "برونکواسپاسم در برونشیت مزمن و آمفیزم",
                adultDoseDisplay = "دو استنشاق چهار بار در روز، حداکثر 12 استنشاق در 24 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به آتروپین، آلرژی به سویا/بادامزمینی",
                precautions = "گلوکوم زاویه بسته",
                sideEffects = "گوارش: خشکی دهان. تنفسی: سرفه",
                antidote = "ندارد",
                drugInteractions = "با داروهای استنشاقی حاوی فلوروکربن فاصله لازم است",
                nursingConsiderations = "اثر با تأخیر ظاهر می‌شود، برای تنگی نفس حاد مناسب نیست",
                calculationMethod = "fixed",
                doseValue = 0.5,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 25. Ketorolac
            Drug(
                drugName = "کتورولاک",
                genericNameEn = "Ketorolac Tromethamine",
                tradeNames = "Toradol",
                pharmClass = "NSAID",
                therapeuticClass = "ضد درد، ضد التهاب",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 10mg، تزریقی 15-30mg",
                indications = "مدیریت کوتاه‌مدت درد متوسط تا شدید",
                adultDoseDisplay = "دوز پرکننده 30mg وریدی یا 60mg عضلانی، سپس 15-30mg هر 6 ساعت (حداکثر 5 روز). نیاز به تأیید پزشک.",
                contraindications = "زخم گوارشی فعال، خطر خونریزی، اختلال شدید کلیه",
                precautions = "سابقه زخم پپتیک، سالمندان",
                sideEffects = "گوارش: خونریزی، سوءهاضمه. کلیوی: کاهش برونده ادرار",
                antidote = "ندارد",
                drugInteractions = "سطح متوترکسات و لیتیوم را افزایش می‌دهد",
                nursingConsiderations = "هیپوولمی قبل از تجویز اصلاح شود؛ حداکثر 5 روز مصرف",
                calculationMethod = "fixed",
                doseValue = 30.0,
                concentrationMgMl = 30.0,
                maxSafeDose = 120.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 26. Lorazepam
            Drug(
                drugName = "لورازپام",
                genericNameEn = "Lorazepam",
                tradeNames = "Ativan",
                pharmClass = "بنزودیازپین",
                therapeuticClass = "ضد اضطراب، خواب‌آور",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 1/2mg، تزریقی 2-4mg/mL",
                indications = "اضطراب، بی‌خوابی، استاتوس اپیلپتیکوس",
                adultDoseDisplay = "اضطراب: 2-6mg خوراکی روزانه منقسم. استاتوس: 4mg وریدی آهسته. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم حاد زاویهبسته، کوما، مسمومیت حاد با الکل",
                precautions = "سایکوز، میاستنی گراویس، سالمندان",
                sideEffects = "CNS: خواب‌آلودگی، لتارژی. تنفسی: تضعیف تنفسی",
                antidote = "فلومازنیل",
                drugInteractions = "ریفامپین، باربیتوراتها اثر را کاهش می‌دهند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 6.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 27. Magnesium Sulfate
            Drug(
                drugName = "منیزیوم سولفات",
                genericNameEn = "Magnesium Sulfate",
                tradeNames = "Epsom Salt",
                pharmClass = "مینرال/الکترولیت",
                therapeuticClass = "ضد تشنج",
                pregnancyCategory = "A",
                isHighRisk = true,
                availableForms = "تزریقی 10%/20%/50%",
                indications = "تشنج ناشی از کمبود منیزیم، پرهاکلامپسی/اکلامپسی",
                adultDoseDisplay = "پرهاکلامپسی: شروع 4g وریدی، سپس بر اساس پروتکل. نیاز به تأیید پزشک.",
                contraindications = "بلوک قلبی، صدمه میوکارد",
                precautions = "اختلال کلیوی، حین زایمان",
                sideEffects = "CNS: تضعیف رفلکس، فلج شل (علامت مسمومیت). تنفسی: فلج تنفسی",
                antidote = "کلسیم گلوکونات",
                drugInteractions = "با مضعفهای CNS تشدید تضعیف تنفسی",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ رفلکسها و تنفس مرتب چک شود",
                calculationMethod = "fixed",
                doseValue = 4000.0,
                concentrationMgMl = 500.0,
                maxSafeDose = 10000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 28. Metoprolol
            Drug(
                drugName = "متوپرولول",
                genericNameEn = "Metoprolol Tartrate",
                tradeNames = "Lopressor",
                pharmClass = "بتابلوکر",
                therapeuticClass = "ضد هیپرتانسیون، کمکی در MI حاد",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 50/100mg، تزریقی 5mg/5ml",
                indications = "هیپرتانسیون، MI حاد، آنژین",
                adultDoseDisplay = "هیپرتانسیون: 50-100mg خوراکی روزانه. نیاز به تأیید پزشک.",
                contraindications = "برادی‌کاردی سینوسی، بلوک قلبی، شوک کاردیوژنیک",
                precautions = "دیابت، اختلال تنفسی/کبدی",
                sideEffects = "قلبی: برادی‌کاردی، نارسایی قلبی. تنفسی: برونکواسپاسم",
                antidote = "آتروپین برای برادی‌کاردی",
                drugInteractions = "آمیودارون اثر را تشدید می‌کند",
                nursingConsiderations = "پالس و فشار خون قبل از تجویز چک شود",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 29. Metronidazole
            Drug(
                drugName = "مترونیدازول",
                genericNameEn = "Metronidazole",
                tradeNames = "Flagyl",
                pharmClass = "نیترو ایمیدازول",
                therapeuticClass = "ضد باکتری، ضد آمیب",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 250mg، تزریقی 5mg/mL",
                indications = "آبسه آمیبی، عفونت بیهوازی، تریکومونیازیس",
                adultDoseDisplay = "عفونت بیهوازی: دوز بارگیری 15mg/kg وریدی، نگهدارنده 7.5mg/kg هر 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به مترونیدازول",
                precautions = "اختلالات CNS، نارسایی کبد",
                sideEffects = "گوارش: طعم فلزی، تهوع. CNS: سردرد",
                antidote = "ندارد",
                drugInteractions = "با الکل واکنش دیسولفیراممانند",
                nursingConsiderations = "مصرف همزمان با الکل ممنوع است",
                calculationMethod = "weight_mg_kg",
                doseValue = 7.5,
                concentrationMgMl = 5.0,
                maxSafeDose = 4000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 30. Midazolam
            Drug(
                drugName = "میدازولام",
                genericNameEn = "Midazolam",
                tradeNames = "Versed",
                pharmClass = "بنزودیازپین",
                therapeuticClass = "آرام‌بخش قبل از جراحی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "تزریقی 5mg/mL، شربت",
                indications = "آرامبخشی/آمنزی قبل از جراحی، آرامبخشی در ICU",
                adultDoseDisplay = "آرامبخشی قبل جراحی: 0.07-0.08mg/kg عضلانی. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم حاد زاویه بسته، شوک، کوما",
                precautions = "بیماران بدحال، ریوی، سالمندان",
                sideEffects = "تنفسی: آپنه (شایع)، ایست تنفسی. قلبی: ایست قلبی",
                antidote = "فلومازنیل",
                drugInteractions = "با مضعفهای CNS/تنفسی تشدید اثر",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تجهیزات احیا آماده باشد",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.07,
                concentrationMgMl = 5.0,
                maxSafeDose = 10.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 31. Nitroglycerin
            Drug(
                drugName = "نیتروگلیسیرین",
                genericNameEn = "Nitroglycerin",
                tradeNames = "Nitro-Bid",
                pharmClass = "نیترات",
                therapeuticClass = "ضد آنژین، وازودیلاتور",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص زیرزبانی 0.4mg، تزریقی 1-5mg/mL",
                indications = "آنژین حاد/مزمن، MI حاد، بحران هیپرتانسیون، ادم ریوی",
                adultDoseDisplay = "زیرزبانی: 1 قرص، تکرار هر 5 دقیقه تا 3 دوز. انفوزیون MI: شروع 12.5-25mcg/دقیقه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به نیتراتها، افزایش فشار داخل جمجمه",
                precautions = "افت فشار یا کمبود حجم",
                sideEffects = "CNS: سردرد. قلبی: افت فشار ارتواستاتیک",
                antidote = "ندارد",
                drugInteractions = "با سایر وازودیلاتورها افت فشار تشدید می‌شود",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ فشار خون مداوم پایش شود",
                calculationMethod = "fixed",
                doseValue = 0.4,
                concentrationMgMl = 1.0,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 32. Phenytoin
            Drug(
                drugName = "فنیتوئین",
                genericNameEn = "Phenytoin",
                tradeNames = "Dilantin",
                pharmClass = "مشتق هیدانتوئین",
                therapeuticClass = "ضد تشنج",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "کپسول 50/100mg، تزریقی 250mg/5ml",
                indications = "تشنج ژنرالیزه تونیک-کلونیک، استاتوس اپیلپتیکوس",
                adultDoseDisplay = "استاتوس: 10-15mg/kg وریدی آهسته (حداکثر 50mg/دقیقه). نیاز به تأیید پزشک.",
                contraindications = "برادی‌کاردی سینوسی (فرم وریدی)، بلوک AV",
                precautions = "نارسایی میوکارد، اختلال کبدی/کلیوی",
                sideEffects = "CNS: آتاکسی. قلبی: افت فشار با تزریق سریع. پوست: سندرم استیون-جانسون",
                antidote = "ندارد",
                drugInteractions = "باربیتوراتها و وارفارین سطح را کاهش می‌دهند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ سرعت تزریق هرگز از 50mg/دقیقه بیشتر نشود",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 33. Ranitidine
            Drug(
                drugName = "رانیتیدین",
                genericNameEn = "Ranitidine HCl",
                tradeNames = "Zantac",
                pharmClass = "آنتاگونیست گیرنده H2",
                therapeuticClass = "ضد ترشح اسید معده",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 150mg، تزریقی 50mg/2cc",
                indications = "زخم دئودنوم/معده، ریفلاکس معده-مری",
                adultDoseDisplay = "150mg خوراکی دو بار در روز یا 50mg وریدی هر 6-8 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به رانیتیدین",
                precautions = "اختلال کبد و کلیه",
                sideEffects = "CNS: سردرد. گوارش: یبوست، اسهال",
                antidote = "ندارد",
                drugInteractions = "آنتیاسید جذب را کاهش می‌دهد",
                nursingConsiderations = "تزریقی با نرمال سالین رقیق و طی 5 دقیقه تجویز شود",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 34. Salbutamol
            Drug(
                drugName = "سالبوتامول",
                genericNameEn = "Salbutamol (Albuterol)",
                tradeNames = "Ventolin",
                pharmClass = "آمین مقلد سمپاتیک",
                therapeuticClass = "گشادکننده برونش",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 2mg، اسپری استنشاقی 100mcg/dose",
                indications = "حملات حاد آسم، برونکواسپاسم",
                adultDoseDisplay = "1-2 پاف اسپری هر 4-6 ساعت یا 2-4mg خوراکی 3-4 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "آریتمی، آنژین حاد، گلوکوم زاویه بسته",
                precautions = "هیپرتانسیون، دیابت، پرکاری تیروئید",
                sideEffects = "قلبی: تپش قلب. متابولیک: هیپوکالمی",
                antidote = "بتابلوکر انتخابی در مسمومیت",
                drugInteractions = "با دیگوکسین خطر آریتمی افزایش می‌یابد",
                nursingConsiderations = "در صورت عدم پاسخ مناسب فوراً به پزشک اطلاع داده شود",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = null,
                maxSafeDose = 16.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 35. Sodium Bicarbonate
            Drug(
                drugName = "سدیم بیکربنات",
                genericNameEn = "Sodium Bicarbonate",
                tradeNames = "Neut",
                pharmClass = "عامل قلیاییکننده",
                therapeuticClass = "بافر سیستمیک",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 7.5%",
                indications = "احیای قلبی-ریوی، اسیدوز متابولیک شدید",
                adultDoseDisplay = "بر اساس ABG و PH؛ CPR کمکی: 200-300mEq بر اساس گازهای خونی. نیاز به تأیید پزشک.",
                contraindications = "آلکالوز متابولیک یا تنفسی، هیپرتانسیون شدید",
                precautions = "نارسایی قلبی، نارسایی کلیوی",
                sideEffects = "متابولیک: هیپرناترمی، آلکالوز. موضعی: نکروز بافتی در نشت",
                antidote = "-",
                drugInteractions = "با نمکهای کلسیم رسوب تشکیل می‌دهد",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ مصرف روتین در CPR توصیه نمی‌شود",
                calculationMethod = "mEq",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 36. Verapamil
            Drug(
                drugName = "وراپامیل",
                genericNameEn = "Verapamil HCl",
                tradeNames = "Calan",
                pharmClass = "مسدودکننده کانال کلسیم",
                therapeuticClass = "ضد آنژین، ضد هیپرتانسیون، ضد آریتمی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 40/80mg، تزریقی 5mg/2mL",
                indications = "هیپرتانسیون، تاکی‌کاردی فوقبطنی، آنژین",
                adultDoseDisplay = "هیپرتانسیون: 80mg خوراکی سه بار در روز. نیاز به تأیید پزشک.",
                contraindications = "نارسایی شدید بطن چپ، شوک کاردیوژنیک، بلوک AV درجه 2/3",
                precautions = "مصرف همزمان با بتابلوکر",
                sideEffects = "قلبی: بلوک AV، برادی‌کاردی، نارسایی قلبی",
                antidote = "کلسیم گلوکونات در مسمومیت",
                drugInteractions = "با بتابلوکرها خطر نارسایی/آریتمی قلبی",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد",
                calculationMethod = "fixed",
                doseValue = 80.0,
                concentrationMgMl = 2.5,
                maxSafeDose = 360.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 37. Warfarin
            Drug(
                drugName = "وارفارین",
                genericNameEn = "Warfarin Sodium",
                tradeNames = "Coumadin",
                pharmClass = "مشتق کومارین",
                therapeuticClass = "ضد انعقاد خوراکی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 2.5/5mg",
                indications = "پروفیلاکسی/درمان ترومبوز وریدی، آمبولی ریوی، فیبریلاسیون دهلیزی",
                adultDoseDisplay = "10-15mg روزانه برای 2-5 روز، نگهدارنده بر اساس PT/INR. نیاز به تأیید پزشک.",
                contraindications = "تمایلات هموراژیک، حاملگی، خونریزی فعال",
                precautions = "الکلیسم، سالمندان",
                sideEffects = "خونریزی از هر بافت (اصلیترین خطر)",
                antidote = "ویتامین K",
                drugInteractions = "استامینوفن، آمیودارون، سایمتیدین PT را افزایش می‌دهند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ PT/INR روزانه چک شود",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 15.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // --- BATCH 3 DRUGS FROM GENERIC REFERENCE ---
            // 38. Captopril
            Drug(
                drugName = "کاپتوپریل",
                genericNameEn = "Captopril",
                tradeNames = "Capoten",
                pharmClass = "مهارکننده ACE",
                therapeuticClass = "ضد هیپرتانسیون، کمکی در نارسایی قلبی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 25/50mg",
                indications = "هیپرتانسیون، نارسایی احتقانی قلب",
                adultDoseDisplay = "هیپرتانسیون: 6.25-25mg خوراکی سه بار در روز، تا 50mg قابل افزایش (حداکثر 450mg/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "نقص عملکرد کلیه، تککلیه، بیماری کلاژن-عروقی (SLE/اسکلرودرمی)",
                sideEffects = "CNS: سردرد، سرگیجه. گوارش: تهوع، اختلال طعم. قلبی: افت فشار دوز اول. خون: نوتروپنی، آگرانولوسیتوز",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "دیورتیکهای نگهدارنده پتاسیم سطح K را بالا میبرند؛ آسپرین/NSAIDs اثر را کم می‌کنند",
                nursingConsiderations = "بهترین زمان مصرف یک ساعت قبل از غذاست؛ در بیماران دیورتیکمصرف احتمال افت فشار شدید دوز اول",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 450.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 39. Chlorpromazine
            Drug(
                drugName = "کلرپرومازین",
                genericNameEn = "Chlorpromazine HCl",
                tradeNames = "Largactil, Thorazine",
                pharmClass = "فنوتیازین آلیفاتیک",
                therapeuticClass = "ضد سایکوز، ضد استفراغ",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 50mg/2ml، قرص 25/100mg",
                indications = "اختلالات سایکوتیک، تهوع/استفراغ، سکسکه مقاوم",
                adultDoseDisplay = "سایکوز: 25mg عضلانی، تکرار تا 400mg هر 4-6 ساعت؛ یا 25mg خوراکی 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، ضعف تنفسی، سرکوب مغز استخوان، کوما",
                precautions = "سالمندان، اختلال کبدی/کلیوی، گلوکوم، هیپرپلازی پروستات",
                sideEffects = "CNS: خواب‌آلودگی، علائم خارج‌هرمی، سندرم بدخیم نورولپتیک. قلبی: افت فشار",
                antidote = "ندارد؛ درمان علامتی",
                drugInteractions = "با سایر مضعفهای CNS تشدید اثر",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 40. Clindamycin
            Drug(
                drugName = "کلیندامایسین",
                genericNameEn = "Clindamycin HCl",
                tradeNames = "Cleocin, Dalacin",
                pharmClass = "مشتق لینکومایسین",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "تزریقی 150mg/mL، کپسول 150mg، کرم واژینال",
                indications = "عفونت ارگانیسمهای حساس، واژینوز باکتریال، آکنه",
                adultDoseDisplay = "150-450mg خوراکی هر 6 ساعت یا 600-2700mg/روز عضلانی/وریدی منقسم. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، سابقه کولیت اولسراتیو",
                precautions = "آسم، اختلال کلیوی/کبدی، سابقه بیماری گوارشی",
                sideEffects = "گوارش: اسهال، ازوفاژیت. کبدی: زردی. خون: ائوزینوفیلی",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "خطر کولیت ناشی از آنتی‌بیوتیک؛ اسهال شدید سریع گزارش شود",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = 150.0,
                maxSafeDose = 2700.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 41. Codeine
            Drug(
                drugName = "کدئین فسفات",
                genericNameEn = "Codeine Phosphate",
                tradeNames = "Paveral",
                pharmClass = "مخدر",
                therapeuticClass = "ضد درد، ضد سرفه",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 30mg",
                indications = "سرفه غیرخلطی، درد خفیف تا متوسط",
                adultDoseDisplay = "سرفه: 10-20mg خوراکی هر 4-6 ساعت (حداکثر 120mg/روز). درد: 15-60mg خوراکی هر 4-6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "سالمندان، اختلال کلیوی/کبدی، آسیب سر، آسم، COPD",
                sideEffects = "CNS: سرخوشی، گیجی. تنفسی: تضعیف تنفسی. گوارش: یبوست",
                antidote = "نالوکسان",
                drugInteractions = "با سایر مضعفهای CNS تشدید اثر",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ قطع ناگهانی بعد مصرف طولانی علائم ترک ایجاد می‌کند",
                calculationMethod = "fixed",
                doseValue = 30.0,
                concentrationMgMl = null,
                maxSafeDose = 120.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 42. Diphenhydramine
            Drug(
                drugName = "دیفن‌هیدرامین",
                genericNameEn = "Diphenhydramine HCl",
                tradeNames = "Benadryl",
                pharmClass = "آنتی‌هیستامین نسل اول",
                therapeuticClass = "آنتی‌هیستامین، ضد استفراغ، خواب‌آور",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "الکسیر 12.5mg/5ml، قرص 25mg، تزریقی 50mg",
                indications = "رینیت، علائم آلرژی، بیماری مسافرت، بی‌خوابی، آرام‌بخش",
                adultDoseDisplay = "25-50mg خوراکی/وریدی/عضلانی 3-4 بار در روز (حداکثر 400mg/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، حمله آسمی حاد، نوزادان نارس، شیردهی",
                precautions = "گلوکوم زاویه بسته، هیپرپلازی پروستات، آسم، COPD",
                sideEffects = "CNS: خواب‌آلودگی، گیجی، تشنج. گوارش: خشکی دهان. قلبی: تپش قلب",
                antidote = "ندارد؛ درمان علامتی",
                drugInteractions = "با سایر مضعفهای CNS تشدید اثر",
                nursingConsiderations = "به دلیل خواب‌آلودگی از رانندگی و کارهای دقیق اجتناب شود",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 43. Enalapril
            Drug(
                drugName = "اِنالاپریل مالئات",
                genericNameEn = "Enalapril Maleate",
                tradeNames = "Vasotec",
                pharmClass = "مهارکننده ACE",
                therapeuticClass = "ضد هیپرتانسیون",
                pregnancyCategory = "C/D",
                isHighRisk = false,
                availableForms = "قرص 5/20mg",
                indications = "هیپرتانسیون، نارسایی قلبی، اختلال بدونعلامت بطن چپ",
                adultDoseDisplay = "هیپرتانسیون: شروع 5mg خوراکی روزانه، نگهدارنده 10-40mg/روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، سابقه آنژیوادم ناشی از مهارکنندههای ACE، خطر شوک کاردیوژنیک",
                precautions = "اختلال کارکرد کلیوی",
                sideEffects = "CNS: سرگیجه، سنکوپ. قلبی: برادی‌کاردی، افت فشار. تنفسی: سرفه خشک مداوم",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با دیورتیک نگهدارنده پتاسیم خطر هیپرکالمی؛ با آسپرین/NSAID اثر کم می‌شود",
                nursingConsiderations = "۲-۳ روز قبل از شروع، دیورتیک قطع شود تا خطر افت فشار کم شود",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 44. Fluconazole
            Drug(
                drugName = "فلوکونازول",
                genericNameEn = "Fluconazole",
                tradeNames = "Diflucan",
                pharmClass = "مشتق بیس-تریازول",
                therapeuticClass = "ضد قارچ",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول/قرص 50/100/150/200mg",
                indications = "کاندیدیاز اوروفارنژیال/سیستمیک، مننژیت کریپتوکوکال",
                adultDoseDisplay = "کاندیدیاز: 200mg خوراکی روز اول سپس 100mg روزانه. مننژیت: 400mg روز اول سپس 200mg روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "نارسایی کلیه (نیاز به تنظیم دوز)",
                sideEffects = "CNS: سردرد. گوارش: تهوع، درد شکم. کبدی: افزایش آنزیمها. پوست: سندرم استیون-جانسون نادر",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "در بیماران دیالیزی، یک دوز کامل بعد از هر دیالیز داده شود",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 45. Hydralazine
            Drug(
                drugName = "هیدرالازین",
                genericNameEn = "Hydralazine HCl",
                tradeNames = "Apresoline",
                pharmClass = "وازودیلاتور محیطی",
                therapeuticClass = "ضد هیپرتانسیون",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 10/25/50mg، تزریقی 20mg/vial",
                indications = "هیپرتانسیون متوسط تا شدید، هیپرتانسیون بدخیم",
                adultDoseDisplay = "10-50mg خوراکی 4 بار در روز؛ یا 10-20mg وریدی هر 4-6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "بیماری شریان کرونر، بیماری دریچه میترال، MI اخیر",
                precautions = "حادثه عروق مغزی، نقص شدید کلیوی",
                sideEffects = "CNS: سردرد، سرگیجه. قلبی: تپش قلب، آنژین، افت فشار وضعیتی. خون: آنمی همولیز ایمنی، لکوپنی",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با بتابلوکرها و سایر ضدهیپرتانسیونها اثر تشدید می‌شود",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = 20.0,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 46. Ketamine
            Drug(
                drugName = "کتامین",
                genericNameEn = "Ketamine HCl",
                tradeNames = "Katalar",
                pharmClass = "مشتق فنسیکلیدین",
                therapeuticClass = "بیهوش‌کننده عمومی سریعالاثر",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "تزریقی 500mg/10ml",
                indications = "القای بیهوشی برای جراحیهای کوتاه‌مدت",
                adultDoseDisplay = "القای بیهوشی: 1-4.5mg/kg وریدی یا 6.5-13mg/kg عضلانی. نیاز به تأیید پزشک.",
                contraindications = "بیماری شدید کرونری، افزایش فشار داخل جمجمه، افزایش BP شدید، سابقه حادثه عروقی",
                precautions = "اختلالات تشنجی، الکلیسم مزمن",
                sideEffects = "CNS: توهم، دلیریوم، تشنجمانند. تنفسی: آپنه، لارنگواسپاسم. قلبی: هیپرتانسیون، آریتمی",
                antidote = "درمان حمایتی تنفسی",
                drugInteractions = "باربیتوراتها و نارکوتیکها ریکاوری را طولانی می‌کنند؛ ناسازگار با باربیتوراتها/دیازپام در سرنگ",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تزریق وریدی آهسته طی یک دقیقه انجام شود",
                calculationMethod = "weight_mg_kg",
                doseValue = 2.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 47. Levothyroxine
            Drug(
                drugName = "لووتیروکسین سدیم",
                genericNameEn = "Levothyroxine Sodium",
                tradeNames = "Synthroid, Levothroid",
                pharmClass = "هورمون تیروئید (T4)",
                therapeuticClass = "جایگزین هورمون تیروئید",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص 50/100mg",
                indications = "هیپوتیروئیدیسم، کرتینیسم",
                adultDoseDisplay = "هیپوتیروئیدیسم خفیف: شروع 50mcg روزانه خوراکی، افزایش تدریجی 25-50mcg هر 2-4 هفته. نیاز به تأیید پزشک.",
                contraindications = "تیروتوکسیکوز، انفارکتوس میوکارد، درمان چاقی",
                precautions = "آنژین و بیماری قلبی-عروقی، دیابت ملیتوس",
                sideEffects = "CNS: بی‌خوابی، ترمور. قلبی: تاکی‌کاردی، آنژین، ایست قلبی در مصرف بیشازحد",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "دوز باید بهتدریج افزایش یابد؛ در بیماران قلبی احتیاط ویژه لازم است",
                calculationMethod = "fixed",
                doseValue = 0.05,
                concentrationMgMl = null,
                maxSafeDose = 0.2,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 48. Metformin
            Drug(
                drugName = "متفورمین هیدروکلراید",
                genericNameEn = "Metformin HCl",
                tradeNames = "Glucophage",
                pharmClass = "بیگوانید",
                therapeuticClass = "ضد دیابت",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 500mg",
                indications = "دیابت نوع ۲",
                adultDoseDisplay = "شروع 500mg خوراکی دو بار در روز با غذا، هفتگی قابل افزایش (حداکثر 2500mg/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، نارسایی قلبی، بیماری کبدی/کلیوی، اسیدوز متابولیک، مصرف همزمان با ماده حاجب یددار",
                precautions = "سالمندان، سوءتغذیه، نارسایی آدرنال/هیپوفیز",
                sideEffects = "گوارش: نفخ، اسهال، طعم فلزی. متابولیک: اسیدوز لاکتیک (نادر ولی جدی). خون: آنمی مگالوبلاستیک",
                antidote = "ندارد",
                drugInteractions = "با مواد حاجب یددار تزریقی خطر نارسایی کلیه/اسیدوز لاکتیک",
                nursingConsiderations = "قبل از تصویربرداری با ماده حاجب موقتاً قطع شود",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 2500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 49. Neostigmine
            Drug(
                drugName = "نئوستیگمین",
                genericNameEn = "Neostigmine",
                tradeNames = "Prostigmin",
                pharmClass = "مهارکننده کولیناستراز",
                therapeuticClass = "محرک عضله، آنتیدوت شل‌کننده عضلانی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 0.5/2.5mg/mL، قرص 15mg",
                indications = "آنتیدوت مسدودکنندههای عصبی-عضلانی، آتونی مثانه بعد از عمل، میاستنی گراویس",
                adultDoseDisplay = "آنتیدوت: 0.5-2mg وریدی آهسته (حداکثر 5mg) همراه آتروپین. میاستنی: 0.5-2.5mg زیرجلدی/وریدی/عضلانی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، پریتونیت یا انسداد مکانیکی روده/ادراری",
                precautions = "آسم برونشیال، برادی‌کاردی، اختلالات تشنجی، هیپرتیروئیدی",
                sideEffects = "CNS: گیجی، ضعف عضلانی، تشنج، سنکوپ",
                antidote = "آتروپین سولفات برای واکنش کولینرژیک",
                drugInteractions = "-",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ آتروپین همیشه در دسترس باشد",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 0.5,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 50. Prednisolone forte
            Drug(
                drugName = "پردنیزولون فورت",
                genericNameEn = "Prednisolone forte",
                tradeNames = "-",
                pharmClass = "گلوکوکورتیکوئید",
                therapeuticClass = "سرکوب سیستم ایمنی، ضد التهاب",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 50mg",
                indications = "التهاب شدید، سرکوب سیستم ایمنی",
                adultDoseDisplay = "50-60mg خوراکی روزانه. نیاز به تأیید پزشک.",
                contraindications = "عفونت فعال قارچی سیستمیک",
                precautions = "دیابت، زخم گوارشی، عفونت",
                sideEffects = "متابولیک: هیپرگلیسمی. گوارش: زخم معده. ایمنی: سرکوب پاسخ ایمنی",
                antidote = "ندارد",
                drugInteractions = "با NSAIDs خطر زخم گوارشی افزایش می‌یابد",
                nursingConsiderations = "قطع ناگهانی بعد از مصرف طولانی ممنوع؛ باید تدریجی کاهش یابد",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 51. Propranolol
            Drug(
                drugName = "پروپرانولول",
                genericNameEn = "Propranolol HCl",
                tradeNames = "Inderal",
                pharmClass = "بتابلوکر",
                therapeuticClass = "ضد آنژین، ضد هیپرتانسیون، ضد آریتمی",
                pregnancyCategory = "C/D",
                isHighRisk = true,
                availableForms = "قرص 10/20/40/80mg، تزریقی 1mg/mL",
                indications = "هیپرتانسیون، آنژین، آریتمی، پیشگیری میگرن، کمکی بعد MI",
                adultDoseDisplay = "هیپرتانسیون: شروع 80mg/روز خوراکی منقسم، تا 640mg/روز. آریتمی وریدی: 1-3mg آهسته (حداکثر 1mg/دقیقه). نیاز به تأیید پزشک.",
                contraindications = "نارسایی قلبی، تاکی‌کاردی سینوسی، بلوک AV درجه 2/3، شوک کاردیوژنیک",
                precautions = "نارسایی کرونری، بیماری ریوی، دیابت، هیپرتیروئیدی",
                sideEffects = "CNS: لتارژی، توهم. قلبی: برادی‌کاردی، افت فشار. گوارش: تهوع، اسهال",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "-",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ قطع ناگهانی ممنوع",
                calculationMethod = "fixed",
                doseValue = 40.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 640.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 52. Succinylcholine
            Drug(
                drugName = "ساکسینیلکولین کلراید",
                genericNameEn = "Succinylcholine Chloride",
                tradeNames = "Anectine",
                pharmClass = "شل‌کننده عصبی-عضلانی دپولاریزان",
                therapeuticClass = "شل‌کننده عضلات اسکلتی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 20/500/1000mg",
                indications = "شلکردن عضلات برای لولهگذاری، تهویه مکانیکی، جراحی کوتاه‌مدت",
                adultDoseDisplay = "0.6-1.1mg/kg وریدی، تکرار عضلانی 3-4mg/kg در صورت نیاز (حداکثر 150mg). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، سابقه هیپرترمی بدخیم، گلوکوم زاویه باریک",
                precautions = "سوختگی شدید، صدمات نخاعی، دهیدراتاسیون",
                sideEffects = "قلبی: تاکی/برادی‌کاردی، هیپرتانسیون. چشمی: افزایش فشار داخل چشم. تنفسی: تضعیف تنفسی طولانی",
                antidote = "ندارد؛ حمایت تنفسی",
                drugInteractions = "-",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ فقط باید توسط فرد آموزشدیده مدیریت راه هوایی تجویز شود",
                calculationMethod = "weight_mg_kg",
                doseValue = 1.0,
                concentrationMgMl = 20.0,
                maxSafeDose = 150.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // --- BATCH 4 DRUGS FROM GENERIC REFERENCE ---
            // 53. Amitriptyline
            Drug(
                drugName = "آمیتریپتیلین",
                genericNameEn = "Amitriptyline HCl",
                tradeNames = "Elavil",
                pharmClass = "ضد افسردگی سه‌حلقه‌ای",
                therapeuticClass = "ضد افسردگی",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "قرص 10/25/50/100mg",
                indications = "افسردگی",
                adultDoseDisplay = "شروع 75-100mg خوراکی روزانه منقسم یا 50-150mg موقع خواب. نیاز به تأیید پزشک.",
                contraindications = "فاز حاد بهبودی MI، حساسیت مفرط، مصرف مهارکننده MAO طی ۱۴ روز اخیر",
                precautions = "MI اخیر، بیماری قلبی ناپایدار، افکار خودکشی",
                sideEffects = "CNS: خواب‌آلودگی، تشنج. قلبی: آریتمی، تغییرات EKG. گوارش: خشکی دهان، یبوست",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با باربیتوراتها اثر کم می‌شود؛ با الکل اثر تشدید می‌شود",
                nursingConsiderations = "خطر بروز افکار خودکشی خصوصاً در شروع درمان پایش شود",
                calculationMethod = "fixed",
                doseValue = 75.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 54. Carbamazepine
            Drug(
                drugName = "کاربامازپین",
                genericNameEn = "Carbamazepine",
                tradeNames = "Tegretol",
                pharmClass = "ضد تشنج",
                therapeuticClass = "ضد تشنج، ضد درد",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 200/400mg",
                indications = "صرع گراندمال، درد عصب سهقلو",
                adultDoseDisplay = "200mg خوراکی دو بار در روز، تدریجاً تا 800-1200mg/روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، سابقه سرکوب مغز استخوان، بیماری قلب/کبد/کلیه",
                precautions = "سالمندان، سابقه بیماری قلبی",
                sideEffects = "CNS: سرگیجه، خواب‌آلودگی، تضعیف تنفسی. کبدی: یرقان، هپاتیت",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "-",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ CBC دورهای لازم است",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = null,
                maxSafeDose = 1200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 55. Cefotaxime
            Drug(
                drugName = "سفوتاکسیم سدیم",
                genericNameEn = "Cefotaxime Sodium",
                tradeNames = "Claforan",
                pharmClass = "سفالوسپورین نسل سوم",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "تزریقی 500mg/1g",
                indications = "عفونت‌های شدید تنفسی، ادراری، CNS، استخوان و مفصل",
                adultDoseDisplay = "1g وریدی/عضلانی هر 6-12 ساعت (تا 2g/روز در عفونت مخاطره‌آمیز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو یا سایر سفالوسپورین‌ها",
                precautions = "شیردهی، نارسایی کلیوی، آلرژی به پنیسیلین",
                sideEffects = "گوارش: اسهال، کولیت. قلبی: فلبیت در تزریق وریدی. خون: آگرانولوسیتوز، آنمی همولیتیک",
                antidote = "همودیالیز در مسمومیت",
                drugInteractions = "-",
                nursingConsiderations = "هر گرم حاوی 2.2mEq سدیم است؛ تزریق وریدی طی 3-5 دقیقه انجام شود",
                calculationMethod = "fixed",
                doseValue = 1000.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 12000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 56. Erythromycin
            Drug(
                drugName = "اریترومایسین",
                genericNameEn = "Erythromycin",
                tradeNames = "E.E.S, Eryped",
                pharmClass = "ماکرولید",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 200/400mg، تزریقی 1g، پماد چشمی 0.5%",
                indications = "عفونت‌های تنفسی/پوستی خفیف تا متوسط، بیماری التهابی لگن",
                adultDoseDisplay = "400-800mg خوراکی هر 6 ساعت یا 15-20mg/kg وریدی روزانه منقسم. نیاز به تأیید پزشک.",
                contraindications = "-",
                precautions = "-",
                sideEffects = "گوارش: تهوع، درد شکم (شایع)",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "جذب با غذا مختل نمی‌شود",
                calculationMethod = "fixed",
                doseValue = 400.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 4000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 57. Flumazenil
            Drug(
                drugName = "فلومازنیل",
                genericNameEn = "Flumazenil",
                tradeNames = "Anexate",
                pharmClass = "آنتاگونیست بنزودیازپین",
                therapeuticClass = "آنتیدوت بنزودیازپینها",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 0.5g/5mL",
                indications = "بازگرداندن اثر آرامبخشی بنزودیازپینها، مسمومیت با بنزودیازپین",
                adultDoseDisplay = "شروع 0.2mg وریدی طی 15 ثانیه، تکرار تا مجموع 1mg (حداکثر 3mg در ساعت). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، مسمومیت شدید با ضدافسردگی سه‌حلقه‌ای، بنزودیازپین برای استاتوس اپیلپتیکوس",
                precautions = "اختلالات روانی، خطر تشنج، تروما به سر",
                sideEffects = "CNS: سرگیجه، تشنج، آژیتاسیون. قلبی: آریتمی، طپش قلب",
                antidote = "-",
                drugInteractions = "موردی گزارش نشده",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ اثرش کوتاهتر از بیشتر بنزودیازپینهاست، امکان بازگشت خواب‌آلودگی وجود دارد",
                calculationMethod = "fixed",
                doseValue = 0.2,
                concentrationMgMl = 0.1,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 58. Fluoxetine
            Drug(
                drugName = "فلوکستین",
                genericNameEn = "Fluoxetine HCl",
                tradeNames = "Prozac",
                pharmClass = "مهارکننده بازجذب سروتونین",
                therapeuticClass = "ضد افسردگی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "کپسول 10/20mg، شربت 20mg/5ml",
                indications = "افسردگی، اختلال وسواس اجباری",
                adultDoseDisplay = "شروع 20mg خوراکی صبح، افزایش تا 40-80mg/روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "اختلال شدید کلیه/کبد، تشنج، دیابت",
                sideEffects = "CNS: بی‌خوابی، آژیتاسیون. گوارش: تهوع، اسهال",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با دیازپام نیمهعمر دیازپام را افزایش می‌دهد",
                nursingConsiderations = "بهتر است صبح‌ها همراه با صبحانه مصرف شود",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 80.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 59. Glibenclamide
            Drug(
                drugName = "گلیبنکلامید",
                genericNameEn = "Glibenclamide",
                tradeNames = "Daonil",
                pharmClass = "سولفونیل اوره",
                therapeuticClass = "ضد دیابت خوراکی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 5mg",
                indications = "دیابت ملیتوس نوع ۲",
                adultDoseDisplay = "شروع 2.5-5mg خوراکی روزانه، افزایش هفتگی تا حداکثر 20mg/روز. نیاز به تأیید پزشک.",
                contraindications = "اسیدوز، کتواسیدوز دیابتی، کومای هیپراسمولار، حاملگی",
                precautions = "اختلال کبد/کلیه، سالمندان",
                sideEffects = "متابولیک: هیپوگلیسمی. خون: آگرانولوسیتوز، ترومبوسیتوپنی",
                antidote = "گلوکز در هیپوگلیسمی",
                drugInteractions = "-",
                nursingConsiderations = "با غذا تجویز شود؛ پایش دقیق قند خون ضروری است",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 60. Lithium Carbonate
            Drug(
                drugName = "کربنات لیتیوم",
                genericNameEn = "Lithium Carbonate",
                tradeNames = "Eskalith",
                pharmClass = "فلز قلیایی",
                therapeuticClass = "ضد سایکوز، ضد مانیا",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 300mg، کپسول آهستهرهش 400mg",
                indications = "پیشگیری و کنترل مانیا، اختلال دوقطبی",
                adultDoseDisplay = "حملات حاد: 300-600mg خوراکی تا 4 بار در روز. نگهدارنده: 300mg 3-4 بار در روز (حداکثر 2.4g/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "بیماری قلبی، بلوک قلبی، کمبود سدیم، دهیدراتاسیون",
                sideEffects = "CNS: ترمور، تشنج، کوما در مسمومیت. قلبی: دیسریتمی",
                antidote = "همودیالیز در سطح بالای مسمومیت",
                drugInteractions = "دیورتیکهای تیازیدی خطر مسمومیت را افزایش می‌دهند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ سطح سرمی و سطح مسمومیت بسیار نزدیکند، پایش منظم لازم است",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = null,
                maxSafeDose = 2400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 61. Losartan Potassium
            Drug(
                drugName = "لوزارتان پتاسیم",
                genericNameEn = "Losartan Potassium",
                tradeNames = "Cozaar",
                pharmClass = "آنتاگونیست گیرنده آنژیوتانسین II",
                therapeuticClass = "ضد فشار خون",
                pregnancyCategory = "C/D",
                isHighRisk = false,
                availableForms = "قرص 25/50mg",
                indications = "هیپرتانسیون، نفروپاتی دیابتی",
                adultDoseDisplay = "شروع 25-50mg خوراکی روزانه، نگهدارنده 25-100mg 1-2 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "اختلال عملکرد کلیه و کبد",
                sideEffects = "CNS: سرگیجه. گوارش: اسهال. عضلانی: کرامپ",
                antidote = "درمان حمایتی؛ همودیالیز مؤثر نیست",
                drugInteractions = "موردی خاص گزارش نشده",
                nursingConsiderations = "در اختلال کبدی نصف دوز معمول تجویز شود",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 62. Meropenem
            Drug(
                drugName = "مروپنم",
                genericNameEn = "Meropenem",
                tradeNames = "Merrem",
                pharmClass = "مشتق کارباپنم",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "تزریقی 500mg/1g",
                indications = "آپاندیسیت و پریتونیت عارضهدار، مننژیت باکتریایی",
                adultDoseDisplay = "1g وریدی هر 8 ساعت (2g هر 8 ساعت برای مننژیت). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو یا بتالاکتامها/پنیسیلین/سفالوسپورین",
                precautions = "سابقه اختلال تشنجی یا کارکرد کلیوی",
                sideEffects = "گوارش: اسهال. تنفسی: آپنه. پوست: التهاب محل تزریق",
                antidote = "قابل حذف با همودیالیز",
                drugInteractions = "پروبنسید دفع کلیوی را کاهش می‌دهد",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ در بیماران با سابقه تشنج/نارسایی کلیه احتیاط بیشتر",
                calculationMethod = "fixed",
                doseValue = 1000.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 6000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 63. Naproxen
            Drug(
                drugName = "ناپروکسن",
                genericNameEn = "Naproxen",
                tradeNames = "Naprosyn",
                pharmClass = "NSAID",
                therapeuticClass = "ضد درد، ضد تب، ضد التهاب",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 250/500mg، شیاف 500mg",
                indications = "آرتریت روماتوئید، درد خفیف تا متوسط، نقرس حاد",
                adultDoseDisplay = "درد: شروع 500mg خوراکی سپس 250mg هر 6-8 ساعت (حداکثر 1250mg/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، آسم/رینیت/پولیپ تشدیدشده با آسپرین یا NSAID",
                precautions = "سالمندان، سابقه زخم گوارشی، بیماری کلیوی/قلبی/کبدی",
                sideEffects = "گوارش: زخم، خونریزی مخفی. کلیوی: سمیت کلیه. خون: آگرانولوسیتوز",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با NSAID/کورتیکواستروئید/سالیسیلات خطر خونریزی گوارشی",
                nursingConsiderations = "همراه با غذا یا یک لیوان پر آب مصرف شود",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 1250.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 64. Prednisone
            Drug(
                drugName = "پردنیزون",
                genericNameEn = "Prednisone",
                tradeNames = "Meticorten",
                pharmClass = "آدرنوکورتیکوئید",
                therapeuticClass = "ضد التهاب، سرکوب ایمنی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 1/50mg",
                indications = "التهاب شدید، سرکوب سیستم ایمنی، عود مولتیپل اسکلروزیس",
                adultDoseDisplay = "التهاب: 5-60mg خوراکی روزانه منقسم یا تکدوز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، عفونت قارچی سیستمیک فعال",
                precautions = "هیپرتانسیون، دیابت، سل، گلوکوم، سیروز کبدی",
                sideEffects = "متابولیک: احتباس سدیم، هیپوکالمی، هیپرگلیسمی. گوارش: زخم پپتیک",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با NSAID/آسپرین خطر عوارض گوارشی؛ هیپوکالمی ناشی از آن خطر مسمومیت دیگوکسین را بالا میبرد",
                nursingConsiderations = "قطع ناگهانی بعد مصرف طولانی ممنوع؛ باید تدریجی کاهش یابد",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 80.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 65. Sertraline
            Drug(
                drugName = "سرترالین",
                genericNameEn = "Sertraline HCl",
                tradeNames = "Zoloft",
                pharmClass = "SSRI (مهارکننده بازجذب سروتونین)",
                therapeuticClass = "ضد افسردگی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 50/100mg",
                indications = "افسردگی، اختلال وسواس اجباری، اختلال هراس اجتماعی، PTSD",
                adultDoseDisplay = "افسردگی: شروع 50mg خوراکی روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، مصرف مهارکننده MAO یا پیموزاید",
                precautions = "بیماران در معرض خطر خودکشی، اختلالات تشنجی",
                sideEffects = "CNS: سردرد، بی‌خوابی، آژیتاسیون. گوارش: تهوع، خشکی دهان",
                antidote = "درمان علامتی/حمایتی؛ لاواژ معده کماثر است",
                drugInteractions = "سایمتیدین سطح سرمی را افزایش می‌دهد",
                nursingConsiderations = "پایش تغییرات خلق و افکار خودکشی ضروری است",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 66. Valproate Sodium
            Drug(
                drugName = "والپروات سدیم",
                genericNameEn = "Valproate Sodium",
                tradeNames = "Depacon",
                pharmClass = "مشتق اسید کربوکسیلیک",
                therapeuticClass = "ضد تشنج",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 200/500mg، شربت 40mg",
                indications = "پیشگیری میگرن، درمان مانیا، تشنجهای میکس",
                adultDoseDisplay = "تشنج: شروع 15mg/kg خوراکی/وریدی روزانه، افزایش هفتگی 5-10mg/kg (حداکثر 60mg/kg/روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، اختلالات چرخه اوره",
                precautions = "سابقه اختلال کبدی",
                sideEffects = "کبدی: سمیت کبدی. خون: سرکوب مغز استخوان، خونریزی. CNS: آتاکسی، خواب‌آلودگی",
                antidote = "درمان علامتی/حمایتی",
                drugInteractions = "با دیازپام متابولیزم آن را مهار می‌کند؛ با کاربامازپین سطح کاربامازپین کاهش می‌یابد",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ عملکرد کبد پایش شود",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 3000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // 67. Vitamin K
            Drug(
                drugName = "ویتامین K (فیتونادیون)",
                genericNameEn = "Vitamin K (Phytonadione)",
                tradeNames = "Aquamephyton, Konakion",
                pharmClass = "ویتامین محلول در چربی",
                therapeuticClass = "ویتامین صناعی، آنتیدوت",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 10mg، تزریقی 1mg/0.5cc، 10mg/1cc",
                indications = "آنتیدوت مصرف بیشازحد وارفارین/کومارین، بیماری هموراژیک نوزادان",
                adultDoseDisplay = "مصرف بیش از حد ضدانعقاد: 2.5-10mg خوراکی/عضلانی/زیرجلدی. فوریت: 10-15mg وریدی آهسته (حداکثر 1mg/دقیقه). نیاز به تأیید پزشک.",
                contraindications = "بیماری شدید کبد",
                precautions = "-",
                sideEffects = "گوارش: ناراحتی معده. تزریق وریدی: واکنش شبه‌آنافیلاکسی، شوک، ایست قلبی/تنفسی (نادر ولی جدی)",
                antidote = "-",
                drugInteractions = "اثرات وارفارین را خنثی می‌کند",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تزریق وریدی سریع می‌تواند واکنش شدید ایجاد کند، همیشه آهسته تزریق شود",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 25.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                source = sourceRef
            ),

            // --- BATCH 5 DRUGS (T-SERIES) FROM GENERIC REFERENCE ---
            // 68. Terfenadine
            Drug(
                drugName = "ترفنادین",
                genericNameEn = "Terfenadine",
                tradeNames = "Ieldane/Seldane",
                pharmClass = "مشتق بوتیروفنون",
                therapeuticClass = "آنتی‌هیستامین، آنتاگونیست گیرنده H1",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 60 mg",
                indications = "تسکین علائم رینیت آلرژیک فصلی و دائمی مانند عطسه، آبریزش بینی و اشک‌ریزش.",
                adultDoseDisplay = "برای رینیت آلرژیک بالغین: 60 میلی‌گرم خوراکی هر 12 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده به ترفنادین",
                precautions = "حاملگی و شیردهی؛ ایمنی و اثربخشی در کودکان کمتر از 12 سال ثابت نشده است.",
                sideEffects = "CNS: خواب‌آلودگی، سردرد، سرگیجه، ضعف، خستگی. GI: تهوع، استفراغ، ناراحتی شکمی، یبوست، اسهال، خشکی دهان/بینی/گلو، سرفه، خون‌دماغ. قلبی: آریتمی. سایر: راش، خارش.",
                antidote = "ندارد",
                drugInteractions = "کتوکونازول، اریترومایسین و سایر ضدقارچ‌های آزول با افزایش خطر آریتمی همراه‌اند.",
                nursingConsiderations = "دارو در دمای کمتر از 40 درجه و ترجیحاً 15 تا 30 درجه و دور از نور نگهداری شود؛ در بیماری راه‌های هوایی تحتانی با احتیاط مصرف شود؛ سالمندان ممکن است به دوز معمول حساس‌تر باشند.",
                calculationMethod = "fixed",
                doseValue = 60.0,
                concentrationMgMl = null,
                maxSafeDose = 120.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 69. Testosterone enanthate
            Drug(
                drugName = "تستوسترون انانتات",
                genericNameEn = "Testosterone enanthate",
                tradeNames = "Androl.A/Andryl/Delatest/Malogex",
                pharmClass = "آندروژن",
                therapeuticClass = "هورمون، استروئید آندروژن/آنابولیک، ضد نئوپلاسم",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "تزریقی 100 mg/mL و 250 mg/mL",
                indications = "درمان جایگزینی آندروژن، بلوغ دیررس در مردان، تسکین سرطان پستان زنان پس از یائسگی و درمان بزرگی پستان پس از زایمان.",
                adultDoseDisplay = "جایگزینی آندروژن: 50 تا 400 میلی‌گرم عضلانی هر 2 تا 4 هفته؛ بلوغ دیررس: 50 تا 200 میلی‌گرم عضلانی هر 2 تا 4 هفته؛ سایر موارد طبق رژیم‌های توصیف‌شده کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط یا واکنش سمی به آندروژن‌ها؛ بیماری شدید قلبی، کبدی یا کلیوی؛ بارداری؛ شیردهی؛ هیپرکلسمی؛ سرطان شناخته‌شده یا مشکوک پروستات یا پستان در مردان؛ هیپرتروفی خوش‌خیم پروستات همراه انسداد؛ وضعیت‌های بدترشونده با احتباس مایعات؛ پرفشاری خون و برخی وضعیت‌های حساس به اثر آندروژن.",
                precautions = "بیماری قلبی، کبدی یا کلیوی؛ مردان نابالغ؛ سالمندان؛ پورفیری حاد متناوب.",
                sideEffects = "CNS: هیجان، بی‌خوابی. GI: تهوع، استفراغ، بی‌اشتهایی، اسهال، درد معده، یرقان. قلبی: برافروختگی. ادراری-تناسلی: سنگ کلیه، تحریک‌پذیری مثانه، افزایش میل جنسی. Hem: لکوپنی. متابولیک: هیپرکلسمی، هیپرکلسترولمی، احتباس سدیم و آب و ادم. پوستی: آکنه و تحریک محل تزریق. آندروژنیک: در زنان اختلال قاعدگی/شیردهی، بم شدن صدا، پرمویی، کلیتوریس بزرگ و ریزش موی با الگوی مردانه؛ در مردان اختلالات بلوغ و اسپرم‌سازی، پریاپیسم و ژنیکوماستی.",
                antidote = "ندارد",
                drugInteractions = "ضدانعقادهای خوراکی ممکن است هیپوپروترومبینمی را تشدید کنند؛ ممکن است نیاز به انسولین کاهش یابد.",
                nursingConsiderations = "فرآورده عضلانی عمیقاً در عضله گلوتئال تزریق شود؛ در دمای 15 تا 30 درجه نگهداری و از یخ‌زدگی جلوگیری شود؛ پریاپیسم و بروز صفات ثانویه جنسی مردانه را گزارش کنید.",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = 250.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 70. Tetracaine (ophthalmic)
            Drug(
                drugName = "تتراکائین (چشمی)",
                genericNameEn = "Tetracaine Hcl (ophthalmic)",
                tradeNames = "Pantocaine",
                pharmClass = "بی‌حس‌کننده موضعی استری",
                therapeuticClass = "بی‌حس‌کننده موضعی (نوع استری)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.5%",
                indications = "بی‌حسی ملتحمه و قرنیه پیش از اقدامات سطحی چشم مانند تونومتری، گونیوسکوپی، خارج کردن جسم خارجی یا بخیه و خراشیدگی قرنیه.",
                adultDoseDisplay = "برای بی‌حسی موضعی بالغین: 1 تا 2 قطره از محلول 0.5% پیش از پروسیجر در کیسه ملتحمه تحتانی چکانده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده به بی‌حس‌کننده‌های موضعی استری",
                precautions = "شیردهی، مصرف طولانی‌مدت",
                sideEffects = "چشم: التهاب شدید قرنیه، کدورت و زخم قرنیه، تاری دید، سوزش چشم.",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "در صورت کدورت، تشکیل بلور یا تغییر رنگ محلول مصرف نشود؛ در 15 تا 30 درجه و دور از نور نگهداری شود؛ مصرف طولانی‌مدت می‌تواند فرسایش قرنیه و تأخیر ترمیم ایجاد کند؛ تا برگشت رفلکس پلک، چشم مالیده نشود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 71. Tetracaine (spinal)
            Drug(
                drugName = "تتراکائین (سیستمیک/نخاعی)",
                genericNameEn = "Tetracaine Hcl (spinal)",
                tradeNames = "Pantocaine",
                pharmClass = "بی‌حس‌کننده موضعی استری",
                therapeuticClass = "بی‌حس‌کننده موضعی (نوع استری)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 1%",
                indications = "بی‌حسی نخاعی برای زایمان واژینال، پیوند و اندام تحتانی و پروسیجرهای ناحیه قفسه سینه.",
                adultDoseDisplay = "برای بی‌حسی نخاعی بالغین: محلول 1% با حجم مساوی دکستروز 10% رقیق و در فضای ساب‌آراکنوئید تزریق می‌شود. نیاز به تأیید پزشک.",
                contraindications = "سالمندان و افراد ناتوان؛ مصرف طولانی فرآورده‌های چشمی؛ حساسیت مفرط به تتراکائین یا سایر بی‌حس‌کننده‌های موضعی استری یا PABA؛ عفونت محل تزریق/استعمال؛ ایمنی در بارداری و کودکان ثابت نشده است.",
                precautions = "شوک، شیردهی، آلرژی شدید، عدم جبران قلبی.",
                sideEffects = "CNS: سردرد پس از نخاعی، فلج عصب نخاعی، اضطراب، عصبی شدن. قلبی: برادی‌کاردی، آریتمی، هیپوتانسیون. چشمی: گزش و آسیب قرنیه با مصرف طولانی. سایر: واکنش آنافیلاکتیک، تشنج، سنکوپ، هایپرتانسیون، خشکی مخاط و تضعیف طولانی رفلکس سرفه.",
                antidote = "ندارد",
                drugInteractions = "داروهای تضعیف‌کننده CNS و منیزیم سولفات تزریقی ممکن است تضعیف CNS را تشدید کنند؛ بتابلوکرها و سایمتیدین ممکن است خطر سمیت را افزایش دهند.",
                nursingConsiderations = "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ محلول کدر، تغییررنگ‌یافته یا کریستالیزه مصرف نشود؛ محلول دور از نور و در 15 تا 30 درجه نگهداری شود؛ تا بازگشت پاسخ حلقی طبیعی، غذا و مایعات تجویز نشود؛ بیمار از نظر عوارض CNS و قلبی ناشی از افزایش سطح خونی پایش شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 72. Tetracycline (ophthalmic)
            Drug(
                drugName = "تتراسایکلین (چشمی)",
                genericNameEn = "Tetracycline (ophthalmic)",
                tradeNames = "Achromycin",
                pharmClass = "تتراسایکلین",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "پماد چشمی 1%",
                indications = "عفونت‌های سطحی چشم ناشی از ارگانیسم‌های حساس؛ درمان کمکی عفونت‌های کلامیدیایی چشم و پروفیلاکسی افتالمی نوزادان ناشی از کلامیدیا یا گونوکوک.",
                adultDoseDisplay = "عفونت باکتریایی چشم بالغین: حدود 1 سانتی‌متر پماد یا 1 تا 2 قطره سوسپانسیون، 2 تا 4 بار در روز. عفونت کلامیدیایی: همین الگو برای 1 تا 2 ماه طبق کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به تتراسایکلین‌ها",
                precautions = "بارداری و شیردهی",
                sideEffects = "سوزش موقت چشم، تاری دید گذرا",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "برای هر چشم جداگانه پاک‌سازی و پماد در کیسه تحتانی ملتحمه قرار داده شود؛ داروی اضافی پس از حدود یک دقیقه پاک شود؛ دارو شسته نشود؛ در 15 تا 30 درجه و دور از نور نگهداری شود؛ کشت و آزمون حساسیت پیش از درمان توصیه شده است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 73. Tetracycline (topical)
            Drug(
                drugName = "تتراسایکلین (موضعی)",
                genericNameEn = "Tetracycline (Topical)",
                tradeNames = "Achromycin",
                pharmClass = "آنتی‌بیوتیک",
                therapeuticClass = "آنتی‌بیوتیک",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "پماد موضعی 3%",
                indications = "عفونت‌های سطحی پوست؛ برای آکنه و لگاریس التهابی نیز در فرآورده‌های موضعی استفاده می‌شود.",
                adultDoseDisplay = "مقدار کافی از پماد روی نواحی تمیزشده، دو بار در روز مالیده شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به تتراسایکلین‌ها",
                precautions = "از تماس با چشم و مخاط‌ها خودداری شود",
                sideEffects = "درماتیت تماسی، قرمزی و سوزش موضعی",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "قبل از استعمال، ناحیه را با آب و صابون تمیز و خشک کنید؛ از تماس با چشم، بینی و دهان جلوگیری شود؛ در صورت تحریک یا سوزش پایدار گزارش شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 30.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 74. Tetracycline (systemic)
            Drug(
                drugName = "تتراسایکلین",
                genericNameEn = "Tetracycline Hcl (systemic)",
                tradeNames = "Achromycin/Achromycin u/Nor-jec/Noootetra/Panmycin/Retet",
                pharmClass = "آنتی‌بیوتیک",
                therapeuticClass = "ضد عفونت، آنتی‌بیوتیک، ضد آکنه",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کپسول 250 mg",
                indications = "طیف وسیعی از عفونت‌های کلامیدیایی، مایکوپلاسمایی، ریکتزیایی، اسپیروکتی، برخی عفونت‌های گرم‌منفی و گرم‌مثبت؛ همچنین آکنه و برخی موارد دیگر که کتاب ذکر کرده است.",
                adultDoseDisplay = "دوز بالغین بر اساس نوع عفونت و فرآورده تعیین می‌شود؛ 250-500 میلی‌گرم خوراکی هر 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به تتراسایکلین‌ها؛ اختلال شدید کلیوی یا کبدی؛ انسداد مجرای صفراوی؛ مصرف در نیمه دوم بارداری، نوزادی و کودکی تا 8 سال و شیردهی.",
                precautions = "سابقه اختلال کبدی یا کلیوی، میاستنی گراویس، آلرژی، آسم، تب یونجه، کهیر و سوءتغذیه.",
                sideEffects = "CNS: سردرد و به‌ندرت افزایش فشار داخل جمجمه. GI: تهوع، استفراغ، ناراحتی اپی‌گاستر، سوزش سردل، اسهال، ازوفاژیت و اولسراسیون مری. Hem: نوتروپنی، ترومبوسیتوپنی و آنمی. کبدی: اختلال تست‌های کبدی و آسیب کبدی. کلیوی: افزایش BUN/کراتینین و اختلال عملکرد کلیه. حساسیتی: کهیر، آنژیوادم، خارش، راش، حساسیت به نور و آنافیلاکسی. پوستی و سایر: فوتوتوکسیسیتی، تغییر ناخن، عفونت ثانویه، کاندیدیازیس و کولیت پسودوممبران.",
                antidote = "ندارد",
                drugInteractions = "آنتی‌اسیدهای کلسیم و منیزیم، مکمل‌های آهن و لبنیات جذب را کاهش می‌دهند؛ ضدانعقادهای خوراکی هیپوپروترومبینمی را تشدید می‌کنند؛ کائولین/پکتین جذب را کاهش می‌دهد؛ اثر ضدبارداری خوراکی کاهش می‌یابد؛ متوکسی‌فلوران می‌تواند نفروتوکسیسیته شدید ایجاد کند.",
                nursingConsiderations = "تاریخ انقضا و شرایط نگهداری کنترل شود؛ فرآورده خوراکی با معده خالی و یک لیوان پر آب مصرف شود و بیمار پس از مصرف دراز نکشد؛ سوسپانسیون به‌خوبی تکان داده شود؛ آزمون کشت و حساسیت و پایش کلیه، کبد و خون انجام شود؛ از نور خورشید اجتناب شود و علائم فشار داخل جمجمه یا کولیت پسودوممبران سریع گزارش شود.",
                calculationMethod = "fixed",
                doseValue = 250.0,
                concentrationMgMl = null,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 75. Theophylline Anhydrous
            Drug(
                drugName = "تئوفیلین بی‌آب",
                genericNameEn = "Theophylline (Anhydrous)",
                tradeNames = "Bronkodyl/Duraphyl/Elixcon/Elixophyllin",
                pharmClass = "مشتق گزانتین",
                therapeuticClass = "گشادکننده برونش، شل‌کننده عضله صاف تنفسی، محرک تنفسی و مغزی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص آهسته‌رهش 100 و 200 mg",
                indications = "پروفیلاکسی و تسکین علائم آسم برونشی و برونکواسپاسم ناشی از برونشیت مزمن و آمفیزم؛ همچنین برخی موارد دیس‌پنه قلبی حمله‌ای و ادم ناشی از CHF.",
                adultDoseDisplay = "دوز در برونکواسپاسم و درمان مزمن بر اساس سن، وضعیت بیمار و سطح سرمی تئوفیلین تنظیم می‌شود؛ معمولاً شروع 200-400 میلی‌گرم در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به گزانتین‌ها؛ بیماری شریان کرونری یا آنژین صدری در صورت مضر بودن تحریک میوکارد؛ اختلال شدید کلیه یا کبد.",
                precautions = "کودکان، ضعف قلبی/گردش خون، پرفشاری خون، پرکاری تیروئید، اولسر پپتیک، هیپرتروفی پروستات، گلوکوم، دیابت، سالمندان و نوزادان.",
                sideEffects = "CNS: تحریک‌پذیری، بی‌قراری، بی‌خوابی، سرگیجه، سردرد، ترمور و پرش عضلانی. GI: تهوع، استفراغ، اسهال و درد اپی‌گاستر. CV: تپش قلب، تاکی‌کاردی، اکستراسیستول و پرفشاری خون. ادراری: تکرر ادرار و تحریک کلیه. تنفسی: تاکی‌پنه و ایست تنفسی. سایر: تب و دهیدراتاسیون.",
                antidote = "ندارد (درمان حمایتی/هموپرفیوژن در سمیت شدید)",
                drugInteractions = "دفع لیتیوم افزایش می‌یابد؛ سایمتیدین، دوز بالای آلوپورینول، سیپروفلوکسازین و اریترومایسین می‌توانند سطح تئوفیلین را افزایش دهند.",
                nursingConsiderations = "داروی با پنجره درمانی باریک - نیاز به تأیید دو نفره دارد؛ فواصل دوز رعایت شود؛ فرآورده‌های آهسته‌رهش کامل بلعیده شوند؛ سطح پلاسمایی پایش شود چون افزایش آن با مسمومیت همراه است؛ علائم حیاتی و جذب/دفع کنترل شود؛ مصرف کافئین محدود و مصرف مایعات کافی توصیه شود.",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = null,
                maxSafeDose = 800.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 76. Theophylline-G
            Drug(
                drugName = "تئوفیلین-جی",
                genericNameEn = "G-Theophylline",
                tradeNames = "Zuinbron",
                pharmClass = "ترکیب تئوفیلین و گایافنزین",
                therapeuticClass = "گشادکننده برونش",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "شربت: تئوفیلین بی‌آب 50 mg/15 mL + گایافنزین 30 mg/15 mL",
                indications = "جلوگیری یا تخفیف علائم آسم، برونکواسپاسم ناشی از برونشیت مزمن، آمفیزم، سایر بیماری‌های انسدادی ریه و سرفه.",
                adultDoseDisplay = "مقدار مصرف بر اساس مقدار تئوفیلین موجود در فرآورده محاسبه می‌شود: 15-30 میلی‌لیتر شربت هر 6-8 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به گزانتین‌ها یا گایافنزین",
                precautions = "بیماری شدید قلبی، زخم پپتیک",
                sideEffects = "بی‌قراری، سردرد، تهوع، تپش قلب",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "برای اطلاعات درمانی بیشتر به مدخل‌های Theophylline و Guaifenesin کتاب مراجعه شود؛ همراه آب کافی مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = 3.33,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 77. Thermorub
            Drug(
                drugName = "ترموراب",
                genericNameEn = "Thermorub",
                tradeNames = "Uicksuaporub",
                pharmClass = "ضد احتقان",
                therapeuticClass = "ضد احتقان، ضد سرفه",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "پماد حاوی منتول، کافور، روغن اکالیپتوس و سایر ترکیبات ذکر‌شده در کتاب",
                indications = "رفع موقت احتقان بینی و سرفه ناشی از سرماخوردگی.",
                adultDoseDisplay = "بالغین و کودکان بالاتر از 2 سال: لایه نازکی از پماد تا سه بار در روز و پیش از خواب روی سینه مالیده شود. نیاز به تأیید پزشک.",
                contraindications = "کودکان زیر 2 سال، زخم‌های باز پوست",
                precautions = "از تماس با چشم و داخل مخاط‌ها خودداری شود",
                sideEffects = "تحریک خفیف موضعی پوست",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "پماد در سوراخ‌های بینی مالیده نشود و از راه خوراکی مصرف نگردد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 78. Thiabendazole
            Drug(
                drugName = "تیابندازول",
                genericNameEn = "Thiabendazole",
                tradeNames = "Mintezol",
                pharmClass = "مشتق بنزیمیدازول",
                therapeuticClass = "ضد کرم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جویدنی 500 mg",
                indications = "انتروبیازیس، آسکاریازیس، استرونژیلوئیدیازیس، لارو مهاجر پوستی و عفونت‌های کرم قلابدار؛ در مرحله تهاجمی تریشینوزیس برای تسکین علائم و در برخی آلودگی‌های چندگانه کرمی.",
                adultDoseDisplay = "رژیم بالغین بر اساس وزن و نوع آلودگی متفاوت است: معمولاً 25 میلی‌گرم به ازای هر کیلوگرم بعد از غذا دو بار در روز (حداکثر 3 گرم در روز). نیاز به تأیید پزشک.",
                contraindications = "ایمنی در بارداری و شیردهی ثابت نشده است.",
                precautions = "اختلال عملکرد کبدی یا کلیوی، وضعیت‌هایی که استفراغ خطرناک است، دهیدراتاسیون یا سوءتغذیه شدید، آنمی و کودکان با وزن کمتر از 15 کیلوگرم.",
                sideEffects = "CNS: خستگی، سرگیجه، خواب‌آلودگی، سردرد. GI: بی‌اشتهایی، تهوع، استفراغ، ناراحتی اپی‌گاستر، یرقان، آسیب کبدی، اسهال و راش اطراف مقعد. قلبی: هیپوتانسیون، برادی‌کاردی. ادراری: بوی بد ادرار، کریستالوری، هماچوری و نفروتوکسیسیته. سایر: تغییر گذرای آزمایش‌های کبدی، لکوپنی، حساسیت مفرط، هیپرگلیسمی و خارش.",
                antidote = "ندارد",
                drugInteractions = "ممکن است سطح تئوفیلین را افزایش دهد",
                nursingConsiderations = "پس از غذا تجویز و قرص پیش از بلع جویده شود؛ در کم‌خونی، دهیدراتاسیون یا سوءتغذیه درمان حمایتی لازم است؛ واکنش‌های حساسیتی را جدی بگیرید؛ به بیمار درباره احتمال خواب‌آلودگی و پرهیز از رانندگی آموزش دهید.",
                calculationMethod = "weight_mg_kg",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 3000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 79. Thiamine HCl (Vitamin B1)
            Drug(
                drugName = "تیامین هیدروکلراید",
                genericNameEn = "Thiamine HCl (Vitamin B1)",
                tradeNames = "Apatate Drops/Dewon/Renitonus/Ihio",
                pharmClass = "ویتامین",
                therapeuticClass = "ویتامین B",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص 100 و 300 mg",
                indications = "درمان و پیشگیری بری‌بری، کمبود تیامین، بی‌اشتهایی ناشی از کمبود، فوریت‌های مرتبط با حاملگی، پلاگر و الکلیسم و سندرم ورنیکه-کورساکوف.",
                adultDoseDisplay = "دوز مصرفی بر اساس اندیکاسیون متفاوت است؛ کمبود تیامین و ورنیکه: 100 تا 300 میلی‌گرم خوراکی یا تزریقی روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به فرآورده‌های تیامین",
                precautions = "تزریق وریدی سریع باید اجتناب شود",
                sideEffects = "حساسیت و واکنش‌های آلرژیک شامل کهیر، خارش، تعریق، تهوع، بی‌قراری و ادم آنژیونوروتیک؛ افت فشار خون پس از تزریق سریع وریدی؛ در موارد شدید آنافیلاکسی، کلاپس قلبی‌عروقی، خونریزی گوارشی و ادم ریوی.",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "در ظروف غیر فلزی، سر‌بسته و مقاوم به نور نگهداری شود؛ اثر درمان با بهبود تظاهرات کمبود ارزیابی شود؛ سابقه رژیم غذایی ثبت و منابع غذایی غنی از تیامین آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 80. Thiethylperazine Diamaleate
            Drug(
                drugName = "تی‌اتیل‌پرازین دی‌مالئات",
                genericNameEn = "Thiethylperazine Diamaleate",
                tradeNames = "Iorecam",
                pharmClass = "مشتق فنوتیازین‌ها، پیپرازین",
                therapeuticClass = "ضداستفراغ",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص 6.5 mg؛ محلول تزریقی 6.5 mg/mL",
                indications = "کنترل تهوع و استفراغ و درمان ورتیگو.",
                adultDoseDisplay = "برای تهوع و استفراغ بالغین: 10 میلی‌گرم (یا 6.5 میلی‌گرم قرص) خوراکی یا عضلانی، 1 تا 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به فنوتیازین‌ها؛ دپرسیون CNS یا کما؛ بارداری؛ تجویز وریدی؛ ایمنی در کودکان زیر 12 سال ثابت نشده است.",
                precautions = "بیماری کلیوی یا کبدی.",
                sideEffects = "CNS: خواب‌آلودگی، سرگیجه، سردرد، بی‌قراری و علائم اکستراپیرامیدال. سایر: خشکی دهان و بینی، تاری دید، وزوز گوش، تب، هیپوتانسیون وضعیتی، تشنج و یرقان انسدادی.",
                antidote = "ندارد",
                drugInteractions = "تشدید اثر تضعیف‌کننده‌های سیستم اعصاب مرکزی",
                nursingConsiderations = "در تزریق عضلانی بیمار در وضعیت خوابیده باشد؛ محلول باید شفاف و بی‌رنگ باشد؛ تزریق عمیق عضلانی و با آسپیره انجام شود؛ از تجویز وریدی اجتناب شود؛ علائم اکستراپیرامیدال فوراً گزارش شوند.",
                calculationMethod = "fixed",
                doseValue = 6.5,
                concentrationMgMl = 6.5,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 81. Thioguanine
            Drug(
                drugName = "تیوگوانین",
                genericNameEn = "Thioguanine (6-Thio TG)",
                tradeNames = "Lanuis",
                pharmClass = "آنتی‌متابولیت",
                therapeuticClass = "ضد نئوپلاسم، آنتی‌متابولیت",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 40 mg",
                indications = "همراه سایر ضدنئوپلاسم‌ها برای ایجاد بهبودی در لوسمی میلوژنوس و درمان لوسمی میلوژنوس مزمن.",
                adultDoseDisplay = "درمان اولیه و نگهدارنده بر اساس وزن و پاسخ خونی بیمار تنظیم می‌شود: 2 میلی‌گرم به ازای هر کیلوگرم خوراکی روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به تیوگوانین، مقاومت قبلی به دارو",
                precautions = "اختلال عملکرد کبدی یا کلیوی.",
                sideEffects = "کبدی: یرقان. خونی: لکوپنی، ترومبوسیتوپنی، آنمی. سایر: هیپراوریسمی، تهوع، استفراغ، بی‌اشتهایی، استوماتیت و اسهال.",
                antidote = "ندارد",
                drugInteractions = "آلوپورینول برخلاف ۶-مرکاپتوپورین دوز تیوگوانین را به شدت کاهش نمی‌دهد ولی احتیاط شود",
                nursingConsiderations = "داروی پرخطر ضد نئوپلاسم - نیاز به تأیید دو نفره دارد؛ در مسمومیت، قطع فوری دارو برای جلوگیری از تضعیف برگشت‌ناپذیر مغز استخوان اهمیت دارد؛ شمارش سلول‌های خون هفتگی انجام شود؛ علائم عفونت و خونریزی پایش شوند؛ نسبت جذب و دفع و نشانه‌های یرقان بررسی شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 2.0,
                concentrationMgMl = null,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 82. Sodium Thiopental
            Drug(
                drugName = "تیوپنتال سدیم",
                genericNameEn = "Sodium Thiopental",
                tradeNames = "Pentothal",
                pharmClass = "باربیتورات",
                therapeuticClass = "بیهوش‌کننده عمومی، آرام‌بخش، خواب‌آور",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال تزریقی 500 mg و 1 g",
                indications = "ایجاد بیهوشی و خواب مصنوعی پیش از سایر بیهوش‌کننده‌ها یا به‌عنوان مکمل؛ پروسیجرهای کوتاه؛ همچنین ضدتشنج، آرام‌بخش-خواب‌آور و نارکوسنتز.",
                adultDoseDisplay = "القای بیهوشی در بالغین: 3 تا 5 میلی‌گرم به ازای هر کیلوگرم وریدی آهسته بعد از دوز آزمون 25-75 میلی‌گرم. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به باربیتورات‌ها؛ تهییج متناقض؛ فقدان ورید مناسب؛ استاتوس آسماتیکوس؛ پورفیری حاد متناوب یا سایر پورفیری‌های کبدی.",
                precautions = "بیماری عروق کرونر، هیپوتانسیون، شوک، اختلال کبدی یا کلیوی، میکزدم، بیماری آدیسون، آنمی شدید، افزایش BUN، افزایش فشار داخل جمجمه، میاستنی گراویس، آسم و سایر بیماری‌های تنفسی.",
                sideEffects = "CNS: سردرد، فراموشی، دلیریوم پس از بیهوشی، خواب‌آلودگی و ریکاوری طولانی. GI: تهوع، استفراغ و برگشت محتویات معده. CV: دپرسیون میوکارد، آریتمی و دپرسیون گردش خون. تنفسی: دپرسیون تنفسی، آپنه، برونکواسپاسم و لارنگواسپاسم. سایر: حساسیت، آنافیلاکسی، هیپوترمی، آسیب محل تزریق، لرز و بیش‌فعالی اسکلتی.",
                antidote = "ندارد (حمایت راه هوایی و گردش خون)",
                drugInteractions = "تضعیف‌کننده‌های CNS دپرسیون CNS و تنفس را تشدید می‌کنند؛ فنوتیازین‌ها خطر هیپوتانسیون را بالا می‌برند؛ پروبنسید ممکن است بیهوشی را طولانی کند.",
                nursingConsiderations = "داروی پرخطر بیهوشی - نیاز به تأیید دو نفره دارد؛ محلول تازه و بدون رسوب تهیه و فوراً مصرف شود؛ بیمار پس از دوز آزمون حداقل یک دقیقه از نظر بیهوشی عمیق و دپرسیون تنفسی پایش شود؛ آهسته وریدی تجویز شود؛ در صورت نشت یا تزریق داخل شریان مراقبت ویژه لازم است؛ علائم حیاتی و فشار خون/نبض پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 4.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 83. Thioridazine HCl
            Drug(
                drugName = "تیوریدازین هیدروکلراید",
                genericNameEn = "Thioridazine Hcl",
                tradeNames = "Mellaril/Millazine/Nouoridazine/Thioril",
                pharmClass = "فنوتیازین، مشتق پیپریدین",
                therapeuticClass = "ضدسایکوز فنوتیازینی، آرام‌بخش",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص روکش‌دار 10، 25 و 100 mg",
                indications = "اختلالات رفتاری غیرسایکوتیک سالمندی، تظاهرات اختلالات سایکوتیک، قطع مصرف الکل، علائم اختلالات ارگانیک مغزی، افسردگی متوسط تا شدید کوتاه‌مدت و سندرم رفتار هیپرکینتیک.",
                adultDoseDisplay = "دوز بالغین برای اختلالات سایکوتیک: شروع 50 تا 100 میلی‌گرم خوراکی سه بار در روز، افزایش تدریجی تا حداکثر 800 میلی‌گرم در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به فنوتیازین‌ها؛ دپرسیون شدید CNS؛ بیماری قلبی‌عروقی؛ کودکان زیر 2 سال؛ ایمنی در بارداری و شیردهی ثابت نشده است.",
                precautions = "انقباضات زودرس بطنی، سابقه سرطان پستان، قرار گرفتن در معرض گرمای شدید یا حشره‌کش‌های ارگانوفسفره و اختلالات تنفسی.",
                sideEffects = "CNS: خواب‌آلودگی، سرگیجه، لتارژی و سندرم‌های خارج‌هرمی. آنتی‌کولینرژیک: خشکی دهان، یبوست، ایلئوس فلجی، احتباس ادراری. قلبی: دیس‌ریتمی بطنی و هیپوتانسیون. غددی: آمنوره، بزرگی پستان و ژنیکوماستی. چشمی: رتینوپاتی رنگدانه‌ای. سایر: گالاکتوره و گیجی شبانه.",
                antidote = "ندارد",
                drugInteractions = "الکل و سایر تضعیف‌کننده‌های CNS دپرسیون CNS را افزایش می‌دهند؛ داروهای طولانی‌کننده فاصله QT",
                nursingConsiderations = "داروی پرخطر ضد سایکوز با خطر آریتمی قلبی و رتینوپاتی - نیاز به تأیید دو نفره دارد؛ در صورت خطر خودکشی دسترسی بیمار به بیش از یک دوز محدود شود؛ فاصله با آنتی‌اسیدها/ضداسهال‌ها رعایت شود؛ فشار خون وضعیتی و تنظیم حرارت بدن پایش شود؛ آزمون‌های دوره‌ای خون و کبد و در درمان طولانی معاینه چشم انجام شود؛ علائم دیسکینزی یا تغییرات بینایی گزارش شوند.",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 800.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 84. Thiotepa
            Drug(
                drugName = "تیوتپا",
                genericNameEn = "Thiotepa",
                tradeNames = "Ispa",
                pharmClass = "ضدنئوپلاسم، عامل آلکیله‌کننده",
                therapeuticClass = "ترکیب آلکیله‌کننده",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 15 mg",
                indications = "ایجاد بهبود موقت در لنفوم‌های بدخیم، آدنوکارسینوم پستان و تخمدان، برخی لوسمی‌ها، سرطان سطحی مثانه، سرطان برونکوژنیک، افیوژن‌های بدخیم و برخی نئوپلاسم‌های مننژیال.",
                adultDoseDisplay = "رژیم مصرف بالغین: وریدی 0.3 تا 0.4 میلی‌گرم به ازای هر کیلوگرم در فواصل 1 تا 4 هفته؛ یا داخل مثانه 30-60 میلی‌گرم در هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو، لوسمی حاد.",
                precautions = "سرکوب مغز استخوان ناشی از رادیاسیون، سایر نئوپلاسم‌ها، درگیری مغز استخوان با سلول‌های تومور و اختلال عملکرد کلیوی یا کبدی.",
                sideEffects = "GI: بی‌اشتهایی، تهوع، استفراغ، استوماتیت و زخم مخاط روده. Hem: لکوپنی، ترومبوسیتوپنی، آنمی و پان‌سیتوپنی. حساسیتی: کهیر، راش و خارش. تولیدمثل: آمنوره و اختلال اسپرماتوژنز. سایر: سردرد، واکنش تب‌زا، درد/ترشح محل تزریق و هیپراوریسمی؛ در مصرف داخل مثانه‌ای درد پایین شکم، هماچوری، سیستیت هموراژیک و تحریک مثانه.",
                antidote = "ندارد",
                drugInteractions = "با سایر داروهای سرکوب‌کننده مغز استخوان سمیت خونی تشدید می‌شود",
                nursingConsiderations = "داروی پرخطر کموتراپی - نیاز به تأیید دو نفره دارد؛ تنها تحت نظارت پزشک مجرب در درمان سایتوتوکسیک مصرف شود؛ از تماس پوست و راه تنفسی با ذرات اجتناب شود؛ محلول طبق دستور کتاب تهیه و در یخچال و دور از نور نگهداری شود؛ در درمان مثانه بیمار هیدراته و از نظر وضعیت و تماس دارو پایش شود؛ Hb، WBC و PLT حداقل هفتگی و بعد از قطع درمان نیز پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.3,
                concentrationMgMl = 10.0,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 85. Thiothixene
            Drug(
                drugName = "تیوتیکسین",
                genericNameEn = "Thiothixene",
                tradeNames = "Navane",
                pharmClass = "تیوکسانتین",
                therapeuticClass = "داروی روان‌درمانی، ضدسایکوز، فنوتیازین (آرام‌بخش)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "کپسول 5 mg",
                indications = "تظاهرات اختلالات سایکوتیک و در موارد ذکر‌شده برای افسردگی.",
                adultDoseDisplay = "برای اختلالات سایکوتیک بالغین: شروع 2 میلی‌گرم خوراکی سه بار در روز، افزایش تدریجی تا 15-30 میلی‌گرم در روز (حداکثر 60 میلی‌گرم در روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت به تیوگزانتین‌ها و فنوتیازین‌ها؛ کودکان زیر 12 سال؛ دپرسیون CNS؛ کما؛ دیس‌کرازی‌های خونی.",
                precautions = "قطع مصرف الکل، سابقه اختلال تشنجی، گلوکوم، هیپرتروفی پروستات، بیماری قلبی‌عروقی، قرارگیری در معرض حشره‌کش‌های ارگانوفسفره یا گرمای شدید، مصرف همزمان آتروپین و داروهای اتوتوکسیک و سرطان پستان.",
                sideEffects = "CNS: خواب‌آلودگی، بی‌خوابی، سرگیجه، تشنج، علائم خارج‌هرمی و تشدید متناقض علائم سایکوتیک. سایر: خشکی دهان، یبوست، تاکی‌کاردی، هیپوتانسیون وضعیتی، ژنیکوماستی، آمنوره، گالاکتوره، ناتوانی جنسی، حساسیت به نور، مرگ ناگهانی، سندرم نورولپتیک بدخیم و دیسکینزی دیررس.",
                antidote = "ندارد",
                drugInteractions = "الکل و سایر تضعیف‌کننده‌های CNS دپرسیون CNS را افزایش می‌دهند.",
                nursingConsiderations = "داروی پرخطر ضد سایکوز - نیاز به تأیید دو نفره دارد؛ در بیمار در معرض خودکشی دسترسی به بیش از یک دوز محدود شود؛ فشار خون و پاسخ به درمان پایش شود؛ در درمان طولانی معاینه چشم و آزمون‌های کبد و خون انجام شود؛ علائم اولیه دیسکینزی دیررس فوراً گزارش و دارو قطع شود؛ از گرما و نور شدید پرهیز شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 86. Thyroid
            Drug(
                drugName = "تیروئید",
                genericNameEn = "Thyroid",
                tradeNames = "Armour Thyroid/Thyrar/Westhroid",
                pharmClass = "هورمون",
                therapeuticClass = "هورمون تیروئید",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص دوخط‌دار 120 mg",
                indications = "درمان جایگزینی در هیپوتیروئیدیسم اولیه و برخی انواع هیپوتیروئیدیسم ناشی از جراحی، رادیاسیون یا درمان ضدتیروئید؛ پیشگیری از گواتر و هیپوتیروئیدیسم در موارد ذکر‌شده و گاهی به‌عنوان درمان کمکی.",
                adultDoseDisplay = "در هیپوتیروئیدیسم متوسط تا شدید: شروع با 15 تا 30 میلی‌گرم خوراکی روزانه، با افزایش تدریجی هر دو هفته تا دوز نگهدارنده 60 تا 120 میلی‌گرم روزانه. نیاز به تأیید پزشک.",
                contraindications = "تیروتوکسیکوز، انفارکتوس حاد میوکارد، بیماری قلبی‌عروقی، هیپوگونادیسم مورفولوژیک، نفروز و هیپوآدرنالیسم اصلاح‌نشده.",
                precautions = "آنژین صدری، پرفشاری خون، سالمندان با احتمال بیماری قلبی پنهان، نارسایی کلیه، مصرف همزمان کاتکول‌آمین‌ها، دیابت ملیتوس، پرکاری تیروئید و سابقه سوءتغذیه.",
                sideEffects = "مصرف مزمن/بیش از حد: علائم تیروتوکسیکوز و طوفان تیروئیدی شامل تب بالا، تاکی‌کاردی، استفراغ، شوک، کما، CHF، آنژین، آریتمی، تپش قلب، کاهش وزن، ترمور، سردرد، عصبی شدن، اسهال/کرامپ شکمی، بی‌خوابی، عدم تحمل گرما و اختلالات قاعدگی.",
                antidote = "ندارد (پروپرانولول و درمان حمایتی در تیروتوکسیکوز)",
                drugInteractions = "ضدانعقادهای خوراکی اثر هیپوپروترومبینمی را تشدید می‌کنند؛ ممکن است نیاز به انسولین و سولفونیل‌اوره‌ها افزایش یابد؛ اپی‌نفرین ممکن است بی‌کفایتی کرونری را تشدید کند؛ کلستیرامین جذب دارو را کاهش می‌دهد.",
                nursingConsiderations = "ترجیحاً یک بار در روز و با معده خالی مصرف شود؛ افزایش دوز به‌صورت تدریجی انجام شود؛ واکنش‌هایی مانند آنژین و تپش قلب پایش شوند؛ بیمار از نظر علائم مصرف بیش از حد و نبض قبل از دوز در دوره تنظیم درمان کنترل شود؛ فرآورده در بطری تیره و خشک نگهداری شود.",
                calculationMethod = "fixed",
                doseValue = 60.0,
                concentrationMgMl = null,
                maxSafeDose = 180.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // --- BATCH 6 DRUGS FROM GENERIC REFERENCE ---
            // 87. Thyrotropin
            Drug(
                drugName = "تیروتروپین",
                genericNameEn = "Thyrotropin",
                tradeNames = "Thytropar",
                pharmClass = "هورمون محرک تیروئید",
                therapeuticClass = "هورمون محرک تیروئید، داروی تشخیصی، ضد نئوپلاسم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تزریقی 10 U",
                indications = "تشخیص کم‌کاری تحت‌بالینی تیروئید و ذخیره پایین تیروئید، افتراق کم‌کاری اولیه و ثانویه، بررسی باقیمانده یا متاستاز سرطان تیروئید و کمک به درمان برخی سرطان‌های تیروئید همراه با ید 131.",
                adultDoseDisplay = "برای اهداف تشخیصی و درمانی: 10 IU عضلانی یا زیرجلدی روزانه برای 1 تا 3 روز طبق پروتکل. نیاز به تأیید پزشک.",
                contraindications = "ترومبوز کرونری",
                precautions = "آنژین صدری، نارسایی قلبی، کاهش فعالیت هیپوفیز، سرکوب قشر آدرنال",
                sideEffects = "CNS/سیستمیک: تب، سردرد، تهوع و استفراغ، کهیر، هیپوتانسیون گذرا، تاکی‌کاردی. قلبی: فیبریلاسیون دهلیزی، ایجاد یا تشدید آنژین و CHF. واکنش آنافیلاکتیک و تورم تیروئید نیز ذکر شده است.",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "برای تزریق، ویال با محلول سالین رقیق شود. فرآورده خشک در دمای اتاق پایدار است و محلول در یخچال قدرت خود را حفظ می‌کند. در انجام آزمون‌های تشخیصی نیز پایش بیمار ضروری است.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 88. Timolol maleate
            Drug(
                drugName = "تیمولول",
                genericNameEn = "Timolol maleate",
                tradeNames = "Timoptic/Blocadren",
                pharmClass = "بتابلوکر؛ آنتاگونیست بتا‌آدرنرژیک",
                therapeuticClass = "ضد هیپرتانسیو، میوتیک، ضد گلوکوم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.25% و 0.5%",
                indications = "کاهش فشار داخل چشم در گلوکوم مزمن زاویه باز، گلوکوم آفاکسی، گلوکوم ثانویه و هیپرتانسیون چشمی؛ ممکن است به‌تنهایی یا همراه داروهای دیگر استفاده شود.",
                adultDoseDisplay = "گلوکوم: یک قطره از محلول 0.25 تا 0.5 درصد دو بار در روز در چشم مبتلا. نیاز به تأیید پزشک.",
                contraindications = "برونکواسپاسم، COPD شدید، آسم برونشیال، نارسایی قلبی",
                precautions = "برونشیت، استعداد برونکواسپاسم، برادی‌کاردی سینوسی، بلوک قلبی درجه دو و سه، شوک کاردیوژنیک، نارسایی بطن راست ناشی از هیپرتانسیون ریوی، میاستنی گراویس",
                sideEffects = "CNS: خستگی، ضعف، خواب‌آلودگی، سرگیجه، سردرد، اغتشاش شعور و دپرسیون. GI: بی‌اشتهایی، سوءهاضمه، تهوع. قلبی: برادی‌کاردی، هیپوتانسیون، سنکوپ، اختلال هدایت AV و CHF. چشمی: التهاب ملتحمه، بلفاریت، کراتیت و تاری دید. همچنین راش، برونکواسپاسم و هیپوگلیسمی.",
                antidote = "ندارد",
                drugInteractions = "داروهای ضد هیپرتانسیون و مدرها اثر کاهنده فشار خون را تشدید می‌کنند؛ NSAIDs ممکن است آن را خنثی کنند.",
                nursingConsiderations = "برای کاهش جذب سیستمیک، پس از چکاندن قطره حدود یک دقیقه روی کیسه اشکی فشار ملایم وارد شود. نبض پیش از تجویز کنترل شود و فشار داخل چشم در طول درمان پایش گردد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 89. Tobramycin sulfate
            Drug(
                drugName = "توبرامایسین",
                genericNameEn = "Tobramycin sulfate",
                tradeNames = "Tobrex/Nebcin",
                pharmClass = "آمینوگلیکوزید",
                therapeuticClass = "ضد عفونت، آنتی‌بیوتیک",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "محلول تزریقی 20 mg/2 mL و 80 mg/2 mL",
                indications = "درمان عفونت‌های شدید ناشی از ارگانیسم‌های حساس (سپسیس، عفونت مجاری ادراری، مننژیت و پنومونی بیمارستانی).",
                adultDoseDisplay = "در عفونت‌های شدید: 1 تا 1.7 mg/kg عضلانی یا وریدی آهسته هر 8 ساعت (یا 3 تا 5 mg/kg یک بار در روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به توبرامایسین یا سایر آمینوگلیکوزیدها",
                precautions = "اختلال عملکرد کلیه، نوزادان نارس و ترم، مصرف همزمان داروهای نفروتوکسیک یا اتوتوکسیک",
                sideEffects = "سمیت عصبی و نفروتوکسیسیتی، افزایش آنزیم‌های کبدی، آنمی، تب، راش، خارش، کهیر، تهوع و استفراغ، سردرد، لتارژی و عفونت‌های ثانویه. چشمی: سوزش، خارش و ادم پلک.",
                antidote = "در بلوک عصبی‌عضلانی ناشی از مسمومیت، نمک‌های کلسیم یا آنتی‌کولین‌استرازها؛ همودیالیز در سطوح سمی بالای سرمی.",
                drugInteractions = "بیهوش‌کننده‌ها و شل‌کننده‌های عضلانی اثر بلوک عصبی‌عضلانی را افزایش می‌دهند. آسیکلوویر، آمفوتریسین B، برخی سفالوسپورین‌ها، ونکومایسین، فوروزماید و سایر داروهای ذکر‌شده خطر اتوتوکسیسیتی یا نفروتوکسیسیتی را افزایش می‌دهند.",
                nursingConsiderations = "داروی پرخطر آمینوگلیکوزید - نیاز به تأیید دو نفره دارد؛ دوز وریدی باید رقیق و طی 20 تا 60 دقیقه انفوزیون شود و با داروهای دیگر مخلوط نشود. وزن، غلظت سرمی اوج و فرود (Peak/Trough)، عملکرد کلیه (Cr/BUN)، شنوایی و وستیبول و جذب/دفع پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 1.5,
                concentrationMgMl = 40.0,
                maxSafeDose = 350.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 90. Tolazamide
            Drug(
                drugName = "تولازامید",
                genericNameEn = "Tolazamide",
                tradeNames = "Tolinase",
                pharmClass = "مشتق سولفونیل‌اوره",
                therapeuticClass = "هورمون، ضد دیابت (سولفونیل‌اوره)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 250 mg",
                indications = "دیابت ملیتوس نوع 2 خفیف تا نسبتاً شدید که با رژیم غذایی و کاهش وزن کنترل نمی‌شود و بدون کتواسیدوز یا کمای پیچیده است؛ در برخی بیماران جایگزین سایر سولفونیل‌اوره‌ها.",
                adultDoseDisplay = "برای دیابت نوع 2: شروع 100 تا 250 میلی‌گرم خوراکی یک بار در روز همراه صبحانه، افزایش تدریجی هفتگی تا حداکثر 1000 میلی‌گرم روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به سولفونیل‌اوره‌ها یا سولفونامیدها، دیابت نوع 1 وابسته به انسولین، کتواسیدوز، عفونت یا تروما همراه دیابت پیچیده",
                precautions = "نارسایی کلیوی یا کبدی، افراد مسن و ناتوان.",
                sideEffects = "تهوع، استفراغ، هیپوگلیسمی، ورتیگو، حساسیت به نور، آگرانولوسیتوز و یرقان کلستاتیک",
                antidote = "دکستروز و گلوکاگون در هیپوگلیسمی شدید",
                drugInteractions = "الکل ممکن است واکنش شبه دی‌سولفیرام ایجاد کند. برخی ضدانعقادها، کلرامفنیکل، کلوفیبرات، فنیل‌بوتازون، MAOIها، سالیسیلات‌ها، پروبنسید و سولفونامیدها ممکن است اثر هیپوگلیسمیک را تشدید کنند؛ تیازیدها ممکن است آن را کاهش دهند؛ سایمتیدین سطح تولازامید را افزایش می‌دهد.",
                nursingConsiderations = "در صورت دشواری بلع می‌توان قرص را خرد کرد. قند خون و ادرار به‌خصوص در هفته‌های ابتدایی پایش شوند و بیمار برای علائم هیپوگلیسمی (تعریق، لرزش، تپش قلب) تحت نظارت دقیق باشد.",
                calculationMethod = "fixed",
                doseValue = 250.0,
                concentrationMgMl = null,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 91. Tolazoline
            Drug(
                drugName = "تولازولین",
                genericNameEn = "Tolazoline",
                tradeNames = "Priscoline/Tolinase",
                pharmClass = "مسدودکننده آلفا‌آدرنرژیک",
                therapeuticClass = "ضد هیپرتانسیون",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "آمپول 10 mg",
                indications = "هیپرتانسیون ریوی پایدار نوزادان؛ بهبود جریان خون در بیماری بورگر، برخی اختلالات وازواسپاستیک محیطی و برخی کاربردهای تشخیصی/عروقی ذکر‌شده در کتاب.",
                adultDoseDisplay = "برای اختلالات وازواسپاستیک: 10 تا 50 میلی‌گرم عضلانی، وریدی یا زیرجلدی 4 بار در روز؛ در نوزادان 1-2 mg/kg وریدی. نیاز به تأیید پزشک.",
                contraindications = "پس از حادثه عروق مغزی، بیماری شریان کرونری، مصرف الکل",
                precautions = "گاستریت، اولسر پپتیک، تنگی میترال",
                sideEffects = "GI: تهوع، استفراغ، اسهال، ناراحتی اپی‌گاستر و تشدید اولسر. CV: تاکی‌کاردی، آریتمی، درد آنژینی، هیپوتانسیون وضعیتی و هیپوتانسیون شدید. Hem: آگرانولوسیتوز، لکوپنی، ترومبوسیتوپنی و پان‌سیتوپنی. همچنین تعریق، برافروختگی و راش.",
                antidote = "اپی‌نفرین نباید استفاده شود؛ وازوپرسورهای آلفا خالص مانند فنیل‌افرین در افت فشار خون شدید",
                drugInteractions = "الکل واکنش شبه دی‌سولفیرام ایجاد می‌کند. اپی‌نفرین و نوراپی‌نفرین ممکن است افت متناقض فشار خون ایجاد کنند.",
                nursingConsiderations = "داروی پرخطر وازودیلاتور ریوی - نیاز به تأیید دو نفره دارد؛ انفوزیون با پمپ انجام شود و فشار خون، نبض، تنفس، الکترولیت‌ها، گازهای خون و فشارهای ریوی پایش شوند. علائم خونریزی و اسیدوز متابولیک نیز بررسی شوند.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 92. Tolmetin sodium
            Drug(
                drugName = "تولمتین",
                genericNameEn = "Tolmetin sodium",
                tradeNames = "Tolectin/Tolectin DS",
                pharmClass = "ضد التهاب غیراستروئیدی",
                therapeuticClass = "ضد درد غیرمخدر، ضد تب",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 200 mg",
                indications = "درمان آرتریت روماتوئید مزمن، استئوآرتریت و آرتریت روماتوئید نوجوانان و نواحی ملتهب؛ ممکن است به‌تنهایی یا همراه داروهای دیگر استفاده شود.",
                adultDoseDisplay = "در آرتریت بالغین: 400 میلی‌گرم خوراکی سه بار در روز (شروع)، تنظیم تا دوز نگهدارنده 600 تا 1800 میلی‌گرم در روز (حداکثر 2000 میلی‌گرم در روز). نیاز به تأیید پزشک.",
                contraindications = "عدم تحمل یا حساسیت به تولمتین، آسپرین یا سایر NSAIDها، اولسر پپتیک فعال، برخی بیماران مبتلا به آسم و پولیپ بینی، آرتریت روماتوئید فانکشنال کلاس IV",
                precautions = "سابقه بیماری دستگاه گوارش فوقانی، نقص عملکرد کلیه، فعالیت قلبی ضعیف",
                sideEffects = "CNS: سردرد، سرگیجه، ورتیگو، منگی، ضعف، خواب‌آلودگی و بی‌خوابی. GI: درد شکمی، سوءهاضمه، تهوع، استفراغ، سوزش سردل، یبوست، اولسر و خونریزی گوارشی. CV: ادم و احتباس آب و سدیم و هیپرتانسیون. Hem: کاهش هموگلوبین/هماتوکریت و سیتوپنی‌ها. Renal: هماچوری، پروتئینوری و افزایش BUN. پوستی: راش و کهیر.",
                antidote = "ندارد",
                drugInteractions = "ضدانعقادهای خوراکی و هپارین زمان خونریزی را طولانی می‌کنند؛ سمیت لیتیوم و متوترکسات ممکن است افزایش یابد؛ آسپرین و سایر NSAIDها عوارض اولسرژنیک را بیشتر می‌کنند.",
                nursingConsiderations = "بیماران با آسیب کلیوی به‌دقت پایش شوند. دارو همراه غذا یا شیر یا آنتی‌اسید مصرف شود. نسبت جذب و دفع، عملکرد کلیه و علائم خونریزی و عوارض گوارشی بررسی شوند.",
                calculationMethod = "fixed",
                doseValue = 400.0,
                concentrationMgMl = null,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 93. Tolnaftate
            Drug(
                drugName = "تولنفتات",
                genericNameEn = "Tolnaftate",
                tradeNames = "Aftote/Pitrex/Tinactin",
                pharmClass = "مشتق اسید کارباموتیویک",
                therapeuticClass = "ضد قارچ موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم موضعی 1%، محلول موضعی 1%",
                indications = "درمان تینیا سر، بدن، کشاله ران، دست و پا و تینئاورسیکالر ناشی از ارگانیسم‌های حساس.",
                adultDoseDisplay = "در تینیا: مقدار کافی کرم یا چند قطره محلول دو بار در روز صبح و شب به مدت 2 تا 6 هفته روی ضایعات تمیزشده استفاده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "تحریک پوستی قبل از درمان، عفونت ناخن و پوست سر، حاملگی، شیردهی، کودکان کمتر از 2 سال",
                precautions = "پوست خراشیده‌شده",
                sideEffects = "تحریک موضعی پوست، سوزش خفیف",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "موضع قبل از مصرف شسته و خشک شود. محلول‌ها برای پوست سر یا نواحی پرمو مناسب‌تر دانسته شده‌اند. از تماس دارو با چشم جلوگیری شود و درمان پس از رفع ظاهری علائم به مدت 2 هفته برای پیشگیری از عود ادامه یابد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 94. Tranexamic Acid
            Drug(
                drugName = "اسید ترانکسامیک",
                genericNameEn = "Acid Tranexamic",
                tradeNames = "Transamin/Cyklokapron",
                pharmClass = "ضد فیبرینولیز",
                therapeuticClass = "ضد فیبرینولیز، بند‌آورنده خون",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "کپسول 200 mg، قرص 500 mg، تزریقی 250 mg/5 mL و 100 mg/mL",
                indications = "درمان کوتاه‌مدت خونریزی یا خطر خونریزی مرتبط با فیبرینولیز، از جمله برخی خونریزی‌های پس از جراحی، منوراژی، خون‌دماغ، خونریزی داخل اتاقک قدامی چشم، کهیر غول‌آسای ارثی و کاربردهای مربوط به هموفیلی.",
                adultDoseDisplay = "خونریزی و فیبرینولیز بالغین: 1000 تا 1500 میلی‌گرم (10-15 mg/kg) خوراکی 2 تا 3 بار در روز؛ یا 10 mg/kg وریدی آهسته هر 8 ساعت. نیاز به تأیید پزشک.",
                contraindications = "اختلالات ترومبوآمبولیک فعال، خونریزی در ساب‌آراکنوئید، کوررنگی اکتسابی",
                precautions = "اختلال عملکرد کلیه، خونریزی شدید دستگاه ادراری فوقانی، انعقاد داخل عروقی (DIC)",
                sideEffects = "GI: تهوع، استفراغ، اسهال. سایر: سرگیجه، هیپوتانسیون (با تزریق سریع وریدی)، ادرار دردناک، میوپاتی، خستگی یا ضعف غیرعادی، برادی‌کاردی، ترومبوز وریدی یا شریانی.",
                antidote = "ندارد",
                drugInteractions = "در مصرف با داروهای ضدانعقاد ممکن است اثر ضدانعقادی آن‌ها کاهش یابد؛ با فاکتور IX یا داروهای پروترومبوتیک خطر ترومبوز افزایش می‌یابد.",
                nursingConsiderations = "تزریق وریدی باید بسیار آهسته (حداکثر 100 mg/min) انجام شود تا از افت فشار خون جلوگیری گردد. در اسرع وقت درمان تزریقی به خوراکی تبدیل شود. عملکرد کلیه، بینایی و علائم ترومبوز پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 10.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 4000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 95. Tranylcypromine sulfate
            Drug(
                drugName = "ترانیل‌سیپرومین",
                genericNameEn = "Tranylcypromine sulfate",
                tradeNames = "Parnate",
                pharmClass = "مهارکننده مونوآمین اکسیداز",
                therapeuticClass = "ضد افسردگی، مهارکننده MAO",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 10 mg",
                indications = "درمان افسردگی شدید در بیماران بستری یا مقاوم که به سایر درمان‌های ضدافسردگی پاسخ نداده‌اند.",
                adultDoseDisplay = "در افسردگی شدید: شروع 10 میلی‌گرم خوراکی دو بار در روز (صبح و ظهر)، افزایش تدریجی تا حداکثر 30 تا 60 میلی‌گرم در روز. نیاز به تأیید پزشک.",
                contraindications = "سن بالای 60 سال، نقص قطعی یا مشکوک عروق مغزی، بیماری قلبی‌عروقی، هیپرتانسیون، فئوکروموسیتوما، سابقه سردردهای شدید یا راجعه، مصرف همزمان غذاهای غنی از تیرامین یا سمپاتومیمتیک‌ها",
                precautions = "خطر واکنش‌های شدید فشارخونی، دیابت، اختلال عملکرد تیروئید و تمایل به خودکشی",
                sideEffects = "CNS: ورتیگو، سرگیجه، ترمور، پرش عضلانی، سردرد شدید و تاری دید. GI: خشکی دهان، بی‌اشتهایی، یبوست، اسهال و ناراحتی شکمی. CV: هیپوتانسیون وضعیتی، آریتمی و بحران هیپرتانسیون کشنده با تیرامین. راش، ادم و تعریق نیز ذکر شده است.",
                antidote = "فنتولامین یا نیتروپروساید در بحران فشار خون ناشی از MAOI",
                drugInteractions = "داروهای ضدافسردگی سه‌حلقه‌ای، فلوکستین، SSRIها، آمفتامین‌ها، افدرین، سودوافدرین و فنیل‌پروپانول‌آمین بحران هیپرتانسیو کشنده ایجاد می‌کنند؛ مپریدین و دکسترومتورفان می‌توانند هایپرترمی و کلاپس قلبی‌عروقی مرگبار ایجاد کنند.",
                nursingConsiderations = "داروی پرخطر مهارکننده MAO - نیاز به تأیید دو نفره دارد؛ به بیمار درباره پرهیز کامل از غذاهای حاوی تیرامین (پنیر کهنه، شراب، باقلا، عصاره مخمر، سوسیس خشک) تا 2 هفته پس از قطع دارو آموزش داده شود. فشار خون مرتباً پایش شود و از مصرف دارو در ساعات پایانی روز برای جلوگیری از بی‌خوابی اجتناب گردد.",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 96. Tretinoin
            Drug(
                drugName = "ترتینوئین",
                genericNameEn = "Tretinoin",
                tradeNames = "Retin-A/Retinic Acid/Vitamin A Acid",
                pharmClass = "اسید رتینولئیک",
                therapeuticClass = "ضد آکنه، رتینوئید، ضد پسوریازیس",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم موضعی 0.05%، لوسیون 0.05%",
                indications = "درمان موضعی آکنه ولگاریس درجات I تا III و برخی کاربردهای پوستی ذکر‌شده در کتاب.",
                adultDoseDisplay = "در آکنه: لایه نازکی یک بار در روز قبل از خواب روی ضایعات تمیز و خشک شده استفاده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "اگزما، تماس با نور خورشید یا اشعه فرابنفش، آفتاب‌سوختگی",
                precautions = "افراد با مواجهه شغلی زیاد با نور خورشید یا گرمای شدید، مادران شیرده",
                sideEffects = "واکنش‌های التهابی موضعی، گزش یا گرما، قرمزی، پوسته‌ریزی، اریتم شدید، تاول، دلمه و کنده‌شدن پوست، حساسیت به نور آفتاب.",
                antidote = "ندارد",
                drugInteractions = "داروهای موضعی ضدآکنه دیگر ممکن است التهاب و پوسته‌ریزی را افزایش دهند؛ فرآورده‌های حاوی الکل یا منتول عوارض را تشدید می‌کنند.",
                nursingConsiderations = "پوست با صابون ملایم و آب گرم تمیز و کاملاً خشک شود و پیش از مصرف 20 تا 30 دقیقه صبر شود. از تماس با چشم، دهان، زخم باز و مخاط جلوگیری شود. استفاده از ضدآفتاب و محافظت در برابر آفتاب ضروری است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 0.5,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 97. Triamcinolone acetonide (systemic)
            Drug(
                drugName = "تریامسینولون (سیستمیک)",
                genericNameEn = "Triamcinolone acetonide (systemic)",
                tradeNames = "Acetospan/Azmacort/Kenalog/Tramacort/Tri-kort",
                pharmClass = "کورتیکواستروئید موضعی و سیستمیک",
                therapeuticClass = "هورمون، کورتیکواستروئید آدرنال، گلوکوکورتیکوئید، ضد التهاب",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "سوسپانسیون تزریقی 40 mg/mL",
                indications = "عامل ضدالتهابی یا سرکوب‌کننده ایمنی در آرتریت، درماتوزهای شدید، آلرژی‌ها و بیماری‌های خودایمن از طریق تزریق عضلانی یا داخل مفصل.",
                adultDoseDisplay = "سیستمیک: 40 تا 80 میلی‌گرم عضلانی عمیق گلوتئال هر 1 تا 4 هفته؛ داخل مفصلی: 2.5 تا 40 میلی‌گرم بر حسب اندازه مفصل. نیاز به تأیید پزشک.",
                contraindications = "عفونت‌های قارچی سیستمیک، پورپورای ترومبوسیتوپنیک ایدیوپاتیک (عضلانی)، حساسیت مفرط",
                precautions = "اختلال عملکرد کلیه، سل فعال یا مخفی، دیابت، پوکی استخوان، زخم پپتیک، نارسایی قلبی",
                sideEffects = "CNS: سردرد، سرگیجه، بی‌خوابی، تشنج. اندوکرین: سرکوب محور هیپوتالاموس-هیپوفیز-آدرنال، سندرم کوشینگ، هیپرگلیسمی. اسکلتی: ضعف عضلانی و پوکی استخوان. موضعی: آتروفی پوستی و هیپوپیگمانتاسیون محل تزریق.",
                antidote = "ندارد",
                drugInteractions = "باربیتورات‌ها، فنی‌توئین و ریفامپین متابولیسم استروئید را افزایش می‌دهند. آمفوتریسین B و مدرها از دست رفتن پتاسیم را تشدید می‌کنند. داروهای ضد دیابت ممکن است نیاز به افزایش دوز داشته باشند.",
                nursingConsiderations = "سوسپانسیون را قبل از کشیدن کاملاً تکان دهید؛ تزریق عمیق در عضله گلوتئال انجام شود تا از آتروفی موضعی جلوگیری گردد؛ از تزریق داخل وریدی اکیداً خودداری شود؛ فشار خون، قند خون، وزن و علائم سرکوب آدرنال پایش شوند؛ قطع دارو باید تدریجی باشد.",
                calculationMethod = "fixed",
                doseValue = 40.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 98. Triamcinolone acetonide (Topical)
            Drug(
                drugName = "تریامسینولون (موضعی)",
                genericNameEn = "Triiamcinolonea cetonide (Topical)",
                tradeNames = "Acetospan/Kenalog/Tramacort",
                pharmClass = "گلوکوکورتیکوئید",
                therapeuticClass = "ضد التهاب، آدرنوکورتیکوئید موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم موضعی 0.1%، پماد موضعی 0.1%",
                indications = "درمان التهاب و خارش درماتوزهای پاسخ‌دهنده به کورتیکواستروئیدها (مانند پسوریازیس، اگزما و درماتیت آتوپیک).",
                adultDoseDisplay = "مقدار کافی از کرم یا پماد 2 تا 4 بار در روز به‌صورت لایه نازک روی موضع مالیده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کورتیکواستروئیدها، ضایعات پوستی قارچی، ویروسی یا سلی درمان‌نشده",
                precautions = "کودکان، استعمال در نواحی وسیع یا با پانسمان بسته",
                sideEffects = "پوستی: بثورات آکنه‌ای، آتروفی پوست، سوزش، خشکی، استریا و پرمویی. سیستمیک در مصرف وسیع: گلیکوزوری و هیپرگلیسمی.",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "لایه نازک مالیده شود؛ از مصرف طولانی‌مدت در صورت، زیر بغل و کشاله ران بدون دستور پزشک خودداری شود؛ در پانسمان بسته مدت استفاده محدود باشد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 99. Triamcinolone NN (Kenacomb)
            Drug(
                drugName = "تریامسینولون ان‌ان (کناکومب)",
                genericNameEn = "Triamcinolone nonog",
                tradeNames = "Kenacomb",
                pharmClass = "ترکیب استروئید",
                therapeuticClass = "آدرنوکورتیکوئید، ضد قارچ و ضد باکتری موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پماد موضعی حاوی تریامسینولون استوناید، نئومایسین، نیستاتین و گرامیسیدین",
                indications = "درمان کاندیدیاز پوستی و التهاب پوستی همراه با عفونت کاندیدیایی و باکتریایی.",
                adultDoseDisplay = "مقدار کافی از پماد 2 تا 3 بار در روز به‌صورت موضعی روی موضع مالیده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "عفونت‌های ویروسی پوست، سوراخ بودن پرده گوش",
                precautions = "نواحی وسیع پوستی، سابقه سمیت گوشی با آمینوگلیکوزیدها",
                sideEffects = "سوزش موضعی، خارش، تحریک، حساسیت تماسی به نئومایسین",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "موضع قبل از مصرف با آب و صابون شسته و کاملاً خشک شود. بدون اجازه پزشک از پانسمان استفاده نشود. کتاب برای جزئیات بیشتر به تریامسینولون، نئومایسین و نیستاتین ارجاع می‌دهد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 100. Triamterene-H
            Drug(
                drugName = "تریامترن-اچ",
                genericNameEn = "H-Triamterene",
                tradeNames = "Dyrenium",
                pharmClass = "دیورتیک",
                therapeuticClass = "دیورتیک نگهدارنده پتاسیم",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص حاوی Triamterene 50 mg و Hydrochlorothiazide 25 mg",
                indications = "کمک به کنترل ادم ناشی از CHF، سیروز، سندرم نفروتیک، ادم ایدیوپاتیک یا ناشی از استروئید و هیپرآلدوسترونیسم ثانویه؛ همچنین در هیپرتانسیون به‌تنهایی یا همراه دیورتیک‌های دیگر.",
                adultDoseDisplay = "برای ادم: رژیم خوراکی بر پایه تریامترن با مصرف دو بار در روز و حداکثر روزانه ذکر‌شده در کتاب ارائه شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، آنوری، بیماری شدید یا پیشرونده کلیه، بیماری شدید کبد، افزایش پتاسیم سرم",
                precautions = "نقص عملکرد کلیه یا کبد، سابقه آرتریت نقرسی، دیابت، سابقه سنگ کلیه",
                sideEffects = "GI: تهوع، استفراغ و سایر اختلالات گوارشی. CNS: سرگیجه و سردرد. سایر: خشکی دهان، راش، حساسیت نوری، ضعف، هیپوتانسیون، کرامپ عضلانی، هیپرکالمی، افزایش BUN، اسیدوز هیپرکلرمیک و آنمی مگالوبلاستیک.",
                antidote = "ندارد",
                drugInteractions = "ممکن است سطح و سمیت لیتیوم افزایش یابد. ایندومتاسین دفع کلیوی تریامترن را کاهش می‌دهد. ACE inhibitorها و سایر دیورتیک‌های نگهدارنده پتاسیم ممکن است هیپرکالمی ایجاد کنند.",
                nursingConsiderations = "برای کاهش تهوع همراه غذا یا پس از آن مصرف شود. وزن، جذب و دفع، پتاسیم و سایر الکترولیت‌ها و عملکرد کلیه پایش شوند. مکمل پتاسیم و رژیم بسیار غنی از پتاسیم معمولاً توصیه نمی‌شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 101. Triclocarban
            Drug(
                drugName = "تریکلوکاربان",
                genericNameEn = "Triclocarban",
                tradeNames = "Nobacter/Gamophen",
                pharmClass = "مشتق کاربانیلین",
                therapeuticClass = "ضدعفونی‌کننده",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "صابون 1% / 100 mg",
                indications = "پاک‌سازی و ضدعفونی پوست در برخی بیماری‌های پوستی.",
                adultDoseDisplay = "در بزرگسالان و کودکان مانند سایر صابون‌ها استفاده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، نوزادان و کودکان زیر ۶ ماه",
                precautions = "زخم‌های باز و سوختگی‌های وسیع",
                sideEffects = "تحریک موضعی، خشکی پوست",
                antidote = "ندارد",
                drugInteractions = "-",
                nursingConsiderations = "از آب داغ بیش از 50 درجه همراه این صابون استفاده نشود. از تماس با چشم و سایر مخاط جلوگیری شود و محل پس از مصرف کاملاً آبکشی گردد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 102. Trifluoperazine dihydrochloride
            Drug(
                drugName = "تری‌فلوئوپرازین",
                genericNameEn = "Trifluoperazine dihydrochloride",
                tradeNames = "Nouoflarozine/Solazine/Stelazine/suprazine/Terfluzine/Triflurin",
                pharmClass = "مشتق پیپرازین",
                therapeuticClass = "ضد سایکوز فنوتیازینی، آرام‌بخش",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص پوشش‌دار 1، 2، 5 و 10 mg؛ تزریقی 1 mg/mL",
                indications = "درمان تظاهرات اختلالات سایکوتیک و برخی موارد اضطراب و تنش شدید.",
                adultDoseDisplay = "در اختلالات سایکوتیک: 2 تا 5 میلی‌گرم خوراکی دو بار در روز؛ یا 1 تا 2 میلی‌گرم عضلانی عمیق هر 4 تا 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به فنوتیازین‌ها، اغما، دپرسیون CNS، دیسکرازی‌های خونی، کودکان زیر 6 سال، تضعیف مغز استخوان، بیماری کبدی قبلی، حاملگی",
                precautions = "سرطان پستان، اختلالات تنفسی، اختلالات تشنجی",
                sideEffects = "خشکی دهان، تعریق، تاری دید، خواب‌آلودگی یا بی‌خوابی، سرگیجه، اثرات اکستراپیرامیدال، آگرانولوسیتوز، حساسیت نوری، راش، یبوست، تاکی‌کاردی، هیپرتانسیون، رتینوپاتی رنگدانه‌ای، ژنیکوماستی و گالاکتوره.",
                antidote = "ندارد (دیفن‌هیدرامین برای واکنش‌های حاد دیستونیک)",
                drugInteractions = "الکل و سایر تضعیف‌کننده‌های CNS دپرسیون CNS را افزایش می‌دهند.",
                nursingConsiderations = "داروی پرخطر ضد سایکوز - نیاز به تأیید دو نفره دارد؛ تزریق عضلانی عمیق و با فاصله حداقل 4 ساعت انجام شود. فشار خون و عوارض اکستراپیرامیدال، یبوست، احتباس ادراری و علائم خودکشی پایش شوند. از گرمای شدید و نور خورشید اجتناب شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 103. Trifluridine
            Drug(
                drugName = "تری‌فلوریدین",
                genericNameEn = "Trifluridine",
                tradeNames = "Viroptic/Triherpine",
                pharmClass = "ضد ویروس",
                therapeuticClass = "ضد ویروس",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی 1%، پماد چشمی 2.5 mg",
                indications = "درمان موضعی کراتوکونژکتیویت و کراتیت اولیه یا عودکننده ناشی از HSV نوع 1 و 2؛ برخی کاربردهای دیگر چشمی نیز ذکر شده‌اند ولی سودمندی بالینی آن‌ها ثابت نشده است.",
                adultDoseDisplay = "قطره چشمی در ساعات بیداری: 1 قطره هر 2 ساعت (حداکثر 9 قطره در روز) تا ایجاد اپی‌تلیزاسیون مجدد و سپس کاهش دفعات. درمان بیش از 21 روز توصیه نمی‌شود. نیاز به تأیید پزشک.",
                contraindications = "ایمنی در حاملگی و شیردهی ثابت نشده است",
                precautions = "سندرم خشکی چشم",
                sideEffects = "چشمی: سوزش یا خارش گذرا، تحریک ملتحمه یا قرنیه، فتوفوبیا، ادم پلک و قرنیه، انسداد مجرای اشکی، کراتوپاتی منقوط یا اپی‌تلیال، افزایش فشار داخل چشم و واکنش حساسیتی نادر.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "در مصرف همزمان سایر فرآورده‌های چشمی با داروساز مشورت شود. قطره در یخچال و پماد در دمای مناسب نگهداری شود. لنز تماسی هنگام مصرف نباید در چشم باشد و در صورت تاری دید رانندگی ممنوع است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 9.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 104. Trihexyphenidyl HCl
            Drug(
                drugName = "تری‌هگزی‌فنیدیل",
                genericNameEn = "Trihexyphenidyl Hcl",
                tradeNames = "Aparkane/Aphen/Apo-Trihex/Artane/Noaohexidyl/Tremin/Trihexane/Trihexdyl/Trihexy",
                pharmClass = "آنتی‌کولینرژیک (پاراسمپاتولیتیک)",
                therapeuticClass = "ضد پارکینسون، ضد موسکارینی، ضد اسپاسم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 2 mg و قرص خط‌دار 5 mg",
                indications = "درمان علامتی انواع پارکینسونیسم و پیشگیری یا کنترل اختلالات اکستراپیرامیدال ناشی از دارو.",
                adultDoseDisplay = "در پارکینسونیسم: افزایش تدریجی دوز خوراکی از 1 میلی‌گرم تا رژیم منقسم 5 تا 15 میلی‌گرم در روز؛ برای عوارض اکستراپیرامیدال نیز 5 تا 15 میلی‌گرم روزانه. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه باریک؛ ایمنی در حاملگی، شیردهی و کودکان ثابت نشده است.",
                precautions = "حساسیت مفرط، آترواسکلروز، هیپرتانسیون، بیماری قلبی، اختلال کلیه یا کبد، انسدادهای گوارشی یا ادراری، سالمندان با هیپرتروفی پروستات",
                sideEffects = "CNS: تحریک، گیجی، دلیریوم، تظاهرات سایکوتیک و سرخوشی. قلبی: تاکی‌کاردی، طپش قلب و هیپرتانسیون. خشکی دهان، سرگیجه، تاری دید، میدریاز، فوتوفوبیا، تهوع، بی‌خوابی، یبوست و احتباس ادراری.",
                antidote = "فیزوستیگمین در موارد شدید مسمومیت در کتاب ذکر شده است.",
                drugInteractions = "ممکن است اثر درمانی کلروپرومازین، هالوپریدول و فنوتیازین‌ها کاهش یابد؛ فراهمی زیستی دیگوکسین افزایش می‌یابد؛ MAOIها اثرات دارو را تقویت می‌کنند.",
                nursingConsiderations = "علائم حیاتی، به‌خصوص نبض، فشار داخل چشم و جذب و دفع کنترل شوند. در سالمندان احتمال حساسیت بیشتر به دوز وجود دارد. بیمار از گرمای شدید و فعالیت‌های نیازمند هوشیاری پرهیز کند.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = null,
                maxSafeDose = 15.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 105. Trimethaphan Camsylate
            Drug(
                drugName = "تری‌متافان",
                genericNameEn = "Trimethaphan Camsylate",
                tradeNames = "Arfonad",
                pharmClass = "مسدودکننده گانگلیونی",
                therapeuticClass = "وازودیلاتور غیرنیترانه، ضد هیپرتانسیون",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 500 mg/10 mL",
                indications = "ایجاد هیپوتانسیون کنترل‌شده در برخی جراحی‌ها و درمان کوتاه‌مدت بحران‌های هیپرتانسیو همراه ادم ریوی.",
                adultDoseDisplay = "برای هیپوتانسیون کنترل‌شده و بحران هیپرتانسیو: انفوزیون وریدی پس از رقیق‌سازی (1 mg/mL) با سرعت اولیه 0.5 تا 1 mg/min و تیتر کردن بر اساس فشار خون. نیاز به تأیید پزشک.",
                contraindications = "آنمی، هیپوولمی، شوک، آسفیکسی، نارسایی تنفسی، گلوکوم، حاملگی",
                precautions = "سابقه آلرژی، سالمندان و ناتوانان، کودکان، بیماری قلبی، آترواسکلروز، بیماری کبدی یا کلیوی، بیماری دژنراتیو CNS، بیماری آدیسون، دیابت و مصرف همزمان استروئیدها، ضد هیپرتانسیون‌ها، بیهوش‌کننده‌ها و مدرها",
                sideEffects = "GI: تهوع، استفراغ، بی‌اشتهایی. CV: تاکی‌کاردی یا برادی‌کاردی، هیپوتانسیون وضعیتی و آنژین. حساسیت: کهیر و خارش. اثرات آنتی‌کولینرژیک مانند آتونی مثانه و دستگاه گوارش، سیکلوپلژی، میدریاز و خشکی دهان. در دوزهای زیاد تضعیف یا ایست تنفسی.",
                antidote = "ندارد (فنیل‌افرین در کلاپس شدید عروقی)",
                drugInteractions = "مدرها، بیهوش‌کننده‌ها و پروکائین‌آمید اثرات هیپوتانسیون را افزایش می‌دهند.",
                nursingConsiderations = "داروی بسیار پرخطر ICU - نیاز به تأیید دو نفره دارد؛ انفوزیون حتماً با پمپ انجام شود. بیمار باید پیوسته تحت نظر باشد و فشار خون در فواصل کوتاه تا تثبیت و سپس هر چند دقیقه کنترل شود. نبض، تنفس و وضعیت مثانه و جذب و دفع نیز پایش شوند.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 106. Trimipramine Mesilate
            Drug(
                drugName = "تری‌میپرامین",
                genericNameEn = "Trimipramine Mesilate",
                tradeNames = "Surmontil",
                pharmClass = "آمین ثالثیه صناعی",
                therapeuticClass = "ضد افسردگی سه‌حلقه‌ای",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 25 mg، قرص پوشش‌دار 100 mg، قطره 4%",
                indications = "درمان افسردگی؛ به‌ویژه افسردگی همراه اضطراب و آشفتگی خواب، با موارد مصرف مشابه ایمی‌پرامین.",
                adultDoseDisplay = "در افسردگی: دوز خوراکی منقسم شروع 75 میلی‌گرم در روز و با افزایش تدریجی تا حداکثر 200 تا 300 میلی‌گرم در روز. نیاز به تأیید پزشک.",
                contraindications = "هیپرتروفی پروستات، دوره بهبودی پس از انفارکتوس میوکارد؛ ایمنی در حاملگی و شیردهی ثابت نشده است.",
                precautions = "اسکیزوفرنی، الکتروشوک‌درمانی، تمایل به خودکشی، بیماری قلبی‌عروقی، کبدی، تیروئیدی و کلیوی",
                sideEffects = "CNS: حملات ناگهانی، ترمور، اغتشاش شعور، تسکین و تاری دید. GI: خشکی دهان، یبوست و ایلئوس فلجی. CV: تاکی‌کاردی و هیپوتانسیون وضعیتی. همچنین احتباس ادراری، حساسیت نوری و تعریق.",
                antidote = "ندارد",
                drugInteractions = "تضعیف‌کننده‌های CNS و الکل دپرسیون CNS را تشدید می‌کنند. مهارکننده‌های MAO می‌توانند واکنش‌های شدید ایجاد کنند؛ متیل‌فنیدات سطوح پلاسمایی TCAها را افزایش می‌دهد؛ داروهای تیروئیدی ممکن است احتمال آریتمی را بالا ببرند؛ سایمتیدین سطح TCAها را افزایش می‌دهد.",
                nursingConsiderations = "برای کاهش ناراحتی معده همراه غذا مصرف شود. فشار خون و نبض پایش شوند و خطر خودکشی با کنترل مصرف دارو در نظر گرفته شود. یبوست و احتباس ادرار به‌ویژه در سالمندان پایش شود.",
                calculationMethod = "fixed",
                doseValue = 75.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 107. Triple Sulfa (Vaginal)
            Drug(
                drugName = "سولفات تریپل",
                genericNameEn = "Triple Sulfat (Vaginal)",
                tradeNames = "Daytosult/Femquard/Yune-sult/Sulfa-gua",
                pharmClass = "سولفونامید",
                therapeuticClass = "آنتی‌بیوتیک واژینال، سولفونامید",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کرم واژینال و قرص واژینال؛ حاوی ترکیبات سولفات با غلظت‌های ذکر‌شده در کتاب",
                indications = "درمان التهاب ولوواژینال ناشی از Candida albicans، Trichomonas vaginalis و Gardnerella vaginalis.",
                adultDoseDisplay = "کرم واژینال با اپلیکاتور دو بار در روز برای چند روز و سپس کاهش مقدار؛ قرص واژینال دو بار در روز برای حدود 10 روز، طبق رژیم کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به سولفونامیدها",
                precautions = "در بارداری پیش از استفاده از اپلیکاتور با پزشک مشورت شود.",
                sideEffects = "خارش، سوزش، راش، قرمزی و تورم",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "دوره درمان کامل شود حتی اگر قاعدگی شروع شود. در صورت عدم بهبود پس از چند روز یا برای پیشگیری از عود، ارزیابی پزشکی و رعایت اصول بهداشتی توصیه شده است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 108. Tropicamide
            Drug(
                drugName = "تروپیکامید",
                genericNameEn = "Tropicamide",
                tradeNames = "Tropicacyl/Mydriacyl",
                pharmClass = "مدریاتیک",
                therapeuticClass = "میدریاتیک، سیکلوپلژیک",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.5% و 1%",
                indications = "ایجاد میدریاز و سیکلوپلژی برای اقدامات تشخیصی چشم و معاینه ته چشم.",
                adultDoseDisplay = "یک تا دو قطره از محلول 0.5% یا 1% در هر چشم؛ در برخی معاینات پس از فاصله زمانی مشخص تکرار می‌شود. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه بسته شناخته‌شده یا مشکوک؛ ایمنی در حاملگی ثابت نشده است.",
                precautions = "اطفال، کودکان با آسیب مغزی یا فلج اسپاستیک، سندرم داون",
                sideEffects = "CNS: واکنش‌های سایکوتیک، اختلال رفتاری در کودکان، خواب‌آلودگی، ضعف و سردرد. CV: تاکی‌کاردی. Eye: سوزش یا گزش گذرا، فوتوفوبیا، تاری دید و افزایش جزئی فشار داخل چشم. همچنین تعریق، برافروختگی و واکنش آلرژیک.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "برای کاهش جذب سیستمیک هنگام چکاندن قطره و 1 تا 2 دقیقه پس از آن روی کیسه اشکی فشار وارد شود. ضربان قلب پایش و شروع تاکی‌کاردی گزارش شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // --- BATCH 7 DRUGS FROM GENERIC REFERENCE (U, V, W, Y, Z SERIES) ---
            // 109. Urokinase
            Drug(
                drugName = "اوروکیناز",
                genericNameEn = "Urokinase",
                tradeNames = "Opencath/Abbokinase",
                pharmClass = "آنزیم ترومبولیتیک",
                therapeuticClass = "آنزیم ترومبولیتیک",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "ویال تزریقی 75,000 IU و 250,000 IU",
                indications = "حل آمبولی حاد و بزرگ ریوی و محیطی، باز کردن کاتترهای وریدی مسدود، MI حاد، انسداد عروق شبکیه و برخی وضعیت‌های ترومبوآمبولیک.",
                adultDoseDisplay = "آمبولی ریوی: دوز لودینگ 4400 IU/kg وریدی در 10 دقیقه، سپس 4400 IU/kg/hr برای 12 ساعت؛ باز کردن کاتتر: 5000 IU در مجرای کاتتر. نیاز به تأیید پزشک.",
                contraindications = "خونریزی فعال داخلی، سابقه CVA اخیر، جراحی داخل جمجمه/نخاعی اخیر، حاملگی و شیردهی",
                precautions = "پایش دقیق خطر خونریزی شدید، بررسی زمان ترومبین و فیبرینوژن",
                sideEffects = "CNS: تب، همی‌پلژی. GI: تهوع و استفراغ. CV: آریتمی، تاکی‌کاردی، هیپوتانسیون و هیپرتانسیون. Hem: خونریزی شدید. Resp: برونکواسپاسم.",
                antidote = "آمینوکاپروئیک اسید یا اسید ترانکسامیک، کریوپرسیپیتات و FFP",
                drugInteractions = "آمینوکاپروئیک اسید ممکن است اثر دارو را مهار کند. مصرف همزمان با ضدانعقادها خطر خونریزی را افزایش می‌دهد.",
                nursingConsiderations = "داروی ترومبولیتیک بسیار پرخطر - نیاز به تأیید دو نفره دارد؛ بلافاصله پیش از مصرف بدون تکان شدید حل شود؛ EKG، فشار خون و علائم خونریزی مغزی و گوارشی به دقت پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 4400.0,
                concentrationMgMl = null,
                maxSafeDose = 300000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 110. Ursodeoxycholic Acid
            Drug(
                drugName = "اسید اورسودزوکسی‌کولیک",
                genericNameEn = "Acid Ursodeoxycholic",
                tradeNames = "Actigall/UDCA/Urso/Ursodiol/Ursofalk",
                pharmClass = "نمک صفراوی",
                therapeuticClass = "حل‌کننده سنگ صفراوی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "کپسول 300 mg، قرص 250 mg",
                indications = "حل برخی سنگ‌های کلسترولی غیرکلسیفیه، پیشگیری از سنگ صفراوی هنگام کاهش سریع وزن و درمان سیروز صفراوی اولیه.",
                adultDoseDisplay = "سنگ صفراوی: 8 تا 10 mg/kg/day خوراکی در 2 یا 3 دوز منقسم؛ سیروز صفراوی اولیه: 13 تا 15 mg/kg/day. نیاز به تأیید پزشک.",
                contraindications = "سنگ‌های کلسترولی کلسیفیه، سنگ‌های رادیولوسنت یا رنگدانه‌ای، کوله‌سیستیت حاد، کلانژیت، انسداد صفراوی، پانکراتیت ناشی از سنگ، فیستول معدی-روده‌ای-صفراوی و برخی بیماری‌های شدید کبدی",
                precautions = "شیردهی؛ ایمنی مصرف بیش از 24 ماه شناخته نشده است.",
                sideEffects = "CNS: سردرد، خستگی، اضطراب، افسردگی و اختلال خواب. GI: تهوع، استفراغ، سوءهاضمه، طعم فلزی، درد شکمی، نفخ، اسهال و یبوست. پوستی: خارش، راش، کهیر و خشکی پوست. همچنین درد پشت، مفاصل و عضلات، سرفه و رینیت.",
                antidote = "ندارد",
                drugInteractions = "آنتی‌اسیدهای آلومینیومی، کلستیرامین و کلستیپول جذب را کاهش می‌دهند؛ کلوفیبرات و ضدبارداری‌های خوراکی/استروژن اثر را کاهش می‌دهند.",
                nursingConsiderations = "دور از نور، حرارت و رطوبت نگهداری شود و بهتر است همراه غذا مصرف شود. درد شدید شکمی و تهوع/استفراغ شدید گزارش شود. سونوگرافی و تست‌های کبدی دوره‌ای انجام شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 111. Sodium Valproate
            Drug(
                drugName = "والپرات سدیم",
                genericNameEn = "sodium Valproate",
                tradeNames = "Depacon/Depakene/Depakote",
                pharmClass = "مشتق اسید کربوکسیلیک",
                therapeuticClass = "ضدتشنج، تثبیت‌کننده خلق، ضد میگرن",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 200 mg، قرص آهسته‌رهش 500 mg، شربت 40 mg/mL، ویال تزریقی 100 mg/mL",
                indications = "پیشگیری از میگرن، درمان مانیا و دوقطبی، درمان انواع تشنج‌های ابسانس، تونیک-کلونیک و میوکلونیک.",
                adultDoseDisplay = "تشنج: شروع با 10 تا 15 mg/kg/day خوراکی یا وریدی منقسم، افزایش هفتگی تا دوز نگهدارنده (حداکثر 60 mg/kg/day)؛ مانیا: 750 تا 1500 mg/day. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، بیماری فعال کبدی شدید، اختلالات چرخه اوره، پورفیری، بارداری (به‌ویژه در میگرن)",
                precautions = "سابقه اختلال کبدی، کودکان زیر 2 سال، اختلالات انعقادی",
                sideEffects = "CNS: فراموشی، ضعف، آتاکسی، دپرسیون، گیجی، سردرد، بی‌خوابی، لرزش دست و خواب‌آلودگی. GI: درد شکمی، بی‌اشتهایی، یبوست، اسهال، پانکراتیت حاد. Hep: سمیت شدید کبدی کشنده. Hem: سرکوب مغز استخوان و ترومبوسیتوپنی و خونریزی. آلوپسی و تراتوژنیسیتی.",
                antidote = "ال-کارنیتین در مسمومیت کبدی ناشی از والپرات؛ نالوکسان در دپرسیون تنفسی",
                drugInteractions = "با کارباپنم‌ها (مروپنم/ایمی‌پنم) سطح والپرات به شدت افت می‌کند؛ اثر فنوباربیتال، لاموتریژین و ضدانعقادها را افزایش می‌دهد.",
                nursingConsiderations = "داروی پرخطر ضد تشنج - نیاز به تأیید دو نفره دارد؛ برای کاهش تحریک گوارشی با غذا مصرف شود؛ قطع ناگهانی ممنوع است؛ سطح پلاسمایی (هدف 50-100 mcg/mL)، آنزیم‌های کبدی (LFT) و پلاکت‌ها پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 3000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 112. Valsartan
            Drug(
                drugName = "والسارتان",
                genericNameEn = "Valsartan",
                tradeNames = "Diovan",
                pharmClass = "عامل قلبی‌عروقی، آنتاگونیست گیرنده آنژیوتنسین II",
                therapeuticClass = "ضد هیپرتانسیون، درمان نارسایی قلبی",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کپسول/قرص خوراکی 80 و 160 و 320 mg",
                indications = "درمان هیپرتانسیون، درمان نارسایی قلبی (NYHA II-IV) و کاهش مرگ‌ومیر پس از انفارکتوس حاد میوکارد.",
                adultDoseDisplay = "فشار خون: شروع 80 تا 160 میلی‌گرم خوراکی روزانه، حداکثر 320 میلی‌گرم روزانه؛ نارسایی قلبی: 40 میلی‌گرم دو بار در روز تا حداکثر 160 میلی‌گرم دو بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، حاملگی (سه‌ماهه دوم و سوم باعث آسیب جنین می‌شود)، شیردهی، مصرف همزمان با آلیسکیرن در دیابت",
                precautions = "اختلال شدید کلیوی یا کبدی، تنگی دوطرفه شریان کلیوی، کاهش حجم داخل عروقی",
                sideEffects = "CNS: سردرد و سرگیجه و خستگی. GI: اسهال و تهوع. Resp: سرفه (کمتر از ACEIها) و سینوزیت. کلیوی/متابولیک: هیپرکالمی و افزایش کراتینین.",
                antidote = "ندارد",
                drugInteractions = "مکمل‌های پتاسیم و دیورتیک‌های نگهدارنده پتاسیم خطر هیپرکالمی را افزایش می‌دهند؛ NSAIDs اثر کاهنده فشار خون را کاهش داده و خطر آسیب کلیوی را زیاد می‌کنند؛ سمیت لیتیوم افزایش می‌یابد.",
                nursingConsiderations = "فشار خون به‌طور منظم کنترل شود. پیش از شروع درمان کاهش حجم بدن اصلاح شود. در اختلال شدید کلیوی یا کبدی پایش Cr، BUN، پتاسیم سرم و تست‌های کبدی انجام شود.",
                calculationMethod = "fixed",
                doseValue = 80.0,
                concentrationMgMl = null,
                maxSafeDose = 320.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 113. Vancomycin Hydrochloride
            Drug(
                drugName = "وانکومایسین هیدروکلراید",
                genericNameEn = "Hydrochlorid Vancomycin",
                tradeNames = "Vancocin",
                pharmClass = "گلیکوپپتید",
                therapeuticClass = "آنتی‌بیوتیک ضد باکتری‌های گرم مثبت",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال تزریقی 500 mg و 1 g، سوسپانسیون 500 mg/6 mL",
                indications = "درمان عفونت‌های شدید استافیلوکوکی (MRSA)، انتروکوکی، سپسیس، اندوکاردیت و انتروکولیت ناشی از کلستریدیوم دیفیسیل (خوراکی).",
                adultDoseDisplay = "سیستمیک: 15 تا 20 mg/kg وریدی آهسته هر 8 تا 12 ساعت (حداکثر 2000 میلی‌گرم در هر نوبت)؛ انتروکولیت C. difficile: 125 تا 500 میلی‌گرم خوراکی هر 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شدید به وانکومایسین",
                precautions = "اختلال کلیوی یا کبدی، کاهش شنوایی، آلرژی به سایر آنتی‌بیوتیک‌ها و مصرف داروهای نوروتوکسیک، نفروتوکسیک یا اتوتوکسیک",
                sideEffects = "تب، تهوع، هیپوتانسیون، سمیت گوش، سمیت کلیوی، ائوزینوفیلی، نوتروپنی، خس‌خس و تنگی نفس. انفوزیون سریع می‌تواند سندرم مرد قرمز (Red Man Syndrome) و ترومبوفلبیت ایجاد کند.",
                antidote = "ندارد (پایش سطح سرمی و همودیالیز در سطوح سمی)",
                drugInteractions = "همراه آمینوگلیکوزیدها، آمفوتریسین B، کولیستین، سیس‌پلاتین و فوروزماید سمیت کلیوی و شنوایی تشدید می‌شود.",
                nursingConsiderations = "داروی پرخطر آنتی‌بیوتیک - نیاز به تأیید دو نفره دارد؛ هر ویال باید در حداقل 100 تا 250 میلی‌لیتر سرم رقیق شده و طی حداقل 60 دقیقه (یا 10 mg/min) انفوزیون وریدی شود. برای عفونت سیستمیک هرگز خوراکی یا عضلانی تجویز نشود؛ غلظت Trough سرمی، کراتینین و شنوایی مرتباً پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 114. Varicella Virus Vaccine
            Drug(
                drugName = "واکسن ویروس واریسلا",
                genericNameEn = "Varicella virus vaccine, Live",
                tradeNames = "Varivax",
                pharmClass = "واکسن ویروسی زنده ضعیف‌شده",
                therapeuticClass = "واکسن پیشگیری از آبله‌مرغان",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تک‌دوز تزریقی 0.5 mL همراه حلال",
                indications = "پیشگیری از عفونت واریسلا-زوستر (آبله‌مرغان) در کودکان و بزرگسالان واجد شرایط بالای 12 ماه.",
                adultDoseDisplay = "در افراد 13 سال و بالاتر: دو نوبت 0.5 میلی‌لیتر زیرجلدی (SC) با فاصله 4 تا 8 هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به نئومایسین یا ژلاتین، نقایص ایمنی شدید، بارداری (تا 1 ماه پس از واکسیناسیون باید از بارداری پرهیز شود)، بیماری‌های حاد تب‌دار",
                precautions = "سابقه تشنج تب‌دار، دریافت اخیر ایمونوگلوبولین یا فرآورده‌های خونی",
                sideEffects = "تب، سردرد، درد و قرمزی محل تزریق، راش خفیف شبیه آبله‌مرغان (در 1 تا 3 درصد افراد).",
                antidote = "ندارد",
                drugInteractions = "فرآورده‌های خون و ایمونوگلوبولین‌ها تا 5 ماه پس از مصرف اثر واکسن را مهار می‌کنند؛ از مصرف سالیسیلات‌ها (آسپرین) تا 6 هفته پس از واکسیناسیون به دلیل خطر سندرم ری پرهیز شود.",
                nursingConsiderations = "تزریق فقط زیرجلدی در عضله دلتوئید یا قدامی ران؛ از تزریق وریدی یا عضلانی پرهیز شود؛ اپی‌نفرین در دسترس باشد؛ واکسن در فریزر نگهداری و پس از بازسازی حداکثر ظرف 30 دقیقه مصرف گردد.",
                calculationMethod = "fixed",
                doseValue = 0.5,
                concentrationMgMl = null,
                maxSafeDose = 0.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 115. Vasopressin
            Drug(
                drugName = "وازوپرسین",
                genericNameEn = "Vasopressin",
                tradeNames = "Diapid/Pitressin",
                pharmClass = "هورمون هیپوفیز خلفی",
                therapeuticClass = "هورمون آنتی‌دیورتیک، وازوپرسور، هموستاتیک",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 20 units/mL",
                indications = "درمان دیابت بی‌مزه سنترال، شوک سپتیک وازودیلاتوری مقاوم به کاتکول‌آمین‌ها، خونریزی واریس مری و اتساع شکم پس از جراحی.",
                adultDoseDisplay = "شوک سپتیک: انفوزیون وریدی مداوم با دوز ثابت 0.01 تا 0.04 units/min؛ دیابت بی‌مزه: 5 تا 10 واحد عضلانی یا زیرجلدی 2 تا 4 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، بیماری پیشرفته شریان کرونر (CAD)، نفریت مزمن همراه احتباس نیتروژن",
                precautions = "نارسایی قلبی، میگرن، آسم، هیپرتانسیون، ترومبوز عروق محیطی، سالمندان",
                sideEffects = "ایسکمی میوکارد و آنژین، آریتمی، انقباض عروق محیطی و گانگرن، کرامپ شکمی، تهوع، برونکواسپاسم، مسمومیت با آب و هیپوناترمی ناشی از رقیق‌شدگی.",
                antidote = "وازودیلاتورهایی مثل نیتروپروساید یا نیتروگلیسیرین در ایسکمی شدید عروقی",
                drugInteractions = "کاربامازپین و کلوفیبرات اثر آنتی‌دیورتیک را تشدید می‌کنند؛ الکل و لیتیم اثر را کاهش می‌دهند.",
                nursingConsiderations = "داروی وازواکتیو بسیار پرخطر - نیاز به تأیید دو نفره دارد؛ ترجیحاً از طریق ورید مرکزی (CVC) با پمپ انفوزیون تزریق شود؛ نشت دارو باعث نکروز شدید بافتی و گانگرن می‌شود؛ فشار خون، EKG، برون‌ده ادراری، سدیم سرم و پرفیوژن اندام‌ها پیوسته پایش شوند.",
                calculationMethod = "fixed",
                doseValue = 0.03,
                concentrationMgMl = 20.0,
                maxSafeDose = 0.04,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 116. Verapamil Hydrochloride
            Drug(
                drugName = "وراپامیل هیدروکلراید",
                genericNameEn = "Hydrochloride Verapamil",
                tradeNames = "Veramil/Calan/Isoptin",
                pharmClass = "مسدودکننده کانال کلسیم",
                therapeuticClass = "ضد آنژین، ضد هیپرتانسیون، ضد آریتمی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی 5 mg/2 mL، قرص 40 و 80 mg، قرص آهسته‌رهش 240 mg",
                indications = "درمان هیپرتانسیون، پیشگیری از تاکی‌کاردی فوق‌بطنی عودکننده (PSVT)، کنترل ریتم بطنی در فلوتر/فیبریلاسیون دهلیزی و درمان آنژین.",
                adultDoseDisplay = "آریتمی فوق‌بطنی: 2.5 تا 5 میلی‌گرم وریدی آهسته طی 2 دقیقه؛ خوراکی: 80 تا 120 میلی‌گرم 3 بار در روز (حداکثر 480 میلی‌گرم در روز). نیاز به تأیید پزشک.",
                contraindications = "نارسایی شدید بطن چپ، شوک کاردیوژنیک، بلوک AV درجه 2 یا 3، سندرم سینوس بیمار، فلوتر/فیبریلاسیون دهلیزی با مسیر فرعی (WPW)",
                precautions = "اختلال کبدی یا کلیوی و مصرف همزمان بتابلوکرها؛ پایش در مصرف داروهای ضد هیپرتانسیون",
                sideEffects = "CNS: رخوت، گیجی، سردرد. GI: یبوست و تهوع. CV: بلوک AV، برادی‌کاردی، نارسایی قلبی، ادم و هیپوتانسیون. Derm: راش.",
                antidote = "در مسمومیت شدید، کلسیم گلوکونات یا کلسیم کلراید، آتروپین، ایزوپروترنول و انسولین با دوز بالا + دکستروز",
                drugInteractions = "با ضد هیپرتانسیون‌ها خطر هیپوتانسیون وجود دارد؛ با بتابلوکرها خطر نارسایی/آریتمی و برادی‌کاردی شدید افزایش می‌یابد؛ سطح دیگوکسین و کاربامازپین را بالا می‌برد.",
                nursingConsiderations = "داروی پرخطر قلبی - در مصرف وریدی EKG و فشار خون پیوسته پایش شود. در اختلال کبدی/کلیوی یا مصرف بتابلوکر کاهش دوز در نظر گرفته شود. عملکرد کبد و نبض کنترل شوند.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = 2.5,
                maxSafeDose = 480.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 117. Venlafaxine
            Drug(
                drugName = "ونلافاکسین",
                genericNameEn = "Venlafaxin",
                tradeNames = "Effexor/Effexor XR",
                pharmClass = "مهارکننده انتخابی بازجذب سروتونین/نوراپی‌نفرین",
                therapeuticClass = "ضد افسردگی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 25، 37.5، 50 و 100 mg؛ کپسول 37.5، 75 و 150 mg",
                indications = "درمان افسردگی؛ مورد غیررسمی ذکر‌شده در کتاب: اختلال وسواس.",
                adultDoseDisplay = "برای افسردگی: شروع با 37.5 تا 75 میلی‌گرم خوراکی روزانه همراه غذا، افزایش تدریجی تا 150 تا 225 میلی‌گرم در روز (حداکثر 375 mg/day). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، مصرف همزمان با مهارکننده‌های MAO",
                precautions = "اختلال کبدی یا کلیوی، سابقه مانیا، اختلال قلبی، MI اخیر",
                sideEffects = "CNS: سرگیجه، خستگی، سردرد، اضطراب، بی‌خوابی و خواب‌آلودگی. GI: تهوع، استفراغ، یبوست، خشکی دهان. CV: افزایش فشار خون و ضربان و طپش قلب. همچنین تغییرات وزن و اختلال عملکرد جنسی.",
                antidote = "ندارد",
                drugInteractions = "با MAOIها ممنوع است و فاصله زمانی پیش و پس از مصرف لازم است؛ سایمتیدین پاکسازی دارو را کاهش می‌دهد.",
                nursingConsiderations = "همراه غذا مصرف شود. BP و HR و لیپیدها پایش شوند. در درمان طولانی، قطع ناگهانی انجام نشود و در اختلال کبد/کلیه دوز کاهش یابد.",
                calculationMethod = "fixed",
                doseValue = 75.0,
                concentrationMgMl = null,
                maxSafeDose = 375.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 118. Vidarabine Monohydrate
            Drug(
                drugName = "ویدارابین مونوهیدرات",
                genericNameEn = "Monohydrate Vidarabin",
                tradeNames = "Adenine Arabinoside, ARA-A, Vira-A",
                pharmClass = "آنالوگ نوکلئوزید",
                therapeuticClass = "ضد عفونت، ضد ویروس",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "سوسپانسیون تزریقی 1000 mg/5 cc",
                indications = "درمان سیستمیک آنسفالیت، هرپس سیمپلکس و هرپس زوستر در بیماران دارای پاسخ ایمنی سرکوب‌شده.",
                adultDoseDisplay = "برای آنسفالیت هرپس سیمپلکس و هرپس زوستر: 15 mg/kg/day انفوزیون وریدی روزانه در مدت 12 تا 24 ساعت برای 10 روز. نیاز به تأیید پزشک.",
                contraindications = "ایمنی در حاملگی و شیردهی ثابت نشده است.",
                precautions = "اختلال عملکرد کبد و کلیه، استعداد بیش‌بار مایعات یا ادم مغزی",
                sideEffects = "CNS: توهم، سایکوز، سرگیجه، اغتشاش شعور، آتاکسی، ضعف، ترمور و آنسفالوپاتی. GI: بی‌اشتهایی، تهوع، اسهال و استفراغ. Hep: افزایش بیلی‌روبین و AST. Hem: کاهش WBC، Hb، HCT، آنمی، ترومبوسیتوپنی و نوتروپنی.",
                antidote = "ندارد",
                drugInteractions = "آلوپورینول ممکن است احتمال عوارض CNS را افزایش دهد.",
                nursingConsiderations = "انفوزیون با سرعت ثابت انجام و از فیلتر غشایی استفاده شود. به‌علت حلالیت پایین، حجم مایع لازم زیاد است. از فرآورده‌های خونی و مایعات کلوئیدی استفاده نشود و آزمایش‌های هماتولوژیک دوره‌ای انجام شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 200.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 119. Vinblastine Sulfate
            Drug(
                drugName = "وین‌بلاستین سولفات",
                genericNameEn = "sulfate Vinblastine",
                tradeNames = "Velban, Velbe, VLB",
                pharmClass = "آلکالوئید وینکا",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 10 mg؛ محلول تزریقی 1 mg/1 cc",
                indications = "درمان تسکینی بیماری هوچکین، لنفوم غیرهوچکینی، کوریوکارسینوم، لنفوسارکوم، نوروبلاستوما و برخی بدخیمی‌های مقاوم.",
                adultDoseDisplay = "برای ضد نئوپلاسم در بزرگسالان: شروع با 3.7 mg/m² انفوزیون وریدی هفتگی با افزایش تدریجی در صورت تحمل تا حداکثر 18.5 mg/m². نیاز به تأیید پزشک.",
                contraindications = "لکوپنی شدید، عفونت باکتریال، حاملگی، تزریق داخل نخاعی (مرگبار)",
                precautions = "یرقان انسدادی، اختلال کبدی، سابقه نقرس، تماس چشمی، ارتشاح مغز استخوان",
                sideEffects = "CNS: سردرد، تشنج، نوریت محیطی، پارستزی. GI: تهوع، استفراغ، بی‌اشتهایی، فارنژیت، استوماتیت، درد شکم، یبوست و خونریزی. Hem: لکوپنی، ترومبوسیتوپنی، آنمی. نشت: فلبیت، نکروز شدید ناشی از نشت. برونکواسپاسم.",
                antidote = "هیالورونیداز به‌صورت موضعی در نشت دارو و کمپرس گرم",
                drugInteractions = "ممکن است اثر ضدنقرس‌ها کاهش یابد؛ داروهای سرکوب‌کننده مغز استخوان اثر تجمعی دارند؛ واکسن‌های زنده ممکن است تکثیر ویروس و عوارض را افزایش دهند.",
                nursingConsiderations = "داروی شیمی‌درمانی بسیار پرخطر - تزریق داخل نخاعی مرگبار است! محلول وریدی با نرمال‌سالین یا دکستروز 5% طی حدود یک دقیقه تزریق شود. در صورت نشت فوراً انفوزیون قطع و اقدامات موضعی انجام شود؛ شمارش سلول‌های خونی و علائم خونریزی پایش شوند.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 6.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 18.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 120. Vincristine Sulfate
            Drug(
                drugName = "وین‌کریستین سولفات",
                genericNameEn = "sulfat Vincristine",
                tradeNames = "LCR/Oncovin/VCR",
                pharmClass = "آلکالوئید وینکا",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 1 mg و 2 mg",
                indications = "لوسمی لنفوبلاستیک حاد و سایر لوسمی‌ها، بیماری هوچکین، لنفوسارکوم، نوروبلاستوما، تومور ویلمز و برخی سارکوم‌ها و بدخیمی‌ها.",
                adultDoseDisplay = "1.4 mg/m² دوز وریدی هفتگی در بزرگسالان و کودکان (حداکثر دوز در هر نوبت 2 میلی‌گرم). نیاز به تأیید پزشک.",
                contraindications = "یرقان انسدادی، حاملگی، تزریق داخل نخاعی (مرگبار)، بیماری دمیلینه‌کننده عصبی",
                precautions = "لکوپنی، بیماری قلبی یا عصبی‌عضلانی، هیپرتانسیون، عفونت و مصرف داروهای نوروتوکسیک",
                sideEffects = "CNS: نوروپاتی محیطی، درد نوروتیک، پارستزی، افتادگی مچ، آتاکسی، پتوز و دوبینی. GI: تهوع، استفراغ، کرامپ شکمی، استوماتیت، یبوست شدید و ایلئوس. همچنین سمیت کبدی، فلبیت، آلوپسی، احتباس ادراری، برونکواسپاسم و اختلالات الکترولیتی.",
                antidote = "هیالورونیداز موضعی و کمپرس گرم در نشت؛ لکوورین و کلسیم در مسمومیت",
                drugInteractions = "آسپاراژیناز ممکن است تجمع وین‌کریستین را افزایش دهد؛ دیگوکسین ممکن است سطح خود را کاهش دهد؛ متوترکسات ممکن است اثر درمانی بیشتری نشان دهد.",
                nursingConsiderations = "داروی شیمی‌درمانی فوق‌العاده پرخطر - برچسب 'فقط تزریق وریدی، تزریق داخل نخاعی کشنده است' الزامی است؛ در نشت انفوزیون قطع و هیالورونیداز موضعی و گرمای ملایم استفاده شود. علائم نوروپاتی، لکوسیت‌ها و عملکرد روده پایش شوند.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 1.4,
                concentrationMgMl = 1.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 121. Vindesine Sulfate
            Drug(
                drugName = "ویندزین سولفات",
                genericNameEn = "sulfate Vindesine",
                tradeNames = "Enison/Eldisine",
                pharmClass = "آلکالوئید وینکا",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 5 mg",
                indications = "لوسمی لنفوبلاستیک حاد کودکان مقاوم، سرطان پستان، ملانوم بدخیم، لنفوسارکوم و برخی سرطان‌های ریه.",
                adultDoseDisplay = "3 تا 4 mg/m² رژیم وریدی بر اساس سطح بدن در فواصل هفتگی یا چندروزه. نیاز به تأیید پزشک.",
                contraindications = "عفونت باکتریال، لکوپنی شدید، تزریق داخل نخاعی (مرگبار)",
                precautions = "یرقان انسدادی، اختلال کبدی، سابقه نقرس",
                sideEffects = "CNS: پارستزی، ضعف عضلانی و کاهش رفلکس عمقی. GI: تهوع، استفراغ، یبوست و کرامپ شکمی. Hem: سرکوب مغز استخوان، لکوپنی، ترومبوسیتوپنی. موضعی: فلبیت و نکروز ناشی از نشت. همچنین درد فک، تب، آلوپسی و برونکواسپاسم.",
                antidote = "هیالورونیداز موضعی و گرمای ملایم در نشت دارو",
                drugInteractions = "مصرف همزمان با سایر داروهای سرکوب‌کننده مغز استخوان سمیت را تشدید می‌کند.",
                nursingConsiderations = "داروی شیمی‌درمانی بسیار پرخطر - تزریق داخل نخاعی کشنده است؛ محلول با دکستروز 5% یا نرمال‌سالین رقیق و طی 1 تا 3 دقیقه تزریق وریدی شود. در نشت تزریق فوراً قطع شود؛ شمارش گرانولوسیت‌ها پایش شود.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 3.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 122. Vitamin A Ophthalmic
            Drug(
                drugName = "ویتامین A (افتالمیک)",
                genericNameEn = "Vitamin A(Ophtalmic)",
                tradeNames = "A-Ocuite",
                pharmClass = "ویتامین محلول در چربی",
                therapeuticClass = "ویتامین",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "پماد چشمی حاوی رتینیل پالمیتات 250 IU/g",
                indications = "درمان عوارض کمبود ویتامین A مانند گزروفتالمی، خشکی اطراف ملتحمه، کراتومالاسی، اولسر قرنیه، بلفاریت و شب‌کوری.",
                adultDoseDisplay = "حدود 1 سانتی‌متر پماد چشمی 2 تا 3 بار در روز روی چشم استفاده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده",
                precautions = "تاری دید موقتی",
                sideEffects = "سوزش موضعی خفیف",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "از تماس نوک تیوپ با چشم خودداری شود؛ پس از استفاده تا رفع تاری دید از رانندگی پرهیز شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 123. Vitamin A (Retinol)
            Drug(
                drugName = "ویتامین A (رتینول)",
                genericNameEn = "Vitamin A(Retinol)",
                tradeNames = "Aquasol A/Del-Vi-A",
                pharmClass = "ویتامین محلول در چربی",
                therapeuticClass = "ویتامین A",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "کپسول/قرص جویدنی 2500 IU، کپسول/قرص 50000 IU، قطره 50000 IU/mL، محلول تزریقی 50000 IU/mL",
                indications = "درمان و پیشگیری کمبود ویتامین A، مکمل در افزایش نیاز، درمان جایگزینی برخی اختلالات سوءجذب و برخی بیماری‌های پوستی.",
                adultDoseDisplay = "برای کمبود شدید: 50,000 تا 100,000 IU خوراکی یا عضلانی برای 3 روز، سپس 50,000 IU روزانه برای 2 هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، هایپرویتامینوز A، دوزهای بالا در بارداری",
                precautions = "زنان مصرف‌کننده ضدبارداری خوراکی، دوزهای بالا در مادران شیرده",
                sideEffects = "CNS: تحریک‌پذیری، سردرد، افزایش فشار داخل جمجمه، لتارژی و بی‌اشتهایی. Skeletal: اختلال رشد و درد استخوان. Skin: خشکی و ترک پوست، خارش، آلوپسی و شکنندگی ناخن. همچنین هیپرکلسمی، یرقان، لکوپنی، آنمی و واکنش آنافیلاکتیک.",
                antidote = "ندارد",
                drugInteractions = "روغن معدنی و کلستیرامین جذب ویتامین A را کاهش می‌دهند.",
                nursingConsiderations = "در ظروف مقاوم به نور نگهداری شود. در صورت ناراحتی گوارشی همراه غذا یا شیر مصرف شود و از خوددرمانی با ویتامین A پرهیز گردد.",
                calculationMethod = "fixed",
                doseValue = 50000.0,
                concentrationMgMl = 50000.0,
                maxSafeDose = 100000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 124. Vitamin A+D (Oral)
            Drug(
                drugName = "ویتامین آ-د",
                genericNameEn = "D+A Vitamin",
                tradeNames = "A+D Drops",
                pharmClass = "ویتامین‌های محلول در چربی",
                therapeuticClass = "التیام‌بخش موضعی و مکمل",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قطره حاوی Vitamin A palmitate 1500 IU/mL و Vitamin D 400 IU/mL",
                indications = "مکمل ویتامینی در رژیم غذایی شیرخواران و کودکان.",
                adultDoseDisplay = "شیرخواران و کودکان: روزانه 1 میلی‌لیتر (25 قطره) خوراکی. نیاز به تأیید پزشک.",
                contraindications = "هایپرویتامینوز A یا D، هایپرکلسمی",
                sideEffects = "در مسمومیت: اسهال، استفراغ، تهوع، بی‌اشتهایی یا خواب‌آلودگی.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "در صورت بروز اسهال، استفراغ، تهوع، بی‌اشتهایی یا خواب‌آلودگی گزارش به پزشک توصیه شده است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 125. Vitamin A+D (Topical)
            Drug(
                drugName = "ویتامین آ + د (توپیکال)",
                genericNameEn = "Topical (D+A Vitamin)",
                tradeNames = "A+D Ointment",
                pharmClass = "ویتامین‌های محلول در چربی",
                therapeuticClass = "التیام‌بخش موضعی",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "پماد موضعی Vitamin A 850 IU/g و Vitamin D 851 IU/g",
                indications = "تسکین درد سوختگی‌های خفیف و تحریکات پوستی خفیف، از جمله ادرارسوختگی و تحریک ناشی از ترشحات ایلئوستومی و کلوستومی.",
                adultDoseDisplay = "به مقدار مورد نیاز روی موضع تمیز مالیده می‌شود و در صورت لزوم می‌توان پانسمان کرد. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به اجزای فرآورده",
                sideEffects = "تحریک موضعی بسیار نادر",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "فقط برای استعمال خارجی است؛ از تماس با چشم جلوگیری شود و پس از شستشو و خشک‌کردن موضع استفاده گردد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 126. Vitamin E
            Drug(
                drugName = "ویتامین E",
                genericNameEn = "Vitamin E",
                tradeNames = "Aquasol E, CEN-E, ferol, Gordo-Vite E, Tocopherol, Vita-Pluse E",
                pharmClass = "ویتامین محلول در چربی",
                therapeuticClass = "ویتامین",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص پوشش‌دار 100 IU، تزریقی 100 IU، قطره خوراکی 5 IU/قطره، کپسول 400 IU",
                indications = "درمان و پیشگیری کمبود ویتامین E، برخی کم‌خونی‌های همولیتیک نوزادان نارس، برخی اختلالات غشای اریتروسیت و مکمل در سوءجذب؛ همچنین استعمال موضعی در پوست خشک.",
                adultDoseDisplay = "برای کمبود و پیشگیری: 100 تا 400 IU خوراکی یا عضلانی روزانه همراه غذا. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف شناخته‌شده‌ای ندارد.",
                precautions = "بیماری کبدی یا کیسه صفرا، مصرف همزمان با وارفارین",
                sideEffects = "در مصرف بیش از حد یا طولانی: ضعف عضلانی، تاری دید، سردرد، اسهال، تهوع، خستگی، کرامپ شکمی، اختلال فعالیت غدد جنسی، افزایش CK، کراتینوری، آبسه استریل، ترومبوفلبیت و درماتیت.",
                antidote = "ندارد",
                drugInteractions = "روغن معدنی و کلستیرامین جذب را کاهش می‌دهند؛ فعالیت ضدانعقادی وارفارین افزایش می‌یابد.",
                nursingConsiderations = "در ظروف بسته و دور از نور نگهداری شود. در صورت ناراحتی گوارشی همراه غذا یا شیر مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 400.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 127. Vitamin K (Phytonadione)
            Drug(
                drugName = "ویتامین K (فیتونادیون)",
                genericNameEn = "Vitamin K, (Phytonadione)",
                tradeNames = "Aqua mephyton, konakion, mephyton, phylloquinone",
                pharmClass = "ویتامین محلول در چربی",
                therapeuticClass = "ویتامین صناعی، آنتیدوت",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 10 mg، تزریقی 1 mg/0.5 cc، محلول تزریقی 10 mg/1 cc",
                indications = "آنتیدوت مصرف بیش از حد ضدانعقادهای کومارینی و اینداندیون؛ درمان هیپوپروترومبینمی ناشی از برخی داروها یا کمبود ویتامین K؛ پروفیلاکسی و درمان بیماری هموراژیک نوزادان.",
                adultDoseDisplay = "برگشت اثر وارفارین: 1 تا 10 میلی‌گرم خوراکی یا وریدی آهسته؛ نوزادان: 0.5 تا 1 میلی‌گرم عضلانی. نیاز به تأیید پزشک.",
                contraindications = "بیماری شدید کبد، حاملگی طبق متن کتاب",
                precautions = "نوزادان نارس، تزریق وریدی سریع",
                sideEffects = "ناراحتی معده و سردرد خوراکی؛ پس از تزریق سریع وریدی واکنش شبه‌آنافیلاکسی، برافروختگی، کرامپ، تب، لرز، برونکواسپاسم، دیس‌پنه، شوک و ایست قلبی/تنفسی. محل تزریق: درد و هماتوم. در نوزادان دوز بالا می‌تواند همولیز و کرنیکتروس ایجاد کند.",
                antidote = "ندارد",
                drugInteractions = "اثر وارفارین را خنثی می‌کند؛ کلیستیرامین و روغن معدنی جذب خوراکی را کاهش می‌دهند.",
                nursingConsiderations = "داروی پرخطر آنتیدوت - از نور محافظت شود. انفوزیون وریدی پس از رقیق‌سازی و با سرعت بسیار آهسته (<1 mg/min) انجام شود. بیمار هنگام تزریق وریدی تحت پایش مداوم باشد و خطر تشکیل لخته پس از برگشت اثر ضدانعقادی در نظر گرفته شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 25.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 128. Sodium Warfarin
            Drug(
                drugName = "وارفارین سدیم",
                genericNameEn = "Sodium Warfarin",
                tradeNames = "coufarin/coumadin sodium/pan warfin/warilone/warnerin",
                pharmClass = "مشتق کومارین",
                therapeuticClass = "ضدانعقاد خوراکی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 2.5 mg و 5 mg",
                indications = "پروفیلاکسی و درمان ترومبوز ورید عمقی و آمبولی ریوی، فیبریلاسیون دهلیزی همراه آمبولیزاسیون، کمک در انسداد کرونر و حملات گذرای ایسکمیک، و پیشگیری در بیماران با دریچه مصنوعی.",
                adultDoseDisplay = "شروع 2.5 تا 5 میلی‌گرم خوراکی روزانه، تنظیم دوز روزانه بر اساس شاخص INR (هدف 2-3 یا 2.5-3.5 در دریچه مکانیکی). نیاز به تأیید پزشک.",
                contraindications = "تمایلات هموراژیک، کمبود ویتامین C یا K، هموفیلی، خونریزی فعال، اولسر پپتیک فعال، برخی بیماری‌های کبد/کلیه، حاملگی و برخی وضعیت‌های جراحی یا خونریزی‌دهنده ذکر‌شده در کتاب",
                precautions = "الکلیسم، سالمندان، بیماری‌های کبدی/کلیوی، CHF، سوءتغذیه، کمبود ویتامین K، هیپوتیروئیدیسم و بسیاری شرایط دیگر ذکر‌شده",
                sideEffects = "خونریزی عمده یا خفیف در هر بافت، تهوع، استفراغ، کرامپ شکمی، اسهال، استوماتیت، واکنش‌های حساسیتی، هپاتیت، یرقان و ریزش موقت مو؛ در مصرف طولانی و دوزهای بالا درد استخوان و استئوپوروز.",
                antidote = "ویتامین K (فیتونادیون)، کنسانتره کمپلکس پروترومبین (PCC) و FFP",
                drugInteractions = "داروهای متعدد مانند استامینوفن در مصرف طولانی، آمیودارون، برخی آنتی‌بیوتیک‌ها، فلوکستین و هپارین می‌توانند PT یا خطر خونریزی را افزایش دهند.",
                nursingConsiderations = "داروی بسیار پرخطر ضدانعقاد - نیاز به تأیید دو نفره دارد؛ PT/INR قبل از شروع و تا تثبیت دوز به‌صورت دوره‌ای پایش شود. سابقه دقیق دارویی گرفته شود. همه فرآورده‌ها از نور و رطوبت محافظت شوند و هر علامت خونریزی فوراً گزارش شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 10.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 129. Yellow Fever Vaccine
            Drug(
                drugName = "واکسن یلوفیور",
                genericNameEn = "Yellow Fever Vaccine,live",
                tradeNames = "YF-Vax/Stamaril",
                pharmClass = "واکسن",
                therapeuticClass = "واکسن ویروسی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "فرم تزریقی 0.5 mL",
                indications = "ایمن‌سازی اولیه علیه تب زرد در بزرگسالان و کودکان واجد شرایط بالای 9 ماه.",
                adultDoseDisplay = "ایمن‌سازی اولیه با تک‌دوز 0.5 میلی‌لیتر زیرجلدی و بوستر هر 10 سال طبق متن کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به تخم‌مرغ، برخی سرطان‌ها یا کمبود گاماگلوبولین، حاملگی و شیرخواران کمتر از 6 ماه مگر در مناطق پرخطر",
                precautions = "افراد بالای 60 سال، نقص ایمنی",
                sideEffects = "CNS: تب، سردرد و ضعف. MS: درد عضلانی. Derm: درد محل تزریق.",
                antidote = "ندارد",
                drugInteractions = "فرآورده‌های خون و برخی واکسن‌های زنده می‌توانند پاسخ ایمنی را مختل کنند.",
                nursingConsiderations = "تزریق فقط زیرجلدی؛ اپی‌نفرین برای واکنش‌های آلرژیک در دسترس باشد. فاصله با سایر واکسن‌های ویروسی زنده رعایت شود و واکسن آماده‌شده طبق دستور سازنده در زمان مقرر مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 0.5,
                concentrationMgMl = null,
                maxSafeDose = 0.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 130. Yohimbine HCl
            Drug(
                drugName = "یوهیمبین",
                genericNameEn = "Yohimbine HCL",
                tradeNames = "Aphrodyne HCL / Corynine HCL",
                pharmClass = "مددکننده/مهارکننده گیرنده‌های آلفا-2 آدرنرژیک",
                therapeuticClass = "درمان ناتوانی جنسی",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص 2 mg، کپسول 5.4 mg",
                indications = "درمان ناتوانی نعوظ مردان بالغ.",
                adultDoseDisplay = "5.4 میلی‌گرم خوراکی سه بار در روز، حداکثر دوره درمانی 10 هفته. نیاز به تأیید پزشک.",
                contraindications = "بیماری کلیوی، حساسیت، مصرف در زنان، حاملگی، کودکان، سالمندان، برخی بیماری‌های قلبی و کلیوی، سابقه زخم معده/اثنی‌عشر و مصرف همزمان برخی ضدافسردگی‌ها",
                precautions = "اضطراب، بیماری قلبی",
                sideEffects = "CNS: افزایش فشار خون، افزایش ضربان، تحریک‌پذیری، عصبانیت و رعشه. همچنین تهوع، استفراغ، تعریق، سرگیجه، سردرد و برافروختگی.",
                antidote = "کلونیدین در افزایش فشار خون",
                drugInteractions = "مصرف همزمان با ضدافسردگی‌ها توصیه نشده است.",
                nursingConsiderations = "در کودکان و زنان منع مصرف طبق کتاب ذکر شده است و در سالمندان و بیماران قلبی/کلیوی احتیاط لازم است؛ فشار خون و نبض پایش شوند.",
                calculationMethod = "fixed",
                doseValue = 5.4,
                concentrationMgMl = null,
                maxSafeDose = 16.2,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 131. Zafirlukast
            Drug(
                drugName = "زافیرلوکاست",
                genericNameEn = "Zafirlukast",
                tradeNames = "Accolole/Accolate",
                pharmClass = "آنتاگونیست گیرنده لکوترین",
                therapeuticClass = "ضد آسم",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 20 mg",
                indications = "پیشگیری و درمان طولانی‌مدت آسم و پیشگیری از رینیت آلرژیک فصلی.",
                adultDoseDisplay = "برای آسم: 20 میلی‌گرم خوراکی دو بار در روز با معده خالی (دور از غذا). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، نارسایی شدید کبدی",
                precautions = "سالمندان و اختلالات کبدی، نباید در حمله حاد آسم استفاده شود",
                sideEffects = "CNS: ضعف، گیجی، تب و سردرد. GI: درد شکمی، اسهال، سوءهاضمه، تهوع و استفراغ. MS: درد کمر و عضلات. افزایش آنزیم‌های کبدی.",
                antidote = "ندارد",
                drugInteractions = "آسپرین ممکن است سطح دارو را افزایش دهد؛ اریترومایسین و تئوفیلین ممکن است سطح آن را کاهش دهند؛ اثر وارفارین افزایش می‌یابد.",
                nursingConsiderations = "برای درمان برونکواسپاسم حاد مناسب نیست. بیمار باید درباره ادامه مصرف برای کنترل طولانی‌مدت آسم و مصرف با معده خالی آموزش ببیند.",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 132. Zidovudine (AZT)
            Drug(
                drugName = "زیدوودین",
                genericNameEn = "Zidovudine (Azidothymidine, AZT)",
                tradeNames = "Retrovir",
                pharmClass = "آنالوگ تیمیدین، مهارکننده NRTI",
                therapeuticClass = "ضد ویروس، ضد رتروویروس HIV",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "کپسول 100 و 250 mg، قرص 300 mg",
                indications = "درمان عفونت HIV در مراحل مختلف بر اساس شمارش CD4 و وضعیت بالینی؛ همچنین برخی کاربردهای پیشگیری پس از تماس ذکر شده است.",
                adultDoseDisplay = "عفونت HIV: 300 میلی‌گرم خوراکی دو بار در روز (یا 200 میلی‌گرم 3 بار در روز). نیاز به تأیید پزشک.",
                contraindications = "واکنش آلرژیک تهدیدکننده زندگی به اجزای دارو، آنمی شدید یا نوتروپنی شدید",
                precautions = "اختلال عملکرد کلیه و کبد، تضعیف مغز استخوان",
                sideEffects = "CNS: بی‌خوابی، سردرد، سرگیجه، اغتشاش شعور، پارستزی و اضطراب. GI: تهوع، استفراغ، اسهال، بی‌اشتهایی و درد گوارش. Hem: سرکوب مغز استخوان، گرانولوسیتوپنی و آنمی. همچنین تعریق، راش، تب، دیس‌پنه و درد عضلانی.",
                antidote = "ندارد",
                drugInteractions = "استامینوفن سرکوب مغز استخوان را افزایش می‌دهد؛ آمفوتریسین B و برخی داروهای شیمی‌درمانی خطر سمیت را افزایش می‌دهند؛ پروبنسید دفع و سطح سرمی را افزایش می‌دهد.",
                nursingConsiderations = "داروی پرخطر ضدویروس - CBC و CD4/Hb/گرانولوسیت‌ها به‌صورت دوره‌ای پایش شوند. در بروز آنمی شدید یا کاهش شدید گرانولوسیت‌ها ممکن است قطع موقت درمان لازم شود.",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 600.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 133. Zinc Oxide
            Drug(
                drugName = "زینک اکسید",
                genericNameEn = "Zinc oxide",
                tradeNames = "Desitine/Dermit",
                pharmClass = "اکسید روی",
                therapeuticClass = "محافظ و ضدعفونی‌کننده پوست",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "پماد موضعی 20%",
                indications = "درمان و محافظت پوست در سوختگی‌های خفیف، اگزما، زخم‌ها، خراشیدگی، آکنه، پسوریازیس، ادرارسوختگی و گزش حشرات.",
                adultDoseDisplay = "به‌حسب نیاز، چند بار در روز روی ضایعات پوستی تمیز مالیده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شناخته‌شده",
                sideEffects = "تحریک موضعی بسیار نادر",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "در ظرف بسته و جای خنک نگهداری شود. از تماس با چشم و مخاط جلوگیری شود و در زخم‌های عمیق یا سوختگی شدید ارزیابی پزشکی انجام شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 200.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 134. Zinc Sulfate
            Drug(
                drugName = "زینک سولفات",
                genericNameEn = "Zinc salfate",
                tradeNames = "Orazinc",
                pharmClass = "سولفات روی",
                therapeuticClass = "مکمل غذایی، ضدعفونی‌کننده پوست",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "کپسول/فرم خوراکی 220 mg",
                indications = "پیشگیری و درمان کمبود روی، آرتریت روماتوئید، آکنه، گرانولوم گوش، آکرودرماتیت انتروپاتیکا، تأخیر در ترمیم زخم همراه کمبود روی و بیماری ویلسون.",
                adultDoseDisplay = "مکمل و کمبود روی: 220 میلی‌گرم (50 میلی‌گرم روی المنتال) خوراکی یک بار در روز همراه غذا. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف شناخته‌شده‌ای ندارد.",
                precautions = "نارسایی کلیوی",
                sideEffects = "CNS: سردرد. GI: درد شکمی، سوءهاضمه، تهوع، استفراغ، اسهال، تحریک معده و گاستریت. Hem: آنمی و نوتروپنی در مصرف زیاد طولانی.",
                antidote = "در مسمومیت، شیر یا کربنات‌های قلیایی و زغال فعال ذکر شده است؛ از القای استفراغ یا شستشوی معده پرهیز شود.",
                drugInteractions = "با مس، آهن، پنی‌سیلامین، فلوروکینولون‌ها و تتراسایکلین‌ها ممکن است جذب متقابل مختل شود.",
                nursingConsiderations = "همراه با غذا مصرف شود؛ از مصرف بیش از مقدار توصیه‌شده خودداری شود. در بروز تهوع، اسهال، بثورات، استفراغ شدید، دهیدراتاسیون یا بی‌قراری، کاهش یا توقف مصرف و ارزیابی پزشکی لازم است.",
                calculationMethod = "fixed",
                doseValue = 220.0,
                concentrationMgMl = null,
                maxSafeDose = 660.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // 135. Zinc Undecylenate
            Drug(
                drugName = "زینک آندسیلنات",
                genericNameEn = "Zinc undecylenate",
                tradeNames = "Mycodecyl / Desenex",
                pharmClass = "ضد قارچ",
                therapeuticClass = "ضد قارچ موضعی",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "پماد موضعی و پودر موضعی؛ Zinc undecylenate 20% + Undecylenate acid 2%",
                indications = "درمان کچلی پا و سایر نواحی بدن و پای ورزشکاران، به‌جز عفونت ناخن و پوست سر.",
                adultDoseDisplay = "مقدار کافی پماد یا پودر دو بار در روز روی موضع تمیز مالیده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، عفونت ناخن و پوست سر",
                sideEffects = "تحریک خفیف موضعی",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "محل عفونت پیش از مصرف شسته و کاملاً خشک شود. در عفونت‌های مداوم، پماد شب و پودر روز استفاده شود. درمان تا دو هفته پس از رفع علائم ادامه یابد و در صورت عدم بهبود طی چهار هفته به پزشک مراجعه شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 200.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-21",
                source = "داروهای ژنریک.pdf"
            ),

            // --- BATCH 8 DRUGS (A SERIES SUPPLEMENT) ---
            // 136. Adult Cold
            Drug(
                drugName = "آدالت کلد",
                genericNameEn = "Adalt cold",
                tradeNames = "Corisan/Dristan",
                pharmClass = "ترکیب استامینوفن، فنیل‌افرین و کلرفنیرامین",
                therapeuticClass = "برطرف‌کننده علائم سرماخوردگی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص حاوی Acetaminophen 325 mg + Phenylephrine HCl 5 mg + Chlorpheniramine maleate 2 mg",
                indications = "درمان علامتی سرماخوردگی، سینوزیت، آنفلوآنزا و تب یونجه.",
                adultDoseDisplay = "بزرگسالان و بالای 12 سال: 1 تا 2 قرص هر 4 تا 6 ساعت خوراکی (حداکثر 8 قرص در روز)؛ کودکان 6 تا 11 سال: نصف تا یک قرص هر 4 تا 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، بحران فشار خون، مصرف همزمان MAOI، گلوکوم زاویه بسته",
                precautions = "بیماری شدید قلبی‌عروقی، هیپرتانسیون، دیابت، هایپرتیروئیدیسم، اختلال کبدی یا کلیوی",
                sideEffects = "CNS: خواب‌آلودگی، گیجی، سردرد، بی‌قراری و بی‌خوابی (فنیل‌افرین). GI: خشکی دهان، تهوع، یبوست. CV: افزایش فشار خون و تپش قلب. GU: احتباس ادراری.",
                antidote = "استیل‌سیستئین (برای مسمومیت ناشی از بخش استامینوفن)",
                drugInteractions = "مصرف همزمان با MAOIها خطر بحران فشار خون ایجاد می‌کند؛ با سایر خواب‌آورها و الکل اثر تسکینی تشدید می‌شود.",
                nursingConsiderations = "در شیردهی به‌ویژه مادران دارای نوزاد نارس مصرف مجاز نیست؛ به علت خواب‌آلودگی از رانندگی خودداری شود؛ پایش فشار خون در بیماران قلبی.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 137. Albendazole
            Drug(
                drugName = "آلبندازول",
                genericNameEn = "Albendazole",
                tradeNames = "Eskazole/Zentel/Albenz",
                pharmClass = "ترکیب بنزیمیدازول کاربامات",
                therapeuticClass = "داروی ضد کرم و ضد انگل",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "سوسپانسیون 40 mg/mL؛ قرص جویدنی 200 mg و 400 mg",
                indications = "درمان اکینوککوز (کیست هیداتید)، نماتودهای روده‌ای مانند آسکاریس، کرمک (انتروبیوس)، کرم قلابدار و تریکوریازیس، ژیاردیازیس، لارو پوستی مهاجر، فیلاریاز لنفاوی و تریشینوز.",
                adultDoseDisplay = "کیست هیداتید: 400 میلی‌گرم دو بار در روز (یا 15 mg/kg/day در 2 دوز) همراه غذای چرب برای دوره‌های 28 روزه؛ کرمک و آسکاریس: 400 میلی‌گرم تک‌دوز خوراکی. نیاز به تأیید پزشک.",
                contraindications = "اختلال شدید کارکرد کبدی، حساسیت به ترکیبات بنزیمیدازول، سه‌ماهه اول بارداری",
                precautions = "سیروز و هپاتیت، سرکوب مغز استخوان",
                sideEffects = "CNS: سرگیجه، سردرد، افزایش فشار داخل جمجمه. GI: درد شکمی، تهوع و استفراغ. Hep: افزایش آنزیم‌های کبدی (ALT/AST). Hem: لکوپنی، آگرانولوسیتوز و پان‌سیتوپنی. Derm: آلوپسی برگشت‌پذیر و راش. شوک آلرژیک در نشت کیست هیداتید.",
                antidote = "ندارد",
                drugInteractions = "سایمتیدین و دگزامتازون سطح سرمی آلبندازول را افزایش می‌دهند؛ ضدتشنج‌ها (کاربامازپین، فنی‌توئین) سطح آن را کاهش می‌دهند.",
                nursingConsiderations = "در درمان طولانی‌مدت و اکینوککوز پایش عملکرد کبد (LFT) و CBC هر 2 هفته یک‌بار الزامی است؛ حتماً همراه غذای چرب مصرف شود تا جذب افزایش یابد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 800.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 138. Albumin Human
            Drug(
                drugName = "آلبومین انسانی",
                genericNameEn = "Albumin (Human)",
                tradeNames = "Albital/Albasol/Albuman",
                pharmClass = "مشتق خون و پروتئین پلاسما",
                therapeuticClass = "افزایش‌دهنده حجم پلاسما، کلوئید",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 5% (50 و 100 و 250 mL) و 20% (50 و 100 mL) و 25%",
                indications = "افزایش حجم پلاسما در شوک هیپوولمیک، هیپوپروتئینمی و سوختگی‌های شدید، سندرم زجر تنفسی حاد (ARDS)، هیپربیلی‌روبینمی نوزادان و افزایش فشار انکوتیک.",
                adultDoseDisplay = "شوک هیپوولمیک: 25 تا 50 گرم (500 تا 1000 میلی‌لیتر آلبومین 5% یا 100 تا 200 میلی‌لیتر آلبومین 25%) انفوزیون وریدی؛ هیپوپروتئینمی: 25 تا 75 گرم روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به آلبومین انسانی، آنمی شدید، نارسایی احتقانی قلب جبران‌نشده",
                precautions = "هیپرتانسیون، بیماری قلبی، عفونت شدید ریوی، هیپوآلبومینمی مزمن همراه ادم محیطی",
                sideEffects = "CNS: سردرد، تب و لرز. GI: تهوع، استفراغ، افزایش بزاق. CV: تاکی‌کاردی، هیپوتانسیون، افزایش حجم داخل عروقی (Hypervolemia) و نارسایی قلبی در تزریق سریع. Resp: تنگی نفس، ادم ریوی حاد. Derm: کهیر و راش.",
                antidote = "ندارد (دیورتیک‌ها در افزایش بار مایعات)",
                drugInteractions = "مهارکننده‌های ACE باید پیش از تعویض پلاسما با آلبومین متوقف شوند تا از افت شدید فشار خون جلوگیری شود.",
                nursingConsiderations = "فرآورده خونی پرخطر - نیاز به دابل‌چک دارد؛ وضعیت هیدراتاسیون و تعادل مایعات پایش شود؛ در صورت کدر بودن یا داشتن رسوب مصرف نشود؛ سرعت انفوزیون در آلبومین 5% نباید از 2-4 mL/min و در 25% از 1 mL/min تجاوز کند مگر در شوک شدید؛ پایش CVP، فشار خون و صداهای ریوی.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = 200.0,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 139. Alendronate Sodium
            Drug(
                drugName = "آلندرونات",
                genericNameEn = "Alendronate Sodium",
                tradeNames = "Fosamax",
                pharmClass = "بیس‌فسفونات، مهارکننده استئوکلاست",
                therapeuticClass = "ضد استئوپروز و تنظیم‌کننده متابولیسم استخوان",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 10، 35 و 70 mg",
                indications = "درمان و پیشگیری استئوپروز پس از یائسگی، افزایش توده استخوانی در مردان مبتلا به استئوپروز، بیماری پاژه استخوان و استئوپروز ناشی از کورتیکواستروئیدها.",
                adultDoseDisplay = "استئوپروز پس از یائسگی: 70 میلی‌گرم هفتگی (یا 10 میلی‌گرم روزانه)؛ بیماری پاژه: 40 میلی‌گرم روزانه برای 6 ماه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، ناتوانی در ایستادن یا نشستن قائم حداقل برای 30 دقیقه، ناهنجاری‌های مری که تخلیه را به تأخیر می‌اندازد (تنگی مری، آشالازی)، هیپوکلسمی اصلاح‌نشده، CrCl < 35 mL/min",
                precautions = "بیماری فعال دستگاه گوارش فوقانی، دیسفاژی، گاستریت، زخم گوارشی",
                sideEffects = "GI: ازوفاژیت شدید، زخم و فرسایش مری، ریفلاکس اسید، دیسفاژی، نفخ، تهوع و استفراغ. MS: درد شدید استخوانی، مفصلی و عضلانی، استئونکروز فک (ONJ). Met: هیپوکلسمی گذرا.",
                antidote = "کلسیم خوراکی و آنتی‌اسیدها در مصرف بیش از حد برای پیوند به دارو",
                drugInteractions = "کلسیم، مکمل‌های آهن، آنتی‌اسیدها و غذاها جذب را مهار می‌کنند؛ NSAIDs خطر تحریک گوارشی و زخم معده را افزایش می‌دهند.",
                nursingConsiderations = "حتماً صبح ناشتا با یک لیوان پر از آب ساده (نه شیر یا آب‌میوه) مصرف شود؛ بیمار باید تا حداقل 30 دقیقه پس از مصرف کاملاً صاف بنشیند یا بایستد و هیچ غذا، نوشیدنی یا داروی دیگری مصرف نکند؛ پیش از شروع هیپوکلسمی اصلاح شود.",
                calculationMethod = "fixed",
                doseValue = 70.0,
                concentrationMgMl = null,
                maxSafeDose = 70.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 140. Alfentanil Hydrochloride
            Drug(
                drugName = "آلفنتانیل",
                genericNameEn = "Alfentanil Hydrochloride",
                tradeNames = "Alfenta",
                pharmClass = "آگونیست اپیوئیدی سنتتیک",
                therapeuticClass = "ضد درد مخدر، داروی کمکی و القای بیهوشی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 0.5 mg/mL (500 mcg/mL)",
                indications = "داروی کمکی بیهوشی، القای بیهوشی و بی‌دردی حین جراحی‌های کوتاه یا طولانی‌مدت.",
                adultDoseDisplay = "بیهوشی کوتاه‌مدت: 8 تا 20 mcg/kg وریدی؛ القای بیهوشی: 130 تا 245 mcg/kg بولوس وریدی، سپس 0.5 تا 1.5 mcg/kg/min انفوزیون. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات اوپیوئیدی، دپرسیون تنفسی شدید بدون ونتیلاسیون مکانیکی",
                precautions = "بیماری انسدادی مزمن ریه (COPD)، آسیب سر و افزایش فشار داخل جمجمه، اختلال عملکرد کبد، سالمندان",
                sideEffects = "CNS: سرخوشی، خواب‌آلودگی، کنفوزیون، سرگیجه. Resp: دپرسیون تنفسی، آپنه، سفتی جدار قفسه سینه (Chest Wall Rigidity). CV: برادی‌کاردی و افت فشار خون. GI: تهوع، استفراغ و خشکی دهان.",
                antidote = "نالوکسان هیدروکلراید (Naloxone HCl)",
                drugInteractions = "تضعیف‌کننده‌های CNS، بنزودیازپین‌ها و الکل خطر آپنه و کما را به شدت می‌افزایند؛ اریترومایسین و سایمتیدین متابولیسم آلفنتانیل را مهار و اثر آن را طولانی می‌کنند.",
                nursingConsiderations = "داروی مخدر بسیار پرخطر و کنترل‌شده - تجهیزات احیا، ونتیلاسیون، اکسیژن و نالوکسان فوراً در دسترس باشد؛ به علت ریسک سفتی عضلات قفسه سینه تزریق بولوس باید بسیار آهسته انجام شود؛ مانیتورینگ مداوم SpO2، HR و BP.",
                calculationMethod = "weight_mcg_kg",
                doseValue = 20.0,
                concentrationMgMl = 0.5,
                maxSafeDose = 250.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 141. Allergen Extract
            Drug(
                drugName = "عصاره آلرژن",
                genericNameEn = "Allergen Extract",
                tradeNames = "Alavac/Alk/Albay/Oralgen/Venomil",
                pharmClass = "فرآورده بیولوژیک آلرژیک",
                therapeuticClass = "آنتی‌ژن، ایمنوتراپی و کمک تشخیصی آلرژی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "فرم تزریقی زیرجلدی/داخل‌پوستی در رقت‌های مختلف",
                indications = "ایمنوتراپی اختصاصی (حساسیت‌زدایی) برای کاهش علائم آلرژی و تست‌های تحریکی پوستی جهت شناسایی آلرژن‌های مسئول.",
                adultDoseDisplay = "حساسیت‌زدایی: شروع با دوزهای بسیار رقیق زیرجلدی با افزایش تدریجی هفتگی بر اساس پروتکل اختصاصی و پاسخ بالینی تا دوز نگهدارنده. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید تهدیدکننده حیات، آسم حاد کنترل‌نشده، بیماری‌های شدید خودایمنی",
                precautions = "کودکان زیر 5 سال، بارداری، مصرف همزمان بتابلوکرها (چون پاسخ به اپی‌نفرین را در آنافیلاکسی مسدود می‌کنند) یا مهارکننده‌های ACE",
                sideEffects = "موضعی: اریتم، تورم و خارش در محل تزریق. سیستمیک: واکنش آنافیلاکسی حاد، کهیر عمومی، آنژیوادم، تنگی نفس و افت فشار خون.",
                antidote = "اپی‌نفرین 1:1000 زیرجلدی/عضلانی برای درمان واکنش آنافیلاکسی",
                drugInteractions = "بتابلوکرها اثر درمانی اپی‌نفرین را در درمان آنافیلاکسی مهار و احتمال شوک را تشدید می‌کنند.",
                nursingConsiderations = "تزریق فقط زیرجلدی با آسپیره دقیق جهت جلوگیری از ورود به رگ؛ پس از تزریق بیمار باید حداقل 30 تا 60 دقیقه در کلینیک تحت نظر بماند؛ ترالی احیا، اپی‌نفرین، آنتی‌هیستامین و کورتیکواستروئید همیشه آماده باشد.",
                calculationMethod = "fixed",
                doseValue = 0.1,
                concentrationMgMl = null,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 142. Allopurinol
            Drug(
                drugName = "آلوپورینول",
                genericNameEn = "Allopurinol",
                tradeNames = "Zyloprim/Purinol/Apo-Allopurinol",
                pharmClass = "مهارکننده گزانتین اکسیداز",
                therapeuticClass = "ضد نقرس، کاهنده اسید اوریک سرم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 100 و 300 mg",
                indications = "درمان نقرس مزمن و هایپراوریسمی، پیشگیری از نفروپاتی ناشی از اسید اوریک حین شیمی‌درمانی سرطان (سندرم لیز تومور)، و سنگ‌های راجعه کلسیم اگزالات.",
                adultDoseDisplay = "نقرس خفیف: 200 تا 300 میلی‌گرم خوراکی روزانه بعد از غذا؛ نقرس شدید: 400 تا 600 میلی‌گرم روزانه؛ پیشگیری سندرم لیز تومور: 600 تا 800 میلی‌گرم روزانه برای 2-3 روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به آلوپورینول، هموکروماتوز ایدیوپاتیک",
                precautions = "اختلال کلیوی یا کبدی (تنظیم دوز ضروری است)، شروع درمان در حمله حاد نقرس توصیه نمی‌شود",
                sideEffects = "Derm: راش ماکولوپاپولار، سندرم استیونز-جانسون (SJS) و نکرولیز اپیدرمال توکسیک (TEN). GI: تهوع، استفراغ، اسهال و درد شکم. Hep: سمیت کبدی و افزایش ترانس‌آمینازها. Hem: لکوپنی، اگرانولوسیتوز و آنمی آپلاستیک. تشدید موقتی حملات حاد نقرس در آغاز درمان.",
                antidote = "ندارد",
                drugInteractions = "آلوپورینول سطح و سمیت مرکاپتوپورین و آزاتیوپرین را تا 4 برابر افزایش می‌دهد (کاهش دوز آزاتیوپرین به یک‌سوم یا یک‌چهارم الزامی است)؛ اثر وارفارین را تشدید می‌کند؛ آمپی‌سیلین/آموکسی‌سیلین خطر راش را به شدت افزایش می‌دهند.",
                nursingConsiderations = "بعد از غذا با آب فراوان (حداقل 2 تا 3 لیتر در روز جهت قلیایی نگه داشتن ادرار و جلوگیری از رسوب سنگ گزانتینی) مصرف شود؛ به بیمار آموزش دهید با دیدن کوچکترین بثورات پوستی دارو را قطع کرده و به پزشک مراجعه کند؛ پایش اسید اوریک، CBC، LFT و کراتینین.",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = null,
                maxSafeDose = 800.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 143. Alprazolam
            Drug(
                drugName = "آلپرازولام",
                genericNameEn = "Alprazolam",
                tradeNames = "Xanax/Xenax/Apo-Alpraz",
                pharmClass = "بنزودیازپین",
                therapeuticClass = "ضد اضطراب، ضد هراس (پنیک)",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 0.25 و 0.5 و 1 mg",
                indications = "درمان اختلالات اضطرابی، اضطراب همراه با افسردگی و درمان حملات هراس (Panic Disorder) همراه یا بدون آگورافوبیا.",
                adultDoseDisplay = "اضطراب: 0.25 تا 0.5 میلی‌گرم 3 بار در روز خوراکی (حداکثر 4 میلی‌گرم روزانه)؛ حمله هراس: 0.5 میلی‌گرم 3 بار در روز با افزایش تدریجی (حداکثر تا 10 میلی‌گرم روزانه در موارد مقاوم). نیاز به تأیید پزشک.",
                contraindications = "حساسیت به بنزودیازپین‌ها، گلوکوم زاویه بسته حاد، مصرف همزمان با مهارکننده‌های قوی CYP3A4 نظیر کتوکونازول و ایتراکونازول، میاستنی گراویس شدید، دپرسیون تنفسی",
                precautions = "سابقه سوءمصرف مواد، اختلالات کبدی یا کلیوی، سالمندان (کاهش دوز به 0.25 میلی‌گرم)، افسردگی ماژور",
                sideEffects = "CNS: خواب‌آلودگی، آتاکسی، گیجی، اختلال حافظه، لتارژی و کندی روانی-حرکتی. وابستگی فیزیکی و روانی شدید و سندرم قطع ناگهانی (تشنج و اضطراب بازگشتی). GI: یبوست، خشکی دهان. تاری دید.",
                antidote = "فلومازنیل (Flumazenil) وریدی",
                drugInteractions = "مصرف همزمان با الکل، اوپیوئیدها و داروهای آرام‌بخش خطر دپرسیون تنفسی مرگبار را به شدت می‌افزاید؛ مهارکننده‌های CYP3A4 سطح سرمی آلپرازولام را افزایش می‌دهند.",
                nursingConsiderations = "داروی پرخطر و خواب‌آور - نیاز به دابل‌چک؛ قطع ناگهانی پس از مصرف طولانی به علت خطر تشنج و هذیان اکیداً ممنوع است و باید به تدریج کاهش یابد؛ از کار با ماشین‌آلات و رانندگی خودداری شود؛ پیشگیری از سقوط در سالمندان.",
                calculationMethod = "fixed",
                doseValue = 0.5,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 144. Alprenolol Hydrochloride
            Drug(
                drugName = "آلپرنولول",
                genericNameEn = "Alprenolol Hcl",
                tradeNames = "Aptin",
                pharmClass = "مسدودکننده گیرنده بتا‌آدرنرژیک با اثر سمپاتومیمتیک ذاتی (ISA)",
                therapeuticClass = "ضد آنژین صدری، ضد فشار خون، ضد آریتمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 50 و 100 و 200 mg",
                indications = "درمان آنژین صدری، کنترل هیپرتانسیون شریانی و تاکی‌آریتمی‌های قلبی.",
                adultDoseDisplay = "آنژین و فشار خون: 50 تا 100 میلی‌گرم خوراکی 2 تا 4 بار در روز همراه غذا، حداکثر تا 400 میلی‌گرم روزانه. نیاز به تأیید پزشک.",
                contraindications = "برادی‌کاردی سینوسی شدید، بلوک قلبی AV درجه 2 یا 3، شوک کاردیوژنیک، آسم برونشیال و نارسایی قلبی جبران‌نشده",
                precautions = "بیماری انسدادی ریه، دیابت ملیتوس (پوشاندن علائم هیپوگلیسمی)، بیماری عروق محیطی، نارسایی کلیه یا کبد",
                sideEffects = "CV: برادی‌کاردی، افت فشار خون، تشدید نارسایی قلبی و سردی اندام‌ها. CNS: خستگی، سرگیجه، اختلال خواب و کابوس. GI: تهوع، استفراغ و اسهال. GU: اختلال عملکرد جنسی. Resp: برونکواسپاسم.",
                antidote = "گلوکاگون وریدی، آتروپین، ایزوپروترنول در مسمومیت و برادی‌کاردی شدید",
                drugInteractions = "همراه با مسدودکننده‌های کانال کلسیم (وراپامیل و دیلتیازم) خطر بلوک شدید قلبی و نارسایی قلبی وجود دارد؛ NSAIDها اثر کاهنده فشار خون را کاهش می‌دهند.",
                nursingConsiderations = "نبض و فشار خون قبل از تجویز کنترل شود (اگر نبض کمتر از 60 باشد دارو نگه داشته شود)؛ قطع ناگهانی دارو باعث آنژین راجعه، انفارکتوس قلبی و هیپرتانسیون ریباند می‌شود؛ پایش دقیق در بیماران دیابتی.",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 145. Alprostadil (Prostaglandin E1)
            Drug(
                drugName = "آلپروستادیل",
                genericNameEn = "Alprostadil (Prostaglandin E1)",
                tradeNames = "Prostin VR/Caverject/Edex",
                pharmClass = "پروستاگلاندین E1 سنتتیک، وازودیلاتور قوی",
                therapeuticClass = "باز نگه‌دارنده مجرای شریانی در نوزادان، درمان ناتوانی نعوظ",
                pregnancyCategory = "X",
                isHighRisk = true,
                availableForms = "آمپول تزریقی 500 mcg/mL؛ پودر تزریق داخل کاورنوس 10 و 20 mcg",
                indications = "باز نگه داشتن موقت مجرای شریانی (Ductus Arteriosus) در نوزادان با نقایص مادرزادی قلبی وابسته به داکتوس تا زمان جراحی؛ درمان اختلال نعوظ در مردان.",
                adultDoseDisplay = "نوزادان باز نگه داشتن مجرا: انفوزیون وریدی پیوسته با شروع 0.05 تا 0.1 mcg/kg/min و سپس کاهش تا حداقل دوز مؤثر (0.01 mcg/kg/min)؛ اختلال نعوظ: 2.5 تا 20 mcg تزریق داخل جسم غاری آلت. نیاز به تأیید پزشک.",
                contraindications = "نوزادان مبتلا به سندرم زجر تنفسی بدون ناهنجاری وابسته به داکتوس؛ در اختلال نعوظ: سابقه پریاپیسم، کم‌خونی داسی‌شکل، میلوم مولتیپل، لوسمی، ناهنجاری آناتومیک آلت",
                precautions = "نوزادان با استعداد خونریزی؛ دپرسیون تنفسی و آپنه شایع است",
                sideEffects = "نوزادان: آپنه شدید (در 10-12% نوزادان)، تب، گرگرفتگی، برادی‌کاردی، افت فشار خون، تشنج، تاکی‌کاردی، ایست قلبی و DIC. اختلال نعوظ: درد آلت، پریاپیسم طولانی و فیبروز بیضه.",
                antidote = "ندارد (قطع انفوزیون در عوارض شدید؛ وازوپرسورها در پریاپیسم)",
                drugInteractions = "مصرف همزمان با وازودیلاتورها و ضد فشار خون‌ها خطر هیپوتانسیون را تشدید می‌کند؛ با داروهای ضد انعقاد خطر خونریزی افزایش می‌یابد.",
                nursingConsiderations = "داروی وازواکتیو بسیار پرخطر - نیاز به دابل‌چک؛ در نوزادان حتماً آماده‌سازی لوله‌گذاری تراشه و ونتیلاتور به دلیل خطر آپنه حاد پیش‌بینی شود؛ انفوزیون مداوم با پمپ سرنگ در ورید مرکزی یا شریان نافی؛ پایش مداوم گازهای خون شریانی (ABG)، فشار خون و دمای بدن.",
                calculationMethod = "weight_mcg_kg",
                doseValue = 0.05,
                concentrationMgMl = 0.5,
                maxSafeDose = 0.1,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 146. Aluminum Chloride
            Drug(
                drugName = "آلومینیوم کلراید",
                genericNameEn = "Aluminum chloride",
                tradeNames = "Anhydrol Forte/Driclor/Drysol",
                pharmClass = "قابض و مسدودکننده مجاری عرق",
                therapeuticClass = "ضد تعریق موضعی (ضد هایپرهیدروز)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "محلول موضعی الکلی 20% و 25%",
                indications = "کنترل و درمان هایپرهیدروزیس (تعریق مفرط) موضعی در زیر بغل، کف دست و کف پا.",
                adultDoseDisplay = "محلول 20% شب‌ها هنگام خواب روی پوست کاملاً خشک و بدون زخم مالیده می‌شود و صبح شسته می‌شود؛ پس از کنترل علائم (1-2 هفته)، 1 تا 2 بار در هفته برای نگهداری مصرف می‌شود. نیاز به تأیید پزشک.",
                contraindications = "پوست زخمی، ملتهب، ترک‌خورده یا پوست تازه تراشیده‌شده با تیغ",
                precautions = "از تماس با چشم و مخاط‌ها خودداری شود؛ ممکن است به لباس و ملحفه آسیب بزند",
                sideEffects = "سوزش، خارش، قرمزی و تحریک موضعی پوست.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "روی پوست کاملاً خشک و تمیز استفاده شود (رطوبت باعث تشکیل اسید کلریدریک و سوزش شدید می‌شود)؛ حداقل 24 تا 48 ساعت پس از اصلاح موهای زیر بغل مصرف نشود؛ صبح با آب و صابون شسته شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 200.0,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 147. Aluminum Hydroxide
            Drug(
                drugName = "آلومینیوم هیدروکساید",
                genericNameEn = "Alumium Hydroxide",
                tradeNames = "Alterna Gel/Alu-cap/Alu-Tab/Amphojel",
                pharmClass = "نمک آلومینیوم معدنی",
                therapeuticClass = "آنتی‌اسید معده، بایندر فسفات خون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جویدنی 300 mg؛ سوسپانسیون 320 mg/5 mL (Alu-gel)",
                indications = "درمان علامتی ریفلاکس گاستروازوفاژیال، سوزش سر دل، هیپراسیدیته معده و کنترل هایپرفسفاتمی در نارسایی مزمن کلیه (CKD).",
                adultDoseDisplay = "آنتی‌اسید: 500 تا 1000 میلی‌گرم (5 تا 10 میلی‌لیتر سوسپانسیون یا 1-2 قرص) 1 تا 3 ساعت پس از غذا و قبل از خواب؛ هایپرفسفاتمی: 300 تا 600 میلی‌گرم 3 بار در روز همراه وعده غذایی. نیاز به تأیید پزشک.",
                contraindications = "هایپوفسفاتمی، انسداد روده یا مشکوک به آپاندیسیت",
                precautions = "بیماران کلیوی (خطر تجمع آلومینیوم و انسفالوپاتی/استئومالاسی)، یبوست شدید، دهیدراتاسیون",
                sideEffects = "GI: یبوست شدید، انسداد و فکال ایمپکشن. متابولیک/استخوان: هیپوفسفاتمی، استئومالاسی و درد استخوان. سمیت آلومینیوم (انسفالوپاتی و زوال عقل در دیالیز طولانی).",
                antidote = "دفروکسامین (Deferoxamine) در مسمومیت مزمن و تجمع آلومینیوم در بافت‌ها",
                drugInteractions = "جذب کینولون‌ها (سیپروفلوکساسین)، تتراسایکلین‌ها، آهن، دیگوکسین، دیازپام و ایزونیازید را به شدت کاهش می‌دهد (باید حداقل 2 ساعت فاصله داده شود).",
                nursingConsiderations = "قرص‌های جویدنی باید کاملاً جویده و با یک لیوان آب میل شوند؛ سوسپانسیون قبل از مصرف به خوبی تکان داده شود؛ در بیماران نارسایی کلیه سطح فسفات و آلومینیوم سرم پایش شود؛ برای پیشگیری از یبوست مایعات و فیبر کافی مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 64.0,
                maxSafeDose = 3000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 148. Aluminum Mgs
            Drug(
                drugName = "آلومینیوم ام‌جی‌اس",
                genericNameEn = "Aluminium Mgs",
                tradeNames = "Magel/Di-Gel/Gastryl/Mylanta",
                pharmClass = "آنتی‌اسید ترکیبی همراه ضد نفخ",
                therapeuticClass = "آنتی‌اسید، ضد اسید و ضد نفخ",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جویدنی و سوسپانسیون حاوی Aluminium Hydroxide 225 mg + Magnesium Hydroxide 200 mg + Simethicone 25 mg در هر 5 mL",
                indications = "تسکین علامتی سوزش سر دل، سوء هاضمه اسیدی، ریفلاکس معده و نفخ و اتساع گاز شکمی.",
                adultDoseDisplay = "بزرگسالان: 10 تا 20 میلی‌لیتر (2 تا 4 قاشق مرباخوری) سوسپانسیون یا 1 تا 2 قرص جویدنی 20 تا 60 دقیقه پس از غذا و هنگام خواب بر حسب نیاز (حداکثر 12 قاشق در روز). نیاز به تأیید پزشک.",
                contraindications = "نارسایی شدید کلیه، هیپوفسفاتمی، آپاندیسیت، انسداد روده",
                precautions = "نارسایی کلیوی متوسط، یبوست یا اسهال مداوم",
                sideEffects = "عدم تعادل در مدفوع (اسهال یا یبوست خفیف)، تغییر طعم دهان، آروغ زدن.",
                antidote = "ندارد",
                drugInteractions = "جذب تتراسایکلین‌ها، کینولون‌ها، آهن و کتوکونازول را کاهش می‌دهد؛ با سایر داروها حداقل 2 ساعت فاصله زمانی رعایت شود.",
                nursingConsiderations = "سوسپانسیون قبل از مصرف به خوبی تکان داده شود؛ قرص‌ها کاملاً جویده شوند؛ مصرف مداوم بیش از 2 هفته بدون مشورت پزشک توصیه نمی‌شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 149. Aluminium-Magnesium Hydroxide
            Drug(
                drugName = "آلومینیوم-منیزیم هیدروکساید",
                genericNameEn = "Aluminium-Magnesium Hydroxide",
                tradeNames = "Losopan/Ripan/Maalox",
                pharmClass = "آنتی‌اسید ترکیبی متعادل",
                therapeuticClass = "ضد اسید معده و محافظت‌کننده موکوزال",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جویدنی 200/200 mg؛ سوسپانسیون 225/200 mg/5 mL (شربت معده)",
                indications = "درمان و تسکین علائم گاستریت، اولسر پپتیک معده و دوازدهه، فتق هیاتال، ریفلاکس معده به مری و سوزش سر دل.",
                adultDoseDisplay = "بزرگسالان: 10 تا 20 میلی‌لیتر سوسپانسیون یا 1 تا 2 قرص بین وعده‌های غذایی و هنگام خواب همراه با آب (حداکثر 80 mL در روز). نیاز به تأیید پزشک.",
                contraindications = "بیماری شدید کلیوی (خطر هایپرمنیزیمی و هایپرآلومینمی)، کمبود فسفات خون، انسداد روده",
                precautions = "نارسایی خفیف کلیه، سیروز کبدی، نارسایی احتقانی قلب (به علت سدیم موجود در برخی فرمولاسیون‌ها)",
                sideEffects = "اسهال یا یبوست، هیپوفسفاتمی، هایپرمنیزیمی در نارسایی کلیه.",
                antidote = "کلسیم گلوکونات وریدی در صورت بروز مسمومیت و هایپرمنیزیمی شدید",
                drugInteractions = "کاهش جذب آنتی‌بیوتیک‌های کینولونی، تتراسایکلین‌ها، دیگوکسین، آهن و ایزونیازید.",
                nursingConsiderations = "سوسپانسیون قبل از مصرف تکان داده شود؛ به بیمار آموزش داده شود با سایر داروهای خوراکی حداقل ۲ ساعت فاصله بگذارد؛ در بیماران دیالیزی منیزیم و فسفات کنترل شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 80.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 150. Amantadine Hydrochloride
            Drug(
                drugName = "آمانتادین هیدروکلراید",
                genericNameEn = "Amamtadine Hydrochloride",
                tradeNames = "Symmetrel/Endentadina",
                pharmClass = "آمین حلقوی صناعی، آگونیست دوپامینرژیک و ضد ویروس",
                therapeuticClass = "ضد پارکینسون، ضد اکستراپیرامیدال، ضد آنفلوآنزا نوع A",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول 100 mg",
                indications = "درمان علامتی بیماری پارکینسون ایدیوپاتیک و پارکینسونیسم پس از آنسفالیت، کنترل عوارض اکستراپیرامیدال ناشی از داروهای ضد سایکوز، و پیشگیری یا درمان علامتی آنفلوآنزا نوع A.",
                adultDoseDisplay = "پارکینسون: 100 میلی‌گرم خوراکی یک یا دو بار در روز (حداکثر 400 میلی‌گرم روزانه در موارد پیشرفته)؛ آنفلوآنزا نوع A: 200 میلی‌گرم روزانه در یک یا دو دوز منقسم برای 5 روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به آمانتادین، گلوکوم زاویه بسته درمان‌نشده",
                precautions = "اختلال عملکرد کلیه (دفع عمدتاً کلیوی است و دوز باید کاهش یابد)، سابقه تشنج، نارسایی احتقانی قلب، سالمندان، بیماری روانی/سایکوز",
                sideEffects = "CNS: سرگیجه، بی‌خوابی، کنفوزیون، توهم، اضطراب، آتاکسی و افسردگی. CV: افت فشار ارتواستاتیک، ادم محیطی و نارسایی قلبی. پوستی: لیودو رتیکولاریس (Livedo Reticularis - تغییر رنگ شبکه‌ای مایل به بنفش پوست). GI: تهوع، بی‌اشتهایی و یبوست. آنتی‌کولینرژیک: خشکی دهان و تاری دید.",
                antidote = "فیزوستیگمین در مسمومیت‌های حاد آنتی‌کولینرژیک شدید",
                drugInteractions = "مصرف همزمان با سایر داروهای آنتی‌کولینرژیک اثرات سمی و گیجی و توهم را تشدید می‌کند؛ الکل اثرات دپرسیون CNS را افزایش می‌دهد.",
                nursingConsiderations = "دارو نباید در اواخر شب مصرف شود تا از بی‌خوابی جلوگیری گردد؛ قطع ناگهانی در بیماران پارکینسون ممکن است باعث بحران پارکینسونی یا سندرم شبیه NMS شود؛ در نارسایی کلیه CrCl پایش و دوز کاهش یابد؛ مراقب افت فشار وضعیتی و لیودو رتیکولاریس باشید.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 151. Ambenonium Chloride
            Drug(
                drugName = "آمبنونیوم کلراید",
                genericNameEn = "Ambenonium Chloride",
                tradeNames = "Mytelase",
                pharmClass = "مهارکننده کولین‌استراز صناعی",
                therapeuticClass = "ضد میاستنی گراویس، پاراسمپاتومیمتیک",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 10 mg",
                indications = "درمان علامتی میاستنی گراویس در بیماران مقاوم یا عدم تحمل نئوستیگمین و پیریدوستیگمین.",
                adultDoseDisplay = "شروع با 5 میلی‌گرم خوراکی 3 تا 4 بار در روز همراه غذا، سپس افزایش تدریجی هر 48 ساعت بر اساس پاسخ بالینی (دوز معمول 10 تا 25 میلی‌گرم 3-4 بار در روز). نیاز به تأیید پزشک.",
                contraindications = "انسداد مکانیکی روده یا مجاری ادراری، مصرف همزمان با سایر مهارکننده‌های کولین‌استراز، حساسیت مفرط",
                precautions = "آسم برونشیال، صرع، برادی‌کاردی، بیماری کرونر قلب، پرکاری تیروئید، زخم پپتیک",
                sideEffects = "کولینرژیک: افزایش شدید بزاق و اشک، میوز، کرامپ شکمی، اسهال، تهوع و استفراغ، برادی‌کاردی، برونکواسپاسم، افزایش ترشحات برونش، فاشیکولاسیون عضلانی و بحران کولینرژیک با ضعف شدید عضلانی و فلج تنفسی.",
                antidote = "آتروپین سولفات (Atropine Sulfate) وریدی",
                drugInteractions = "شل‌کننده‌های عضلانی غیردپولاریزان (نظیر آتراکوریوم) توسط این دارو آنتاگونیزه می‌شوند؛ بتابلوکرها برادی‌کاردی را تشدید می‌کنند.",
                nursingConsiderations = "داروی بسیار پرخطر کولینرژیک - تمایز بین بحران میاستنیک (کمبود دارو) و بحران کولینرژیک (مصرف بیش از حد دارو) حیاتی است؛ آتروپین سولفات و وسایل ساکشن و اینتوباسیون همیشه در دسترس باشد؛ برای کاهش تحریک گوارشی همراه با شیر یا غذا مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 152. Amiloride Hydrochloride
            Drug(
                drugName = "آمیلوراید هیدروکلراید",
                genericNameEn = "Amiloride Hydrochloride",
                tradeNames = "Midamor/Moduretic/Amilmaxaco",
                pharmClass = "دیورتیک مهارکننده کانال سدیم توبول دیستال (نگهدارنده پتاسیم)",
                therapeuticClass = "دیورتیک نگهدارنده پتاسیم، ضد فشار خون",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 5 mg",
                indications = "درمان هیپرتانسیون و ادم ناشی از نارسایی احتقانی قلب یا سیروز کبدی (به عنوان داروی کمکی در کنار تیازیدها/لوپ دیورتیک برای پیشگیری از هیپوکالمی) و پلی‌اوری ناشی از لیتیم.",
                adultDoseDisplay = "هیپرتانسیون و ادم: 5 تا 10 میلی‌گرم خوراکی روزانه یک بار در صبح همراه غذا (حداکثر 20 میلی‌گرم روزانه)؛ پلی‌اوری ناشی از لیتیم: 5 تا 10 میلی‌گرم دو بار در روز. نیاز به تأیید پزشک.",
                contraindications = "پتاسیم سرم > 5.5 mEq/L، مصرف همزمان مکمل‌های پتاسیم یا سایر دیورتیک‌های نگهدارنده پتاسیم (اسپیرونولاکتون، تریامترن)، نارسایی حاد یا مزمن کلیه (CrCl < 30 mL/min)، نفروپاتی دیابتی",
                precautions = "دیابت شیرین، بیماران مسن، نارسایی کبدی",
                sideEffects = "Met: هیپرکالمی شدید تهدیدکننده حیات (آریتمی، ضعف، بلوک قلبی)، هایپوناترمی. CNS: سردرد، سرگیجه، خستگی، انسفالوپاتی. GI: تهوع، بی‌اشتهایی، اسهال، کرامپ. CV: افت فشار وضعیتی.",
                antidote = "در هیپرکالمی شدید: کلسیم گلوکونات وریدی، دکستروز + انسولین رگولار، بیکربنات سدیم و رزین‌های دفع پتاسیم (کایگزالات)",
                drugInteractions = "مصرف همزمان با مهارکننده‌های ACE، ARBها، آلدرین، NSAIDs و مکمل‌های پتاسیم خطر هیپرکالمی کشنده را به شدت بالا می‌برد؛ کلیرانس لیتیم را کاهش داده و سمیت لیتیم ایجاد می‌کند.",
                nursingConsiderations = "پتاسیم سرم، BUN، Cr و EKG قبل از شروع و حین درمان دوره‌ای کنترل شود؛ بیمار باید از مصرف جانشین‌های نمک حاوی پتاسیم و غذاهای غنی از پتاسیم نظیر موز و آب پرتقال پرهیز کند؛ همراه غذا مصرف شود تا عوارض گوارشی کم شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 153. Amiloride/Hydrochlorothiazide
            Drug(
                drugName = "آمیلوراید/هیدروکلروتیازید",
                genericNameEn = "Amiloride/Hydrochlorothiazide",
                tradeNames = "Amilmaxaco/Moduretic/Midamor",
                pharmClass = "ترکیب دیورتیک نگهدارنده پتاسیم و تیازید",
                therapeuticClass = "ضد فشار خون بالا، ضد ادم ترکیبی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص حاوی Amiloride HCl 5 mg + Hydrochlorothiazide 50 mg (مشهور به مدورتیک)",
                indications = "درمان هیپرتانسیون و کاهش ادم ناشی از نارسایی احتقانی قلب، سیروز کبدی و سندرم نفروتیک در بیمارانی که خطر هیپوکالمی دارند.",
                adultDoseDisplay = "بزرگسالان: 1 تا 2 قرص خوراکی یک بار در روز صبح همراه صبحانه (حداکثر 2 قرص در روز). نیاز به تأیید پزشک.",
                contraindications = "پتاسیم سرم بیش از 5.5 mEq/L، آنوری، نارسایی شدید کلیه، حساسیت به سولفونامیدها یا تیازیدها",
                precautions = "دیابت، نقرس، نارسایی کبدی، لوپوس اریتماتوز سیستمیک (SLE)",
                sideEffects = "الکترولیتی: هیپرکالمی یا هیپوکالمی، هیپوناترمی، هایپراوریسمی و هایپرگلیسمی. سرگیجه، سردرد، افت فشار ارتواستاتیک، خستگی و کرامپ عضلانی.",
                antidote = "درمان اختلالات الکترولیتی و تنظیم مایعات",
                drugInteractions = "خطر هیپرکالمی با مهارکننده‌های ACE و مسدودکننده‌های گیرنده آنژیوتنسین افزایش می‌یابد؛ NSAIDها اثر دیورتیک را کم می‌کنند؛ سمیت لیتیم و دیگوکسین افزایش می‌یابد.",
                nursingConsiderations = "صبح‌ها مصرف شود تا اختلال در خواب ایجاد نشود؛ فشار خون در وضعیت نشسته و ایستاده، پتاسیم، سدیم، اسید اوریک و قند خون پایش شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 154. Amino Acid Infusion (TPN)
            Drug(
                drugName = "آمینواسید اینفیوژن",
                genericNameEn = "Aminoacid Infusion",
                tradeNames = "Aminess/Aminostab/Aminoplex",
                pharmClass = "محلول استریل اسیدهای آمینه ضروری و غیرضروری",
                therapeuticClass = "تغذیه تام وریدی (TPN)، داروی کالریک و آنابولیک",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول انفوزیون 5%، 7%، 8.5% و 10% (بطری‌های 500 و 1000 mL)",
                indications = "پیشگیری و درمان تحلیل عضلانی و کمبود نیتروژن در بیماران با اختلال شدید بلع، جراحی‌های گسترده دستگاه گوارش، سوختگی‌های وسیع، سوءتغذیه شدید و بیمارانی که نیاز به تغذیه تام وریدی (TPN) دارند.",
                adultDoseDisplay = "بزرگسالان: 1 تا 1.5 گرم به ازای هر کیلوگرم وزن بدن در روز (معمولاً 500 تا 1500 میلی‌لیتر از محلول‌های 8.5% یا 10%) از طریق ورید مرکزی همراه با محلول‌های دکستروز هیپرتونیک و لیپید. نیاز به تأیید پزشک.",
                contraindications = "اختلال شدید الکترولیت و اسید-باز، کاهش حجم خون اصلاح‌نشده، آنوری، نقص متابولیسم اسیدهای آمینه مادرزادی، هیپرآمونمی شدید و بیماری شدید کبدی در کمای کبدی",
                precautions = "نارسایی احتقانی قلب (خطر اورلود حجم)، نارسایی کلیه، نوزادان نارس",
                sideEffects = "Met: عدم تعادل الکترولیتی، اسیدوز متابولیک، هایپراسمولاریتی، هایپرآمونمی، آزوتِمی پره‌رنال. CV: هیپروولمی، نارسایی قلبی و ترومبوفلبیت ورید در مصرف از ورید محیطی. تب و لرز و تهوع.",
                antidote = "ندارد (تنظیم سرعت انفوزیون و اصلاح الکترولیت‌ها)",
                drugInteractions = "تتراسایکلین‌ها اثر پروتئین‌سازی آمینواسیدها را کاهش می‌دهند؛ با بی‌کربنات سدیم و ویتامین K به دلیل رسوب و عدم سازگاری نباید همزمان در یک لاین مخلوط شود.",
                nursingConsiderations = "محلول بسیار پرخطر تغذیه وریدی - محلول‌های با غلظت بالای 5% حتماً باید از طریق کتتر ورید مرکزی (CVC) تجویز شوند؛ انفوزیون با پمپ با سرعت بسیار ثابت و بدون تغییر ناگهانی انجام شود؛ خط تزریق باید فیلتر داشته باشد؛ پایش دقیق قند خون، الکترولیت‌ها، آمونیاک، BUN/Cr و وزن روزانه.",
                calculationMethod = "weight_mg_kg",
                doseValue = 1200.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 2500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 155. Aminocaproic Acid
            Drug(
                drugName = "آمینوکاپروئیک اسید",
                genericNameEn = "Aminocaproic Acid",
                tradeNames = "Amicar",
                pharmClass = "مشتق سنتتیک اسید آمینه لیزین، مهارکننده فیبرینولیز",
                therapeuticClass = "هموستاتیک، ضد خونریزی، آنتیدوت ترومبولیتیک‌ها",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "محلول تزریقی 250 mg/mL (ویال 20 mL حاوی 5 g)؛ شربت 250 mg/mL؛ قرص 500 mg و 1000 mg",
                indications = "پیشگیری و درمان خونریزی‌های شدید ناشی از هیپرفیبرینولیز (جراحی قلب، پروستاتکتومی، هموفیلی، آپلازی مغز استخوان)؛ آنتیدوت اختصاصی مسمومیت و خونریزی با استرپتوکیناز، آلتپلاز یا اوروکیناز.",
                adultDoseDisplay = "لودینگ دوز: 4 تا 5 گرم وریدی رقیق‌شده در 250 میلی‌لیتر سرم طی یک ساعت، سپس انفوزیون مداوم 1 گرم در ساعت (یا 1 g هر ساعت خوراکی) تا زمان کنترل خونریزی (حداکثر 30 گرم در 24 ساعت). نیاز به تأیید پزشک.",
                contraindications = "انعقاد داخل عروقی منتشر فعال (DIC) بدون مصرف هپارین، هماچوری از مجاری ادراری فوقانی (به علت خطر تشکیل لخته انسدادی در حالب و مثانه)",
                precautions = "بیماری قلبی، کبدی یا کلیوی، سابقه ترومبوز ورید عمقی یا آمبولی ریه",
                sideEffects = "CV: ترومبوز، افت فشار خون و برادی‌کاردی یا آریتمی در تزریق سریع وریدی. MS: میوپاتی، رابدومیولیز و ضعف عضلانی شدید همراه با افزایش CPK و میوگلوبینوری. CNS: سردرد، سرگیجه، تشنج. GI: تهوع، کرامپ، اسهال.",
                antidote = "ندارد (هپارین در صورت بروز ترومبوز)",
                drugInteractions = "مصرف همزمان با قرص‌های ضدبارداری خوراکی (استروژن‌ها) یا کنسانتره‌های کمپلکس پروترومبین خطر ترومبوآمبولی کشنده را به شدت افزایش می‌دهد.",
                nursingConsiderations = "تزریق بولوس سریع و مستقیم رقیق‌نشده وریدی به دلیل ایجاد افت شدید فشار خون و آریتمی ممنوع است؛ باید در دکستروز 5% یا سالین رقیق شده و طی حداقل 30 تا 60 دقیقه انفوزیون شود؛ در مصرف طولانی‌مدت آنزیم‌های عضلانی (CPK) و عملکرد کلیه پایش شوند؛ مراقب لخته در سوند ادراری باشید.",
                calculationMethod = "fixed",
                doseValue = 4000.0,
                concentrationMgMl = 250.0,
                maxSafeDose = 30000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 156. A.S.A Codeine
            Drug(
                drugName = "آ.اس.آ کدئین",
                genericNameEn = "A.S.A codeine",
                tradeNames = "Empirin with Codeine",
                pharmClass = "ترکیب سالیسیلات (NSAID) و مخدر ضعیف",
                therapeuticClass = "ضد درد ترکیبی، ضد تب، ضد التهاب",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص حاوی Acetylsalicylic Acid 500 mg + Codeine Phosphate 10 mg",
                indications = "تسکین دردهای حاد و خفیف تا متوسط مانند دردهای اسکلتی-عضلانی، سردرد، دندان‌درد، دیسمنوره و دردهای پس از تروما.",
                adultDoseDisplay = "بزرگسالان: 1 تا 2 قرص خوراکی هر 4 تا 6 ساعت همراه با یک لیوان پر از آب و بعد از غذا (حداکثر 8 قرص در 24 ساعت). نیاز به تأیید پزشک.",
                contraindications = "زخم فعال گوارشی، آسم حساس به سالیسیلات، تمایل به خونریزی و هموفیلی، کودکان و نوجوانان مبتلا به عفونت‌های ویروسی (خطر سندرم ری کشنده)، نارسایی شدید کبدی یا کلیوی",
                precautions = "آسم، بیماری مزمن انسدادی ریه، سابقه زخم معده، سابقه سوءمصرف اپیوئیدها",
                sideEffects = "GI: سوزش سر دل، درد معده، تهوع، یبوست ناشی از کدئین، خونریزی گوارشی پنهان. CNS: خواب‌آلودگی، سرگیجه، سرخوشی، سردرد. Resp: دپرسیون تنفسی در دوزهای بالا.",
                antidote = "نالوکسان (برای بخش کدئین)؛ قلیایی کردن ادرار با بی‌کربنات سدیم و همودیالیز (برای مسمومیت با سالیسیلات)",
                drugInteractions = "با وارفارین و هپارین خطر خونریزی شدید افزایش می‌یابد؛ الکل و سایر سداتیوها دپرسیون CNS را تشدید و آسیب معده را زیاد می‌کنند؛ سمیت متوترکسات افزایش می‌یابد.",
                nursingConsiderations = "داروی پرخطر ترکیبی مخدر - همراه غذا یا با یک لیوان کامل آب مصرف شود تا عوارض گوارشی به حداقل برسد؛ در کودکان به دلیل خطر سندرم ری به هیچ وجه تجویز نشود؛ برای پیشگیری از یبوست ناشی از کدئین رژیم پرفیبر و مایعات زیاد توصیه شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 157. Asparaginase
            Drug(
                drugName = "آسپاراژیناز",
                genericNameEn = "Asparginase",
                tradeNames = "Kidrolase/Elspar",
                pharmClass = "آنزیم پروتئینی اختصاصی فاز G1 چرخه سلولی",
                therapeuticClass = "ضد نئوپلاسم و داروی شیمی‌درمانی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال تزریقی 10,000 IU (پودر برای بازسازی)",
                indications = "درمان لوسمی لنفوبلاستیک حاد (ALL) در ترکیب با سایر داروهای شیمی‌درمانی جهت القای بهبودی.",
                adultDoseDisplay = "به تنهایی: 200 IU/kg/day وریدی برای 28 روز؛ در رژیم‌های ترکیبی: 6000 IU/m² عضلانی یا وریدی در روزهای مشخص پروتکل شیمی‌درمانی. نیاز به تأیید پزشک.",
                contraindications = "سابقه پانکراتیت حاد یا مزمن، واکنش‌های آنافیلاکتیک شدید قبلی به آسپاراژیناز، حوادث ترومبوتیک جدی در درمان‌های قبلی",
                precautions = "اختلال عملکرد کبد، بارداری، دیابت قندی (به علت مهار ترشح انسولین)",
                sideEffects = "واکنش‌های آلرژیک: شوک آنافیلاکسی در 20-35% بیماران، کهیر، برونکواسپاسم و تب. GI/غدد: پانکراتیت حاد هموراژیک کشنده، هیپرگلیسمی شدید و دیابت، تهوع و استفراغ. کبد: سمیت شدید کبدی، کاهش آلبومین و کلسترول. انعقاد: کاهش فاکتورهای انعقادی (فیبرینوژن) و آنتی‌ترومبین III با خطر همزمان خونریزی و ترومبوز مغزی. CNS: کنفوزیون، کما و لتارژی.",
                antidote = "ندارد (اپی‌نفرین در آنافیلاکسی؛ انسولین در هیپرگلیسمی)",
                drugInteractions = "همراه متوترکسات اثر ضد توموری آنتاگونیزه می‌شود (باید با فاصله تجویزشوند)؛ همراه پردنیزون خطر هیپرگلیسمی به شدت افزایش می‌یابد؛ همراه وین‌کریستین سمیت عصبی و خونی تشدید می‌شود.",
                nursingConsiderations = "داروی شیمی‌درمانی بسیار پرخطر - انجام تست پوستی آلرژی (انجام اینترادرمال 0.1 mL از محلول 20 IU/mL) قبل از شروع درمان اولیه الزامی است؛ اپی‌نفرین، آنتی‌هیستامین و اکسیژن حین تزریق بر بالین بیمار آماده باشد؛ پایش مکرر سطح آمیلاز/لیپاز، گلوکز خون، LFT، فیبرینوژن و PT/PTT؛ در تزریق عضلانی حجم تزریق در یک محل نباید از 2 mL بیشتر شود.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 6000.0,
                concentrationMgMl = 1000.0,
                maxSafeDose = 10000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 158. Amrinone Lactate (Inamrinone)
            Drug(
                drugName = "آمرینون لاکتات",
                genericNameEn = "Lactate Amrinone",
                tradeNames = "Inocor/Inecor",
                pharmClass = "مهارکننده فسفودی‌استراز نوع 3 (PDE-3)",
                therapeuticClass = "اینوتروپیک مثبت، وازودیلاتور (اینودیلاتور)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "آمپول تزریقی 100 mg/20 mL (5 mg/mL)",
                indications = "درمان کوتاه‌مدت نارسایی احتقانی قلب شدید و مقاوم به دیژیتال و دیورتیک‌ها (CHF با برون‌ده پایین).",
                adultDoseDisplay = "دوز بولوس لودینگ: 0.75 mg/kg وریدی آهسته طی 2 تا 3 دقیقه، سپس انفوزیون مداوم وریدی با سرعت 5 تا 10 mcg/kg/min (حداکثر دوز روزانه 10 mg/kg). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات بیسولفیت یا آمرینون، بیماری شدید دریچه‌ای آئورت یا ریوی تنگی‌دهنده",
                precautions = "انفارکتوس حاد میوکارد (MI)، ترومبوسیتوپنی پیشین، آریتمی‌های فوق‌بطنی یا بطنی",
                sideEffects = "Hem: ترومبوسیتوپنی وابسته به دوز (افت پلاکت در 2.4% بیماران). CV: آریتمی‌های بطنی، تاکی‌کاردی و افت فشار خون. GI: تهوع، استفراغ، درد شکم و سمیت کبدی. Derm: سوزش موضعی در محل تزریق.",
                antidote = "ندارد (قطع انفوزیون و تجویز وازوپرسورها در افت فشار)",
                drugInteractions = "رسوب فوری با محلول‌های حاوی دکستروز یا فوروزماید (در یک لاین یا سرنگ مخلوط نشود)؛ با وازودیلاتورها اثر کاهنده فشار خون تشدید می‌شود.",
                nursingConsiderations = "داروی بسیار پرخطر اینوتروپیک - نیاز به دابل‌چک؛ فقط باید با نرمال‌سالین رقیق شود؛ هرگز در محلول‌های قندی دکستروز حل نشود؛ پایش مداوم EKG، فشار خون، پلاکت‌ها (CBC) و تست‌های کبدی؛ انفوزیون از طریق پمپ و ترجیحاً ورید مرکزی.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.75,
                concentrationMgMl = 5.0,
                maxSafeDose = 10.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 159. Amyl Nitrite
            Drug(
                drugName = "آمیل نیتریت",
                genericNameEn = "Amyl Nitrite",
                tradeNames = "Amyl Nitrite Inhalant",
                pharmClass = "نیتریت فرار و وازودیلاتور سریع‌الاثر",
                therapeuticClass = "آنتیدوت اورژانسی سیانید، ضد آنژین صدری حاد",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول/آمپول پارچه‌ای شکننده استنشاقی 0.18 mL و 0.3 mL (Crushable ampules)",
                indications = "پروتکل اورژانسی درمان مسمومیت با سیانید (ایجاد متهموگلوبینمی جهت به دام انداختن سیانید)؛ تسکین فوری حمله آنژین صدری حاد.",
                adultDoseDisplay = "مسمومیت سیانید: شکستن آمپول درون گاز/دستمال و استنشاق بخارات به مدت 15 تا 30 ثانیه در هر دقیقه تا زمان آماده شدن سدیم نیتریت وریدی؛ آنژین: استنشاق 1 آمپول به مدت 15-30 ثانیه در حالت نشسته یا خوابیده. نیاز به تأیید پزشک.",
                contraindications = "خونریزی حاد مغزی، ترومای سر و افزایش فشار داخل جمجمه، گلوکوم، آنمی شدید، افت شدید فشار خون",
                precautions = "سالمندان، مصرف همزمان مهارکننده‌های PDE-5 (سیلدنافیل)",
                sideEffects = "CV: هیپوتانسیون ارتوستاتیک شدید، سنکوپ، گرگرفتگی شدید صورت و تاکی‌کاردی رفلکسی. CNS: سردرد ضربان‌دار شدید، سرگیجه و ضعف. Hem: متهموگلوبینمی شدید در مصرف بیش از حد.",
                antidote = "متیلن بلو (Methylene Blue) در صورت متهموگلوبینمی سمی و بیش از حد",
                drugInteractions = "مصرف همزمان با سیلدنافیل، تادالافیل و واردنافیل باعث افت کشنده فشار خون و شوک کاردیوژنیک می‌شود.",
                nursingConsiderations = "فرآورده به شدت قابل اشتعال و فرار است؛ بیمار باید حین استنشاق حتماً درازکشیده یا نشسته باشد تا از افتادن ناشی از سنکوپ جلوگیری شود؛ بوی بسیار تند و مشخصی دارد؛ در اورژانس مسمومیت با سیانید تا رسیدن نیتریت سدیم وریدی بلافاصله استفاده شود.",
                calculationMethod = "fixed",
                doseValue = 0.3,
                concentrationMgMl = null,
                maxSafeDose = 0.6,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 160. Anthocyanoside A
            Drug(
                drugName = "آنتوسیانوزید A",
                genericNameEn = "Anthocyanoside A",
                tradeNames = "E-Difrarel",
                pharmClass = "بیوفلاوونوئید و بتاکاروتن (عصاره بیلبری)",
                therapeuticClass = "محافظت‌کننده عروقی، بهبود رتینوپاتی و خونریزی مویرگی",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص روکش‌دار حاوی Anthocyanosides 100 mg + Beta-carotene 5 mg",
                indications = "درمان کمکی در شکنندگی مویرگی، اکیموز و پتشی، نارسایی وریدی-لنفاوی مزمن، رتینوپاتی دیابتی و شب‌کوری.",
                adultDoseDisplay = "بزرگسالان: 3 تا 6 قرص در روز به صورت منقسم همراه با وعده‌های غذایی به مدت 20 روز در هر ماه. نیاز به تأیید پزشک.",
                contraindications = "بارداری (به دلیل مقادیر بالای بتاکاروتن)",
                sideEffects = "اختلالات خفیف گوارشی، تهوع یا سوزش معده گذرا.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "همراه با وعده غذایی مصرف شود؛ رژیم درمانی طبق دستور دوره‌ای تکرار می‌شود.",
                calculationMethod = "fixed",
                doseValue = 3.0,
                concentrationMgMl = null,
                maxSafeDose = 6.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 161. Anti-D Immune Globulin
            Drug(
                drugName = "ایمنوگلوبولین ضد D",
                genericNameEn = "Anti-D Immune Globulin",
                tradeNames = "RhoGAM/Gamulin Rh",
                pharmClass = "ایمونوگلوبولین اختصاصی انسانی ضد آنتی‌ژن Rho(D)",
                therapeuticClass = "پیشگیری از حساسیت ارهاش (Rh Isoimmunization)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "سرنگ از پیش پرشده عضلانی 250 mcg (1250 IU) و 300 mcg (1500 IU)",
                indications = "پیشگیری از تشکیل آنتی‌بادی ضد Rho(D) در زنان باردار Rh منفی با نوزاد Rh مثبت، پس از زایمان، سقط جنین، حاملگی خارج رحمی، آمنیوسنتز یا انتقال تصادفی خون Rh مثبت به فرد Rh منفی.",
                adultDoseDisplay = "پس از زایمان نوزاد Rh مثبت: یک دوز 300 میکروگرم (1500 IU) عضلانی عمیق ظرف حداکثر 72 ساعت پس از زایمان؛ پروفیلاکسی هفته 28 بارداری: یک دوز 300 mcg عضلانی؛ پس از سقط: 250 تا 300 mcg. نیاز به تأیید پزشک.",
                contraindications = "افراد Rh مثبت، زنان Rh منفی با سابقه وجود آنتی‌بادی ضد D در سرم، سابقه آنافیلاکسی به ایمونوگلوبولین‌های انسانی",
                precautions = "کمبود انتخابی IgA (خطر واکنش آنافیلاکتوئید)",
                sideEffects = "درد، قرمزی و تورم در محل تزریق، تب خفیف، سردرد، درد عضلانی. واکنش‌های آلرژیک نادر.",
                antidote = "ندارد (اپی‌نفرین در صورت آنافیلاکسی)",
                drugInteractions = "پاسخ ایمنی به واکسن‌های ویروسی زنده (سرخک، سرخجه، اوریون) را تا 3 ماه مهار می‌کند (باید فاصله زمانی رعایت شود).",
                nursingConsiderations = "تزریق فقط به صورت عضلانی عمیق در عضله دلتوئید یا گلوتئال انجام شود و هرگز وریدی تزریق نشود مگر فرم‌های اختصاصی وریدی؛ زمان طلایی تزریق حداکثر ظرف 72 ساعت پس از زایمان یا سقط است؛ بررسی نمونه خون بندناف نوزاد جهت تعیین گروه و Rh و انجام تست کومبس غیرمستقیم مادر.",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 162. Antihemophilic Factor (Factor VIII)
            Drug(
                drugName = "فاکتور ضدهموفیلی VIII",
                genericNameEn = "Antihemophilic Factor (VIII)",
                tradeNames = "Profilate/Bioclate/Helixate",
                pharmClass = "کنسانتره فاکتور انعقادی VIII خالص یا نوترکیب",
                therapeuticClass = "عامل ضد هموفیلی A، هموستاتیک",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تزریقی پودر لیوفیلیزه 250 U، 500 U و 1000 U همراه حلال استریل",
                indications = "درمان و پیشگیری از خونریزی‌های حاد در بیماران مبتلا به هموفیلی کلاسیک A (کمبود مادرزادی فاکتور VIII) و کنترل خونریزی حین اعمال جراحی.",
                adultDoseDisplay = "خونریزی خفیف: 10 تا 15 IU/kg وریدی جهت رساندن سطح فاکتور به 20-30%؛ خونریزی شدید/جراحی عمده: 40 تا 50 IU/kg وریدی جهت رساندن سطح به 80-100%، سپس دوزهای نگهدارنده هر 8 تا 12 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده به فرآورده‌های گاوی/موشی یا فاکتور VIII",
                precautions = "بیماران با مهارکننده‌های فاکتور VIII (توسعه آنتی‌بادی مهارکننده)",
                sideEffects = "تب، لرز، سردرد، تهوع، گرگرفتگی، افت فشار خون گذرا، کهیر و واکنش‌های آنافیلاکتوئید؛ تشکیل آنتی‌بادی مهارکننده فاکتور VIII.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "ویال و حلال قبل از بازسازی به دمای اتاق برسند؛ از تکان دادن شدید محلول خودداری شود تا کف نکند؛ انفوزیون وریدی آهسته با سرعت حداکثر 2 تا 10 mL/min انجام شود؛ علائم حیاتی و نبض قبل و حین تزریق پایش شود؛ سطح فاکتور VIII و PTT کنترل شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 30.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 50.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 163. Antihemorrhoid
            Drug(
                drugName = "آنتی‌هموروئید",
                genericNameEn = "Antihemorrhoid",
                tradeNames = "Xyloproct",
                pharmClass = "ترکیب بی‌حس‌کننده موضعی، کورتیکواستروئید و قابض",
                therapeuticClass = "ضد التهاب، بی‌حس‌کننده و درمان هموروئید موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "شیاف رکتال و پماد مقعدی حاوی Lidocaine + Hydrocortisone acetate + Aluminum subacetate + Zinc oxide",
                indications = "تسکین علامتی درد، سوزش، خارش و التهاب ناشی از هموروئید داخلی و خارجی، شقاق مقعد (فیشر) و پروکتیت.",
                adultDoseDisplay = "پماد یا شیاف: یک عدد شیاف یا مقدار کافی پماد مقعدی 1 تا 2 بار در روز (ترجیحاً صبح و شب و بعد از اجابت مزاج). نیاز به تأیید پزشک.",
                contraindications = "عفونت‌های باکتریایی، ویروسی یا قارچی درمان‌نشده ناحیه مقعد، حساسیت به بی‌حس‌کننده‌های آمیدی",
                sideEffects = "سوزش موضعی خفیف، در مصرف طولانی آتروفی پوست و مخاط ناحیه مقعد.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "قبل از استعمال، ناحیه به آرامی تمیز و خشک شود؛ مصرف طولانی‌مدت به دلیل خطر آتروفی پوست و جذب سیستمیک کورتون توصیه نمی‌شود؛ رژیم پرفیبر و مصرف آب کافی جهت رفع یبوست به بیمار آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 164. Antihistamine Decongestant
            Drug(
                drugName = "آنتی‌هیستامین دکونژستانت",
                genericNameEn = "Antihistamin Decongestant",
                tradeNames = "Naldecon",
                pharmClass = "ترکیب آنتی‌هیستامین و سمپاتومیمتیک",
                therapeuticClass = "ضد احتقان بینی، ضد آلرژی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص و شربت حاوی Chlorpheniramine maleate 2.5 mg + Phenylephrine HCl 5 mg + Phenylpropanolamine HCl 20 mg",
                indications = "کاهش احتقان بینی و سینوس‌ها، عطسه، آبریزش بینی و خارش چشم ناشی از رینیت آلرژیک و سرماخوردگی.",
                adultDoseDisplay = "بزرگسالان: 1 قرص یا 10 میلی‌لیتر شربت خوراکی هر 6 تا 8 ساعت (حداکثر 3 تا 4 بار در روز)؛ کودکان 6 تا 12 سال: نصف دوز بزرگسالان. نیاز به تأیید پزشک.",
                contraindications = "هیپرتانسیون شدید، بیماری شدید عروق کرونر، گلوکوم زاویه بسته، مصرف همزمان MAOIs",
                precautions = "دیابت، هیپرتیروئیدیسم، بزرگی پروستات، نارسایی کلیه",
                sideEffects = "خواب‌آلودگی، گیجی، بی‌خوابی، تپش قلب، افزایش فشار خون، خشکی دهان، تاری دید و احتباس ادرار.",
                antidote = "ندارد",
                drugInteractions = "همراه با MAOIها باعث بحران فشار خون می‌شود؛ با آرام‌بخش‌ها خواب‌آلودگی تشدید می‌شود.",
                nursingConsiderations = "به دلیل ایجاد خواب‌آلودگی از رانندگی خودداری شود؛ در بیماران مبتلا به فشار خون بالا با احتیاط مصرف شود؛ در شیردهی به ویژه مادران نوزادان نارس ممنوع است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 165. Antihistamine Decongestant SR
            Drug(
                drugName = "آنتی‌هیستامین دکونژستانت اس‌آر",
                genericNameEn = "Antihistauin Decongestant SR",
                tradeNames = "Dimetapp Extentabs",
                pharmClass = "آنتی‌هیستامین و دکونژستانت آهسته‌رهش",
                therapeuticClass = "ضد آلرژی، ضد احتقان طولانی‌اثر",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص آهسته‌رهش حاوی Brompheniramine maleate 12 mg + Phenylephrine HCl 15 mg + Phenylpropanolamine HCl 15 mg",
                indications = "کاهش طولانی‌مدت احتقان مخاط بینی و مجاری تنفسی فوقانی در رینیت آلرژیک فصلی و سرماخوردگی.",
                adultDoseDisplay = "بزرگسالان و بالای 12 سال: 1 قرص خوراکی هر 12 ساعت (حداکثر 2 قرص در 24 ساعت). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، فشار خون بالا، مصرف MAOIها طی 14 روز اخیر",
                sideEffects = "خواب‌آلودگی، خشکی دهان و بینی، افزایش ضربان قلب، سرگیجه.",
                antidote = "ندارد",
                nursingConsiderations = "قرص‌های پیوسته‌رهش نباید خرد یا جویده شوند و باید با یک لیوان کامل آب بلعیده شوند.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 166. Antiscorpion Venom Serum
            Drug(
                drugName = "سرم آنتی‌اسکورپیون",
                genericNameEn = "Antiscorpion Venom Serum",
                tradeNames = "Antivenum Scorpion Polyvalent",
                pharmClass = "سرم ایمنی هترولوگ تصفیه‌شده اسبی",
                therapeuticClass = "آنتی‌توکسین پلی‌والان خنثی‌کننده سم عقرب",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 5 mL",
                indications = "خنثی‌سازی سم و درمان عقرب‌زدگی در بزرگسالان و کودکان دارای علائم موضعی شدید یا سیستمیک.",
                adultDoseDisplay = "1 تا 2 آمپول (5 تا 10 میلی‌لیتر) وریدی بسیار آهسته یا عضلانی؛ در موارد مسمومیت حاد و در کودکان ممکن است تا 3-4 آمپول نیاز باشد. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف مطلق در مسمومیت شدید وجود ندارد",
                precautions = "سابقه آلرژی به فرآورده‌های سرمی اسبی",
                sideEffects = "واکنش‌های آنافیلاکتیک و آنافیلاکتوئید، افت فشار خون، برونکواسپاسم، بیماری سرم (Serum Sickness با تب و درد مفاصل پس از 7 تا 14 روز).",
                antidote = "ندارد (اپی‌نفرین و آنتی‌هیستامین در دسترس باشد)",
                drugInteractions = "",
                nursingConsiderations = "انجام تست پوستی حساسیت قبل از تزریق طبق دستورالعمل؛ اپی‌نفرین 1:1000 و تجهیزات احیا آماده باشد؛ تزریق وریدی باید بسیار آهسته (طی 10-15 دقیقه) انجام شود؛ پایش دقیق علائم حیاتی و علائم نوروتوکسیک و همولیز.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 167. Antisnake Venom Serum
            Drug(
                drugName = "سرم آنتی‌اسنک ونوم",
                genericNameEn = "Antisnak Venom Serum",
                tradeNames = "Polyvalent Snake Antivenom",
                pharmClass = "سرم ایمنی پلی‌والان هترولوگ تصفیه‌شده اسبی",
                therapeuticClass = "آنتی‌توکسین خنثی‌کننده سم مارهای سمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تزریقی 10 mL",
                indications = "درمان گزیدگی مارهای سمی (افعی‌ها و کبرا) با علائم پیشرونده موضعی (تورم پیشرونده) یا مسمومیت سیستمیک (اختلال انعقادی، شوک، علائم عصبی).",
                adultDoseDisplay = "مسمومیت خفیف: 2 تا 4 ویال؛ مسمومیت متوسط تا شدید: 5 تا 10 ویال رقیق‌شده در 250 تا 500 میلی‌لیتر نرمال‌سالین به صورت انفوزیون وریدی طی 1 ساعت. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف مطلق در مسمومیت حاد تهدیدکننده حیات وجود ندارد",
                precautions = "حساسیت به پروتئین‌های اسبی",
                sideEffects = "واکنش آنافیلاکسی شدید و شوک، کهیر، برونکواسپاسم، بیماری سرم (تب، درد مفصلی و نفریت چند روز پس از تزریق).",
                antidote = "ندارد (اپی‌نفرین و کورتیکواستروئیدها برای آنافیلاکسی)",
                drugInteractions = "از تجویز داروهای مسکن مخدر تضعیف‌کننده تنفس در سموم نوروتوکسیک پرهیز شود.",
                nursingConsiderations = "تست حساسیت پوستی قبل از انفوزیون انجام شود؛ ترجیحاً به صورت انفوزیون وریدی در سالین داده شود؛ اندام گزیده شده ثابت و بدون تحرک نگه داشته شود؛ محیط دور اندام هر 15-30 دقیقه جهت بررسی پیشرفت ادم اندازه‌گیری شود؛ پایش PT/PTT، فیبرینوژن و ادرار از نظر هماچوری.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = null,
                maxSafeDose = 15.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 168. Apomorphine Hydrochloride
            Drug(
                drugName = "آپومورفین HCl",
                genericNameEn = "Apomorphine HCl",
                tradeNames = "Apokyn",
                pharmClass = "آگونیست قوی غیرارگوتی گیرنده دوپامین (D1/D2)",
                therapeuticClass = "ضد پارکینسون، درمان دوره‌های خاموشی (Off episodes)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 10 mg/mL در کارتریج یا آمپول",
                indications = "درمان حملات حاد خاموشی و ناتوانی حرکتی شدید (Off episodes) در بیماری پارکینسون پیشرفته؛ کمک تشخیصی پاسخ دوپامینرژیک.",
                adultDoseDisplay = "تست تشخیصی/درمانی: شروع با 2 میلی‌گرم (0.2 mL) زیرجلدی، در صورت تحمل افزایش تدریجی با پله‌های 1-2 میلی‌گرم تا دوز مؤثر (معمولاً 2 تا 6 میلی‌گرم زیرجلدی بر حسب نیاز، حداکثر دوز منفرد 6 میلی‌گرم). نیاز به تأیید پزشک.",
                contraindications = "مصرف همزمان با آنتاگونیست‌های 5-HT3 (اندانسترون، گرانیسترون) به دلیل افت شدید فشار خون و از دست رفتن هوشیاری، حساسیت به متابی‌سولفیت",
                precautions = "افت فشار وضعیتی، بیماری قلبی‌عروقی، خواب‌آلودگی ناگهانی و حملات خواب، توهم و سایکوز",
                sideEffects = "تهوع و استفراغ بسیار شدید (نیاز به پیش‌درمان با تری‌متوبنزامید)، افت فشار ارتواستاتیک و سنکوپ، دیس‌کینزی، خواب‌آلودگی ناگهانی، توهم و گیجی، اکیموز در محل تزریق.",
                antidote = "ندارد (دوپامین/وازوپرسورها در افت شدید فشار)",
                drugInteractions = "مصرف همزمان با اندانسترون اکیداً ممنوع و کشنده است؛ داروهای کاهنده فشار خون اثر ارتوستاتیک را تشدید می‌کنند.",
                nursingConsiderations = "داروی بسیار پرخطر دوپامینرژیک - تزریق فقط زیرجلدی (SC) انجام شود و هرگز وریدی تزریق نشود؛ شروع درمان با داروی ضد تهوع تری‌متوبنزامید از 3 روز قبل الزامی است؛ فشار خون در حالت خوابیده و ایستاده قبل و در دقایق 20، 40 و 60 بعد از تزریق اندازه گرفته شود.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 6.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 169. Aprotinin
            Drug(
                drugName = "آپروتینین",
                genericNameEn = "Aprotinin",
                tradeNames = "Trasylol",
                pharmClass = "مهارکننده طبیعی پروتئازهای سرینی پپتیدی (کالیکرئین، پلاسمین)",
                therapeuticClass = "مهارکننده فیبرینولیز، کاهش‌دهنده خونریزی جراحی قلب",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "ویال تزریقی 10,000 KIU/mL (1.4 mg/mL) در ویال 100 و 200 mL",
                indications = "کاهش خونریزی و نیاز به انتقال خون در جراحی بای‌پس عروق کرونر (CABG) با پمپ قلبی-ریوی؛ درمان پانکراتیت حاد هموراژیک.",
                adultDoseDisplay = "جراحی قلب: دوز تست 10,000 KIU وریدی 10 دقیقه قبل، سپس دوز لودینگ 2 میلیون KIU طی 20-30 دقیقه پس از بیهوشی، 2 میلیون KIU به مایع پرایم پمپ، و انفوزیون پیوسته 500,000 KIU/hr حین عمل. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به پروتئین گاوی، دریافت قبلی آپروتینین طی 12 ماه گذشته (خطر آنافیلاکسی بسیار بالا)",
                precautions = "نارسایی کلیوی (خطر آسیب حاد توبولار کلیه)، اختلالات ترومبوتیک",
                sideEffects = "واکنش‌های آنافیلاکتیک مرگبار، نارسایی حاد کلیوی و افزایش کراتینین، انفارکتوس میوکارد و انسداد گرافت عروقی، سکته مغزی، ترومبوز ورید عمقی.",
                antidote = "ندارد",
                drugInteractions = "می‌تواند زمان سیلان ACT (Activated Clotting Time) در حضور هپارین را به طور مصنوعی بالا ببرد؛ اثر ترومبولیتیک‌ها (استرپتوکیناز) را مهار می‌کند.",
                nursingConsiderations = "تزریق حتماً از لاین ورید مرکزی اختصاصی انجام شود و با هیچ داروی دیگری مخلوط نشود؛ دوز آزمایشی (Test dose) حداقل 10 دقیقه قبل الزامی است؛ ترالی احیا و اپی‌نفرین در دسترس باشد؛ کراتینین و برون‌ده ادراری به دقت مانیتور شود.",
                calculationMethod = "fixed",
                doseValue = 2000000.0,
                concentrationMgMl = 10000.0,
                maxSafeDose = 6000000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 170. Arginine Hydrochloride
            Drug(
                drugName = "آرژینین HCl",
                genericNameEn = "Arginine HCl",
                tradeNames = "Gene-R/R-Gene 10",
                pharmClass = "اسید آمینه پایه‌ای و محرک ترشح هورمون هیپوفیز",
                therapeuticClass = "کمک تشخیصی ارزیابی ترشح هورمون رشد (GH)",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "محلول تزریقی 10% (100 mg/mL - 950 mOsmol/L) در باتل 300 mL",
                indications = "تست تحریک ترشح هورمون رشد جهت تشخیص کمبود هورمون رشد (هیپوپیتوئیتاریسم) در نارسایی رشد کودکان و بزرگسالان.",
                adultDoseDisplay = "بزرگسالان: 30 گرم (300 میلی‌لیتر محلول 10%) انفوزیون وریدی پیوسته طی 30 دقیقه؛ کودکان: 0.5 g/kg (5 mL/kg) وریدی طی 30 دقیقه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شدید، حاملگی",
                precautions = "نارسایی شدید کلیه یا کبد، اختلالات الکترولیتی و هیپرکالمی",
                sideEffects = "گرگرفتگی، تهوع و استفراغ، سردرد، بی‌حسی اندام‌ها، سوزش و فلبیت در محل تزریق وریدی، هایپرکالمی به دلیل شیفت پتاسیم.",
                antidote = "ندارد",
                drugInteractions = "استروژن‌ها و ضدبارداری‌های خوراکی پاسخ GH به آرژینین را افزایش می‌دهند.",
                nursingConsiderations = "بیمار باید از نیمه‌شب قبل ناشتا باشد و 30 دقیقه قبل از شروع تست در آرامش دراز بکشد؛ نمونه‌های خون برای سنجش GH در دقایق صفر، 30، 60، 90 و 120 گرفته شوند؛ انفوزیون از یک ورید مطمئن با سوزن مناسب به علت اسیدی بودن محلول انجام شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 500.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 30000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 171. Arsenic Trioxide
            Drug(
                drugName = "آرسنیک تری‌اکساید",
                genericNameEn = "Arsenic Trioxide",
                tradeNames = "Trisenox",
                pharmClass = "ترکیب آرسنیکال ضد نئوپلاسم",
                therapeuticClass = "شیمی‌درمانی ضد لوسمی پرومیلوستیک حاد (APL)",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "محلول تزریقی 1 mg/mL و 2 mg/mL (آمپول 10 mL)",
                indications = "القا و تثبیت بهبودی در بیماران مبتلا به لوسمی پرومیلوستیک حاد (APL) مقاوم به درمان یا عود کرده.",
                adultDoseDisplay = "القا (Induction): 0.15 mg/kg وریدی روزانه تا زمان بهبودی مغز استخوان (حداکثر 60 دوز)؛ تثبیت (Consolidation): 0.15 mg/kg روزانه برای 25 دوز طی 5 هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به آرسنیک، بارداری و شیردهی",
                precautions = "سندرم QT طولانی مادرزادی یا اکتسابی، نارسایی قلبی یا کلیوی، اختلال الکترولیت‌ها (هیپوکالمی، هیپومنیزیمی)",
                sideEffects = "CV: طولانی شدن فاصله QT/QTc، آریتمی تورساد دی پوینت (Torsades de Pointes) و بلوک AV کامل. سندرم تمایز APL (تب، تنگی نفس، افزایش وزن، پلورال افیوژن و نارسایی حاد ریوی کشنده). CNS: سردرد، سرگیجه، تشنج، ترمور و نوروپاتی محیطی. GI: تهوع، اسهال، درد شکم. Hem: لکوسیتوز، آنمی و ترومبوسیتوپنی.",
                antidote = "دیمرکاپرول (BAL) در مسمومیت حاد؛ دگزامتازون با دوز بالا در سندرم تمایز APL",
                drugInteractions = "مصرف همزمان با داروهای طولانی‌کننده فاصله QT (ضدآریتمی‌های کلاس IA و III، هالوپریدول، کینولون‌ها) خطر آریتمی کشنده را تشدید می‌کند؛ دیورتیک‌ها با دفع پتاسیم خطر آریتمی را زیاد می‌کنند.",
                nursingConsiderations = "داروی شیمی‌درمانی فوق‌العاده پرخطر - در 100 تا 250 میلی‌لیتر دکستروز 5% یا سالین رقیق شده و طی 1 تا 2 ساعت انفوزیون شود؛ مانیتورینگ مداوم EKG قبل و حین درمان الزامی است (اگر QTc > 500 ms باشد متوقف شود)؛ سطح پتاسیم (>4.0) و منیزیم (>1.8) باید قبل از شروع به حد نرمال برسد؛ علائم سندرم تمایز APL سریعاً گزارش و درمان با دگزامتازون آغاز گردد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.15,
                concentrationMgMl = 1.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 172. Artificial Saliva
            Drug(
                drugName = "بزاق مصنوعی",
                genericNameEn = "Artificial Saliva",
                tradeNames = "Salivart/Mouth Kote/Biotene",
                pharmClass = "محلول حاوی الکترولیت‌ها و مشتقات سلولز (کربوکسی‌متیل سلولز)",
                therapeuticClass = "مرطوب‌کننده دهان و برطرف‌کننده گزروستومی",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "اسپری، ژل دهانی و دهانشویه",
                indications = "تسکین خشکی شدید دهان (گزروستومی) ناشی از رادیوتراپی سر و گردن، سندرم شوگرن، داروها یا دیابت.",
                adultDoseDisplay = "اسپری یا ژل دهانی: 1 تا 2 پاف روی مخاط دهان و زبان بر حسب نیاز روزانه (معمولاً هر 2 تا 4 ساعت). نیاز به تأیید پزشک.",
                contraindications = "ندارد",
                precautions = "از بلع مقادیر بسیار زیاد خودداری شود",
                sideEffects = "عوارض جانبی گزارش نشده است.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "مستقیماً در دهان و روی زبان اسپری شود؛ حدود چند ثانیه در دهان چرخانده شود؛ مدت اثربخشی حدود 2 ساعت است؛ رعایت بهداشت دهان و دندان به دلیل کاهش اثر محافظتی بزاق طبیعی آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 10.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 173. Artificial Tears
            Drug(
                drugName = "اشک مصنوعی",
                genericNameEn = "Artificial Tears",
                tradeNames = "Moisture Drops/Tearisol/Refresh/HypoTears",
                pharmClass = "پلیمرهای روان‌کننده (پلی‌وینیل الکل، متیل سلولز، دکستران)",
                therapeuticClass = "مرطوب‌کننده چشم و التیام‌بخش خشکی قرنیه",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قطره چشمی 0.5% و 1% و ژل چشمی",
                indications = "تسکین خشکی چشم ناشی از کمبود ترشح اشک، سندرم شوگرن، لنز تماسی، باد، خستگی چشم و محافظت از قرنیه در بیهوشی.",
                adultDoseDisplay = "1 تا 2 قطره در چشم مبتلا 3 تا 4 بار در روز یا بر حسب نیاز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به مواد نگهدارنده",
                sideEffects = "تاری دید موقتی پس از چکاندن قطره.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "نوک قطره‌چکان با سطح چشم یا پلک تماس پیدا نکند؛ در صورت استفاده همزمان با سایر قطره‌های چشمی، حداقل 5 تا 10 دقیقه بین دو قطره فاصله داده شود؛ تا برطرف شدن تاری دید از رانندگی خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // 174. Azathioprine
            Drug(
                drugName = "آزاتیوپرین",
                genericNameEn = "Azathioprine",
                tradeNames = "Imuran/Azasan",
                pharmClass = "آنالوگ آنتی‌متابولیت پورین (پیش‌داروی 6-مرکاپتوپورین)",
                therapeuticClass = "سرکوب‌کننده قوی سیستم ایمنی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 50 mg؛ ویال تزریقی لیوفیلیزه 50 mg",
                indications = "پیشگیری از رد پیوند کلیه (در ترکیب با کورتیکواستروئیدها)؛ درمان آرتریت روماتوئید شدید و فعال مقاوم به درمان‌های معمول؛ بیماری التهابی روده (IBD/کرون).",
                adultDoseDisplay = "پیوند کلیه: 3 تا 5 mg/kg/day خوراکی یا وریدی در روز پیوند، سپس دوز نگهدارنده 1 تا 3 mg/kg/day؛ آرتریت روماتوئید: شروع با 1 mg/kg/day خوراکی و افزایش تدریجی تا حداکثر 2.5 mg/kg/day. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به آزاتیوپرین یا 6-مرکاپتوپورین، بارداری (تراتوژنیک)، آرتریت روماتوئید در زنان باردار",
                precautions = "نارسایی کلیوی یا کبدی، کمبود آنزیم تیومتیل‌ترانسفراز (TPMT) که باعث سرکوب شدید و کشنده مغز استخوان می‌شود",
                sideEffects = "Hem: سرکوب شدید مغز استخوان، لکوپنی، ترومبوسیتوپنی، آنمی و پان‌سیتوپنی. عفونت‌های فرصت‌طلب شدید و نئوپلازی‌ها (لنفوم). GI: تهوع، استفراغ، اسهال و پانکراتیت حاد. Hep: سمیت کبدی و یرقان انسدادی.",
                antidote = "ندارد",
                drugInteractions = "آلوپورینول و فبوکسوستات آنزیم گزانتین اکسیداز را مهار کرده و سمیت آزاتیوپرین را به شدت افزایش می‌دهند (در صورت لزوم مصرف همزمان، دوز آزاتیوپرین باید به 25 تا 33 درصد دوز معمول کاهش یابد)؛ ACEIها و کوتریموکسازول خطر لکوپنی را تشدید می‌کنند.",
                nursingConsiderations = "داروی بسیار پرخطر سرکوب‌کننده ایمنی - نیاز به دابل‌چک؛ پایش کامل CBC و پلاکت‌ها به صورت هفتگی در ماه اول و ماهانه در ادامه درمان؛ تست عملکرد کبد (LFT) مرتباً انجام شود؛ بیمار از نظر بروز هرگونه تب، گلودرد، خونریزی و عفونت آموزش داده شود؛ همراه غذا مصرف شود تا تحریک گوارشی کم شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 2.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 250.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-22",
                source = "داروهای ژنریک.pdf"
            ),

            // --- BATCH 9 DRUGS (B & C SERIES SUPPLEMENT) ---
            // 175. Benzoyl Peroxide
            Drug(
                drugName = "بنزوئیل پراکساید",
                genericNameEn = "Benzoyl Peroxide",
                tradeNames = "Accid/Acneran/Benzac/Benzogel/Zeroxin-5",
                pharmClass = "کراتولیتیک، ضد باکتری اکسیدان",
                therapeuticClass = "کراتولیتیک، ضد آکنه ولگاریس",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ژل 5% و 10%، لوسیون 5% و 10%، صابون 5% و 10%",
                indications = "درمان موضعی آکنه ولگاریس خفیف تا متوسط.",
                adultDoseDisplay = "ژل روزانه یک یا دو بار و لوسیون/صابون روزانه یک تا چهار بار روی موضع تمیز و خشک استفاده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، پوست ملتهب، ترک‌خورده یا بسیار نازک، کودکان زیر سن مجاز",
                precautions = "آسم، پوست بسیار حساس و آتوپیک",
                sideEffects = "Derm: اریتم، درماتیت تماسی، سوزش، پوسته‌ریزی، خشکی پوست و خارش موضعی.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با ترتینوئین یا سایر داروهای پوستی خشک‌کننده ممکن است تحریک پوستی شدید ایجاد کند.",
                nursingConsiderations = "ممکن است مو، ابرو و لباس یا پارچه را بی‌رنگ (دکلره) کند؛ خشک‌شدن و پوسته‌ریزی خفیف در ابتدای درمان طبیعی است؛ از تماس با چشم، دور دهان و مخاطات اکیداً خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 176. Benztropine Mesylate
            Drug(
                drugName = "بنزتروپین مزیلات",
                genericNameEn = "Benztropine Mesylate",
                tradeNames = "Cogentin/Akitan",
                pharmClass = "آنتی‌کولینرژیک سنتتیک مرکزی",
                therapeuticClass = "ضد پارکینسون، درمان واکنش‌های اکستراپیرامیدال (EPS)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 0.5 و 1 و 2 mg؛ آمپول تزریقی 2 mg/2 mL (1 mg/mL)",
                indications = "واکنش دیستونیک حاد ناشی از داروهای ضد جنون (آنتی‌سایکوتیک)، پارکینسونیسم و عوارض اکستراپیرامیدال (EPS).",
                adultDoseDisplay = "دیستونی حاد: 1 تا 2 میلی‌گرم عضلانی یا وریدی آهسته، قابل تکرار در صورت نیاز؛ عوارض اکستراپیرامیدال/پارکینسون: 1 تا 4 میلی‌گرم خوراکی روزانه در 1 یا 2 دوز منقسم. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه باریک یا بسته، انسداد گوارشی یا ادراری، میاستنی گراویس، کودکان زیر 3 سال",
                precautions = "هیپرتروفی خوش‌خیم پروستات (BPH)، تاکی‌آریتمی، سالمندان (حساسیت بالا به هذیان و گیجی)",
                sideEffects = "CNS: سرگیجه، کنفوزیون، توهم، تاری دید، اختلال حافظه. GI: خشکی دهان، یبوست شدید، تهوع. CV: تپش قلب، تاکی‌کاردی. GU: احتباس ادراری و سوزش. آنهیدروز (کاهش تعریق) و خطر گرمازدگی شدید.",
                antidote = "فیزوستیگمین سالیسیلات در مسمومیت حاد آنتی‌کولینرژیک شدید و دلیریوم",
                drugInteractions = "مصرف همزمان با سایر داروهای آنتی‌کولینرژیک، ضد افسردگی‌های سه‌حلقه‌ای (TCA)، آنتی‌هیستامین‌ها و فنوتیازین‌ها عوارض آنتی‌کولینرژیک را تشدید می‌کند؛ اثر پروکینتیک‌ها (متوکلوپرامید) را مهار می‌کند.",
                nursingConsiderations = "شروع و قطع دارو باید به صورت تدریجی باشد تا از عوارض بازگشتی جلوگیری شود؛ تزریق وریدی باید بسیار آهسته انجام گیرد؛ جذب و دفع ادرار و اجابت مزاج پایش شود؛ بیمار از ماندن در هوای گرم به دلیل کاهش تعریق پرهیز کند.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 6.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 177. Benzydamine HCl
            Drug(
                drugName = "بنزیدامین HCl",
                genericNameEn = "Benzydamine HCl",
                tradeNames = "Andolex/Tantum/Difflam",
                pharmClass = "مشتق دی‌متیل پروپیل آمین با خاصیت بی‌حس‌کننده موضعی",
                therapeuticClass = "ضد درد، ضد التهاب موضعی دهان و حلق (NSAID موضعی)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "محلول دهان‌شویه و اسپری موضعی مخاطی 0.15%",
                indications = "تسکین درد و التهاب حاد مخاط دهان و حلق، فارنژیت، استوماتیت، التهاب لثه (ژنژیویت) و پس از جراحی دندان یا تانسیلکتومی.",
                adultDoseDisplay = "15 میلی‌لیتر دهان‌شویه رقیق‌نشده (یا غرغره) هر 1.5 تا 3 ساعت در صورت نیاز، به مدت 20 تا 30 ثانیه در دهان چرخانده و سپس بیرون ریخته شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو یا ترکیبات آن",
                precautions = "نارسایی کلیوی شدید، بیماران آسمی و حساس به آسپرین",
                sideEffects = "احساس بی‌حسی یا سوزش موضعی در دهان، تغییر موقت حس چشایی، خشکی یا تشنگی دهان.",
                antidote = "ندارد",
                drugInteractions = "تداخل دارویی سیستمیک قابل توجهی گزارش نشده است.",
                nursingConsiderations = "محلول دهان‌شویه نباید بلعیده شود و پس از غرغره باید دور ریخته شود؛ در صورت احساس سوزش شدید می‌توان آن را با حجم مساوی آب رقیق کرد؛ از تماس با چشم خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = 1.5,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 178. Benzyl Benzoate
            Drug(
                drugName = "بنزیل بنزوات",
                genericNameEn = "Benzyl Benzoate",
                tradeNames = "Hemril/Pulemx/Benylate",
                pharmClass = "استر بنزیل الکل و اسید بنزوئیک",
                therapeuticClass = "ضد جرب (گال) و ضد شپش (اکتوپارازیتوسید)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "لوسیون موضعی 25%",
                indications = "درمان آلودگی به جرب (اسکابیز/گال) و درمان شپش سر، بدن و عانه (پدیکولوزیس).",
                adultDoseDisplay = "گال: پس از استحمام گرم، لوسیون 25% از گردن به پایین روی کل بدن مالیده شده و پس از 24 ساعت شسته می‌شود (در صورت لزوم روز بعد تکرار)؛ شپش: مالیدن به موها و شستشو پس از 12 تا 24 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو، پوست شدیداً ملتهب، زخمی یا ترشح‌دار، نوزادان نارس",
                precautions = "کودکان خردسال (رقیق‌سازی با آب توصیه می‌شود)، پایش از نظر درماتیت تماسی",
                sideEffects = "تحریک، سوزش شدید پوست و خارش موضعی، درماتیت تماسی؛ سوزش و تحریک شدید چشم در صورت تماس.",
                antidote = "ندارد",
                drugInteractions = "تداخل دارویی خاصی گزارش نشده است.",
                nursingConsiderations = "فقط برای استعمال خارجی؛ اکیداً از تماس با چشم و غشاهای مخاطی و مصرف خوراکی جلوگیری شود؛ تمامی لباس‌ها، ملافه‌ها و حوله‌های بیمار باید با آب داغ شسته شوند؛ درمان همزمان تمام افراد خانواده یا تماس‌های نزدیک توصیه می‌شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 250.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 179. Bephenium Hydroxynaphthoate
            Drug(
                drugName = "بفنیوم هیدروکسی‌نفتات",
                genericNameEn = "Bephenium Hydroxynaphthoate",
                tradeNames = "Alcopar",
                pharmClass = "آگونیست گیرنده کولینرژیک عضلانی انگل، مهارکننده عصبی-عضلانی انگل",
                therapeuticClass = "داروی ضد کرم (آنتی‌هلمینتیک)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "گرانول / ساشه 5 g (حاوی 2.5 گرم باز بفنیوم)",
                indications = "درمان آلودگی به کرم‌های قلابدار (Ancylostoma duodenale و Necator americanus) و آسکاریس لومبریکوئیدس.",
                adultDoseDisplay = "بزرگسالان و کودکان بالای 20 کیلوگرم: یک ساشه 5 گرمی خوراکی به صورت تک‌دوز صبح ناشتا (در عفونت نکاتیور ممکن است برای 3 روز متوالی تکرار شود). نیاز به تأیید پزشک.",
                contraindications = "منع مصرف مطلق شناخته‌شده‌ای ندارد؛ حساسیت مفرط",
                precautions = "آنمی شدید، بیماران به شدت ناتوان یا دچار سوءتغذیه، بیماران با فشار خون متغیر",
                sideEffects = "GI: تهوع، استفراغ، اسهال و کرامپ شکمی. CNS: سرگیجه و سردرد گذرا.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "دارو با معده خالی (صبح ناشتا) مصرف شود و حداقل تا یک ساعت پس از مصرف از خوردن غذا خودداری گردد؛ به علت طعم تلخ می‌توان گرانول را در آب‌میوه یا شیر حل کرد؛ مسهل پس از مصرف دارو لازم نیست.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 180. Beractant
            Drug(
                drugName = "براکتانت",
                genericNameEn = "Beractant",
                tradeNames = "Survanta",
                pharmClass = "عصاره طبیعی سورفکتانت ریوی گاوی اصلاح‌شده همراه با فسفولیپیدها و پروتئین‌های B و C",
                therapeuticClass = "سورفکتانت ریوی، درمان و پیشگیری سندرم دیسترس تنفسی نوزادان (RDS)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "سوسپانسیون داخل تراشه 25 mg/mL فسفولیپید (ویال‌های 4 و 8 mL)",
                indications = "پیشگیری و درمان سندرم زجر تنفسی (RDS یا بیماری غشای هیالن) در نوزادان نارس با وزن کم هنگام تولد.",
                adultDoseDisplay = "نوزادان: 4 mL/kg (معادل 100 mg/kg فسفولیپید) به صورت داخل تراشه‌ای از طریق سوند تغذیه در لوله تراشه در 4 نوبت با تغییر وضعیت بدن نوزاد؛ در صورت نیاز تا 4 دوز در 48 ساعت اول با فاصله حداقل 6 ساعت قابل تکرار است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سورفکتانت گاوی یا ترکیبات فرآورده",
                precautions = "خونریزی داخل جمجمه‌ای یا ریوی، ناهنجاری‌های شدید مادرزادی، شوک همودینامیک",
                sideEffects = "حین تجویز: برادی‌کاردی گذرا، افت اشباع اکسیژن (Desaturation)، انسداد لوله تراشه یا رفلکس سوسپانسیون. پس از تجویز: هایپروانتیلاسیون، پنوموتوراکس، هایپوکاپنی و خونریزی ریوی نوزادان.",
                antidote = "ندارد (تنظیم فوری پارامترهای ونتیلاتور و ساکشن تراشه)",
                drugInteractions = "تداخل دارویی مستقیمی ذکر نشده است.",
                nursingConsiderations = "داروی بسیار پرخطر بخش مراقبت‌های ویژه نوزادان (NICU) - نیاز به دابل‌چک؛ فقط داخل تراشه با مانیتورینگ پیوسته ضربان قلب و اکسیژن شریانی تجویز شود؛ سوسپانسیون به آرامی تا دمای اتاق گرم شود و از تکان دادن شدید آن اکیداً خودداری شود (کف می‌کند)؛ تا حداقل 1 ساعت پس از تجویز از ساکشن تراشه خودداری شود مگر در انسداد حاد لوله.",
                calculationMethod = "weight_mg_kg",
                doseValue = 100.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 181. Betacarotene
            Drug(
                drugName = "بتاکاروتن",
                genericNameEn = "Betacarotene",
                tradeNames = "Max-Caro/Provatene/Solatene",
                pharmClass = "کاروتنوئید، پروویتامین A و آنتی‌اکسیدان محلول در چربی",
                therapeuticClass = "محافظت‌کننده نوری پوست، پیش‌ساز ویتامین A",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول 15، 25 و 30 mg",
                indications = "کاهش شدت حساسیت به نور (حساسیت به نور خورشید) در بیماران مبتلا به پروتوپورفیری اریتروپوئتیک (EPP)؛ مکمل غذایی.",
                adultDoseDisplay = "پروتوپورفیری: 30 تا 300 میلی‌گرم خوراکی روزانه در دوزهای منقسم همراه غذا بر اساس پاسخ بالینی و سطح کاروتن سرم. نیاز به تأیید پزشک.",
                contraindications = "اسهال مزمن، سندرم‌های سوءجذب چربی یا استئاتوره شدید، حساسیت مفرط",
                precautions = "اختلال شدید عملکرد کلیه یا کبد، افراد سیگاری (خطر افزایش بروز سرطان ریه در دوزهای بالای مکمل)",
                sideEffects = "تغییر رنگ پوست به زرد-نارنجی یا طلایی (کاروتنودرمی که بی‌خطر و برگشت‌پذیر است)، اسهال گذرا، دردهای مفصلی (آرترالژی).",
                antidote = "ندارد",
                drugInteractions = "ارلیستات و کلستیرامین جذب بتاکاروتن را کاهش می‌دهند؛ در صورت مصرف بتاکاروتن نباید مکمل اضافی ویتامین A به صورت همزمان مصرف شود.",
                nursingConsiderations = "همراه با وعده غذایی حاوی چربی مصرف شود تا جذب آن تسهیل گردد؛ به بیمار اطمینان داده شود تغییر رنگ زرد پوست به معنای یرقان نیست (سفیدی چشم درگیر نمی‌شود)؛ اثرات محافظت نوری پس از 2 تا 6 هفته مصرف مداوم ظاهر می‌شود.",
                calculationMethod = "fixed",
                doseValue = 30.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 182. Betahistine HCl
            Drug(
                drugName = "بتاهیستین HCl",
                genericNameEn = "Betahistine HCl",
                tradeNames = "Bestin/Betaserc/Vertilox",
                pharmClass = "آنالوگ ضعیف هیستامین و آنتاگونیست قوی گیرنده‌های هیستامینی H3",
                therapeuticClass = "ضد سرگیجه، بهبود جریان خون گوش داخلی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 8 و 16 و 24 mg",
                indications = "کاهش علائم سرگیجه، وزوز گوش، کاهش شنوایی و تهوع ناشی از بیماری منییر (Ménière's disease).",
                adultDoseDisplay = "شروع با 8 تا 16 میلی‌گرم خوراکی 3 بار در روز همراه با غذا؛ دوز نگهدارنده 24 تا 48 میلی‌گرم در روز به صورت منقسم. نیاز به تأیید پزشک.",
                contraindications = "فئوکروموسیتوما (خطر تحریک ترشح کاتکول‌آمین‌ها و بحران فشار خون)، حساسیت مفرط",
                precautions = "آسم برونشیال (خطر برونکواسپاسم)، سابقه زخم پپتیک فعال گوارشی، بارداری و شیردهی",
                sideEffects = "CNS: سردرد، گیجی. GI: تهوع، استفراغ، سوء هاضمه و نفخ شکمی. Derm: راش، خارش پوستی و کهیر.",
                antidote = "ندارد (آنتی‌هیستامین‌ها در مصرف بیش از حد)",
                drugInteractions = "آنتی‌هیستامین‌ها اثرات درمانی بتاهیستین را مهار و خنثی می‌کنند؛ مهارکننده‌های MAO ممکن است اثر آن را تشدید کنند.",
                nursingConsiderations = "حتماً همراه یا بلافاصله پس از غذا مصرف شود تا عوارض گوارشی به حداقل برسد؛ پایش دوره‌ای علائم شنوایی و تعادل؛ در صورت سابقه آسم، وضعیت تنفسی بیمار پیگیری شود.",
                calculationMethod = "fixed",
                doseValue = 16.0,
                concentrationMgMl = null,
                maxSafeDose = 48.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 183. Betamethasone Disodium Phosphate
            Drug(
                drugName = "بتامتازون دی‌سدیم فسفات",
                genericNameEn = "Betamethasone Disodium Phosphate",
                tradeNames = "Betacortal/Betnesol/Celestone phosphate",
                pharmClass = "کورتیکواستروئید گلوکوکورتیکوئیدی با قدرت بالا و اثر ضدالتهابی قوی",
                therapeuticClass = "ضد التهاب استروئیدی موضعی چشمی، گوشی و بینی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی-گوشی-بینی 0.1%؛ پماد چشمی 0.1%",
                indications = "درمان حالات التهابی غیرعفونی ملتحمه، قرنیه و سگمان قدامی چشم؛ اوتیت اکسترن حاد و مزمن آلرژیک گوش؛ رینیت آلرژیک.",
                adultDoseDisplay = "چشمی: 1 تا 2 قطره هر 1 تا 2 ساعت در فاز حاد و سپس کاهش به 1 تا 2 قطره 3 تا 4 بار در روز؛ گوشی: 3 تا 4 قطره 2 تا 3 بار در روز در مجرای گوش. نیاز به تأیید پزشک.",
                contraindications = "عفونت‌های ویروسی حاد چشم (کراتیت هرپسی هرپس سیمپلکس)، عفونت‌های قارچی یا سل چشم یا گوش، سوراخ بودن پرده صماخ در مصرف گوشی",
                precautions = "گلوکوم، کاتاراکت، مصرف طولانی‌مدت (خطر افزایش IOP و آسیب عصب بینایی)",
                sideEffects = "سوزش و تحریک موضعی گذرا، افزایش فشار داخل چشمی (IOP)، ایجاد کاتاراکت ساب‌کپسولار خلفی، نازک شدن قرنیه و صلبیه، عفونت‌های ثانویه چشمی.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "در صورت مصرف چشمی طولانی بیش از 10 روز، پایش فشار داخل چشم (تونومتری) الزامی است؛ قبل از مصرف در گوش، سلامت پرده صماخ توسط پزشک تأیید شود؛ در عفونت‌های فعال ویروسی و قارچی هرگز تجویز نشود؛ قطع دارو باید به صورت تدریجی صورت گیرد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 184. Betaxolol (as HCl)
            Drug(
                drugName = "بتاکسولول",
                genericNameEn = "Betaxolol (as HCl)",
                tradeNames = "Betoptic/Betoptic S",
                pharmClass = "مسدودکننده انتخابی گیرنده بتا-1 آدرنرژیک (کاردیوسلکتیو)",
                therapeuticClass = "ضد گلوکوم چشمی، کاهنده فشار داخل چشم (IOP)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.5% و سوسپانسیون چشمی 0.25%",
                indications = "کاهش فشار داخل چشم در گلوکوم زاویه باز مزمن و هایپرتانسیون چشمی.",
                adultDoseDisplay = "1 قطره در چشم مبتلا دو بار در روز (هر 12 ساعت). نیاز به تأیید پزشک.",
                contraindications = "برادی‌کاردی سینوسی شدید، بلوک دهلیزی-بطنی درجه 2 یا 3، شوک کاردیوژنیک، نارسایی قلبی بارز و جبران‌نشده",
                precautions = "دیابت قندی (پوشاندن علائم تاکی‌کاردی ناشی از هیپوگلیسمی)، آسم یا COPD (گرچه کاردیوسلکتیو است اما در دوزهای بالا ممکن است برونکواسپاسم بدهد)",
                sideEffects = "EENT: سوزش، خارش، قرمزی، تاری دید، احساس جسم خارجی و خشکی چشم. سیستمیک: برادی‌کاردی خفیف، افت فشار خون، خستگی و افسردگی.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با بتابلوکرهای خوراکی یا مسدودکننده‌های کانال کلسیم (وراپامیل) خطر برادی‌کاردی و عوارض سیستمیک قلبی را تشدید می‌کند.",
                nursingConsiderations = "برای به حداقل رساندن جذب سیستمیک دارو، پس از چکاندن قطره گوشه داخلی چشم (مجرای نازولاکریمال) به مدت 1 تا 2 دقیقه فشرده شود؛ لنزهای تماسی قبل از مصرف خارج شوند و حداقل 15 دقیقه بعد قرار داده شوند؛ کنترل منظم فشار داخل چشم.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 185. Bethanechol Chloride
            Drug(
                drugName = "بتانکول کلراید",
                genericNameEn = "Bethanechol Chloride",
                tradeNames = "Duroid/Myotonachol/Urabeth/Urecholine",
                pharmClass = "استر کولین صناعی، آگونیست مستقیم گیرنده‌های موسکارینی",
                therapeuticClass = "محرک عضلات صاف مثانه و دستگاه گوارش (پاراسمپاتومیمتیک)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 10 و 25 و 50 mg",
                indications = "احتباس ادراری حاد غیرانسدادی پس از جراحی یا زایمان، آتونی نوروژنیک مثانه با احتباس، ریفلاکس گاستروازوفاژیال و گاستروپارزی.",
                adultDoseDisplay = "احتباس ادرار: 10 تا 50 میلی‌گرم خوراکی 3 تا 4 بار در روز با معده خالی (شروع معمول 10-25 میلی‌گرم). نیاز به تأیید پزشک.",
                contraindications = "انسداد مکانیکی مجاری ادراری یا روده، آسم برونشیال، بیماری شدید کرونری یا برادی‌کاردی، پرکاری تیروئید، زخم پپتیک فعال، صرع و پارکینسونیسم",
                precautions = "هیپوتانسیون وضعیتی، بیماری‌های التهابی حاد گوارشی، سالمندان",
                sideEffects = "کولینرژیک: تهوع، استفراغ، کرامپ شکمی، اسهال، ترشح بزاق فراوان، برادی‌کاردی، گرگرفتگی، تعریق، تنگی نفس، فوریت و تکرر ادراری.",
                antidote = "آتروپین سولفات (Atropine Sulfate) وریدی یا زیرجلدی 0.5 تا 1 mg",
                drugInteractions = "مهارکننده‌های کولین‌استراز سمیت کولینرژیک را تشدید می‌کنند؛ کینیدین، پروکائین‌آمید و داروهای آنتی‌کولینرژیک اثرات آن را خنثی می‌کنند.",
                nursingConsiderations = "دارو باید با معده خالی (۱ ساعت قبل یا ۲ ساعت بعد از غذا) مصرف شود تا از تهوع و استفراغ جلوگیری شود؛ آتروپین به عنوان آنتیدوت در دسترس باشد؛ کنترل دقیق برون‌ده ادرار (I&O)، فشار خون و نبض؛ به علت هیپوتانسیون وضعیتی بیمار با احتیاط بایستد.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 186. Biperiden
            Drug(
                drugName = "بای‌پریدین",
                genericNameEn = "Biperiden",
                tradeNames = "Akineton",
                pharmClass = "آنتی‌کولینرژیک سنتتیک انتخابی گیرنده‌های M1 مرکزی",
                therapeuticClass = "ضد پارکینسون، درمان علامتی واکنش‌های اکستراپیرامیدال (EPS)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 2 mg؛ قرص آهسته‌رهش 4 mg؛ آمپول تزریقی 5 mg/mL",
                indications = "درمان انواع علائم بیماری پارکینسون، رفع دیستونی حاد و عوارض اکستراپیرامیدال ناشی از داروهای آنتی‌سایکوتیک، کاهش اسپاسم مرتبط با آسیب نخاعی.",
                adultDoseDisplay = "عوارض حاد اکستراپیرامیدال: 2 تا 5 میلی‌گرم عضلانی یا وریدی آهسته؛ پارکینسون: شروع با 2 میلی‌گرم خوراکی 2 بار در روز و افزایش تدریجی تا حداکثر 16 میلی‌گرم در روز. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه بسته، مگاکولون، انسداد مکانیکی گوارشی، BPH شدید با احتباس ادرار، حساسیت مفرط",
                precautions = "دیس‌ریتمی قلبی و تاکی‌کاردی، سابقه تشنج، افراد مسن (خطر هذیان و زوال عقل)",
                sideEffects = "CNS: خواب‌آلودگی، سرگیجه، اختلال حافظه، کنفوزیون، توهم و بی‌قراری. GI: خشکی دهان، یبوست، تهوع. CV: افت فشار وضعیتی و تاکی‌کاردی. GU: احتباس ادرار. EENT: تاری دید و میدریاز.",
                antidote = "فیزوستیگمین در مسمومیت‌های حاد شدید",
                drugInteractions = "مصرف همزمان با سایر داروهای آنتی‌کولینرژیک، آمپی‌سیلین، فنوتیازین‌ها و ضد افسردگی‌های سه‌حلقه‌ای عوارض را تشدید می‌کند؛ اثر داروهای محرک کولینرژیک (نظیر بتانکول) را خنثی می‌کند.",
                nursingConsiderations = "برای کاهش عوارض گوارشی همراه یا بلافاصله پس از غذا مصرف شود؛ تزریق وریدی باید به آرامی در طول حداقل 2 دقیقه انجام شود و فشار خون و ضربان قلب کنترل گردد؛ رژیم غذایی پرفیبر و مایعات فراوان جهت جلوگیری از یبوست.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 16.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 187. Bisacodyl
            Drug(
                drugName = "بیزاکودیل",
                genericNameEn = "Bisacodyl",
                tradeNames = "Bisacolax/Dacodyl/Dulcolax/Theralax",
                pharmClass = "ملین محرک، مشتق دی‌فنیل متان",
                therapeuticClass = "ملین محرک روده، تخلیه‌کننده کولون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص با پوشش روده‌ای (Enteric-coated) 5 mg؛ شیاف رکتال اطفال 5 mg و بزرگسالان 10 mg",
                indications = "درمان یبوست کوتاه‌مدت، آماده‌سازی روده پیش از جراحی، کلونوسکوپی و معاینات رادیولوژیک گوارشی.",
                adultDoseDisplay = "خوراکی: 5 تا 15 میلی‌گرم (1 تا 3 قرص) شب‌ها قبل از خواب با یک لیوان آب؛ رکتال: یک شیاف 10 میلی‌گرم صبح‌ها در رکتوم قرار داده شود (اثر شیاف معمولاً طی 15 تا 60 دقیقه ظاهر می‌شود). نیاز به تأیید پزشک.",
                contraindications = "شکم حاد جراحی، آپاندیسیت، انسداد روده، فکال ایمپکشن، خونریزی بدون علت رکتال، شقاق یا هموروئید زخمی شدید، دهیدراتاسیون حاد",
                precautions = "بیماری‌های شدید قلبی-عروقی، پرهیز از مصرف مداوم بیش از 7 روز",
                sideEffects = "GI: کرامپ شدید شکمی، دل‌پیچه، تهوع، اسهال؛ سوزش و تحریک رکتوم با مصرف شیاف. مصرف طولانی: وابستگی به ملین و آتونی روده، اختلالات آب و الکترولیت (هیپوکالمی).",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با آنتی‌اسیدها، مهارکننده‌های پمپ پروتون (PPI) یا شیر پوشش روده‌ای قرص را زودتر در معده حل کرده و سوزش شدید معده ایجاد می‌کند (حداقل ۱ ساعت فاصله داده شود).",
                nursingConsiderations = "قرص روکش‌دار باید کاملاً بلعیده شود و هرگز خرد یا جویده نشود؛ با شیر یا آنتی‌اسیدها مصرف نشود؛ مصرف مایعات کافی در طول درمان توصیه گردد؛ بیمار از وابستگی به ملین و مصرف مداوم منع شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 188. Bismuth Subcitrate
            Drug(
                drugName = "بیسموت ساب‌سیترات",
                genericNameEn = "Bismuth Subcitrate (Bismuth Oxide)",
                tradeNames = "Bismol/Stomux/Bismed/Pepto",
                pharmClass = "نمک بیسموت نامحلول با اثر محافظت موکوزال و ضد باکتری",
                therapeuticClass = "ضد زخم پپتیک، داروی کمکی ریشه‌کنی هلیکوباکتر پیلوری",
                pregnancyCategory = "C (در سه‌ماهه سوم: D)",
                isHighRisk = false,
                availableForms = "قرص 120 mg (معادل 108 mg تری‌اکسید بیسموت)",
                indications = "درمان و تسریع ترمیم زخم‌های معده و دوازدهه (اولسر پپتیک)؛ جزئی از رژیم ۴ دارویی ریشه‌کنی هلیکوباکتر پیلوری (همراه با PPI و دو آنتی‌بیوتیک).",
                adultDoseDisplay = "رژیم معمول: 240 میلی‌گرم (2 قرص) دو بار در روز با معده خالی (نیم ساعت قبل از صبحانه و شام) یا 120 میلی‌گرم 4 بار در روز برای 1 تا 2 ماه. نیاز به تأیید پزشک.",
                contraindications = "نارسایی حاد یا مزمن کلیه (CrCl < 30 mL/min)، حساسیت مفرط، بارداری و شیردهی",
                precautions = "سالمندان، مصرف طولانی‌مدت (بیش از 2 ماه به دلیل ریسک انسفالوپاتی بیسموت ممنوع است)",
                sideEffects = "سیاه شدن مدفوع و زبان (کاملاً بی‌ضرر به علت تولید سولفید بیسموت)، تهوع، استفراغ. در مسمومیت مزمن: انسفالوپاتی، ترمور، آتاکسی و سمیت کلیوی.",
                antidote = "دیمرکاپرول (BAL) در مسمومیت حاد یا تجمع بیسموت",
                drugInteractions = "جذب تتراسایکلین‌ها و فلوروکینولون‌ها را کاهش می‌دهد؛ با شیر و آنتی‌اسیدها نباید همزمان مصرف شود (نیم ساعت فاصله).",
                nursingConsiderations = "به بیمار اطمینان داده شود که تیرگی رنگ زبان و سیاه شدن مدفوع واکنش طبیعی و بی‌خطر داروست؛ این تیرگی نباید با ملنا (خونریزی گوارشی) اشتباه گرفته شود؛ دوره درمان نباید از ۲ ماه متوالی تجاوز کند.",
                calculationMethod = "fixed",
                doseValue = 240.0,
                concentrationMgMl = null,
                maxSafeDose = 480.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 189. Bleomycin (as sulfate)
            Drug(
                drugName = "بلئومایسین",
                genericNameEn = "Bleomycin (as sulfate)",
                tradeNames = "Bleo/Blenoxane",
                pharmClass = "آنتی‌بیوتیک ضد تومور گلیکوپپتیدی متصل‌شونده به DNA",
                therapeuticClass = "ضد نئوپلاسم و داروی شیمی‌درمانی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی لیوفیلیزه 15 U (واحد)",
                indications = "لنفوم هوچکین، لنفوم‌های غیرهوچکین، کارسینوم سلول سنگفرشی (سر و گردن، دهانه رحم، آلت)، سرطان بیضه و تزریق داخل پلور در افیوژن بدخیم پلور.",
                adultDoseDisplay = "لنفوم‌ها و تومورها: 10 تا 20 واحد/m2 (یا 0.25 تا 0.50 واحد/kg) وریدی، عضلانی یا زیرجلدی 1 تا 2 بار در هفته؛ حداکثر دوز تجمعی در طول عمر نباید از 400 واحد تجاوز کند تا از فیبروز کشنده ریه پیشگیری شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط یا واکنش ایدیوپاتیک آنافیلاکتیک به بلئومایسین، بیماری شدید ریوی و فیبروز ریوی زمینه‌ای",
                precautions = "نارسایی کلیوی (دفع کلیوی است)، سالمندان بالای 70 سال، رادیوتراپی قبلی قفسه سینه، قرارگیری در معرض غلظت‌های بالای اکسیژن (FiO2 بالا)",
                sideEffects = "Resp: فیبروز ریوی، پنومونیت بینابینی، رال ریوی، سرفه خشک و تنگی نفس پیشرونده. واکنش‌های شدید تب و لرز و آنافیلاکسی حاد در تزریق اول لنفوم. Derm: هیپرپیگمانتاسیون پوست، تاول، اریتم، استریای پوستی، هیپرکراتوز و آلوپسی برگشت‌پذیر.",
                antidote = "ندارد (کورتیکواستروئیدها در مراحل اولیه پنومونیت)",
                drugInteractions = "سیس‌پلاتین کلیرانس بلئومایسین را کاهش داده و سمیت ریوی را تشدید می‌کند؛ تنفس اکسیژن با درصد بالا (حین بیهوشی) آسیب ریوی ناشی از بلئومایسین را شعله‌ور می‌کند.",
                nursingConsiderations = "داروی بسیار پرخطر شیمی‌درمانی - نیاز به دابل‌چک؛ پایش دقیق و دوره‌ای آزمون‌های عملکرد ریه (PFT/DLCO) و رادیوگرافی سینه؛ در بیماران لنفوم دوز آزمایشی 1-2 واحد قبل از شروع درمان تجویز شود؛ به متخصص بیهوشی اطلاع داده شود که حداقل غلظت اکسیژن حین جراحی تجویز گردد؛ دوز تجمعی کل عمر با دقت در پرونده ثبت شود.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 15.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 190. Borax
            Drug(
                drugName = "بوراکس",
                genericNameEn = "Borax",
                tradeNames = "Sodium Borate",
                pharmClass = "بورات سدیم، ماده معدنی قلیایی ضعیف",
                therapeuticClass = "آنتی‌سپتیک، تمیزکننده و قابض موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "فرم پودر حجیم جهت فرآورده‌های جالینوسی و شستشو",
                indications = "شستشو و ضدعفونی موضعی مجرای گوش در اوتیت خارجی، دهان‌شویه در درمان کمکی آفت و برفک دهانی و ضدعفونی سطحی.",
                adultDoseDisplay = "محلول موضعی 1% تا 2% برای شستشوی خارجی یا غرغره بر حسب دستور پزشک. نیاز به تأیید پزشک.",
                contraindications = "پوست زخمی یا سوخته، مخاطات بریده‌شده، نوزادان و کودکان خردسال",
                precautions = "پرهیز اکید از بلع و مصرف خوراکی",
                sideEffects = "سوزش موضعی؛ در صورت جذب سیستمیک یا بلع: مسمومیت، تهوع، استفراغ، اسهال و آسیب کلیوی.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "فقط برای استعمال خارجی؛ از بلعیدن آن اکیداً خودداری شود؛ روی زخم‌های باز و پوست آسیب‌دیده به علت خطر جذب سیستمیک و سمیت مصرف نشود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 191. Boric Acid
            Drug(
                drugName = "بوریک اسید",
                genericNameEn = "Boric Acid",
                tradeNames = "Bofax/Hydralin",
                pharmClass = "اسید ضعیف باکتریواستاتیک و ضد قارچ",
                therapeuticClass = "آنتی‌سپتیک موضعی، ضد باکتری و ضد قارچ خفیف",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پودر حجیم، محلول موضعی چشمی/گوشی 2% و شیاف واژینال 600 mg",
                indications = "ضدعفونی مجرای گوش در اوتیت خارجی، شستشوی تحریکات چشمی، و درمان عفونت‌های قارچی راجعه کاندیدیازیس واژینال غیرآلبیکنس.",
                adultDoseDisplay = "واژینال: یک کپسول/شیاف 600 میلی‌گرم هنگام خواب برای 14 روز؛ گوش: 2 تا 4 قطره محلول 2% در گوش هر 4 تا 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "زخم‌های باز و عمیق، پوست سوخته یا پوسته پوسته شده، کودکان زیر 2 سال",
                precautions = "جذب سیستمیک سریع از سطوح آسیب‌دیده با سمیت ارگان‌های داخلی",
                sideEffects = "تحریک موضعی، سوزش واژینال؛ در مسمومیت سیستمیک: تهوع، استفراغ، اسهال، اریتم پوستی شدید شبیه سوختگی و نارسایی حاد کلیه.",
                antidote = "درمان حمایتی و در موارد شدید دیالیز برای تصفیه بورات",
                drugInteractions = "",
                nursingConsiderations = "مصرف خوراکی به شدت سمی و کشنده است؛ روی زخم‌های باز و سوختگی هرگز استفاده نشود؛ در مصرف واژینال به بیمار تأکید شود که کپسول فقط جهت استعمال واژینال است نه بلع خوراکی.",
                calculationMethod = "fixed",
                doseValue = 600.0,
                concentrationMgMl = null,
                maxSafeDose = 600.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 192. Botulinum Toxin Type A
            Drug(
                drugName = "توکسین بوتولینیوم تیپ A",
                genericNameEn = "Botulinum toxin Type A",
                tradeNames = "Botox/Dysport",
                pharmClass = "نوروتوکسین باکتریایی، مسدودکننده آزادسازی استیل‌کولین در محل سیناپس عصب-عضله",
                therapeuticClass = "شل‌کننده عضلانی، ضد اسپاستیسیتی، کاهنده تعریق",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال پودر تزریقی استریل 50 و 100 و 500 واحدی (U)",
                indications = "استرابیسم، بلفارواسپاسم، دیستونی دهانه گردن (تورتیکولی)، اسپاستیسیتی اندام‌ها، هایپرهیدروزیس زیر بغل، پیشگیری از میگرن مزمن و اصلاح خطوط اخم و زیبایی.",
                adultDoseDisplay = "میگرن مزمن: 155 واحد عضلانی در 31 نقطه سر و گردن هر 12 هفته؛ بلفارواسپاسم/دیستونی: دوزهای اختصاصی محاسبه‌شده در هر عضله طبق پروتکل رقیق‌سازی ویال. نیاز به تأیید پزشک.",
                contraindications = "عفونت در محل تزریق، حساسیت مفرط به سم بوتولینوم یا آلبومین انسانی، بیماری‌های اختلال اتصال عصب-عضله (مانند میاستنی گراویس و سندرم لامبرت-ایتون)",
                precautions = "بیماری‌های تنفسی زمینه‌ای، دیسفاژی، ضعف شدید عضلانی، اختلال بلع",
                sideEffects = "فلج موضعی ناخواسته عضلات، افتادگی پلک (پتوز)، دوبینی، ضعف عمومی عضلات، دیسفاژی شدید و تنگی نفس در صورت انتشار سیستمیک توکسین.",
                antidote = "آنتی‌توکسین بوتولینوم (فقط توکسین آزاد در خون را خنثی می‌کند و روی توکسین متصل به پایانه عصب اثری ندارد)",
                drugInteractions = "مصرف همزمان با آمینوگلیکوزیدها، شل‌کننده‌های عضلانی و سایر مهارکننده‌های هدایت عصبی-عضلانی اثر فلج‌کنندگی دارو را تشدید می‌کند.",
                nursingConsiderations = "داروی بسیار پرخطر با هشدار سرایت اثر سم (Boxed Warning) - نیاز به دابل‌چک؛ تزریق فقط توسط پزشک متخصص دوره دیده؛ پس از رقیق‌سازی با نرمال سالین بدون ماده نگهدارنده به آرامی مخلوط شود (کف نکند) و در یخچال نگهداری و حداکثر طی 24 ساعت مصرف شود؛ بیمار از نظر بروز دیسفاژی، تنگی نفس یا پتوز پایش شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 193. Botulism Antitoxin Monovalent
            Drug(
                drugName = "آنتی‌توکسین مونووالان بوتولیسم",
                genericNameEn = "Botulism Antitoxin Monovalent",
                tradeNames = "Botulism Antitoxin Type E",
                pharmClass = "ایمونوسرم خنثی‌کننده سم بوتولینوم اسبی",
                therapeuticClass = "پادزهر و آنتی‌توکسین خنثی‌کننده مسمومیت بوتولیسم",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 50,000 واحد در 20 mL",
                indications = "پیشگیری و درمان علامتی مسمومیت غذایی یا زخمی با سم بوتولینوم نوع E (کلستریدیوم بوتولینوم).",
                adultDoseDisplay = "یک ویال به صورت رقیق‌شده در نرمال سالین با انفوزیون وریدی آهسته؛ در صورت لزوم دوز دوم پس از 2 تا 4 ساعت قابل تکرار است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید تهدیدکننده حیات به سرم اسبی (مگر با پروتکل حساسیت‌زدایی تحت احیا)",
                precautions = "سابقه آسم، آلرژی به فرآورده‌های اسبی، سابقه بیماری سرم",
                sideEffects = "شوک آنافیلاکسی حاد، کهیر، آنژیوادم، تنگی نفس، هیپوتانسیون و بیماری سرم تاخیری (تب، درد مفاصل، راش).",
                antidote = "اپی‌نفرین و آنتی‌هیستامین‌ها در درمان واکنش‌های آنافیلاکسی",
                drugInteractions = "",
                nursingConsiderations = "داروی نجات‌بخش پرخطر - قبل از تزریق انجام تست حساسیت پوستی و آماده‌سازی فوری اپی‌نفرین 1:1000، هیدروکورتیزون و وسایل اینتوباسیون الزامی است؛ انفوزیون اولیه با سرعت بسیار کم (0.5 mL/min) آغاز شود؛ علائم حیاتی و واکنش بیمار هر 5 تا 15 دقیقه چک شود.",
                calculationMethod = "fixed",
                doseValue = 50000.0,
                concentrationMgMl = 2500.0,
                maxSafeDose = 100000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 194. Bovactant
            Drug(
                drugName = "بواکتانت",
                genericNameEn = "Bovactant",
                tradeNames = "Alveofact",
                pharmClass = "عصاره طبیعی سورفکتانت شستشوی ریه گاو (فسفولیپیدها و پروتئین‌های SP-B و SP-C)",
                therapeuticClass = "سورفکتانت ریوی، درمان سندرم دیسترس تنفسی نوزادان نارس (RDS)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال حاوی 50 میلی‌گرم لیپید سورفکتانت همراه با 1.2 mL آمپول آب قابل تزریق",
                indications = "پیشگیری و درمان سندرم زجر تنفسی نوزادان نارس (RDS/HMD).",
                adultDoseDisplay = "نوزادان: 50 mg/kg وزن بدن (معادل 1.2 mL/kg سوسپانسیون آماده‌شده) به صورت داخل تراشه‌ای تک‌دوز؛ در صورت تداوم نیاز به تهویه مکانیکی تا 3 دوز دیگر با فواصل 12 تا 24 ساعت قابل تکرار است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به پروتئین‌های گاوی",
                precautions = "خونریزی ریوی نوزادان، ناهنجاری‌های قلبی مادرزادی",
                sideEffects = "انسداد لوله تراشه حین تجویز، برادی‌کاردی و افت اشباع اکسیژن شریانی، خونریوی ریوی نوزاد.",
                antidote = "ندارد",
                nursingConsiderations = "داروی بسیار پرخطر NICU - تجویز فقط توسط تیم متخصص نوزادان؛ پودر به آرامی با آب مقطر حل شود و از ایجاد کف پرهیز گردد؛ پایش مداوم اکسیژناسیون (SpO2) و پارامترهای گاز خون؛ با بهبود انطباق‌پذیری ریه فشار تهویه ونتیلاتور سریعاً کاهش یابد تا پنوموتوراکس رخ ندهد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 50.0,
                concentrationMgMl = 41.6,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 195. Bretylium Tosylate
            Drug(
                drugName = "بریتیلیوم توسیلات",
                genericNameEn = "Bretylium Tosylate",
                tradeNames = "Bretylol/Bretylate",
                pharmClass = "مسدودکننده نورون‌های آدرنرژیک، ضد آریتمی کلاس III",
                therapeuticClass = "ضد آریتمی بطنی مقاوم و احیاگر قلبی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "محلول تزریقی 50 mg/mL (آمپول‌های 10 mL حاوی 500 mg)",
                indications = "درمان و پیشگیری فیبریلاسیون بطنی (VF) مقاوم و تاکی‌کاردی بطنی ناپایدار (VT) مقاوم به لیدوکائین و الکتروشوک.",
                adultDoseDisplay = "ایست قلبی به علت VF: 5 mg/kg بولوس وریدی سریع، در صورت تداوم افزایش به 10 mg/kg با فواصل 15 تا 30 دقیقه (حداکثر دوز کلی 30 تا 35 mg/kg)؛ سپس انفوزیون مداوم 1 تا 2 mg/min. نیاز به تأیید پزشک.",
                contraindications = "آریتمی‌های ناشی از سمیت دیژیتال (خطر مرگ و تشدید آریتمی بطنی)",
                precautions = "تنگی آئورت، هیپرتانسیون پولمونر، نارسایی شدید کلیه",
                sideEffects = "CV: هیپوتانسیون وضعیتی شدید (تقریباً در تمام بیماران هوشیار)، افزایش فشار خون و تاکی‌کاردی گذرا در ابتدای تزریق به علت آزاد شدن نوراپی‌نفرین، برادی‌کاردی و آریتمی. GI: تهوع و استفراغ شدید در انفوزیون سریع.",
                antidote = "دوپامین یا نوراپی‌نفرین و مایعات وریدی جهت اصلاح افت شدید فشار خون",
                drugInteractions = "همراهی با سایر ضدآریتمی‌ها ممکن است اثر مهارکننده میوکارد را تشدید کند؛ حساسیت به کاتکول‌آمین‌ها را افزایش می‌دهد.",
                nursingConsiderations = "داروی احیا و بسیار پرخطر بخش‌های اورژانس و CCU - نیاز به دابل‌چک؛ مانیتورینگ مداوم ECG و فشار خون شریانی؛ بیمار هوشیار باید کاملاً به صورت درازکش (Supine) بماند تا از سنکوپ و افت فشار خون وضعیتی جلوگیری شود؛ انفوزیون غیر اورژانسی باید طی 10 تا 30 دقیقه انجام شود تا از تهوع و استفراغ جلوگیری شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 5.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 35.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 196. Brimonidine Tartrate
            Drug(
                drugName = "بریمونیدین تارتارات",
                genericNameEn = "Brimonidine Tartrate",
                tradeNames = "Alphagan",
                pharmClass = "آگونیست بسیار انتخابی گیرنده‌های آلفا-2 آدرنرژیک",
                therapeuticClass = "ضد گلوکوم، کاهنده فشار داخل چشم (کاهش ساخت زلالیه و افزایش خروج یووه‌اسکلرال)",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.15% و 0.20%",
                indications = "کاهش فشار داخل چشم در بیماران مبتلا به گلوکوم زاویه باز و هایپرتانسیون چشمی.",
                adultDoseDisplay = "1 قطره در چشم مبتلا هر 8 ساعت (3 بار در روز). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به بریمونیدین، نوزادان و کودکان زیر 2 سال (خطر کما و هایپوتانسیون شدید)، مصرف همزمان با داروهای مهارکننده مونوآمین اکسیداز (MAOI)",
                precautions = "بیماری‌های قلبی-عروقی شدید، نارسایی عروق مغزی، افسردگی، افت فشار خون ارتواستاتیک، فنومن رینود",
                sideEffects = "EENT: پرخونی ملتحمه، خارش، سوزش، ادم پلک و واکنش‌های آلرژیک موضعی چشم، تاری دید. سیستمیک: خشکی دهان (شایع)، خواب‌آلودگی، خستگی، سردرد، سرگیجه، افت فشار خون.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با MAOIها ممنوع است؛ داروهای تضعیف‌کننده CNS، الکل و باربیتورات‌ها ممکن است خواب‌آلودگی را تشدید کنند؛ با داروهای کاهنده فشار خون اثر هم‌افزایی دارد.",
                nursingConsiderations = "لنزهای تماسی نرم قبل از مصرف خارج شده و حداقل ۱۵ دقیقه بعد استفاده شوند؛ انسداد مجرای نازولاکریمال برای ۱ دقیقه پس از مصرف جهت کاهش جذب سیستمیک؛ پایش منظم فشار داخل چشم و فشار خون.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 197. Brinzolamide
            Drug(
                drugName = "برینزولامید",
                genericNameEn = "Brinzolamide",
                tradeNames = "Azopt",
                pharmClass = "مهارکننده انتخابی آنزیم کربنیک انهیدراز II (CA-II) موضعی چشمی",
                therapeuticClass = "ضد گلوکوم چشمی، کاهنده ترشح مایع زلالیه",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "سوسپانسیون استریل چشمی 1%",
                indications = "کاهش فشار داخل چشم در گلوکوم زاویه باز و هایپرتانسیون چشمی به تنهایی یا همراه با سایر قطره‌ها.",
                adultDoseDisplay = "1 قطره در چشم مبتلا 2 تا 3 بار در روز (هر 8 تا 12 ساعت). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات سولفونامیدی یا برینزولامید، نارسایی شدید کلیه (CrCl < 30 mL/min)",
                precautions = "اختلال عملکرد کبد، بیماری‌های اندوتلیوم قرنیه",
                sideEffects = "تاری دید موقت بلافاصله پس از چکاندن قطره، طعم تلخ یا نامطبوع در دهان (دیس‌ژوزی)، احساس سوزش چشم، خشکی چشم و ترشحات چشمی.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با مهارکننده‌های خوراکی کربنیک انهیدراز (مانند استازولامید) به دلیل تجمع سمیت توصیه نمی‌شود؛ در صورت مصرف آسپرین با دوز بالا احتیاط شود.",
                nursingConsiderations = "قبل از مصرف بطری به خوبی تکان داده شود؛ لنز تماسی خارج شده و پس از ۱۵ دقیقه قرار داده شود؛ حداقل ۱۰ دقیقه بین این قطره و سایر قطره‌های چشمی فاصله باشد؛ انسداد مجرای اشکی برای ۱ دقیقه جهت جلوگیری از طعم تلخ دهان.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 198. Bromhexine HCl
            Drug(
                drugName = "برم‌هگزین HCl",
                genericNameEn = "Bromhexine HCl",
                tradeNames = "Bisolvon",
                pharmClass = "مشتق سنتتیک آلکالوئید وازیسین، موکولیتیک و خلط‌آور",
                therapeuticClass = "موکولیتیک، تسهیل‌کننده خروج خلط در بیماری‌های تنفسی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 8 mg؛ الگزیر / شربت 4 mg/5 mL؛ آمپول تزریقی 4 mg/2 mL",
                indications = "برونشیت حاد و مزمن، برونشکتازی، آسم برونشیال همراه با خلط غلیظ، سینوزیت و بیماری‌های تنفسی با احتباس ترشحات موکوسی.",
                adultDoseDisplay = "بزرگسالان و بالای 12 سال: 8 تا 16 میلی‌گرم خوراکی (یا 10 تا 20 mL الگزیر) 3 بار در روز؛ در موارد حاد تزریق آهسته وریدی یا عضلانی 4 تا 8 میلی‌گرم 2 تا 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به برم‌هگزین",
                precautions = "سابقه زخم پپتیک معده (موکولیتیک‌ها می‌توانند سد مخاطی معده را تضعیف کنند)، نارسایی شدید کبد و کلیه",
                sideEffects = "GI: ناراحتی گوارشی، تهوع، درد بالای شکم. CNS: سردرد، سرگیجه. تعریق، واکنش‌های حساسیتی پوستی (راش و خارش).",
                antidote = "ندارد",
                drugInteractions = "نفوذ برخی آنتی‌بیوتیک‌ها (مانند آموکسی‌سیلین، اریترومایسین، اکسی‌تتراسایکلین و سفوروکسیم) را به ترشحات برونش افزایش می‌دهد.",
                nursingConsiderations = "برای کاهش عوارض گوارشی بعد از غذا مصرف شود؛ مصرف مقادیر کافی آب و مایعات ولرم در طول روز به رقیق شدن ترشحات ریوی کمک شایانی می‌کند؛ الگزیر بدون شکر بوده و برای افراد دیابتی مناسب است.",
                calculationMethod = "fixed",
                doseValue = 8.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 48.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 199. Bromocriptine (as Mesylate)
            Drug(
                drugName = "بروموکریپتین",
                genericNameEn = "Bromocriptine (as Mesylate)",
                tradeNames = "Parlodel/Minobromocriptine",
                pharmClass = "آگونیست قوی گیرنده‌های دوپامینی D2، مشتق نیمه‌سنتتیک آلکالوئید ارگوت",
                therapeuticClass = "مهارکننده ترشح پرولاکتین، مهارکننده هورمون رشد، ضد پارکینسون",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص خط‌دار 2.5 mg؛ کپسول 5 mg",
                indications = "هیپرپرولاکتینمی (آمنوره، گالاکتوره، ناباروری زنانه و مردانه)، میکرو یا ماکروپرولاکتینوما، آکرومگالی، بیماری پارکینسون ایدیوپاتیک و درمان کمکی دیابت نوع ۲.",
                adultDoseDisplay = "هیپرپرولاکتینمی: شروع با 1.25 تا 2.5 میلی‌گرم خوراکی روزانه هنگام خواب همراه غذا و افزایش تدریجی هر 3 تا 7 روز تا دوز درمانی معمول 2.5 تا 7.5 میلی‌گرم در روز؛ پارکینسون: شروع با 1.25 میلی‌گرم دو بار در روز با افزایش تا 10 تا 40 میلی‌گرم در روز. نیاز به تأیید پزشک.",
                contraindications = "فشار خون کنترل‌نشده، فشار خون ناشی از بارداری (اکلامپسی و پره‌اکلامپسی)، بیماری شدید عروق کرونر یا ایسکمیک قلبی، حساسیت به آلکالوئیدهای ارگوت",
                precautions = "سابقه انفارکتوس میوکارد همراه آریتمی، سایکوز و اختلالات روانی شدید، زخم پپتیک گوارشی، فیبروز ریوی یا رتروپریتونئال",
                sideEffects = "GI: تهوع و استفراغ شدید در ابتدای درمان، یبوست، درد شکم. CV: افت شدید فشار خون ارتواستاتیک و سنکوپ در اولین دوز، آریتمی. CNS: سرگیجه، سردرد، خواب‌آلودگی ناگهانی در طول روز، توهم و هذیان. احتقان بینی.",
                antidote = "ندارد (مایعات وریدی در هیپوتانسیون)",
                drugInteractions = "آنتی‌سایکوتیک‌ها، متوکلوپرامید و هالوپریدول اثرات درمانی بروموکریپتین را آنتاگونیزه می‌کنند؛ اریترومایسین و سایر مهارکننده‌های CYP3A4 سطح سرمی آن را بالا می‌برند؛ داروهای ضد فشار خون اثر افت فشار وضعیتی را تشدید می‌کنند.",
                nursingConsiderations = "همیشه همراه با غذا و دوز اول هنگام رفتن به رختخواب میل شود تا از تهوع و غش و افت فشار خون پیشگیری گردد؛ فشار خون به صورت مرتب به خصوص در هفته‌های اول پایش شود؛ به بیمار در مورد حملات ناگهانی خواب‌آلودگی حین رانندگی هشدار داده شود؛ پایش دوره‌ای عملکرد کبد، کلیه و نوار قلب در درمان طولانی‌مدت.",
                calculationMethod = "fixed",
                doseValue = 2.5,
                concentrationMgMl = null,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 200. Buprenorphine HCl
            Drug(
                drugName = "بوپرنورفین HCl",
                genericNameEn = "Buprenorphine HCl",
                tradeNames = "Buprexin/Buprenex/Temgesic",
                pharmClass = "آگونیست نسبی گیرنده‌های مو (Mu) و آنتاگونیست گیرنده‌های کاپا (Kappa) اپیوئیدی",
                therapeuticClass = "ضد درد مخدر، درمان وابستگی و سم‌زدایی اعتیاد به اوپیوئیدها",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص زیرزبانی 0.4 و 2 و 8 mg؛ آمپول تزریقی 0.3 mg/mL",
                indications = "تسکین دردهای متوسط تا شدید پس از جراحی یا تروما؛ درمان نگهدارنده و سم‌زدایی وابستگی به اوپیوئیدها؛ بی‌دردی پس از زایمان.",
                adultDoseDisplay = "درد حاد: 0.3 میلی‌گرم عضلانی یا وریدی آهسته هر 6 ساعت؛ یا 0.2 تا 0.4 میلی‌گرم زیرزبانی هر 6 تا 8 ساعت؛ درمان وابستگی: شروع زیرزبانی بر اساس پروتکل پس از بروز علائم اولیه خماری (معمولاً 4 تا 8 میلی‌گرم روزانه تا حداکثر 24-32 mg). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به بوپرنورفین، دپرسیون تنفسی شدید، نارسایی شدید کبدی، انسداد گوارشی و ایلئوس پارالیتیک",
                precautions = "آسیب سر و افزایش فشار داخل جمجمه (ICP)، بیماران با نقص عملکرد تنفسی (COPD)، سالمندان، نارسایی آدرنال",
                sideEffects = "CNS: سرگیجه، آرام‌بخشی، سردرد، کنفوزیون، سرخوشی. Resp: دپرسیون تنفسی (با پدیده سقف/Ceiling Effect اما طولانی‌اثر). GI: تهوع، استفراغ، یبوست، خشکی دهان. CV: برادی‌کاردی، افت فشار خون. وابستگی و علائم محرومیت.",
                antidote = "نالوکسان وریدی در دوزهای بالاتر و مکرر یا انفوزیون مداوم (چون میل پیوندی بوپرنورفین به گیرنده بسیار محکم است)",
                drugInteractions = "مصرف همزمان با بنزودیازپین‌ها یا الکل خطر کلاپس تنفسی کشنده و کما را به شدت می‌افزاید؛ در بیماران وابسته به مخدرهای کامل آگونیست (مورفین/متادون) باعث شعله‌ور شدن سندرم محرومیت حاد می‌شود.",
                nursingConsiderations = "داروی مخدر بسیار پرخطر و تحت کنترل - نیاز به دابل‌چک؛ قرص زیرزبانی باید تا حل شدن کامل زیر زبان نگه داشته شود و جویده یا بلعیده نشود؛ پایش مداوم وضعیت تنفسی، سطح هوشیاری و علائم حیاتی؛ قطع دارو پس از مصرف طولانی باید تدریجی انجام گیرد.",
                calculationMethod = "fixed",
                doseValue = 0.3,
                concentrationMgMl = 0.3,
                maxSafeDose = 32.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 201. Buprenorphine / Naloxone
            Drug(
                drugName = "بوپرنورفین/نالوکسان HCl",
                genericNameEn = "Buprenorphine HCl/Naloxone HCl",
                tradeNames = "Suboxone",
                pharmClass = "ترکیب آگونیست نسبی اوپیوئید + آنتاگونیست اپیوئیدی خالص به نسبت 4 به 1",
                therapeuticClass = "درمان نگهدارنده و سم‌زدایی وابستگی به اوپیوئیدها (با طراحی ضد سوءمصرف تزریقی)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص زیرزبانی حاوی Buprenorphine 2 mg + Naloxone 0.5 mg و Buprenorphine 8 mg + Naloxone 2 mg",
                indications = "درمان نگهدارنده و القایی وابستگی به اوپیوئیدها (نالوکسان خوراکی/زیرزبانی جذب ناچیز دارد اما در صورت سوءمصرف تزریقی بلافاصله فعال شده و مانع نشئگی می‌شود).",
                adultDoseDisplay = "شروع معمول در روز اول: 2 تا 4 میلی‌گرم بوپرنورفین به صورت زیرزبانی هنگام مشاهده علائم خماری متوسط (COWS > 12) و تنظیم تدریجی تا دوز هدف نگهدارنده معمول 8 تا 16 میلی‌گرم در روز به صورت تک‌دوز روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، دپرسیون شدید تنفسی، نارسایی شدید کبد، مسمومیت حاد با الکل",
                precautions = "آسیب سر، نارسایی تنفسی زمینه‌ای، خطر مصرف همزمان بنزودیازپین‌ها",
                sideEffects = "سردرد، سندرم محرومیت، بی‌خوابی، تعریق، درد شکمی، تهوع، یبوست، ادم محیطی و افزایش ترانس‌آمینازهای کبدی.",
                antidote = "نالوکسان با دوزهای بالا در مسمومیت اورژانسی",
                drugInteractions = "مهارکننده‌ها و القاکننده‌های CYP3A4 سطح خونی را تغییر می‌دهند؛ مصرف همزمان با داروهای آرام‌بخش و الکل بسیار خطرناک و کشنده است.",
                nursingConsiderations = "داروی پرخطر تحت کنترل - قرص‌ها تا جذب کامل زیر زبان قرار داده شوند و بیمار تا زمان حل شدن کامل از صحبت کردن، بلعیدن آب دهان یا نوشیدن پرهیز کند؛ تجویز اولیه فقط زمانی آغاز شود که بیمار در فاز مشخص خماری اوپیوئیدی باشد تا از بروز خماری رسوب‌یافته (Precipitated Withdrawal) جلوگیری شود؛ عملکرد کبد مرتباً بررسی گردد.",
                calculationMethod = "fixed",
                doseValue = 8.0,
                concentrationMgMl = null,
                maxSafeDose = 24.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 202. Bupropion HCl
            Drug(
                drugName = "بوپروپیون HCl",
                genericNameEn = "Bupropion HCl",
                tradeNames = "Wellbutrin/Wellbutrin SR/Zyban",
                pharmClass = "آمینوکتون، مهارکننده بازجذب نوراپی‌نفرین و دوپامین (NDRI)",
                therapeuticClass = "ضد افسردگی، داروی کمکی ترک سیگار",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص ساده 75 mg؛ قرص آهسته‌رهش (SR) 100 و 150 mg؛ قرص طولانی‌اثر (XL) 150 و 300 mg",
                indications = "درمان اختلال افسردگی اساسی (MDD)، اختلال خلقی فصلی (SAD) و درمان کمکی جهت ترک مصرف سیگار (توتون).",
                adultDoseDisplay = "افسردگی: شروع با 100 تا 150 میلی‌گرم خوراکی روزانه صبح‌ها و افزایش تا 300 میلی‌گرم در روز در دو دوز منقسم با فاصله حداقل 8 ساعت (حداکثر 400 میلی‌گرم در روز برای فرم SR)؛ ترک سیگار: 150 میلی‌گرم روزانه برای 3 روز سپس 150 میلی‌گرم دو بار در روز برای 7 تا 12 هفته. نیاز به تأیید پزشک.",
                contraindications = "اختلالات تشنجی و صرع، سابقه بولیمیا یا آنورکسیا نروزا (بی‌اشتهایی عصبی)، ترک ناگهانی الکل یا بنزودیازپین‌ها، مصرف همزمان MAOIها طی 14 روز اخیر",
                precautions = "سابقه ضربه مغزی، بیماری‌های قلبی-عروقی، اختلال عملکرد کبد یا کلیه، سابقه مانیا و دوقطبی",
                sideEffects = "CNS: بی‌خوابی شدید، اضطراب، بی‌قراری، لرزش دست‌ها (ترمور)، سردرد، سرگیجه و خطر بروز تشنج در دوزهای بالا (> 450 mg/day). GI: خشکی دهان، تهوع، یبوست، کاهش وزن و بی‌اشتهایی. CV: افزایش فشار خون و تاکی‌کاردی.",
                antidote = "ندارد (بنزودیازپین‌ها در صورت بروز تشنج)",
                drugInteractions = "مصرف با داروهای مهارکننده MAO ممنوع است و خطر بحران فشار خون دارد؛ مصرف همزمان با داروهایی که آستانه تشنج را پایین می‌آورند (ضدجنون‌ها، کورتون‌ها، تئوفیلین) احتیاط شود؛ مهارکننده قوی CYP2D6 است و سطح متوپرولول و برخی داروها را بالا می‌برد.",
                nursingConsiderations = "برای پیشگیری از بی‌خوابی، دوز دوم فرم SR نباید پس از ساعت ۱۷ عصر مصرف شود؛ قرص‌های SR و XL باید کاملاً بلعیده شوند و هرگز خرد یا جویده نشوند؛ به بیمار در مورد عدم مصرف الکل به دلیل خطر تشنج هشدار داده شود؛ پایش فشار خون و افکار خودکشی در آغاز درمان.",
                calculationMethod = "fixed",
                doseValue = 150.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 203. Burn Ointment
            Drug(
                drugName = "پماد سوختگی",
                genericNameEn = "Burn Ointment (For minor burns)",
                tradeNames = "Burn Ointment-Najo/Dermilon",
                pharmClass = "ترکیب التیام‌بخش روغنی و محافظ پوست",
                therapeuticClass = "التیام‌بخش سوختگی‌های خفیف، محافظ پوست",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "پماد موضعی تیوبی حاوی روغن کبد ماهی (Cod Liver Oil) 50% و زینک اکساید 30%",
                indications = "تسکین درد، سوزش و تسریع بهبود سوختگی‌های درجه یک و سطحی، ادرارسوختگی شیرخواران، آفتاب‌سوختگی و خراشیدگی‌های پوستی.",
                adultDoseDisplay = "لایه نازکی از پماد 3 تا 4 بار در روز بر روی ناحیه تمیز مالیده شود. نیاز به تأیید پزشک.",
                contraindications = "سوختگی‌های عمیق درجه سه، زخم‌های عفونی و تاول‌های باز شدید، حساسیت مفرط",
                precautions = "از تماس با چشم‌ها و بافت‌های مخاطی خودداری شود",
                sideEffects = "تحریک موضعی خفیف یا اریتم موضعی در افراد بسیار حساس.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "قبل از مالیدن پماد موضع با آب خنک یا سرم شستشو تمیز شود؛ روی زخم‌های ترشح‌دار و چرکی مالیده نشود؛ در صورت تداوم سوختگی یا مشاهده تاول‌های وسیع ارزیابی تخصصی جراحی انجام گیرد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 204. Buserelin Acetate
            Drug(
                drugName = "بوسرلین استات",
                genericNameEn = "Buserelin Acetate",
                tradeNames = "Suprefact/Suprecure",
                pharmClass = "آنالوگ سنتتیک بسیار قوی هورمون آزادکننده گونادوتروپین (GnRH)",
                therapeuticClass = "ضد نئوپلاسم پروستات، مهارکننده ترشح استروئیدهای جنسی، داروی کمکی ناباروری و آندومتریوز",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 1 mg/mL؛ اسپری بینی 150 mcg در هر پاف",
                indications = "درمان تسکینی سرطان پروستات پیشرفته وابسته به هورمون؛ آندومتریوز؛ تحریک تخمک‌گذاری و کنترل دقیق در لقاح خارج رحمی (IVF).",
                adultDoseDisplay = "سرطان پروستات: 500 میکروگرم زیرجلدی هر 8 ساعت برای 7 روز اول، سپس اسپری بینی 1 پاف در هر سوراخ بینی 4 بار در روز (یا ایمپلنت)؛ آندومتریوز: 300 میکروگرم (1 پاف در هر سوراخ بینی) 3 بار در روز برای 6 ماه. نیاز به تأیید پزشک.",
                contraindications = "بارداری (اکیداً ممنوع و تراتوژنیک)، شیردهی، خونریزی غیرطبیعی تشخیص‌داده‌نشده واژینال، حساسیت مفرط به ترکیبات پپتیدی",
                precautions = "متاستاز مهره‌ای ستون فقرات یا انسداد مجاری ادرار (به دلیل پدیده Tumor Flare در هفته‌های اول)",
                sideEffects = "گرگرفتگی شدید، تعریق شبانه، کاهش میل جنسی، پوکی استخوان (استئوپنی)، سردرد، تغییرات خلقی و افسردگی، ادم، خشکی واژن. در ابتدای درمان تشدید موقت درد استخوانی (Tumor Flare).",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با داروهای ضد دیابت ممکن است نیاز به تنظیم دوز انسولین/داروهای خوراکی داشته باشد.",
                nursingConsiderations = "در سرطان پروستات برای مهار پدیده اولیه شعله‌وری تومور (Tumor Flare)، تجویز آنتی‌آندروژن خوراکی (نظیر بیکالوتامید) از چند روز قبل آغاز شود؛ روش صحیح تخلیه بینی قبل از اسپری آموزش داده شود؛ سنجش تراکم استخوان (BMD) در درمان‌های طولانی؛ در بارداری کاملاً ممنوع است.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 205. Buspirone HCl
            Drug(
                drugName = "بوسپیرون HCl",
                genericNameEn = "Buspirone HCl",
                tradeNames = "Buspar/Buspirax",
                pharmClass = "مشتق آزاسپیرودکان‌دیون، آگونیست نسبی گیرنده‌های سروتونینی 5-HT1A",
                therapeuticClass = "ضد اضطراب غیربنزودیازپینی (فاقد اثرات خواب‌آور، شل‌کننده عضلانی یا اعتیادآور)",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص خط‌دار 5 و 10 و 15 mg",
                indications = "درمان اختلال اضطراب فراگیر (GAD) و تسکین علامتی اضطراب مزمن بدون ایجاد وابستگی.",
                adultDoseDisplay = "شروع با 7.5 میلی‌گرم خوراکی دو بار در روز (یا 5 میلی‌گرم 3 بار در روز)، با افزایش 5 میلی‌گرم هر 2 تا 3 روز بر حسب نیاز تا دوز معمول درمانی 20 تا 30 میلی‌گرم در روز (حداکثر 60 mg/day). نیاز به تأیید پزشک.",
                contraindications = "مصرف همزمان با مهارکننده‌های MAO طی 14 روز اخیر (خطر بحران فشار خون)، نارسایی شدید کبد یا کلیه، حساسیت مفرط",
                precautions = "اختلال خفیف تا متوسط کلیه یا کبد",
                sideEffects = "سرگیجه، سردرد، خواب‌آلودگی یا بی‌خوابی، سبکی سر، تهوع، عصبی شدن و تپش قلب (وابستگی فیزیکی یا علائم قطع ایجاد نمی‌کند).",
                antidote = "ندارد",
                drugInteractions = "مصرف با مهارکننده‌های MAO خطر سندرم سروتونین و فشار خون بالا دارد؛ اریترومایسین، دیلتیازم و آب گریپ‌فروت غلظت پلاسمایی بوسپیرون را افزایش می‌دهند؛ ریفامپین غلظت آن را کاهش می‌دهد.",
                nursingConsiderations = "به بیمار آموزش داده شود که بر خلاف بنزودیازپین‌ها، شروع اثر درمانی بوسپیرون تدریجی بوده و حداقل ۱ تا ۲ هفته طول می‌کشد؛ این دارو آرام‌بخش سریع نیست؛ همیشه با الگوی یکنواخت (همیشه با غذا یا همیشه با معده خالی) مصرف شود؛ فاقد پتانسیل اعتیاد و سوءمصرف است.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = null,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 206. Busulfan
            Drug(
                drugName = "بوسولفان",
                genericNameEn = "Busulfan",
                tradeNames = "Myleran/Busilvex",
                pharmClass = "ترکیب آلکیله‌کننده، مشتق دی‌متیل سولفونات",
                therapeuticClass = "ضد نئوپلاسم، داروی سرکوب‌کننده سلول‌های میلوئیدی مغز استخوان",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 2 mg؛ محلول کنسانتره تزریقی وریدی 6 mg/mL (آمپول 10 mL حاوی 60 mg)",
                indications = "لوسمی میلوژنوس مزمن (CML) فاز مزمن، ترومبوسیتمی اساسی، پلی‌سیتمی ورا و رژیم آماده‌سازی پیش از پیوند مغز استخوان (BMT/HSCT).",
                adultDoseDisplay = "CML مزمن: 4 تا 8 میلی‌گرم خوراکی روزانه تا زمان افت لکوسیت‌ها و سپس دوز نگهدارنده 1 تا 3 میلی‌گرم در روز؛ رژیم آماده‌سازی پیوند: 0.8 mg/kg وریدی هر 6 ساعت برای 4 روز (مجموعاً 16 دوز) همراه با سیکلوفسفامید. نیاز به تأیید پزشک.",
                contraindications = "سابقه مقاومت به بوسولفان، بارداری، سرکوب قبلی و شدید مغز استخوان",
                precautions = "ضعف سیستم ایمنی، نارسایی کلیه یا کبد، سابقه نقرس یا هایپراوریسمی، خطر بالای تشنج در دوزهای آمادگی پیوند",
                sideEffects = "خونی: سرکوب شدید و طولانی‌مدت مغز استخوان (پان‌سیتوپنی و آنمی آپلاستیک برگشت‌ناپذیر). ریوی: فیبروز ریوی بینابینی موذی (سندرم ریه بوسولفان). کبد: بیماری انسداد وریدی کبد (VOD/SOS). CNS: تشنج در دوزهای بالا. پوستی: هیپرپیگمانتاسیون پوست شبیه بیماری آدیسون، ناباروری و آمنوره دائم.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با فنی‌توئین یا بنزودیازپین‌ها در رژیم‌های با دوز بالا جهت پیشگیری از تشنج الزامی است؛ استامینوفن کلیرانس بوسولفان را کاهش می‌دهد؛ متوترکسات سمیت ریوی را تشدید می‌کند.",
                nursingConsiderations = "داروی شیمی‌درمانی بسیار پرخطر - نیاز به دابل‌چک؛ در رژیم پیوند حتماً پیش‌درمان ضدتشنج (کلونازپام یا فنی‌توئین) آغاز شود؛ شمارش کامل سلول‌های خونی (CBC) هفتگی پایش شود؛ در صورت بروز سرفه خشک و تنگی نفس، دارو فوراً قطع و عکس ریه بررسی گردد؛ مایعات فراوان و آلوپورینول جهت پیشگیری از نفروپاتی اسید اوریک تجویز شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 4.0,
                concentrationMgMl = 6.0,
                maxSafeDose = 12.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 207. Cabergoline
            Drug(
                drugName = "کابرگولین",
                genericNameEn = "Cabergoline",
                tradeNames = "Dostinex",
                pharmClass = "آلکالوئید ارگوت سنتتیک، آگونیست قوی و طولانی‌اثر گیرنده‌های دوپامینی D2",
                therapeuticClass = "مهارکننده بسیار قوی ترشح پرولاکتین، ضد گالاکتوره، درمان بیماری پارکینسون",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص خط‌دار 0.5 و 1 mg",
                indications = "درمان اختلالات ناشی از هیپرپرولاکتینمی (پرولاکتینوما، آمنوره، الیگومنوره، گالاکتوره و ناباروری)، مهار ترشح شیر پس از زایمان به دلایل پزشکی و درمان کمکی بیماری پارکینسون.",
                adultDoseDisplay = "هیپرپرولاکتینمی: شروع با 0.25 میلی‌گرم خوراکی دو بار در هفته (یا 0.5 میلی‌گرم یک بار در هفته) و افزایش ماهانه تا دوز معمول 1 میلی‌گرم در هفته (حداکثر 4.5 mg/week)؛ مهار شیردهی: 1 میلی‌گرم تک‌دوز خوراکی در روز اول پس از زایمان. نیاز به تأیید پزشک.",
                contraindications = "فشار خون کنترل‌نشده، سابقه بیماری‌های فیبروتیک قلبی، ریوی یا رتروپریتونئال، نارسایی دریچه‌های قلبی، حساسیت به ارگوت",
                precautions = "بیماری شدید کبدی، سابقه بیماری روانی و سایکوز، زخم پپتیک",
                sideEffects = "GI: تهوع، استفراغ، سوءهاضمه، یبوست، درد شکمی. CV: افت فشار ارتواستاتیک، فیبروز دریچه‌های قلبی در مصرف طولانی و دوزهای بالا. CNS: سرگیجه، سردرد، خستگی، افسردگی، خواب‌آلودگی. درد پستان.",
                antidote = "ندارد",
                drugInteractions = "آنتی‌سایکوتیک‌ها، متوکلوپرامید و سایر آنتاگونیست‌های دوپامین اثر کابرگولین را مهار می‌کنند؛ با داروهای منقبض‌کننده عروقی و ماکرولیدها احتیاط شود.",
                nursingConsiderations = "برای کاهش تهوع و افت فشار، دارو همراه وعده غذایی مصرف شود؛ در مصرف طولانی‌مدت اکوکاردیوگرافی دوره‌ای از نظر سلامت دریچه‌های قلب توصیه می‌شود؛ سطح پرولاکتین سرم به صورت ماهانه پایش شود؛ فشار خون در ابتدای درمان کنترل شود.",
                calculationMethod = "fixed",
                doseValue = 0.5,
                concentrationMgMl = null,
                maxSafeDose = 4.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 208. Cade Oil
            Drug(
                drugName = "کاداوایل",
                genericNameEn = "Cade Oil",
                tradeNames = "Goodron/Juniper Tar",
                pharmClass = "قطران تقطیری درخت ارس (تار چوب عرعر)",
                therapeuticClass = "کراتولیتیک، آنتی‌سپتیک، ضد خارش و ضد پسوریازیس موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "فرم مایع حجیم جهت ساخت پماد و شامپوهای ضد شوره و ضد پسوریازیس 1% تا 5%",
                indications = "درمان درماتیت سبورئیک پوست سر و بدن، پسوریازیس مزمن، اگزمای ضخیم‌شده و خارش‌های مزمن پوستی.",
                adultDoseDisplay = "پماد یا شامپوی حاوی 1% تا 5% کاد اویل 1 تا 3 بار در هفته طبق دستور پزشک روی موضع مالیده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "پسوریازیس حاد تاول‌دار و اریترودرمیک، پوست ملتهب، ترک‌خورده یا باز، حساسیت مفرط",
                precautions = "پرهیز از مصرف روی صورت و ناحیه تناسلی، حساسیت به نور خورشید",
                sideEffects = "تحریک پوستی، فولیکولیت موضعی، لکه‌دار شدن لباس و پوست، بوی نامطبوع و حساسیت به نور.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "روی زخم باز یا پوست حاد ملتهب استفاده نشود؛ از تماس با چشم‌ها اکیداً خودداری شود؛ پس از مصرف از قرارگیری طولانی در معرض نور مستقیم آفتاب پرهیز شود زیرا پوست را به نور حساس می‌کند.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 209. D-Calamine
            Drug(
                drugName = "د-کالامین",
                genericNameEn = "D-Calamine",
                tradeNames = "Livarest/Calamax",
                pharmClass = "ترکیب اکسید روی (قابض) + دیفن‌هیدرامین هیدروکلراید (آنتی‌هیستامین H1)",
                therapeuticClass = "ضد خارش، قابض، التیام‌بخش درماتوزهای آلرژیک و آفتاب‌سوختگی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "لوسیون و کرم موضعی حاوی Calamine 8% + Diphenhydramine HCl 1%",
                indications = "تسکین موضعی خارش ناشی از کهیر، گزش حشرات، آبله‌مرغان، پیچک سمی، اگزمای خشک یا مرطوب و آفتاب‌سوختگی خفیف.",
                adultDoseDisplay = "لایه نازکی از لوسیون یا کرم 3 تا 4 بار در روز بر روی موضع مالیده شود. نیاز به تأیید پزشک.",
                contraindications = "زخم‌های باز و تاول‌های وسیع ترشح‌دار، نوزادان نارس",
                precautions = "پرهیز از تماس با چشم و غشاهای مخاطی",
                sideEffects = "التهاب و خشکی خفیف پوست در صورت مصرف بیش از حد.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "قبل از مصرف لوسیون را به خوبی تکان دهید؛ فقط برای استعمال خارجی است؛ از پانسمان بسته (Occlusive) روی دارو پرهیز شود؛ در صورت عدم بهبودی پس از ۷ روز به پزشک مراجعه شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 210. Calcium (Carbonate, Chloride, Gluconate)
            Drug(
                drugName = "کلسیم (کربنات، کلراید، گلوکونات)",
                genericNameEn = "Calcium (Carbonate, Chloride, Gluconate)",
                tradeNames = "Calcit 500/Calsan/Dicarbosil/Oscal/Titralac/Tums",
                pharmClass = "یون معدنی ضروری، الکترولیت اساسی بدن",
                therapeuticClass = "مکمل کلسیم، درمان تتانی و هیپوکلسمی حاد، آنتیدوت هیپرکالمی و مسمومیت با بتابلوکرها/کلسیم بلوکرها",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص خوراکی 500 mg کلسیم المنتال؛ آمپول کلسیم گلوکونات 10% (10 mL)؛ آمپول کلسیم کلراید 10% (10 mL)",
                indications = "تتانی ناشی از هیپوکلسمی حاد؛ ایست قلبی و هایپرکالمی شدید جهت تثبیت غشای میوکارد؛ مسمومیت با کلسیم بلوکرها و منیزیم؛ پیشگیری و درمان استئوپروز.",
                adultDoseDisplay = "هیپوکلسمی اورژانسی/هایپرکالمی: 1 تا 2 گرم کلسیم گلوکونات 10% (10 تا 20 mL) وریدی آهسته طی 5 تا 10 دقیقه تحت مانیتورینگ EKG؛ مکمل پوکی استخوان: 500 تا 1200 میلی‌گرم کلسیم المنتال خوراکی روزانه در 1 یا 2 دوز منقسم. نیاز به تأیید پزشک.",
                contraindications = "هایپرکلسمی، هایپرکلسیوری شدید، مسمومیت با دیگوکسین (خطر مرگ و آریتمی کشنده)، فیبریلاسیون بطنی، سنگ‌های اگزالات کلسیمی راجعه کلیه",
                precautions = "اختلال عملکرد کلیه، سارکوئیدوز، دهیدراتاسیون",
                sideEffects = "تزریق وریدی سریع: سنکوپ، افت فشار خون، تاکی‌کاردی، ایست قلبی در سیستول، احساس گرگرفتگی، طعم گچی در دهان؛ اکستراوازاسیون باعث نکروز و تاول شدید بافتی (به ویژه با کلسیم کلراید) می‌شود. خوراکی: یبوست، نفخ، هیپرکلسمی.",
                antidote = "مایعات وریدی فراوان و فوروزماید، کلسیتونین و بیس‌فسفونات‌ها در مسمومیت و هایپرکلسمی حاد",
                drugInteractions = "مصرف در بیمار تحت درمان با دیگوکسین خطر آریتمی مهلک ایجاد می‌کند؛ جذب آنتی‌بیوتیک‌های کینولونی و تتراسایکلین‌ها و آهن را کاهش می‌دهد (حداقل ۲ ساعت فاصله الزامی است).",
                nursingConsiderations = "فرآورده تزریقی بسیار پرخطر - نیاز به دابل‌چک؛ کلسیم گلوکونات باید به آرامی تزریق شود (حداکثر سرعت 1.5 تا 2 mL/min) با مانیتورینگ نوار قلب؛ در صورت خروج از رگ به بافت (اکستراوازاسیون) خطر نکروز شدید وجود دارد، لذا ترجیحاً از رگ بزرگ یا مرکزی تزریق شود؛ قرص‌های کلسیم با آب فراوان بعد از غذا مصرف شوند.",
                calculationMethod = "fixed",
                doseValue = 1000.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 3000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 211. D-Calcium
            Drug(
                drugName = "کلسیم-دی",
                genericNameEn = "D-Calcium",
                tradeNames = "Cal-D/Calcium+Vitamin D",
                pharmClass = "ترکیب هم‌افزای کلسیم معدنی و کوله‌کلسفرول (ویتامین D3)",
                therapeuticClass = "مکمل تغذیه‌ای، پیشگیری و درمان استئوپروز و راشیتیسم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص حاوی Calcium carbonate 500 mg (کلسیم المنتال) + Vitamin D 200 یا 400 IU",
                indications = "پیشگیری و درمان استئوپروز در زنان یائسه و سالمندان، استئومالاسی، راشیتیسم و جبران کمبود کلسیم و ویتامین D در رژیم غذایی.",
                adultDoseDisplay = "بزرگسالان: 1 تا 2 قرص خوراکی در روز همراه با وعده غذایی و یک لیوان پر از آب. نیاز به تأیید پزشک.",
                contraindications = "هایپرکلسمی، مسمومیت با ویتامین D، هایپرکلسیوری شدید، سنگ‌های کلیوی کلسیمی",
                precautions = "نارسایی کلیوی، آترواسکلروز شدید قلبی",
                sideEffects = "یبوست، نفخ، کرامپ خفیف شکمی، هیپرکلسمی در مصرف بیش از حد طولانی.",
                antidote = "ندارد",
                drugInteractions = "جذب آهن، کینولون‌ها، تتراسایکلین‌ها و تیروکسین را کاهش می‌دهد؛ با تیازیدها خطر هایپرکلسمی دارد.",
                nursingConsiderations = "بهتر است همراه با غذا مصرف شود تا جذب کلسیم کربنات افزایش یابد؛ با سایر داروهای خوراکی حداقل ۲ ساعت فاصله زمانی رعایت شود؛ برای پیشگیری از یبوست مایعات کافی نوشیده شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 212. Calcium Dobesilate
            Drug(
                drugName = "کلسیم دوبزیلات",
                genericNameEn = "Calcium Dobesilate",
                tradeNames = "Doxium",
                pharmClass = "مشتق هیدروکینون سولفونات، تثبیت‌کننده اندوتلیوم مویرگ و کاهنده ویسکوزیته خون",
                therapeuticClass = "محافظت‌کننده عروقی (Vascoprotective)، ضد هموروئید، درمان نارسایی وریدی و رتینوپاتی دیابتی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول و قرص 250 و 500 mg",
                indications = "رتینوپاتی دیابتی غیرپرولیفراتیو، نارسایی مزمن وریدی ساق پا (درد، سنگینی و ادم پا)، سندرم پس از ترومبوز و بحران‌های حاد هموروئید.",
                adultDoseDisplay = "نارسایی وریدی و رتینوپاتی: 500 میلی‌گرم خوراکی 2 بار در روز (یا 250 میلی‌گرم 3 بار در روز) همراه وعده‌های غذایی برای چند هفته تا چند ماه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دوبزیلات یا ترکیبات فرآورده، سه‌ماهه اول بارداری",
                precautions = "نارسایی شدید کلیه (کاهش دوز لازم است)",
                sideEffects = "GI: تهوع، اسهال، استفراغ و سوزش سر دل. بثورات پوستی آلرژیک، سردرد، تب نادر، آگرانولوسیتوز بسیار نادر.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "برای کاهش عوارض گوارشی حتماً در حین یا بعد از غذا با یک لیوان آب میل شود؛ به بیمار آموزش داده شود در صورت بروز تب ناگهانی، گلودرد یا زخم‌های دهانی (علائم احتمالی آگرانولوسیتوز) فوراً مراجعه کند.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 213. Calcium Forte
            Drug(
                drugName = "کلسیم فورت",
                genericNameEn = "Calcium Forte",
                tradeNames = "Calcium-Sandoz Forte",
                pharmClass = "نمک‌های حل‌پذیر کلسیم (کربنات کلسیم و لاکتات گلوکونات کلسیم)",
                therapeuticClass = "مکمل پرقدرت کلسیم جوشان، افزایش‌دهنده کلسیم یونیزه خون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جوشان حاوی 500 mg یا 1000 mg کلسیم المنتال",
                indications = "پیشگیری و درمان استئوپروز شدید، تتانی مزمن، راشیتیسم و جبران نیازهای افزایش‌یافته کلسیم در سنین رشد و بارداری.",
                adultDoseDisplay = "بزرگسالان: 1 قرص جوشان (500 تا 1000 میلی‌گرم) یک تا دو بار در روز در یک لیوان آب حل شده و پس از غذا میل شود. نیاز به تأیید پزشک.",
                contraindications = "هایپرکلسمی، هایپرکلسیوری، سنگ کلیه کلسیمی، سمیت با دیگوکسین",
                precautions = "بیماران مبتلا به نارسایی کلیه، رژیم‌های بدون سدیم (قرص‌های جوشان معمولاً مقداری سدیم دارند)",
                sideEffects = "نفخ، تهوع، یبوست یا اسهال خفیف، تحریک موضعی معده.",
                antidote = "ندارد",
                drugInteractions = "کاهش جذب کینولون‌ها، تتراسایکلین‌ها، بیوفسفونات‌ها و لووتیروکسین.",
                nursingConsiderations = "قرص جوشان باید کاملاً در یک لیوان پر از آب حل شده و فوراً نوشیده شود؛ از بلعیدن یا جویدن قرص حل‌نشده اکیداً خودداری گردد؛ فاصله حداقل ۲ ساعته با سایر داروهای خوراکی رعایت شود.",
                calculationMethod = "fixed",
                doseValue = 1000.0,
                concentrationMgMl = null,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 214. Calcium Pantothenate
            Drug(
                drugName = "کلسیم پنتوتنات",
                genericNameEn = "Calcium Pantothenate",
                tradeNames = "Pantholin/Vitamin B5",
                pharmClass = "نمک کلسیم ویتامین B5 (اسید پانتوتنیک)، کوآنزیم A ضروری در متابولیسم",
                therapeuticClass = "مکمل ویتامینی، محرک رشد بافت و متابولیسم سلولی",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص 100 mg؛ جزئی از مولتی‌ویتامین‌ها و قطره‌های تقویتی",
                indications = "پیشگیری و درمان کمبود اسید پانتوتنیک ناشی از سوءتغذیه یا سندرم‌های سوءجذب؛ تقویت پوست، مو و ناخن.",
                adultDoseDisplay = "بزرگسالان: 100 تا 200 میلی‌گرم خوراکی روزانه همراه با غذا. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات فرآورده",
                precautions = "بیماران مبتلا به هموفیلی (ممکن است زمان خونریزی را طولانی کند)",
                sideEffects = "در دوزهای معمول فاقد عارضه است؛ در دوزهای بسیار بالا ممکن است اسهال خفیف ایجاد کند.",
                antidote = "ندارد",
                drugInteractions = "تداخل دارویی بالینی قابل توجهی گزارش نشده است.",
                nursingConsiderations = "همراه غذا با آب کافی مصرف شود؛ اصلاح رژیم غذایی و مصرف منابع طبیعی ویتامین‌های گروه B به بیمار آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 215. Calcium Supplements
            Drug(
                drugName = "شربت کلسیم",
                genericNameEn = "Calcium Supplements",
                tradeNames = "Calcium Syrup/Cal-G",
                pharmClass = "ترکیبات شربت نمک‌های آلی کلسیم (گلوکوبیونات و لاکتوبیونات کلسیم)",
                therapeuticClass = "مکمل کلسیم مایع خوراکی، افزایش‌دهنده کلسیم خون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "شربت خوراکی حاوی کلسیم گلوکوبیونات معادل حدود 115 mg کلسیم المنتال در هر 5 mL",
                indications = "درمان و پیشگیری کمبود کلسیم و راشیتیسم در اطفال، شیرخواران، زنان باردار و شیرده و سالمندان با مشکل بلع قرص.",
                adultDoseDisplay = "بزرگسالان: 15 تا 30 میلی‌لیتر (1 تا 2 قاشق غذاخوری) 2 تا 3 بار در روز پیش از غذا همراه با آب یا آب‌میوه؛ اطفال: 5 تا 10 میلی‌لیتر 2 تا 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "هایپرکلسمی، مسمومیت با دیگوکسین، فیبریلاسیون بطنی، هایپرفسفاتمی شدید",
                precautions = "بیماری‌های قلبی، سابقه سنگ کلیه، سارکوئیدوز",
                sideEffects = "تحریک گوارشی، طعم گچی در دهان، یبوست، سردرد خفیف.",
                antidote = "ندارد",
                drugInteractions = "کاهش جذب تتراسایکلین‌ها و کینولون‌ها؛ تداخل با دیگوکسین.",
                nursingConsiderations = "پیش از وعده غذایی یا همراه با غذا مصرف شود تا جذب بهتری داشته باشد؛ در چند دوز منقسم در طول روز تجویز شود؛ بطری قبل از مصرف به خوبی تکان داده شود.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = 23.0,
                maxSafeDose = 60.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 216. Camphor
            Drug(
                drugName = "کامفور",
                genericNameEn = "Camphor",
                tradeNames = "Campholinit",
                pharmClass = "ترپن کتون آروماتیک طبیعی/سنتتیک با اثر تحریک‌کننده انتخابی پایانه‌های حسی",
                therapeuticClass = "ضد درد موضعی، ضد خارش، ضد احتقان موضعی و روبفاسینت (Rubefacient)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پماد، لوسیون و روغن موضعی 3% تا 11%؛ الکل کامفره",
                indications = "تسکین موضعی دردهای عضلانی، مفصلی، روماتیسمی، کوفتگی، پیچ‌خوردگی، خارش پوستی و احتقان مجاری تنفسی.",
                adultDoseDisplay = "مالیدن لایه نازکی از فرآورده موضعی روی ناحیه مبتلا 3 تا 4 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "مصرف خوراکی به شدت ممنوع (کشنده در کودکان)، پوست سوخته، تاول‌زده یا به شدت آسیب‌دیده، مصرف داخل بینی در شیرخواران (خطر آپنه و اسپاسم حنجره)",
                precautions = "زنان باردار و شیرده، اجتناب از تماس با چشم و مخاطات",
                sideEffects = "تحریک موضعی، سوزش پوست؛ در مسمومیت و جذب خوراکی: تهوع، تشنج‌های مکرر، دپرسیون تنفسی و کما.",
                antidote = "در مسمومیت خوراکی: کنترل فوری تشنج با بنزودیازپین‌ها و اقدامات حمایتی (شستشوی معده و زغال فعال)",
                drugInteractions = "",
                nursingConsiderations = "فقط برای استعمال خارجی - مصرف خوراکی کامفور حتی در مقادیر کم می‌تواند باعث تشنج و مرگ به ویژه در کودکان شود؛ روی پوست ملتهب و زخم باز استفاده نشود؛ از پانسمان بسته یا گرمای شدید روی موضع اجتناب شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 217. Capecitabine
            Drug(
                drugName = "کاپسیتابین",
                genericNameEn = "Capecitabine",
                tradeNames = "Xeloda",
                pharmClass = "پیش‌داروی فلوروپیریمیدین خوراکی، آنتی‌متابولیت ضد سرطان (تبدیل به 5-FU در بافت تومور)",
                therapeuticClass = "ضد نئوپلاسم و داروی شیمی‌درمانی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص روکش‌دار 150 و 500 mg",
                indications = "درمان کمکی سرطان کولورکتال استیج III، سرطان کولورکتال متاستاتیک، سرطان پستان پیشرفته یا متاستاتیک موضعی مقاوم به آنتراسایکلین و تاکسان.",
                adultDoseDisplay = "1250 mg/m2 خوراکی دو بار در روز (دوز کل روزانه 2500 mg/m2) در انتهای وعده غذایی (ظرف 30 دقیقه پس از صبحانه و شام) به مدت 14 روز، به دنبال آن 7 روز استراحت (دوره‌های 21 روزه). نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید به کاپسیتابین یا 5-FU، کمبود شناخته‌شده آنزیم دی‌هیدروپیریمیدین دهیدروژناز (DPD)، نارسایی شدید کلیه (CrCl < 30 mL/min)",
                precautions = "نارسایی متوسط کلیه (کاهش دوز به 75%)، بیماری ایسکمیک قلبی، سالمندان بالای 70 سال",
                sideEffects = "Derm: سندرم دست و پا (Palmar-Plantar Erythrodysesthesia - قرمزی، درد، تورم و تاول کف دست و پا). GI: اسهال شدید، تهوع، استفراغ، استوماتیت. خونی: آنمی، نوتروپنی، ترومبوسیتوپنی. کبد: هیپربیلی‌روبینمی. سمیت قلبی (اسپاسم عروق کرونر و آنژین).",
                antidote = "اوریدین تری‌استات (Vistogard) در مسمومیت حاد و مصرف بیش از حد 5-FU و کاپسیتابین",
                drugInteractions = "تداخل بسیار شدید با وارفارین (خطر خونریزی کشنده و افزایش شدید INR - باید مکرراً چک شود)؛ مصرف با آنتی‌اسیدها جذب آن را افزایش می‌دهد؛ فنی‌توئین سمیت بالاتری پیدا می‌کند.",
                nursingConsiderations = "داروی بسیار پرخطر شیمی‌درمانی خوراکی - نیاز به دابل‌چک؛ قرص‌ها باید ظرف ۳۰ دقیقه پس از اتمام وعده غذایی با یک لیوان کامل آب بلعیده شوند و هرگز خرد یا جویده نشوند؛ بیمار از نظر بروز اسهال شدید (بیش از ۴ نوبت در روز) و سندرم دست و پا آموزش داده شود تا در صورت لزوم دوز تعدیل گردد؛ پایش INR، CBC، کراتینین و بیلیروبین.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 1250.0,
                concentrationMgMl = null,
                maxSafeDose = 3000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 218. Capreomycin Sulfate
            Drug(
                drugName = "کاپرئومایسین سولفات",
                genericNameEn = "Capreomycin Sulfate",
                tradeNames = "Capastat Sulfate/Ogostal",
                pharmClass = "آنتی‌بیوتیک پلی‌پپتیدی حلقوی با ساختار و اثر مشابه آمینوگلیکوزیدها",
                therapeuticClass = "داروی ضد سل خط دوم (Antitubercular)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تزریقی حاوی پودر لیوفیلیزه 1 g",
                indications = "درمان سل ریوی فعال مقاوم به داروهای خط اول (MDR-TB) یا در صورت عدم تحمل ایزونیازید و ریفامپین، همیشه همراه با سایر داروهای حساس ضد سل.",
                adultDoseDisplay = "1 گرم روزانه (یا 15 mg/kg روزانه) به صورت تزریق عضلانی عمیق یا انفوزیون وریدی طی 60 دقیقه برای 60 تا 120 روز، و سپس کاهش به 1 گرم 2 تا 3 بار در هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کاپرئومایسین",
                precautions = "نارسایی کلیه (کاهش دوز الزامی است)، آسیب عصب شنوایی (عصب VIII) و اختلال شنوایی قبلی، میاستنی گراویس و پارکینسونیسم",
                sideEffects = "سمیت کلیوی شدید (پلی‌اوری، پروتئینوری، افزایش BUN و کراتینین، نکروز توبولار حاد)، سمیت گوشی (کاهش شنوایی حسی-عصبی، وزوز گوش، اختلال تعادل)، اختلالات شدید الکترولیتی (هیپوکالمی، هیپومنیزیمی و هیپوکلسمی)، بلوک عصبی-عضلانی و ضعف عضلانی.",
                antidote = "ندارد (دیالیز در نارسایی حاد کلیه)",
                drugInteractions = "مصرف همزمان با سایر داروهای نفروتوکسیک و اتوتوکسیک (آمینوگلیکوزیدها، آمفوتریسین B، ونکومایسین، سیس‌پلاتین، فوروزماید) سمیت کلیه و گوش را به شدت تشدید می‌کند و ممنوع است؛ اثر شل‌کننده‌های عضلانی را تقویت می‌کند.",
                nursingConsiderations = "آزمون‌های دوره‌ای شنوایی‌سنجی (Audiometry) و عملکرد وستیبولار قبل و حین درمان الزامی است؛ پایش هفتگی کراتینین، BUN، پتاسیم، منیزیم و کلسیم سرم؛ تزریق عضلانی باید در عضله بزرگ و به صورت عمیق انجام شود تا از آبسه موضعی پیشگیری گردد؛ پایش برون‌ده ادرار (I&O).",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 219. Capsaicin
            Drug(
                drugName = "کپسایسین",
                genericNameEn = "Capsaicin",
                tradeNames = "Zostrix/Capzasin/Qutenza",
                pharmClass = "آلکالوئید طبیعی فلفل تند، تخلیه‌کننده ماده P از پایانه‌های اعصاب حسی C",
                therapeuticClass = "ضد درد موضعی، تسکین نوروپاتی محیطی و دردهای اسکلتی-عضلانی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم موضعی 0.025% و 0.075%؛ پچ و پلاستر موضعی 0.025% و 8%",
                indications = "تسکین دردهای نوروپاتی دیابتی، دردهای پس از زونا (نورالژی پس از هرپس/PHN)، استئوآرتریت و آرتریت روماتوئید.",
                adultDoseDisplay = "کرم 0.025% یا 0.075%: 3 تا 4 بار در روز لایه نازکی روی موضع مالیده شود (اثر کامل ضد درد پس از 2 تا 4 هفته ظاهر می‌شود). نیاز به تأیید پزشک.",
                contraindications = "پوست زخمی، بریده‌شده، ملتهب یا تاول‌زده، حساسیت مفرط به فلفل",
                precautions = "از تماس با چشم‌ها، غشاهای مخاطی و ناحیه تناسلی اکیداً خودداری شود",
                sideEffects = "سوزش شدید، قرمزی و خارش موضعی در ابتدای مصرف (طی چند روز تا ۲ هفته مداوم کاهش می‌یابد).",
                antidote = "شستشو با روغن معدنی یا صابون و آب خنک",
                drugInteractions = "",
                nursingConsiderations = "پس از مالیدن کرم دست‌ها بلافاصله با آب و صابون شسته شوند (مگر اینکه دست‌ها موضع درمان باشند که در آن صورت ۳۰ دقیقه بعد شسته شوند)؛ از استنشاق پودر یا بخارات آن پرهیز شود؛ موضع تحت پانسمان محکم یا کیسه آب گرم قرار داده نشود؛ به بیمار آموزش داده شود که احساس سوزش در روزهای اول طبیعی بوده و به تدریج برطرف می‌شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 220. Capsicum
            Drug(
                drugName = "کپسیکوم",
                genericNameEn = "Capsicum",
                tradeNames = "Capsin/Capsamol",
                pharmClass = "عصاره اولئورزین فلفل قرمز تند، روبفاسینت و ضد درد موضعی",
                therapeuticClass = "ضد درد موضعی، ضد خارش و گرم‌کننده عضلانی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پماد، لوسیون و چسب موضعی فلفل (Capsicum Oleoresin)",
                indications = "تسکین دردهای عضلانی، لومباگو، اسپاسم‌های عضلانی پشت، روماتیسم و دردهای مفصلی.",
                adultDoseDisplay = "مالیدن لایه نازکی روی ناحیه دردناک 2 تا 3 بار در روز یا چسباندن پچ برای 8 تا 12 ساعت. نیاز به تأیید پزشک.",
                contraindications = "پوست آسیب‌دیده، تاول‌دار، کودکان زیر 2 سال",
                precautions = "پرهیز از تماس با چشم و غشاهای مخاطی",
                sideEffects = "سوزش، قرمزی و احساس گرمای شدید موضعی.",
                antidote = "شستشوی موضع با آب و صابون خنک",
                drugInteractions = "",
                nursingConsiderations = "فقط برای استعمال خارجی؛ پس از مصرف دست‌ها کاملاً شسته شوند؛ از بستن محکم بانداژ یا کمپرس گرم خودداری شود زیرا احساس سوزش را تشدید می‌کند.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-08-24",
                source = "داروهای ژنریک.pdf"
            ),

            // 221. Chloramphenicol
            Drug(
                drugName = "کلرامفنیکل",
                genericNameEn = "Chloramphenicol",
                tradeNames = "Linfolysin/Leukeran",
                pharmClass = "مشتق دی‌کلرواستیک اسید",
                therapeuticClass = "آنتی‌بیوتیک وسیع‌الطیف",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تزریقی 1 g؛ کپسول 250 mg؛ سوسپانسیون خوراکی 150 mg/5 mL؛ قطره چشمی 0.5%",
                indications = "عفونت کانال خارجی گوش، عفونت‌های سطحی ملتحمه و قرنیه، تب تیفوئید و مننژیت و عفونت‌های شدید باکتریایی حساس.",
                adultDoseDisplay = "50 تا 100 mg/kg روزانه خوراکی یا وریدی منقسم در 4 دوز (هر 6 ساعت)؛ قطره چشمی هر 1 تا 4 ساعت طبق شدت عفونت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کلرامفنیکل",
                precautions = "مصرف همزمان داروهای سرکوب‌کننده مغز استخوان، نارسایی کبدی یا کلیوی، پورفیری حاد متناوب و کمبود G6PD",
                sideEffects = "CNS: کنفوزیون، دلیریوم، سردرد، نوروپاتی محیطی. GI: اسهال، آنتروکولیت، تهوع، استفراغ، استوماتیت. EENT: اختلال بینایی، نوریت اپتیک، سوزش چشم. Hem: آگرانولوسیتوز، آنمی آپلاستیک، ترومبوسیتوپنی. Met: سندرم نوزاد خاکستری (Gray Baby Syndrome)، اسیدوز لاکتیک. Derm: زردی، ادم، کهیر و خارش.",
                antidote = "ندارد",
                drugInteractions = "سطح سرمی فنی‌توئین، تولبوتاماید، فنوباربیتال و دیکومارول را افزایش می‌دهد؛ با پنی‌سیلین‌ها آنتاگونیسم باکتریوسیدی؛ فولیک اسید، آهن و ویتامین B12 اثر هماتولوژیک را کاهش می‌دهند.",
                nursingConsiderations = "فقط برای عفونت‌های شدید/مخاطره‌آمیز استفاده شود؛ پایش منظم CBC، رتیکولوسیت و آهن سرم؛ در صورت افت سلول‌های خونی سریعاً قطع شود؛ در نوزادان علائم سندرم خاکستری (سیانوز، هیپوترمی، اتساع شکم) تحت نظر باشد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 50.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 222. Chloramphenicol Ophthalmic
            Drug(
                drugName = "کلرامفنیکل افتالمیک",
                genericNameEn = "Chloramphenicol (OPH)",
                tradeNames = "Ophthochlor/Chlorafair",
                pharmClass = "مشتق دی‌کلرواستیک اسید",
                therapeuticClass = "آنتی‌بیوتیک موضعی چشمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.5%",
                indications = "عفونت باکتریایی سطحی قرنیه و ملتحمه؛ ترجیحاً در عفونت‌های شدید یا مقاوم به سایر آنتی‌بیوتیک‌ها.",
                adultDoseDisplay = "یک قطره در فواصل 1 تا 4 ساعت برحسب شدت عفونت؛ پس از بهبود فواصل تجویز افزایش یابد. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کلرامفنیکل",
                precautions = "آبله، آبله‌مرغان، عفونت‌های قارچی چشم",
                sideEffects = "سوزش موضعی، خارش، قرمزی، تحریک ملتحمه و در موارد بسیار نادر دیسکرازی خونی پس از جذب سیستمیک.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "درمان چشمی تا 48 ساعت پس از بازگشت ظاهر طبیعی چشم ادامه یابد؛ از آلوده‌شدن نوک قطره‌چکان جلوگیری شود؛ در یخچال نگهداری گردد؛ افزایش تحریک یا سوزش فوراً به پزشک گزارش شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 223. Chlordiazepoxide
            Drug(
                drugName = "کلردیازپوکساید",
                genericNameEn = "Chlordiazepoxide",
                tradeNames = "Mitran/Librium",
                pharmClass = "بنزودیازپین",
                therapeuticClass = "ضد اضطراب، آرام‌بخش، ضد تشنج و خواب‌آور",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 5 و 10 mg",
                indications = "اضطراب و فشار عصبی حاد و مزمن، اضطراب پیش از جراحی، کنترل علائم حاد محرومیت از الکل.",
                adultDoseDisplay = "اضطراب خفیف تا متوسط: 5 تا 10 mg خوراکی 3 تا 4 بار در روز؛ اضطراب شدید: 20 تا 25 mg سه الی چهار بار در روز؛ محرومیت الکل: 50 تا 100 mg خوراکی، تا سقف 300 mg روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، گلوکوم زاویه بسته حاد، میاستنی گراویس، شوک، کوما، تضعیف شدید تنفسی",
                precautions = "نارسایی کبدی یا کلیوی، سالمندان، کاهش سطح هوشیاری، پورفیری، سابقه سوءمصرف مواد",
                sideEffects = "CNS: خواب‌آلودگی، سرگیجه، آتاکسی، کنفوزیون، لتارژی، تغییرات EEG و علائم خارج‌هرمی. CV: ادم، افت فشار خون. GI: تهوع، یبوست. Hep: زردی کلستاتیک. GU: تغییر میل جنسی، بی‌نظمی قاعدگی. Hem: آگرانولوسیتوز. Derm: راش پوستی.",
                antidote = "فلومازنیل (Anexate)",
                drugInteractions = "آنتی‌اسیدها جذب را کند می‌کنند؛ الکل، باربیتورات‌ها، مخدرها، فنوتیازین‌ها و ضدافسردگی‌ها دپرسیون تنفسی و CNS را به شدت تشدید می‌کنند؛ سطح فنی‌توئین و دیگوکسین ممکن است افزایش یابد.",
                nursingConsiderations = "داروی پرخطر و وابسته به پایش تنفسی؛ در اختلال کبدی یا سالمندان دوزهای کمتر تجویز شود؛ قطع ناگهانی پس از مصرف طولانی منجر به علائم محرومیت و تشنج می‌شود؛ آموزش پرهیز از رانندگی و کارهای نیازمند هوشیاری کامل.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 224. Chlorhexidine Gluconate
            Drug(
                drugName = "کلرهگزیدین گلوکونات",
                genericNameEn = "Chlorhexidine Gluconate",
                tradeNames = "Peridex/Corsodyl",
                pharmClass = "بیس‌بی‌گوانید",
                therapeuticClass = "ضدعفونی‌کننده و آنتی‌سپتیک موضعی دهان و دندان",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "دهان‌شویه 0.2%",
                indications = "استوماتیت، ژینژیویت، ضدعفونی حفره دهان، کاهش ترشحات باکتریایی و پیشگیری از تشکیل پلاک دندان.",
                adultDoseDisplay = "10 تا 15 mL از محلول دهان‌شویه را به مدت 30 تا 60 ثانیه در دهان غرغره کرده و سپس دور ریخته شود، 2 بار در روز بعد از مسواک زدن. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کلرهگزیدین",
                precautions = "کودکان زیر 12 سال مگر با دستور دندانپزشک",
                sideEffects = "تغییر موقت حس چشایی، تغییر رنگ دندان‌ها و زبان، سوزش مخاط، تشکیل جرم دندانی (calculus)، تورم موقت غدد پاروتید.",
                antidote = "ندارد",
                drugInteractions = "خمیردندان‌های حاوی سدیم لوریل سولفات ممکن است اثر آن را کاهش دهند (حداقل 30 دقیقه فاصله رعایت شود).",
                nursingConsiderations = "دهان‌شویه نباید بلعیده شود؛ پس از مصرف تا حداقل 30 دقیقه از خوردن، نوشیدن یا شستن دهان با آب خودداری شود؛ تغییر رنگ دندان‌ها با پولیش دندانپزشکی قابل برگشت است.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 225. Chlorhexidine Gluconate + Detergent
            Drug(
                drugName = "کلرهگزیدین گلوکونات + دترجنت",
                genericNameEn = "Chlorhexidine Gluconate + Detergent",
                tradeNames = "Betasept/Hibiscrub",
                pharmClass = "ترکیب ضدعفونی‌کننده بی‌گوانید و پاک‌کننده موضعی",
                therapeuticClass = "اسکراب ضدعفونی‌کننده جراحی و پوست",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "محلول و اسکراب 4%",
                indications = "ضدعفونی جراحی دست پرسنل اتاق عمل، ضدعفونی پوست بیمار قبل از پروسیجرهای جراحی و شستشوی ضد باکتری دست‌ها.",
                adultDoseDisplay = "اسکراب جراحی: حدود 5 mL روی دست‌ها و ساعد مرطوب مالیده، با برس اسکراب به مدت 3 تا 5 دقیقه شسته و سپس آبکشی شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، پرده صماخ سوراخ‌شده (خطر اتوتوکسیسیتی)، استفاده روی چشم و بافت مغزی",
                precautions = "سوختگی‌های عمیق و وسیع، زخم‌های باز بزرگ سیستم عصبی مرکزی",
                sideEffects = "خشکی پوست، درماتیت تماسی، قرمزی و در صورت تماس با چشم یا گوش میانی سمیت حسی/شنوایی شدید.",
                antidote = "شستشوی فوری موضع با آب جاری",
                drugInteractions = "",
                nursingConsiderations = "اکیداً از تماس با چشم‌ها، مجرای گوش میانی و بافت‌های پرده‌ای مغز خودداری شود؛ فقط برای استعمال خارجی؛ پس از اسکراب با حوله استریل خشک شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 226. Chlormethine HCl (Nitrogen Mustard)
            Drug(
                drugName = "کلرمتین HCl (نیتروژن موستارد)",
                genericNameEn = "Chlormethine HCl (Nitrogen Mustard)",
                tradeNames = "Mustargen",
                pharmClass = "ترکیب آلکیله‌کننده نیتروژن موستارد",
                therapeuticClass = "ضد نئوپلاسم و سایتوتوکسیک",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال پودر تزریقی 10 mg",
                indications = "لنفوم هوچکین، لنفوم‌های غیرهوچکین، برونکوژنیک کارسینوما، پلی‌سیتمی ورا، میکوزیس فونگوئیدس و افیوژن‌های بدخیم پلور/صفاق.",
                adultDoseDisplay = "0.4 mg/kg مجموع دوز یک دوره به صورت وریدی تک‌دوز یا منقسم در 2 تا 4 روز متوالی؛ در افیوژن پلورال/پریتونئال داخل حفره‌ای 0.2 تا 0.4 mg/kg. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، عفونت حاد واریسلا زوستر، تضعیف شدید مغز استخوان",
                precautions = "ترومبوسیتوپنی، لکوپنی، نقرس یا سابقه سنگ‌های اوراتی کلیوی",
                sideEffects = "خون: ترومبوسیتوپنی، آگرانولوسیتوز، آنمی شدید ناشی از تضعیف میلوئید. گوارش: تهوع و استفراغ شدید حاد، بی‌اشتهایی، اسهال. شنوایی: وزوز گوش، کاهش شنوایی. عصبی: نوروپاتی محیطی، سردرد، سرگیجه. موضعی: وسیکانت بسیار قوی، تاول‌زایی، نکروز شدید بافتی در صورت اکستراوازیشن.",
                antidote = "سدیم تیوسولفات 1/6 مولار موضعی برای خنثی‌سازی اکستراوازیشن",
                drugInteractions = "تضعیف میلوئید با سایر داروهای سایتوتوکسیک و پرتودرمانی تشدید می‌شود؛ واکسن‌های زنده نباید تجویز شوند.",
                nursingConsiderations = "داروی پرخطر سایتوتوکسیک و تاول‌زا؛ لزوم استفاده از دستکش و محافظ چشم در حین آماده‌سازی؛ تزریق حتماً از طریق سرم در حال جریان آزاد طی 3 تا 5 دقیقه انجام شود؛ در صورت اکستراوازیشن فوراً تزریق متوقف و با تیوسولفات سدیم خنثی‌سازی شود؛ هیدراتاسیون قوی و پیشگیری از نفروپاتی اسید اوریک با آلوپورینول.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.4,
                concentrationMgMl = 1.0,
                maxSafeDose = 0.4,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 227. Chlorpropamide
            Drug(
                drugName = "کلروپروپاماید",
                genericNameEn = "Chlorpropamide",
                tradeNames = "Diabinese/Glucamide",
                pharmClass = "سولفونیل‌اوره نسل اول",
                therapeuticClass = "ضد دیابت خوراکی، افزایش‌دهنده اثر ADH (آنتی‌دیورتیک)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 100 و 250 mg",
                indications = "درمان دیابت شیرین نوع 2 غیروابسته به انسولین در کنار رژیم غذایی؛ دیابت بی‌مزه مرکزی ناشی از کمبود نسبی هورمون ضدادرار.",
                adultDoseDisplay = "شروع 100 تا 250 mg خوراکی یک بار در روز همراه صبحانه؛ در صورت نیاز تنظیم هر 3 تا 5 روز تا حداکثر 500 mg روزانه. نیاز به تأیید پزشک.",
                contraindications = "دیابت نوع 1، کتواسیدوز دیابتی، کمای دیابتی، حاملگی، شیردهی، حساسیت به سولفونیل‌اوره‌ها، نارسایی شدید کبدی یا کلیوی",
                precautions = "سالمندان، بیماران با سوءتغذیه، بیماری‌های قلبی عروقی، پورفیری حاد",
                sideEffects = "متابولیک: هیپوگلیسمی شدید و طولانی‌مدت، هیپوناترمی و احتباس آب (سندرم شبیه SIADH). گوارش: سوزش سردل، ناراحتی اپیگاستر، تهوع و استفراغ. خون: آنمی آپلاستیک، آگرانولوسیتوز، لکوپنی، ترومبوسیتوپنی. پوست: راش آلرژیک، خارش، واکنش‌های شبه‌دی‌سولفیرام با مصرف الکل.",
                antidote = "گلوکز خوراکی یا دکستروز وریدی هیپرتونیک / اکتروتاید در هیپوگلیسمی مداوم",
                drugInteractions = "وارفارین، سالیسیلات‌ها، سولفونامیدها، آلونوپینول، کلرامفنیکل، بتابلوکرها و MAOI اثر هیپوگلیسمی را تشدید می‌کنند؛ تیازیدها، کورتیکواستروئیدها، OCP و فنی‌توئین اثر کاهش قند را تضعیف می‌کنند؛ با الکل واکنش شبه‌دی‌سولفیرام (فلاشینگ، تپش قلب) می‌دهد.",
                nursingConsiderations = "نیمه‌عمر دارو بسیار طولانی است (حدود 36 ساعت)؛ هیپوگلیسمی ممکن است چند روز ادامه یابد و نیاز به مانیتورینگ بیمارستانی دارد؛ بیمار و خانواده علائم هیپوگلیسمی را بیاموزند؛ سطح گلوکز ناشتا و HbA1c و سدیم سرم پایش شود.",
                calculationMethod = "fixed",
                doseValue = 250.0,
                concentrationMgMl = null,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 228. Chlorthalidone
            Drug(
                drugName = "کلرتالیدون",
                genericNameEn = "Chlorthalidone",
                tradeNames = "Hygroton/Thalitone",
                pharmClass = "دیورتیک شبه‌تیازیدی",
                therapeuticClass = "دیورتیک، ضد هیپرتانسیون",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 25 و 50 mg",
                indications = "درمان فشار خون بالا (هیپرتانسیون) اولیه؛ ادم ناشی از نارسایی قلبی احتقانی، سیروز کبدی و سندرم نفروتیک.",
                adultDoseDisplay = "هیپرتانسیون: 12.5 تا 25 mg خوراکی یک بار در روز صبح‌ها، قابل افزایش تا 50 mg روزانه؛ کنترل ادم: 50 تا 100 mg روزانه یا یک روز در میان. نیاز به تأیید پزشک.",
                contraindications = "آنوری، حساسیت مفرط به تیازیدها یا داروهای مشتق سولفونامید، کمای کبدی، هیپوکالمی یا هیپوناترمی شدید و غیرقابل کنترل",
                precautions = "اختلال شدید کلیوی (GFR < 30)، نارسایی پیشرونده کبدی، نقرس، دیابت شیرین، لوپوس اریتماتوز سیستمیک",
                sideEffects = "متابولیک: هیپوکالمی، هیپوناترمی، هیپومنیزیمی، هیپرکلسمی، هیپراوریسمی (حمله نقرس)، هیپرگلیسمی. قلب و عروق: افت فشار خون وضعیتی، دهیدراتاسیون. CNS: سردرد، سرگیجه، ضعف. GI: تهوع، استفراغ، درد کرامپی شکم، پانکراتیت نادر.",
                antidote = "ندارد؛ درمان حمایتی و اصلاح الکترولیت‌ها و حجم مایع",
                drugInteractions = "خطر مسمومیت با دیگوکسین را به علت هیپوکالمی افزایش می‌دهد؛ سمیت لیتیوم را به دلیل کاهش کلیرانس لیتیوم تشدید می‌کند؛ NSAIDs اثر ضد فشار خون را کاهش می‌دهند؛ اثر داروهای ضد دیابت را تضعیف می‌کند.",
                nursingConsiderations = "مصرف صبح‌ها جهت جلوگیری از بیداری شبانه برای ادرار کردن؛ کنترل مرتب فشار خون، وزن، تعادل آب و الکترولیت‌ها (به‌ویژه K و Na)، قند خون و اسید اوریک؛ رژیم غذایی غنی از پتاسیم به بیمار توصیه شود.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 229. Cholestyramine
            Drug(
                drugName = "کلستیرامین",
                genericNameEn = "Cholestyramine",
                tradeNames = "Questran/Novo-cholamine",
                pharmClass = "رزین متصل‌شونده به اسیدهای صفراوی",
                therapeuticClass = "کاهنده چربی خون، ضد خارش صفراوی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ساشه پودر خوراکی 4 g بر پایه کلستیرامین رزین",
                indications = "هیپرکلسترولمی اولیه و تیپ IIa، کاهش ریسک بیماری‌های کرونری آترواسکلروتیک، تسکین خارش ناشی از انسداد نسبی مجاری صفراوی، اسهال ناشی از سوءجذب اسیدهای صفراوی.",
                adultDoseDisplay = "شروع 4 g (یک ساشه) 1 تا 2 بار در روز پیش از وعده غذایی؛ دوز نگهدارنده 8 تا 16 g روزانه منقسم در 2 تا 4 دوز، حداکثر تا 24 g در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، انسداد کامل مجاری صفراوی",
                precautions = "یبوست شدید، بواسیر، بیماری شریان کرونر، کودکان",
                sideEffects = "گوارش: یبوست شدید، مدفوع سفت، ایمپکشن مدفوعی، نفخ شکم، تهوع، استفراغ، سوءهاضمه. متابولیک: اسیدوز متابولیک هیپرکلرمیک در مصرف دوزهای بالا، اختلال در جذب ویتامین‌های محلول در چربی (A, D, E, K). پوست: خارش و راش.",
                antidote = "ندارد",
                drugInteractions = "جذب بسیاری از داروها شامل وارفارین، دیگوکسین، هورمون‌های تیروئیدی، دیورتیک‌های تیازیدی، بتابلوکرها و کورتیکواستروئیدها را مهار می‌کند؛ داروها باید حداقل 1 ساعت قبل یا 4 تا 6 ساعت بعد از کلستیرامین مصرف شوند.",
                nursingConsiderations = "پودر هرگز به صورت خشک بلعیده نشود؛ در حداقل 60 تا 180 mL آب، آبمیوه، شیر یا سوپ کاملاً مخلوط و مصرف گردد؛ برای جلوگیری از یبوست مایعات فراوان و فیبر کافی مصرف شود؛ در مصرف طولانی سطح چربی‌ها، PT/INR و ویتامین‌های محلول در چربی پایش شوند.",
                calculationMethod = "fixed",
                doseValue = 4.0,
                concentrationMgMl = null,
                maxSafeDose = 24.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 230. Chorionic Gonadotropin (HCG)
            Drug(
                drugName = "کوریونیک گنادوتروپین انسانی (HCG)",
                genericNameEn = "Chorionic Gonadotropin, Human (H.C.G)",
                tradeNames = "Profasi/Pregnyl/Chorex",
                pharmClass = "هورمون گنادوتروپین جفتی",
                therapeuticClass = "محرک تخمک‌گذاری، محرک اسپرماتوژنز و تستوسترون",
                pregnancyCategory = "X",
                isHighRisk = true,
                availableForms = "ویال تزریقی پودر لیوفیلیزه 500، 1500، 5000 و 10000 IU به همراه حلال",
                indications = "القای تخمک‌گذاری و درمان ناباروری در زنان (پس از تحریک با منوتروپین‌ها)، کریپتورکیدیسم غیرانسدادی در پسران پیش از بلوغ، هیپوگنادیسم هیپوگنادوتروپیک در مردان.",
                adultDoseDisplay = "القای تخمک‌گذاری: 5,000 تا 10,000 واحد عضلانی یک روز پس از آخرین دوز منوتروپین؛ هیپوگنادیسم در مردان: 500 تا 2,000 واحد عضلانی 2 تا 3 بار در هفته. نیاز به تأیید پزشک.",
                contraindications = "حاملگی قطعی، سرطان پروستات یا سایر نئوپلاسم‌های وابسته به آندروژن، بلوغ زودرس در پسران، حساسیت مفرط، نئوپلاسم تخمدانی کنترل‌نشده",
                precautions = "آسم، میگرن، صرع، نارسایی احتقانی قلبی یا کلیوی به علت احتباس مایعات",
                sideEffects = "سندرم تحریک بیش‌ازحد تخمدان (OHSS) با درد شدید شکمی، آسیت، پلورال افیوژن و هیپوولمی؛ احتباس مایع و ادم؛ ژنیکوماستی در مردان؛ سردرد، تحریک‌پذیری، افسردگی و خستگی؛ درد و واکنش موضعی در محل تزریق.",
                antidote = "ندارد",
                drugInteractions = "می‌تواند در تست‌های رادیوایمونواسی گنادوتروپین‌ها و تست‌های تشخیص بارداری تداخل کاذب ایجاد کند.",
                nursingConsiderations = "داروی هورمونی حساس با خطر بارداری چندقلویی و OHSS؛ تزریق فقط به صورت عضلانی عمیق؛ به زن توصیه شود در صورت افزایش وزن ناگهانی، درد شکمی یا تنگی نفس فوراً مراجعه کند؛ پایش سونوگرافی فولیکولی و سطح استرادیول سرم؛ ویال آماده‌شده در یخچال نگهداری و طی 30 تا 90 روز مصرف شود.",
                calculationMethod = "units",
                doseValue = 5000.0,
                concentrationMgMl = 1000.0,
                maxSafeDose = 10000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 231. Ciclosporin
            Drug(
                drugName = "سیکلوسپورین",
                genericNameEn = "Ciclosporin",
                tradeNames = "Neoral/Sandimmune/SangCya",
                pharmClass = "مهارکننده کلسینورین، پلی‌پپتید حلقوی",
                therapeuticClass = "داروی سرکوب‌کننده اختصاصی ایمنی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "کپسول ژلاتینی 25، 50 و 100 mg؛ محلول خوراکی 100 mg/mL؛ آمپول تزریقی 50 mg/mL",
                indications = "پیشگیری از رد پیوند کلیه، کبد، قلب و سایر اعضا؛ درمان آرتریت روماتوئید فعال شدید مقاوم؛ پسوریازیس شدید پلاک‌مانند؛ سندرم نفروتیک مقاوم.",
                adultDoseDisplay = "پیوند عضو: 10 تا 15 mg/kg خوراکی منقسم در دو دوز به عنوان دوز اولیه پیش و پس از پیوند، سپس کاهش تدریجی به دوز نگهدارنده 5 تا 10 mg/kg/روز؛ تزریق وریدی 1/3 دوز خوراکی به صورت انفوزیون آهسته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سیکلوسپورین یا روغن کرچک پلی‌اکسی‌اتیلاتی (حلال فرم تزریقی)، بدخیمی فعال، هیپرتانسیون کنترل‌نشده، نارسایی کلیوی شدید در اندیکاسیون‌های غیرپیوند",
                precautions = "نارسایی کلیوی یا کبدی، عفونت‌های فعال فرصت‌طلب، هیپرکالمی، هیپومنیزیمی",
                sideEffects = "کلیه: سمیت کلیوی وابسته به دوز (افزایش کراتینین و BUN). قلب: هیپرتانسیون ثانویه. دهان: هیپرپلازی لثه (Gingival Hyperplasia). پوست: پرمویی (Hirsutism). کبد: اختلال آنزیم‌های کبدی. CNS: ترمور، سردرد، پارستزی، تشنج. خون: لکوپنی، ترومبوسیتوپنی، لنفوم و بدخیمی‌های ثانویه.",
                antidote = "ندارد",
                drugInteractions = "کتوکونازول، اریترومایسین، کلاریترومایسین، دیلتیازم، وراپامیل و آب گریپ‌فروت سطح سیکلوسپورین را به شدت افزایش می‌دهند؛ ریفامپین، کاربامازپین، فنی‌توئین، فنوباربیتال و سنت جانز وورت سطح دارو را کاهش می‌دهند؛ داروهای نفروتوکسیک (NSAIDs، آمینوگلیکوزیدها، وانکومایسین) سمیت کلیه را تشدید می‌کنند.",
                nursingConsiderations = "داروی پرخطر با پنجره درمانی بسیار باریک؛ کنترل مکرر سطح سرمی تراف (Trough Level) سیکلوسپورین؛ فرم‌های Neoral (میکروامولسیون) و Sandimmune غیرقابل تعویض بدون نظر پزشک هستند؛ فرم خوراکی با آب پرتقال یا شیر در لیوان شیشه‌ای رقیق شود (پلاستیک ممنوع است)؛ بهداشت دهان و دندان آموزش داده شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 10.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 15.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 232. Cimetidine
            Drug(
                drugName = "سایمتیدین",
                genericNameEn = "Cimetidine",
                tradeNames = "Tagamet/APO-Cimetidine",
                pharmClass = "آنتاگونیست گیرنده هیدروژن H2 هیستامینی",
                therapeuticClass = "ضد اولسر پپتیک و مهارکننده ترشح اسید معده",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 200 mg؛ شربت 200 mg/5 mL؛ آمپول تزریقی 200 mg/2 mL",
                indications = "زخم فعال دوازدهه و معده، پیشگیری از عود زخم، بیماری ریفلاکس معده به مری (GERD)، پیشگیری از استرس اولسر در بیماران بحرانی، سندرم زولینگر-الیسون.",
                adultDoseDisplay = "زخم دوازدهه/معده: 800 mg موقع خواب یا 400 mg دو بار در روز یا 300 mg چهار بار در روز همراه غذا؛ تزریق وریدی 300 mg هر 6 تا 8 ساعت به صورت انفوزیون یا تزریق آهسته وریدی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سایمتیدین یا سایر مسدودکننده‌های H2",
                precautions = "سالمندان، بیماران با اختلال عملکرد کلیه یا کبد (خطر دلیریوم و گیجی)",
                sideEffects = "CNS: گیجی، کنفوزیون، توهم، سردرد، سرگیجه و افسردگی به خصوص در سالمندان یا نارسایی کلیه. اندوکرین: ژنیکوماستی و کاهش میل جنسی/ناتوانی در مردان ناشی از اثر ضدآندروژنی در مصرف طولانی. GI: اسهال، نفخ. کبد: افزایش گذرا در ترانس‌آمینازها. خون: اگرانولوسیتوز و ترومبوسیتوپنی نادر.",
                antidote = "ندارد؛ همودیالیز به حذف دارو در مسمومیت شدید کمک می‌کند",
                drugInteractions = "مهارکننده قوی سیتوکروم P450 کبدی (CYP1A2, CYP2D6, CYP3A4)؛ باعث افزایش چشمگیر غلظت و سمیت وارفارین، تئوفیلین، فنی‌توئین، لیدوکائین، دیازپام، پروپرانولول و متوپرولول می‌شود؛ آنتی‌اسیدها جذب سایمتیدین را کم می‌کنند (حداقل 1 ساعت فاصله الزامی است).",
                nursingConsiderations = "تزریق مستقیم وریدی باید بسیار آهسته طی حداقل 5 دقیقه رقیق‌شده انجام شود، زیرا تزریق سریع ممکن است آریتمی قلبی و افت فشار ایجاد کند؛ وضعیت هوشیاری سالمندان تحت نظر باشد؛ بیمار از مصرف دخانیات و الکل که اثر درمانی را کاهش می‌دهند خودداری کند.",
                calculationMethod = "fixed",
                doseValue = 400.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 2400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 233. C-Cetrimide
            Drug(
                drugName = "ستریماید-C",
                genericNameEn = "C-Cetrimide",
                tradeNames = "Savlon/Crodex",
                pharmClass = "ترکیب آمونیوم چهارتایی (ستریماید) + بیس‌بی‌گوانید (کلرهگزیدین)",
                therapeuticClass = "ضدعفونی‌کننده، آنتی‌سپتیک و پاک‌کننده زخم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "محلول غلیظ حاوی Cetrimide 15% + Chlorhexidine Gluconate 1.5%",
                indications = "ضدعفونی و تمیزکردن زخم‌های سطحی و سوختگی‌ها، شستشوی جراحی پوست و تجهیزات پزشکی.",
                adultDoseDisplay = "محلول غلیظ باید پیش از مصرف با آب مقطر به نسبت 1:30 (برای زخم‌ها) یا 1:100 (برای شستشوی عمومی پوست) رقیق شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، پرده صماخ سوراخ‌شده، استفاده روی بافت‌های مننژ و چشم",
                precautions = "سوختگی‌های درجه ۳ وسیع، استفاده طولانی در غلظت‌های بالا",
                sideEffects = "تحریک موضعی پوست، درماتیت تماسی، قرمزی و سوزش.",
                antidote = "شستشوی فوری با آب فراوان",
                drugInteractions = "با صابون‌ها و مواد شوینده آنیونی ناسازگار است و اثر میکروب‌کشی آن غیرفعال می‌شود.",
                nursingConsiderations = "هرگز محلول غلیظ بدون رقیق‌سازی استفاده نشود؛ از تماس با چشم و گوش داخلی اکیداً پرهیز گردد؛ پس از ضدعفونی پوست، زخم با گاز استریل پانسمان شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 234. Cetylpyridinium + Benzocaine
            Drug(
                drugName = "ستیل پیریدینیوم-بنزوکائین",
                genericNameEn = "B-Cetylpyridinium",
                tradeNames = "Cepacol Lozenges",
                pharmClass = "ترکیب سورفاکتانت کاتیونی چهارتایی و بی‌حس‌کننده موضعی استری",
                therapeuticClass = "ضدعفونی‌کننده و تسکین‌دهنده موضعی درد گلو و دهان",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص مکیدنی حاوی Cetylpyridinium Chloride 2 mg + Benzocaine 10 mg",
                indications = "تسکین موقت درد و سوزش ناشی از گلودرد حاد، استوماتیت، التهاب حلق، آفت و پروسیجرهای دندانپزشکی.",
                adultDoseDisplay = "یک قرص مکیدنی هر 2 تا 3 ساعت در دهان مکیده شود تا به آرامی حل گردد؛ حداکثر 8 قرص در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به بنزوکائین یا سایر بی‌حس‌کننده‌های استری، کودکان زیر 6 سال",
                precautions = "سابقه متهموگلوبینمی، وجود زخم‌های عمیق باز در دهان",
                sideEffects = "بی‌حسی موقت زبان و دهان، خطر آسپیراسیون حین غذا خوردن، سوزش خفیف، به ندرت متهموگلوبینمی با بنزوکائین.",
                antidote = "متیلن بلو در صورت بروز متهموگلوبینمی",
                drugInteractions = "",
                nursingConsiderations = "قرص باید به آرامی در دهان مکیده شود و جویده یا یکجا بلعیده نشود؛ تا حداقل 1 ساعت پس از مصرف از خوردن و آشامیدن خودداری شود تا از آسپیراسیون و گاز گرفتن زبان جلوگیری شود؛ در صورت تداوم گلودرد بیش از 2 روز یا بروز تب مراجعه به پزشک الزامی است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 235. Cetylpyridinium Chloride
            Drug(
                drugName = "ستیل پیریدینیوم کلراید",
                genericNameEn = "Cetylpyridinium Chloride",
                tradeNames = "Cepacol Mouthwash",
                pharmClass = "سورفاکتانت کاتیونی آمونیوم چهارتایی",
                therapeuticClass = "ضدعفونی‌کننده موضعی دهان و حلق",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "محلول دهان‌شویه 0.05%",
                indications = "ضدعفونی حفره دهان و حلق، کاهش پلاک دندانی، تسکین ژینژیویت و بوی نامطبوع دهان.",
                adultDoseDisplay = "15 تا 20 mL دهان‌شویه را بدون رقیق‌کردن یا رقیق‌شده با مقدار مساوی آب به مدت 30 ثانیه در دهان غرغره کرده و دور ریخته شود، هر 2 تا 4 ساعت برحسب نیاز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ستیل پیریدینیوم، بلعیدن محلول غلیظ",
                precautions = "کودکان زیر 6 سال بدون نظارت بزرگسالان",
                sideEffects = "تحریک موضعی، لکه‌دار شدن جزئی دندان‌ها، احساس سوزش گذرا؛ در صورت بلع تصادفی مقادیر زیاد خطر تهوع، نکروز مری، افت فشار خون و تنگی نفس وجود دارد.",
                antidote = "شیر یا سفیده تخم‌مرغ در صورت بلع تصادفی",
                drugInteractions = "با ترکیبات آنیونی مثل صابون‌ها غیرفعال می‌شود.",
                nursingConsiderations = "محلول نباید بلعیده شود؛ پس از غرغره حداقل تا 30 دقیقه از خوردن و آشامیدن پرهیز گردد؛ در صورت بلع اتفاقی حجم زیاد فوراً اقدامات حمایتی انجام شود.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = 0.5,
                maxSafeDose = 80.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 236. Children Cold
            Drug(
                drugName = "چیلدرن کلد",
                genericNameEn = "Children Cold",
                tradeNames = "Doricidin/Demilets",
                pharmClass = "ترکیب ضد درد/ضد تب غیراپیوئیدی و آنتی‌هیستامین/دکونژستانت",
                therapeuticClass = "تسکین‌دهنده علائم سرماخوردگی و رینیت آلرژیک کودکان",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جویدنی حاوی Acetaminophen 80 mg + Chlorpheniramine/Phenylpropanolamine",
                indications = "تسکین تب، درد، آبریزش بینی، احتقان و علائم سرماخوردگی فصلی و آنفلوآنزا در کودکان.",
                adultDoseDisplay = "کودکان 6 تا 11 سال: 1 تا 2 قرص هر 4 تا 6 ساعت جویده شود؛ حداکثر 6 تا 8 قرص در روز؛ برای بزرگسالان فرم‌های مخصوص بزرگسالان ارجح است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات، نارسایی شدید کبدی، نوزادان و کودکان زیر 2 سال بدون دستور پزشک",
                precautions = "کودکان با آسم، بیماری قلبی، اختلال کلیوی یا کمبود G6PD",
                sideEffects = "خواب‌آلودگی یا بی‌قراری متناقض در کودکان، خشکی دهان، ناراحتی گوارشی؛ مسمومیت کبدی در مصرف بیش از حد استامینوفن.",
                antidote = "ان-استیل‌سیستئین برای مسمومیت با استامینوفن",
                drugInteractions = "پرهیز از مصرف همزمان سایر داروهای حاوی استامینوفن یا آنتی‌هیستامین‌ها جهت جلوگیری از اوردوز دارو.",
                nursingConsiderations = "قرص‌ها باید قبل از قورت دادن کاملاً جویده شوند؛ پایش عدم مصرف همزمان شربت یا قطره استامینوفن؛ در صورت تداوم تب بیش از 3 روز مراجعه به پزشک ضروری است.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 237. Chloroquine (Phosphate & Sulfate)
            Drug(
                drugName = "کلروکین (فسفات و سولفات)",
                genericNameEn = "Chloroquine (as phosphate & sulfate)",
                tradeNames = "Resochin/Aralen",
                pharmClass = "4-آمینوکینولین",
                therapeuticClass = "ضد مالاریا، ضد آمیب خارج روده‌ای، سرکوب‌کننده التهاب روماتیسمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 250 mg (معادل 150 mg باز)؛ شربت 50 mg/5 mL؛ آمپول تزریقی 200 mg/5 mL",
                indications = "درمان حمله حاد و پروفیلاکسی مالاریا ناشی از پلاسمودیوم ویواکس، مالاریه و اوواله؛ آبسه آمیبی کبد؛ آرتریت روماتوئید و لوپوس اریتماتوز سیستمیک مقاوم.",
                adultDoseDisplay = "حمله حاد مالاریا: ابتدا 1 g فسفات (600 mg باز) خوراکی، سپس 500 mg پس از 6 ساعت، و 500 mg در روزهای دوم و سوم؛ پروفیلاکسی: 500 mg خوراکی یک بار در هفته؛ آمیبیاز کبدی: 1 g روزانه برای 2 روز، سپس 500 mg روزانه به مدت 2 تا 3 هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، تغییرات دژنراتیو شبکیه یا میدان بینایی، پورفیری، میاستنی گراویس",
                precautions = "بیماری کبدی، الکلیسم مزمن، کمبود آنزیم G6PD (خطر همولیز)، اختلالات تشنجی، پسوریازیس",
                sideEffects = "چشم: رتینوپاتی غیرقابل برگشت با تشکیل ضایعه چشم گاوی (Bull's eye maculopathy)، تاری دید، اختلال تطابق. گوش: وزوز گوش، کاهش شنوایی عصبی. قلب: طولانی شدن QT، آریتمی و کاردیومیوپاتی. گوارش: بی‌اشتهایی، تهوع، استفراغ، اسهال و دل‌پیچه. خون: آگرانولوسیتوز، ترومبوسیتوپنی و آنمی آپلاستیک. پوست: سفید شدن موها، خارش شدید و تشدید پسوریازیس.",
                antidote = "دیازپام + اپینفرین وریدی و تهویه مکانیکی در مسمومیت حاد کشنده",
                drugInteractions = "آنتی‌اسیدهای حاوی آلومینیوم و منیزیم و سایمتیدین جذب را کاهش می‌دهند؛ سطح خونی دیگوکسین و سیکلوسپورین را افزایش می‌دهد؛ با داروهای طویل‌کننده فاصله QT خطر آریتمی قلبی تورساد د پوانت را بالا می‌برد.",
                nursingConsiderations = "معاینه کامل چشم‌پزشکی (فوندوسکوپی و میدان دید) قبل از شروع و هر 3 تا 6 ماه در مصرف طولانی‌مدت؛ دارو همراه با غذا یا شیر جهت کاهش عوارض گوارشی میل شود؛ در کودکان مسمومیت بسیار کشنده است و باید کاملاً دور از دسترس نگهداری شود; نوار قلب پایش گردد.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 238. Chloroxylenol
            Drug(
                drugName = "کلرگزیلنول",
                genericNameEn = "Chloroxylenol",
                tradeNames = "Dettol",
                pharmClass = "ترکیب فنلی کلردار",
                therapeuticClass = "آنتی‌سپتیک و ضدعفونی‌کننده موضعی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "محلول موضعی 5%",
                indications = "ضدعفونی زخم‌های جزئی، بریدگی‌ها، خراشیدگی‌ها، گزش حشرات و ضدعفونی پوست و دست‌ها.",
                adultDoseDisplay = "محلول باید قبل از مصرف با آب رقیق شود (معمولاً 1 قاشق غذاخوری در نصف لیوان آب ولرم) و روی زخم مالیده شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کلروکسیلنول، اگزما یا درماتیت شدید و گسترده",
                precautions = "پرهیز از تماس با چشم و مخاط‌ها، زخم‌های عمیق یا سوراخ‌شده",
                sideEffects = "سوزش گذرا، درماتیت تماسی، قرمزی و خشکی پوست.",
                antidote = "شستشوی موضع با آب جاری فراوان",
                drugInteractions = "",
                nursingConsiderations = "فقط برای استعمال خارجی؛ محلول غلیظ هرگز مستقیم روی پوست آسیب‌دیده استفاده نشود؛ در صورت بلع تصادفی اقدامات اورژانس مسمومیت انجام شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 239. Cinnarizine
            Drug(
                drugName = "سیناریزین",
                genericNameEn = "Cinnarizine",
                tradeNames = "Stugeron/Cinaziere",
                pharmClass = "آنتی‌هیستامین مشتق پیپرازین و مسدودکننده کانال کلسیم",
                therapeuticClass = "ضد سرگیجه، ضد تهوع مسافرتی و گشادکننده عروق مغزی/محیطی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 25 و 75 mg",
                indications = "کنترل سرگیجه و اختلالات تعادلی ناشی از سندرم منییر و لابیرنتیت، پیشگیری از بیماری حرکت (Motion Sickness)، اختلالات گردش خون مغزی و عروق محیطی (سندرم رینود، لنگش متناوب).",
                adultDoseDisplay = "سرگیجه و بیماری منییر: 25 mg خوراکی 3 بار در روز یا 75 mg یک بار در روز؛ بیماری حرکت: 25 mg دو ساعت قبل از حرکت، سپس 25 mg هر 8 ساعت در صورت نیاز؛ اختلالات عروقی: 75 mg خوراکی 2 تا 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، بیماری پارکینسون یا علائم خارج‌هرمی شدید، دپرسیون حاد",
                precautions = "سالمندان، گلوکوم زاویه بسته، احتباس ادراری و هایپرتروفی پروستات، نارسایی شدید کبدی یا کلیوی",
                sideEffects = "CNS: خواب‌آلودگی، سردرد، علائم خارج‌هرمی یا پارکینسونیسم دارویی در سالمندان، افسردگی. GI: ناراحتی معده، خشکی دهان، افزایش وزن و اشتها. پوست: راش و تعریق.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با الکل، خواب‌آورها، آرام‌بخش‌ها و مخدرها سدیشن و اثرات تضعیف CNS را به شدت افزایش می‌دهد؛ با داروهای ضد ریتم یا آنتی‌کولینرژیک اثر تشدیدشونده دارد.",
                nursingConsiderations = "دارو همراه غذا میل شود تا تحریکات گوارشی کاهش یابد؛ به ویژه در سالمندان از نظر بروز علائم پارکینسونی یا حرکات غیرطبیعی تحت نظر باشد؛ آموزش پرهیز از رانندگی و کارهای نیازمند دقت بالا به علت خواب‌آلودگی.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 225.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 240. Ciprofloxacin Ophthalmic
            Drug(
                drugName = "سیپروفلوکساسین (افتالمیک)",
                genericNameEn = "Ciprofloxacin Hydrochloride (ophthalmic)",
                tradeNames = "Ciloxan",
                pharmClass = "فلوروکینولون چشمی",
                therapeuticClass = "آنتی‌باکتریال وسیع‌الطیف چشمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.3%",
                indications = "درمان اولسر قرنیه و کونژکتیویت باکتریایی شدید ناشی از گونه‌های حساس سودوموناس، استافیلوکوک و استرپتوکوک.",
                adultDoseDisplay = "اولسر قرنیه: 2 قطره هر 15 دقیقه برای 6 ساعت اول، سپس هر 30 دقیقه تا پایان روز اول؛ روز دوم 2 قطره هر ساعت؛ روزهای 3 تا 14 دو قطره هر 4 ساعت؛ کونژکتیویت باکتریایی: 1 تا 2 قطره هر 2 ساعت به مدت 2 روز، سپس هر 4 ساعت برای 5 روز بعدی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سیپروفلوکساسین یا سایر فلوروکینولون‌ها",
                precautions = "استفاده طولانی‌مدت به علت خطر عفونت‌های قارچی ثانویه",
                sideEffects = "سوزش و احساس جسم خارجی در چشم، رسوب کریستالی سفیدرنگ در بستر اولسر، دلمه‌بستن حاشیه پلک، پرخونی ملتحمه، طعم ناخوشایند در دهان پس از چکاندن قطره، فتوفوبی و تاری دید گذرا.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "رسوب کریستالی سفید معمولاً طی چند روز خودبخود برطرف شده و نشانه توقف درمان نیست؛ نوک قطره‌چکان با چشم یا مژه‌ها تماس نیابد؛ دست‌ها قبل و بعد از مصرف شسته شوند؛ در طول دوره درمان از لنز تماسی استفاده نشود؛ گوشه داخلی چشم پس از چکاندن به مدت 1 دقیقه فشرده شود تا از جذب سیستمیک و طعم تلخ جلوگیری گردد.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = 3.0,
                maxSafeDose = 16.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 241. Cisapride
            Drug(
                drugName = "سیساپراید",
                genericNameEn = "Cisapride (as monohydrate)",
                tradeNames = "Propulsid/Alimix",
                pharmClass = "آگونیست انتخابی گیرنده سروتونین 5-HT4 و پروکینتیک",
                therapeuticClass = "محرک حرکات دستگاه گوارش (پروکینتیک)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 5 و 10 mg؛ سوسپانسیون خوراکی 1 mg/mL",
                indications = "بیماری ریفلاکس علامت‌دار معده به مری شبانه مقاوم به سایر درمان‌ها؛ گاستروپارزی دیابتی؛ سوءهاضمه عملکردی و یبوست ایدیوپاتیک.",
                adultDoseDisplay = "5 تا 10 mg خوراکی 3 تا 4 بار در روز، حداقل 15 دقیقه پیش از وعده‌های غذایی و هنگام خواب؛ حداکثر 40 mg در روز. نیاز به تأیید پزشک.",
                contraindications = "خونریزی، انسداد مکانیکی یا سوراخ‌شدگی گوارشی؛ سابقه طولانی‌شدن فاصله QT، آریتمی‌های بطنی یا ایسکمی قلبی؛ مصرف همزمان با مهارکننده‌های CYP3A4 (کتوکونازول، ماکرولیدها و غیره) به دلیل خطر آریتمی کشنده تورساد د پوانت",
                precautions = "نارسایی کبدی یا کلیوی (کاهش دوز به نصف)، اختلالات الکترولیتی (هیپوکالمی، هیپومنیزیمی)، سالمندان",
                sideEffects = "قلب: طولانی شدن فاحش فاصله QT، آریتمی بطنی خطرناک و کشنده تورساد د پوانت، تپش قلب. گوارش: اسهال، درد کرامپی شکم، تهوع و بوربوریگموس. عصبی: سردرد، گیجی، تشنج. ادراری: تکرر ادرار.",
                antidote = "ندارد؛ درمان حمایتی فوری قلبی و تجویز منیزیم سولفات وریدی برای تورساد د پوانت",
                drugInteractions = "مصرف همزمان با ضدقارچ‌های آزول (کتوکونازول، ایتراکونازول)، آنتی‌بیوتیک‌های ماکرولید (کلاریترومایسین، اریترومایسین)، مهارکننده‌های پروتئاز HIV و داروهای ضدآریتمی کلاس IA و III به علت خطر فیبریلاسیون بطنی و مرگ ناگهانی اکیداً ممنوع است.",
                nursingConsiderations = "داروی پرخطر قلبی؛ بررسی دقیق نوار قلب (ECG) و فاصله QTc و سطح الکترولیت‌های سرم (پتاسیم و منیزیم) قبل و حین درمان الزامی است؛ مصرف 15 دقیقه قبل از غذا؛ در صورت احساس سرگیجه، سنکوپ یا تپش قلب سریعاً مصرف قطع و بیمار به اورژانس منتقل شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 242. Cisatracurium Besylate
            Drug(
                drugName = "سیساتراکوریوم بسلات",
                genericNameEn = "Cisatracurium Besylate",
                tradeNames = "Nimbex",
                pharmClass = "مسدودکننده عصبی-عضلانی غیردپلاریزان بنزیل‌ایزوکینولینیوم",
                therapeuticClass = "شل‌کننده عضلات اسکلتی در بیهوشی و ICU",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "آمپول و ویال تزریقی 2 mg/mL و 10 mg/mL",
                indications = "شل کردن عضلات اسکلتی جهت تسهیل لوله‌گذاری تراشه، بیهوشی جراحی و تهویه مکانیکی در بخش‌های مراقبت‌های ویژه (ICU).",
                adultDoseDisplay = "لوله‌گذاری تراشه: بولوس اولیه 0.15 تا 0.2 mg/kg وریدی؛ حفظ شلی عضلانی حین جراحی: بولوس‌های 0.03 mg/kg هر 20 دقیقه یا انفوزیون مداوم وریدی با سرعت 1 تا 3 mcg/kg/دقیقه؛ شلی عضلانی در ICU: انفوزیون 0.5 تا 10.2 mcg/kg/دقیقه بر اساس پایشگر تحریک عصب (TOF). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سیساتراکوریوم، آتراکوریوم، یا بنزیل الکل",
                precautions = "میاستنی گراویس، سندرم میاستنیک ایتون-لامبرت، سوختگی‌های شدید، عدم تعادل الکترولیتی یا اسید-باز",
                sideEffects = "برخلاف آتراکوریوم رهایش هیستامین بسیار ناچیز دارد؛ گرگرفتگی پوستی گذرا، برادی‌کاردی خفیف، هیپوتانسیون خفیف، برونکواسپاسم نادر، بلوک طولانی‌مدت عضلانی.",
                antidote = "نئوستیگمین همراه آتروپین یا سوگامادکس",
                drugInteractions = "آمینوگلیکوزیدها، کلیندامایسین، وانکومایسین، بی‌حس‌کننده‌های استنشاقی، منیزیم سولفات و لیتیوم اثر شل‌کنندگی را طولانی می‌کنند؛ کاربامازپین و فنی‌توئین طول مدت اثر را کاهش می‌دهند.",
                nursingConsiderations = "داروی بسیار پرخطر و فلج‌کننده عضلات تنفسی؛ فقط و فقط در شرایط دسترسی فوری به تجهیزات کامل لوله‌گذاری و تهویه مکانیکی تجویز شود؛ هیچ‌گونه اثر آرام‌بخشی یا ضددرد ندارد و باید حتماً همراه با داروی خواب‌آور/بیهوشی و مسکن قوی تجویز شود؛ پایش منظم عمق شلی عضلانی با محرک عصب محیطی (Train of Four - TOF)؛ دفع دارو عمدتاً از طریق تجزیه هافمن وابسته به دما و pH است و به کبد و کلیه وابسته نیست.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.15,
                concentrationMgMl = 2.0,
                maxSafeDose = 0.4,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 243. Cisplatin
            Drug(
                drugName = "سیسپلاتین",
                genericNameEn = "Cisplatin",
                tradeNames = "Platinol/Abiplatin",
                pharmClass = "کمپلکس هماهنگی پلاتین غیرکلاسیک و آلکیله‌کننده",
                therapeuticClass = "ضد نئوپلاسم و ضد تومور قوی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 10 mg/10 mL و 50 mg/50 mL (1 mg/mL)",
                indications = "سرطان بیضه متاستاتیک، سرطان پیشرفته تخمدان، سرطان پیشرفته مثانه، سرطان‌های سر و گردن، سرطان سلول کوچک و غیرکوچک ریه و استئوسارکوم.",
                adultDoseDisplay = "سرطان بیضه: 20 mg/m² سطح بدن وریدی روزانه برای 5 روز متوالی در هر دوره؛ سرطان پیشرفته مثانه/تخمدان: 50 تا 100 mg/m² وریدی تک‌دوز هر 3 تا 4 هفته همراه با هیدراتاسیون شدید. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید به سیسپلاتین یا سایر ترکیبات پلاتین، نارسایی کلیوی پیشین (CrCl < 50 mL/min)، سرکوب شدید مغز استخوان، نقص شنوایی از قبل موجود",
                precautions = "سالمندان، مصرف همزمان داروهای اتوتوکسیک یا نفروتوکسیک، نوروپاتی محیطی",
                sideEffects = "کلیه: نفروتوکسیسیتی شدید وابسته به دوز و تجمع‌پذیر (نکروز توبولی حاد). گوارش: تهوع و استفراغ بسیار شدید، حاد و تاخیری (یکی از امتیک‌ترین داروهای شیمی‌درمانی). شنوایی: سمیت گوشی با وزوز و کری فرکانس‌های بالا. عصبی: نوروپاتی محیطی حسی در دست و پا، تتانی. متابولیک: هیپومنیزیمی شدید، هیپوکالمی، هیپوکلسمی. خون: ترومبوسیتوپنی و لکوپنی.",
                antidote = "آموفوستین (Amifostine) جهت کاهش نفروتوکسیسیتی",
                drugInteractions = "مصرف همزمان با آمینوگلیکوزیدها، آمفوتریسین B و وانکومایسین سمیت کلیه و گوش را چند برابر می‌کند؛ دیورتیک‌های لوپ اتوتوکسیسیتی را تشدید می‌کنند.",
                nursingConsiderations = "داروی پرخطر سایتوتوکسیک؛ هیدراتاسیون شدید قبل و بعد از تجویز (حداقل 1 تا 2 لیتر سالین نرمال همراه مانیتول) جهت برقراری دیورز حداقل 100 تا 150 mL/ساعت؛ از سوزن یا ست سرم حاوی آلومینیوم استفاده نشود زیرا آلومینیوم با سیسپلاتین واکنش داده و رسوب می‌دهد؛ رژیم ضدتهوع بسیار قوی (اندانسترون + دگزامتازون + آپرپیتانت)؛ پایش منظم Cr، BUN، الکترولیت‌ها (به‌ویژه Mg و K) و ادیومتری شنوایی.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 50.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 244. Citalopram Hydrobromide
            Drug(
                drugName = "سیتالوپرام هیدروبروماید",
                genericNameEn = "Citalopram Hydrobromide",
                tradeNames = "Celexa",
                pharmClass = "مهارکننده انتخابی بازجذب سروتونین (SSRI)",
                therapeuticClass = "ضد افسردگی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 20 و 40 mg؛ قطره خوراکی 40 mg/mL",
                indications = "درمان اختلال افسردگی اساسی (MDD)، اختلال هراس (Panic Disorder)، اضطراب منتشر و اختلال وسواسی جبری (OCD).",
                adultDoseDisplay = "شروع با 20 mg خوراکی یک بار در روز صبح یا عصر، قابل افزایش تا 40 mg روزانه پس از حداقل یک هفته؛ در سالمندان بالای 60 سال یا نارسایی کبدی حداکثر دوز مجاز 20 mg در روز است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، مصرف همزمان با مهارکننده‌های MAO یا تا 14 روز پس از قطع MAOI، سابقه طولانی شدن فاصله QT مادرزادی یا ضربان غیرطبیعی قلب، مصرف همزمان پیموزاید",
                precautions = "سابقه تشنج، بیماری دو قطبی (خطر مانیا)، تمایلات خودکشی در جوانان زیر 24 سال، نارسایی شدید کبدی یا کلیوی",
                sideEffects = "قلب: طولانی‌شدن وابسته به دوز فاصله QT و خطر تورساد د پوانت (علت محدودیت سقف دوز به 40 mg). CNS: بی‌خوابی یا خواب‌آلودگی، سرگیجه، اضطراب و افکار خودکشی در هفته‌های اول. گوارش: تهوع، خشکی دهان، اسهال یا یبوست. جنسی: تاخیر در انزال، ناتوانی جنسی و آنورگاسمی. متابولیک: سندرم ترشح نامناسب هورمون ضدادرار (SIADH) و هیپوناترمی به ویژه در سالمندان.",
                antidote = "ندارد؛ درمان حمایتی و پایش ECG",
                drugInteractions = "مصرف با MAOIها، ترامادول، لاینزولید، مشتقات ارگوت یا سنت جانز وورت خطر سندرم کشنده سروتونین را ایجاد می‌کند؛ داروهای طویل‌کننده فاصله QT ریسک آریتمی قلبی را بالا می‌برند؛ آسپرین و NSAIDs خطر خونریزی گوارشی را افزایش می‌دهند.",
                nursingConsiderations = "شروع اثر ضدافسردگی 2 تا 4 هفته زمان می‌برد؛ مانیتورینگ دقیق بیمار از نظر تغییرات خلقی و بروز افکار خودکشی به ویژه در ماه اول شروع درمان؛ قطع دارو به صورت تدریجی انجام شود تا از سندرم محرومیت SSRI (سرگیجه، پارستزی، شوک‌مانند) جلوگیری گردد; دوز بالای 40 mg به دلیل خطر آریتمی قلبی اکیداً ممنوع است.",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 245. Citicoline (as Sodium Salt)
            Drug(
                drugName = "سیتیکولین (نمک سدیم)",
                genericNameEn = "Citicoline (as Sodium Salt)",
                tradeNames = "Acticolin/Citidel/Somazina",
                pharmClass = "پیش‌ساز فسفاتیدیل کولین، واسطه بیوسنتز فسفولیپیدهای غشای سلولی مغز",
                therapeuticClass = "داروی محافظت‌کننده عصبی و فعال‌کننده متابولیسم مغزی",
                pregnancyCategory = "NR",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 250 mg/2 mL و 500 mg/2 mL و 1000 mg/4 mL؛ قطره خوراکی و قرص 500 mg",
                indications = "مراحل حاد و تحت‌حاد سکته مغزی ایسکمیک، صدمات تروماتیک مغزی و ضربه به سر، نارسایی عروقی مغز، اختلالات شناختی و حافظه ناشی از سن.",
                adultDoseDisplay = "فاز حاد سکته مغزی و تروما: 500 تا 1000 mg وریدی یا عضلانی یک تا دو بار در روز؛ در موارد مزمن: 500 تا 1000 mg خوراکی روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، هیپرتونی شدید سیستم عصبی پاراسمپاتیک",
                precautions = "خونریزی حاد داخل جمجمه‌ای فعال بدون کنترل فشار، تزریق وریدی سریع",
                sideEffects = "به ندرت افت فشار خون، برادی‌کاردی یا تاکی‌کاردی گذرا، سردرد، بی‌خوابی، تحریک‌پذیری و ناراحتی خفیف گوارشی.",
                antidote = "ندارد",
                drugInteractions = "اثر لوودوپا را تشدید می‌کند (امکان نیاز به کاهش دوز لوودوپا).",
                nursingConsiderations = "تزریق وریدی باید بسیار آهسته طی 3 تا 5 دقیقه یا به صورت انفوزیون سرمی رقیق‌شده تجویز شود تا از افت ناگهانی فشار خون جلوگیری شود؛ نباید به عنوان درمان هیپرتانسیون استفاده گردد؛ کنترل علائم حیاتی حین تزریق.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 250.0,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 246. Citric Acid
            Drug(
                drugName = "اسید سیتریک",
                genericNameEn = "Citric Acid",
                tradeNames = "Citrosteril/Polycitra",
                pharmClass = "اسید آلی کربوکسیلیک و نمک‌های بافر سیترات",
                therapeuticClass = "قلیایی‌کننده ادرار، ضد سنگ‌های ادراری اسیداوریکی و سیستینی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پودر حجیم، گرانول و محلول خوراکی بافر سیترات (Citric Acid + Potassium/Sodium Citrate)",
                indications = "قلیایی‌کردن ادرار جهت انحلال و پیشگیری از تشکیل سنگ‌های ادراری اسیداوریکی، سیستینی و کلسیم اگزالات؛ کنترل اسیدوز متابولیک مزمن در بیماری مزمن کلیه؛ ماده کمکی در فرآورده‌های جوشان.",
                adultDoseDisplay = "10 تا 30 mL محلول رقیق‌شده در یک لیوان کامل آب یا آبمیوه 4 بار در روز پس از غذا و قبل از خواب جهت حفظ pH ادرار بین 6.5 تا 7.5. نیاز به تأیید پزشک.",
                contraindications = "نارسایی شدید کلیوی همراه اولیگوری یا ازوتمی، هیپرکالمی (در فرم‌های پتاسیم‌دار)، نارسایی قلبی درمان‌نشده، بیماری ادیسون",
                precautions = "زخم پپتیک، بیماران مصرف‌کننده دیورتیک‌های نگهدارنده پتاسیم",
                sideEffects = "گوارش: اسهال، تهوع، استفراغ و درد کرامپی شکم؛ اختلالات الکترولیتی و آلکالوز متابولیک در مصرف مقادیر بالا.",
                antidote = "ندارد",
                drugInteractions = "با قلیایی کردن ادرار کلیرانس سالیسیلات‌ها و فنوباربیتال را افزایش داده و دفع کینیدین و آمفتامین را کاهش می‌دهد؛ با آنتی‌اسیدهای آلومینیومی ممکن است جذب آلومینیوم را به شدت افزایش دهد.",
                nursingConsiderations = "محلول غلیظ باید کاملاً با حداقل یک لیوان آب یا آبمیوه خنک رقیق شود تا از تحریک شدید معده و فرسایش مینای دندان جلوگیری شود؛ پس از وعده‌های غذایی میل شود؛ پایش منظم pH ادرار با نوار کاغذی و الکترولیت‌های سرمی.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = null,
                maxSafeDose = 120.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 247. Cladribine
            Drug(
                drugName = "کلادریبین",
                genericNameEn = "Cladribine",
                tradeNames = "Leustatin",
                pharmClass = "آنالوگ پورین هالوژنه",
                therapeuticClass = "ضد نئوپلاسم و آنتی‌متابولیت",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال تزریقی 1 mg/mL (10 mL) و 2 mg/mL (5 mL)",
                indications = "لوسمی سلول مویی (Hairy Cell Leukemia)، لوسمی لنفوسیتی مزمن (CLL) و لنفوم‌های غیرهوچکین مقاوم.",
                adultDoseDisplay = "0.09 mg/kg/روز به صورت انفوزیون وریدی مداوم 24 ساعته برای 7 روز متوالی (یک دوره درمانی). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کلادریبین، تضعیف شدید مغز استخوان، حاملگی و شیردهی",
                precautions = "نارسایی کلیوی یا کبدی، عفونت‌های فعال، سابقه سرکوب ایمنی",
                sideEffects = "خون: تضعیف شدید و طولانی‌مدت مغز استخوان شامل نوتروپنی شدید، ترومبوسیتوپنی و آنمی. سیستم ایمنی: سرکوب شدید لنفوسیت‌های CD4 و خطر عفونت‌های فرصت‌طلب قارچی و ویروسی. کلیه: نارسایی حاد کلیه در دوزهای بالا. گوارش: تهوع، اسهال، استفراغ. CNS: سمیت عصبی، سردرد، گیجی.",
                antidote = "ندارد",
                drugInteractions = "آمفوتریسین B سمیت کلیوی را تشدید می‌کند؛ داروهای سایتوتوکسیک و سرکوب‌کننده مغز استخوان سمیت خونی را به شدت افزایش می‌دهند؛ واکسن‌های زنده ممنوع است.",
                nursingConsiderations = "داروی پرخطر سایتوتوکسیک با پایش شدید هماتولوژیک؛ تهیه محلول در شرایط آسپتیک و تجویز مداوم وریدی با پمپ انفوزیون؛ پایش دقیق تب و علائم عفونت؛ پروتیلاکسی عفونت‌های فرصت‌طلب (مانند کوتریموکسازول و آسیکلوویر) طبق نظر پزشک؛ آزمایش منظم CBC و عملکرد کلیه/کبد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.09,
                concentrationMgMl = 1.0,
                maxSafeDose = 0.09,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 248. Clarithromycin
            Drug(
                drugName = "کلاریترومایسین",
                genericNameEn = "Clarithromycin",
                tradeNames = "Biaxin/Klacid",
                pharmClass = "آنتی‌بیوتیک ماکرولید نیمه‌سنتتیک",
                therapeuticClass = "آنتی‌باکتریال ماکرولیدی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 250 و 500 mg؛ سوسپانسیون خوراکی 125 mg/5 mL و 250 mg/5 mL",
                indications = "عفونت‌های تنفسی فوقانی و تحتانی (فارنژیت، سینوزیت، برونشیت، پنومونی)، ریشه‌کنی هلیکوباکتر پیلوری در زخم پپتیک، عفونت منتشر مایکوباکتریوم آویوم (MAC) در بیماران نقص ایمنی، عفونت‌های پوست و بافت نرم.",
                adultDoseDisplay = "250 تا 500 mg خوراکی هر 12 ساعت به مدت 7 تا 14 روز؛ در ریشه‌کنی هلیکوباکتر 500 mg هر 12 ساعت همراه آموکسی‌سیلین و PPI برای 10 تا 14 روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ماکرولیدها، سابقه طولانی‌شدن فاصله QT یا آریتمی بطنی، مصرف همزمان با پیموزاید، استمیزول، ترفنادین، ارگوتامین یا سیتالوپرام/استاتین‌های حساس به CYP3A4",
                precautions = "نارسایی کلیوی شدید (کلیرانس زیر 30 نیاز به نصف دوز دارد)، اختلال کبدی، میاستنی گراویس",
                sideEffects = "گوارش: اسهال، درد شکمی، تهوع، استفراغ، اختلال و طعم فلزی چشایی. کبد: افزایش آنزیم‌های کبد، یرقان کلستاتیک. قلب: طولانی‌شدن فاصله QT و آریتمی تورساد دی پوینت. پوست: راش، سندرم استیونز-جانسون نادر.",
                antidote = "ندارد",
                drugInteractions = "مهارکننده قوی آنزیم CYP3A4؛ افزایش غلظت و سمیت کاربامازپین، تئوفیلین، وارفارین (افزایش PT/INR)، دیگوکسین، کلشی‌سین، بنزودیازپین‌ها و استاتین‌ها (ریسک رابدومیولیز).",
                nursingConsiderations = "می‌تواند همراه یا بدون غذا مصرف شود؛ سوسپانسیون خوراکی در دمای اتاق نگهداری شود و در یخچال گذاشته نشود؛ اتمام کامل دوره درمانی به بیمار آموزش داده شود؛ پایش EKG در بیماران پرخطر قلبی؛ گزارش علائم زردی یا اسهال شدید آبکی (کولیت پسودوممبران).",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 249. Clemastine Fumarate
            Drug(
                drugName = "کلماستین فومارات",
                genericNameEn = "Clemastine Fumarate",
                tradeNames = "Tavist Allergy/Tavegyl",
                pharmClass = "آنتی‌هیستامین مشتق اتانول‌آمین نسل اول",
                therapeuticClass = "آنتی‌هیستامین H1، ضد حساسیت و خارش",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 1.34 mg (معادل 1 mg کلماستین باز)؛ آمپول تزریقی 2 mg/2 mL",
                indications = "تسکین علائم رینیت آلرژیک، کهیر حاد و مزمن، آنژیوادم، خارش پوستی و خارش چشم.",
                adultDoseDisplay = "1.34 mg خوراکی 2 بار در روز (صبح و شب)، قابل افزایش در صورت لزوم تا حداکثر 2.68 mg سه بار در روز؛ تزریق عضلانی یا وریدی آهسته 2 mg هر 12 ساعت در موارد حاد. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، حملات حاد آسم، نوزادان نارس یا تازه متولدشده، مادران شیرده، مصرف همزمان با داروهای MAOI",
                precautions = "گلوکوم زاویه بسته، هیپرتروفی پروستات، احتباس ادراری، انسداد خروجی معده، هیپرتیروئیدیسم، بیماری‌های قلبی عروقی، سالمندان",
                sideEffects = "CNS: خواب‌آلودگی، گیجی، رخوت، خستگی، سرگیجه، عدم تعادل، تاری دید؛ به ندرت تحریک‌پذیری متناقض در کودکان. آنتی‌کولینرژیک: خشکی دهان و بینی، غلیظ شدن ترشحات برونش، یبوست، احتباس ادراری. قلب: تپش قلب، افت فشار خون وضعیتی.",
                antidote = "ندارد؛ در مسمومیت حاد لاواژ معده و درمان حمایتی",
                drugInteractions = "تشدید شدید تضعیف CNS با الکل، خواب‌آورها، آرام‌بخش‌ها و مخدرها؛ تشدید اثرات آنتی‌کولینرژیک با داروهای ضد افسردگی سه‌حلقه‌ای و مهارکننده‌های MAO.",
                nursingConsiderations = "به دلیل خواب‌آلودگی بیمار از رانندگی و کار با ماشین‌آلات خودداری کند؛ تزریق وریدی باید بسیار آهسته طی حداقل 2 تا 3 دقیقه انجام شود؛ پیش از تست‌های پوستی آلرژی حداقل 4 روز دارو قطع شود؛ مصرف آب کافی و جویدن آدامس بدون قند برای کاهش خشکی دهان.",
                calculationMethod = "fixed",
                doseValue = 1.34,
                concentrationMgMl = 1.0,
                maxSafeDose = 8.04,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 250. Clidinium-C
            Drug(
                drugName = "کلیدینیوم-سی",
                genericNameEn = "Clidinium-C",
                tradeNames = "Librax/Clindex",
                pharmClass = "ترکیب آنتی‌کولینرژیک آمونیوم چهارتایی (کلیدینیوم بروماید) + بنزودیازپین (کلردیازپوکساید)",
                therapeuticClass = "آرام‌بخش، ضد اسپاسم گوارشی و ضد ترشح اسید معده",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص/کپسول حاوی Clidinium Bromide 2.5 mg + Chlordiazepoxide 5 mg",
                indications = "درمان کمکی اولسر پپتیک معده و دوازدهه، سندرم روده تحریک‌پذیر (IBS)، کولیت حاد، اسپاسم‌های گوارشی عصبی و گاستریت.",
                adultDoseDisplay = "1 تا 2 قرص خوراکی 3 تا 4 بار در روز، ترجیحاً 30 تا 60 دقیقه قبل از وعده‌های غذایی و موقع خواب. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه باریک، احتباس ادراری یا انسداد خروجی مثانه (هیپرتروفی پروستات شدید)، انسداد مکانیکی دستگاه گوارش یا ایلئوس فلجی، میاستنی گراویس، حساسیت مفرط، تضعیف شدید تنفسی",
                precautions = "سالمندان (خطر گیجی، سقوط و احتباس ادرار)، آریتمی و بیماری‌های قلبی، کولیت اولسراتیو شدید (خطر مگاکولون توکسیک)، نارسایی کبد و کلیه",
                sideEffects = "آنتی‌کولینرژیک: خشکی شدید دهان، تاری دید ناشی از سیکلوپلژی، یبوست، کاهش تعریق و احتباس ادرار. بنزودیازپینی: خواب‌آلودگی، آتاکسی، گیجی، سرگیجه، وابستگی فیزیکی و روانی در مصرف طولانی.",
                antidote = "فلومازنیل (برای جز بنزودیازپین)؛ فیزوستیگمین در مسمومیت آنتی‌کولینرژیک شدید با دستور پزشک",
                drugInteractions = "تشدید سداسیون با سایر مضعف‌های CNS و الکل؛ تشدید اثرات آنتی‌کولینرژیک با TCAها، آنتی‌هیستامین‌ها و هالوپریدول؛ آنتی‌اسیدها جذب دارو را کاهش می‌دهند (حداقل 1 ساعت فاصله رعایت شود).",
                nursingConsiderations = "داروی پرخطر ترکیبی؛ ترجیحاً قبل از غذا میل شود؛ در سالمندان با کمترین دوز ممکن شروع شود؛ در هوای گرم به دلیل مهار تعریق خطر گرمازدگی و تب بالا وجود دارد؛ قطع ناگهانی پس از مصرف مداوم به دلیل وجود کلردیازپوکساید می‌تواند سندرم محرومیت ایجاد کند.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 8.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 251. Clotrimazole
            Drug(
                drugName = "کلوتریمازول",
                genericNameEn = "Clotrimazole",
                tradeNames = "Canesten/Lotrimin/Femcare",
                pharmClass = "مشتق صناعی ایمیدازول",
                therapeuticClass = "ضد قارچ موضعی وسیع‌الطیف",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "کرم موضعی 1%؛ لوسیون/محلول موضعی 1%؛ کرم واژینال 1% و 2%؛ قرص واژینال 100 و 500 mg",
                indications = "کاندیدیاز ولوواژینال حاد و مزمن؛ عفونت‌های قارچی پوستی شامل کاندیدیاز پوستی، درماتوفیتوزیس، تینیا پدیس (پای ورزشکار)، تینیا کروریس و تینیا ورسیکالر.",
                adultDoseDisplay = "عفونت پوستی: مالیدن لایه نازکی از کرم یا قطره 2 بار در روز (صبح و شب) روی موضع تمیز و خشک برای 2 تا 4 هفته؛ کاندیدیاز واژینال: یک اپلیکاتور کرم 1% یا یک قرص 100 mg واژینال هر شب به مدت 6 تا 7 شب متوالی هنگام خواب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کلوتریمازول یا سایر ضدقارچ‌های آزول",
                precautions = "استفاده چشمی اکیداً ممنوع؛ سه‌ماهه اول بارداری (با احتیاط و زیر نظر متخصص)",
                sideEffects = "تحریک موضعی، سوزش، قرمزی، خارش، پوسته پوسته شدن موضعی؛ در فرم واژینال دل‌پیچه خفیف تحتانی شکم و تحریک مخاط واژن.",
                antidote = "ندارد",
                drugInteractions = "فرآورده‌های واژینال ممکن است به ترکیبات لاتکس کاندوم‌ها و دیافراگم‌های ضدبارداری آسیب رسانده و اثربخشی آنها را از بین ببرند.",
                nursingConsiderations = "موضع قبل از استعمال کاملاً با آب و صابون شسته و خشک شود؛ کرم واژینال در حالت خوابیده با اپلیکاتور عمیق وارد شود؛ رعایت بهداشت فردی و پرهیز از تماس جنسی در طول دوره درمان واژینال؛ طول دوره درمان حتی با رفع علائم تکمیل شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 252. Sodium Cloxacillin
            Drug(
                drugName = "کلوگزاسیلین سدیم",
                genericNameEn = "Sodium Cloxacillin",
                tradeNames = "Tegopen/Orbenin",
                pharmClass = "پنی‌سیلین مقاوم به آنزیم پنی‌سیلیناز (ایزوکسازولیل پنی‌سیلین)",
                therapeuticClass = "آنتی‌بیوتیک باکتریوسید ضد استافیلوکوک",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "کپسول 250 و 500 mg؛ سوسپانسیون 125 mg/5 mL؛ ویال پودر تزریقی 250، 500 mg و 1 g",
                indications = "عفونت‌های ناشی از استافیلوکوک‌های حساس تولیدکننده پنی‌سیلیناز از جمله عفونت‌های پوست و بافت نرم، استئومیلیت، سلولیت، سپتی‌سمی و عفونت‌های تنفسی.",
                adultDoseDisplay = "عفونت خفیف تا متوسط: 250 تا 500 mg خوراکی هر 6 ساعت؛ عفونت‌های شدید: 500 mg تا 1 g عضلانی یا وریدی هر 4 تا 6 ساعت. نیاز به تأیید پزشک.",
                contraindications = "سابقه حساسیت شدید آنافیلاکتیک به پنی‌سیلین‌ها",
                precautions = "سابقه آلرژی به سفالوسپورین‌ها (احتمال حساسیت متقاطع 5 تا 10 درصد)، نارسایی کلیوی یا کبدی",
                sideEffects = "گوارش: تهوع، استفراغ، اسهال، کولیت پسودوممبران. حساسیتی: راش پوستی، تب دارویی، کهیر، آنافیلاکسی. خون: لکوپنی، نوتروپنی، ائوزینوفیلی نادر. موضعی: درد در محل تزریق عضلانی و فلبیت وریدی.",
                antidote = "اپی‌نفرین و آنتی‌هیستامین در شوک آنافیلاکسی",
                drugInteractions = "پروبنسید دفع کلیوی کلوگزاسیلین را مهار کرده و غلظت پلاسمایی آن را افزایش می‌دهد؛ با آمینوگلیکوزیدها در یک سرم یا سرنگ فیزیکوشیمیایی ناسازگار است (باید جداگانه تجویز شوند).",
                nursingConsiderations = "فرم خوراکی باید با معده خالی (حداقل 1 ساعت قبل یا 2 ساعت بعد از غذا) همراه یک لیوان پر از آب مصرف شود؛ در تزریق وریدی محلول به آرامی طی 3 تا 5 دقیقه تزریق یا به صورت انفوزیون سرمی مصرف شود؛ پایش منظم علائم آلرژیک، CBC و عملکرد کبد در درمان‌های طولانی.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 6000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 253. Clozapine
            Drug(
                drugName = "کلوزاپین",
                genericNameEn = "Clozapin",
                tradeNames = "Leponex/Clozaril",
                pharmClass = "آنتی‌سایکوتیک آتیپیک مشتق دی‌بنزودیازپین",
                therapeuticClass = "ضد سایکوز، کنترل اسکیزوفرنی مقاوم",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "قرص 25 و 100 mg",
                indications = "اسکیزوفرنی شدید و مقاوم به سایر داروهای ضد سایکوز؛ کاهش رفتارهای خودکشی راجعه در بیماران اسکیزوفرن یا اسکیزوافکتیو.",
                adultDoseDisplay = "شروع 12.5 mg خوراکی یک یا دو بار در روز، افزایش تدریجی 25 تا 50 mg هر چند روز تا رسیدن به 300 تا 450 mg روزانه منقسم؛ حداکثر دوز مجاز 900 mg روزانه. نیاز به تأیید پزشک.",
                contraindications = "سابقه آگرانولوسیتوز یا گرانولوسیتوپنی ناشی از کلوزاپین، سابقه اختلالات سرکوب مغز استخوان، صرع کنترل‌نشده، تضعیف شدید CNS، کما، ایلئوس پارالیتیک",
                precautions = "بیماری‌های قلبی عروقی (میوکاردیت و کاردیومیوپاتی)، هیپرتروفی پروستات، گلوکوم زاویه بسته، یبوست شدید",
                sideEffects = "خون: آگرانولوسیتوز تهدیدکننده حیات (حدود 1-2٪) و نوتروپنی شدید. قلبی: میوکاردیت، کاردیومیوپاتی، تاکی‌کاردی سینوسی مداوم، افت فشار خون وضعیتی، سنکوپ. CNS: خواب‌آلودگی شدید، کاهش آستانه تشنج و تشنج وابسته به دوز، سرگیجه، افزایش ترشح بزاق دهان (سودوریشن). گوارش: یبوست شدید که ممکن است به ایلئوس انسدادی بیانجامد. متابولیک: افزایش وزن شدید، هیپرگلیسمی و دیابت ناشی از دارو.",
                antidote = "ندارد؛ درمان حمایتی در مسمومیت",
                drugInteractions = "مصرف همزمان با سایر داروهای سرکوب‌کننده مغز استخوان (مانند کاربامازپین، کوتریموکسازول، ضدسرطان‌ها) اکیداً ممنوع است؛ بنزودیازپین‌ها خطر کلاپس قلبی-تنفسی را افزایش می‌دهند؛ سیگار کشیدن القاکننده آنزیم بوده و سطح کلوزاپین را کاهش می‌دهد.",
                nursingConsiderations = "داروی بسیار پرخطر؛ پایش دقیق و اجباری شمارش گلبول‌های سفید (WBC) و نوتروفیل مطلق (ANC) به صورت هفتگی در 6 ماه اول، سپس هر 2 هفته در 6 ماه دوم و سپس ماهانه؛ آموزش به بیمار برای گزارش فوری تب، گلودرد، علائم شبه‌آنفلوآنزا یا لتارژی؛ پایش وضعیت قلب از نظر علائم میوکاردیت (درد قفسه سینه، تپش قلب، تنگی نفس)؛ پایش حرکات روده به دلیل خطر ایلئوس انسدادی کشنده؛ قطع مصرف دارو باید تدریجی باشد.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 900.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 254. Coal Tar
            Drug(
                drugName = "قطران زغال سنگ",
                genericNameEn = "Coal Tar",
                tradeNames = "Psorigel/Tegrin/Ionil T",
                pharmClass = "ترکیب هیدروکربنی فنلی زغال سنگ",
                therapeuticClass = "کراتولیتیک، ضد خارش و ضد پسوریازیس موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "شامپو 1% و 2%؛ صابون 2%؛ لوسیون و ژل موضعی 5%؛ پماد موضعی",
                indications = "پسوریازیس خفیف تا متوسط، اگزمای مزمن، درماتیت سبورئیک و شوره شدید سر.",
                adultDoseDisplay = "شامپو: 2 بار در هفته روی پوست سر خیس ماساژ داده شده و پس از 5 تا 10 دقیقه شسته شود؛ ژل و لوسیون: روزی 1 تا 3 بار روی ضایعات تمیز مالیده شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، زخم‌های باز، پوست ملتهب و تاول‌دار ترشحی، پسوریازیس اریترودرمیک حاد یا چرکی",
                precautions = "پرهیز از مصرف در ناحیه تناسلی، مقعدی، چشم و مخاط‌ها؛ کودکان زیر 2 سال",
                sideEffects = "حساسیت شدید به نور خورشید (فتوسنسیتیویتی)، درماتیت تماسی، رنگی شدن پوست، مو و لباس، بوی تند و نامطبوع، فولیکولیت.",
                antidote = "شستشو با آب ولرم و صابون ملایم",
                drugInteractions = "مصرف همزمان با سایر داروهای حساس‌کننده به نور (مانند متوکسالن، تتراسایکلین‌ها) خطر سوختگی و فتوتوکسیسیتی را تشدید می‌کند.",
                nursingConsiderations = "فقط برای استعمال خارجی؛ پس از مصرف موضع تا حداقل 24 تا 72 ساعت از تابش مستقیم آفتاب و اشعه UV محافظت شود؛ لوسیون‌ها و محلول‌های الکلی حاوی قطران قابل اشتعال هستند؛ از تماس با چشم‌ها اکیداً خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 255. Co-Amoxiclav
            Drug(
                drugName = "کو-آموکسی‌کلاو",
                genericNameEn = "Co-Amoxiclav (Amoxicillin and Potassium Clavulanate)",
                tradeNames = "Augmentin/Clavulin/Farmentin",
                pharmClass = "آمینوپنی‌سیلین وسیع‌الطیف + مهارکننده بتالاکتاماز (اسید کلاولانیک)",
                therapeuticClass = "آنتی‌بیوتیک باکتریوسید وسیع‌الطیف",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 375 mg (250/125)، 625 mg (500/125) و 1 g (875/125)؛ سوسپانسیون 156 mg/5 mL، 312 mg/5 mL، 228 mg/5 mL و 457 mg/5 mL",
                indications = "عفونت‌های تنفسی تحتانی و فوقانی (سینوزیت، اوتیت میانی، برونشیت و پنومونی)، عفونت‌های پوست و بافت نرم، عفونت‌های ادراری-تناسلی، عفونت‌های دندانی و گزش حیوانات ناشی از باکتری‌های تولیدکننده بتالاکتاماز.",
                adultDoseDisplay = "عفونت‌های خفیف تا متوسط: قرص 625 mg هر 12 ساعت یا قرص 375 mg هر 8 ساعت؛ عفونت‌های شدید: قرص 1 g (875/125) هر 12 ساعت یا 625 mg هر 8 ساعت به مدت 7 تا 10 روز. نیاز به تأیید پزشک.",
                contraindications = "سابقه آلرژی شدید به پنی‌سیلین‌ها، سابقه یرقان کلستاتیک یا نارسایی کبدی ناشی از مصرف کو-آموکسی‌کلاو",
                precautions = "بیماران با مونونوکلئوز عفونی (خطر بالای بروز راش اریتماتوز)، نارسایی کلیوی شدید، بیماران با اختلال عملکرد کبد",
                sideEffects = "گوارش: اسهال شایع (ناشی از کلاولانیک اسید)، تهوع، استفراغ، سوءهاضمه، کولیت پسودوممبران. کبد: افزایش ترانس‌آمینازها، هپاتیت کلستاتیک موقت. حساسیتی: راش پوستی، کهیر، آنژیوادم، واکنش آنافیلاکسی.",
                antidote = "اپی‌نفرین و آنتی‌هیستامین در واکنش آنافیلاکتیک",
                drugInteractions = "آلوپورینول ریسک راش پوستی را افزایش می‌دهد؛ وارفارین ممکن است افزایش اثر ضدانعقادی و افزایش INR پیدا کند؛ اثربخشی داروهای ضدبارداری خوراکی را کاهش می‌دهد؛ پروبنسید دفع آموکسی‌سیلین را مهار می‌کند.",
                nursingConsiderations = "مصرف در ابتدای وعده غذایی تهوع و اسهال را به حداقل رسانده و جذب را بهبود می‌بخشد؛ سوسپانسیون پس از آماده‌سازی باید حتماً در یخچال نگهداری شود و حداکثر تا 7 روز مصرف گردد؛ دوره درمان حتی در صورت قطع تب و بهبودی باید کامل شود؛ در صورت بروز اسهال آبکی مداوم یا زردی چشم و پوست فوراً به پزشک گزارش گردد.",
                calculationMethod = "fixed",
                doseValue = 625.0,
                concentrationMgMl = null,
                maxSafeDose = 2000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 256. Colchicine
            Drug(
                drugName = "کلشی‌سین",
                genericNameEn = "Colchicine",
                tradeNames = "Colchrys/Colchimax",
                pharmClass = "آلکالوئید طبیعی ضد التهاب اختصاصی میکروتوبول‌ها",
                therapeuticClass = "ضد نقرس، درمان و پیشگیری از حملات نقرس حاد، کنترل تب مدیترانه‌ای فامیلی (FMF)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص 0.5 و 1 mg",
                indications = "تسکین حملات حاد آرتریت نقرسی؛ پیشگیری از عود حملات نقرس در شروع درمان با کاهنده‌های اسید اوریک؛ درمان تب مدیترانه‌ای فامیلی (FMF) و آمیلوئیدوز؛ سندرم بهجت و پریکاردیت حاد راجعه.",
                adultDoseDisplay = "حمله حاد نقرس: 1 mg خوراکی در اولین علامت حمله، سپس 0.5 mg یک ساعت بعد (مجموعاً 1.5 mg در یک دوره حمله حاد؛ دوزهای قدیمی مکرر تا بروز اسهال منسوخ است)؛ پیشگیری از نقرس: 0.5 تا 1 mg روزانه؛ FMF: 1 تا 2 mg روزانه. نیاز به تأیید پزشک.",
                contraindications = "نارسایی شدید کلیوی یا کبدی در صورت مصرف همزمان با مهارکننده‌های P-gp یا CYP3A4، حساسیت مفرط به کلشی‌سین، اختلالات شدید خونی",
                precautions = "سالمندان، بیماران با نارسایی کلیوی یا کبدی، بیماران قلبی، سوءتغذیه",
                sideEffects = "گوارش: اسهال حاد، تهوع، استفراغ، دردهای کرامپی شکمی (اولین و شایع‌ترین علامت مسمومیت). عصبی-عضلانی: میوپاتی، رابدومیولیز و ضعف عضلانی در مصرف طولانی. خون: ترومبوسیتوپنی، لکوپنی، آنمی آپلاستیک. پوست: آلوپسی برگشت‌پذیر.",
                antidote = "ندارد؛ درمان حمایتی شدید و لاواژ معده در مسمومیت حاد",
                drugInteractions = "مهارکننده‌های قوی CYP3A4 و P-gp (مانند کلاریترومایسین، کتوکونازول، ریتوناویر، وراپامیل و دیلتیازم) غلظت کلشی‌سین را به شدت افزایش داده و مسمومیت کشنده ایجاد می‌کنند؛ استاتین‌ها خطر میوپاتی و رابدومیولیز را بالا می‌برند.",
                nursingConsiderations = "داروی پرخطر با شاخص درمانی باریک؛ با اولین نشانه اسهال، استفراغ یا درد شدید شکم دارو باید قطع و بیمار ارزیابی شود؛ تکرار دوره حمله حاد نقرس نباید تا حداقل 3 روز انجام شود؛ در نارسایی کلیوی دوز دارو کاهش یابد؛ پایش منظم CBC و کراتین کیناز (CK) در درمان‌های طولانی.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 257. Colfosceril Palmitate
            Drug(
                drugName = "کولفوسریل پالمیتات",
                genericNameEn = "Colfosceril Palmitate",
                tradeNames = "Exosurf Neonatal",
                pharmClass = "سورفکتانت ریوی سنتتیک فسفولیپیدی (DPPC)",
                therapeuticClass = "سورفکتانت تنفسی، عامل پایدارکننده آلوئول",
                pregnancyCategory = "NR",
                isHighRisk = true,
                availableForms = "ویال پودر لیوفیلیزه 108 mg همراه با 8 mL آب استریل برای تزریق داخل لوله تراشه",
                indications = "پیشگیری و درمان سندرم دیسترس تنفسی (RDS) در نوزادان نارس کم‌وزن.",
                adultDoseDisplay = "اختصاصی نوزادان: 5 mL/kg (معادل 67.5 mg/kg) از سوسپانسیون آماده‌شده به صورت مستقیم داخل لوله تراشه، در دوزهای منقسم با تغییر پوزیشن نوزاد طی تهویه مکانیکی. نیاز به تأیید پزشک.",
                contraindications = "مورد منع مصرف مطلق شناخته‌شده‌ای وجود ندارد؛ تنها در نوزادان دارای لوله تراشه و تحت ونتیلاتور استفاده شود.",
                precautions = "نوزادان بسیار نارس با خطر خونریزی داخل بطنی مغزی یا خونریزی ریوی",
                sideEffects = "تنفسی: مسدود شدن موقت لوله تراشه با ترشحات، نشت هوا (پنوموتوراکس)، آپنه، خونریزی ریوی. قلبی: مجرای شریانی باز (PDA)، برادی‌کاردی موقت حین تزریق، افت اکسیژن خون حین تجویز.",
                antidote = "ندارد",
                drugInteractions = "",
                nursingConsiderations = "داروی پرخطر بخش مراقبت‌های ویژه نوزادان (NICU)؛ قبل از تجویز لوله تراشه ساکشن و پاک شود؛ پس از تجویز تا حداقل 2 ساعت از ساکشن لوله تراشه خودداری شود مگر انسداد حاد رخ دهد؛ تغییر سریع کمپلیانس ریه و اکسیژناسیون بلافاصله رخ می‌دهد و باید تنظیمات ونتیلاتور سریعاً تعدیل گردد؛ مانیتورینگ مداوم SaO2 و گازهای خون شریانی (ABG).",
                calculationMethod = "weight_mg_kg",
                doseValue = 67.5,
                concentrationMgMl = 13.5,
                maxSafeDose = 67.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 258. Colistin Sulphate
            Drug(
                drugName = "کولیستین سولفات",
                genericNameEn = "Colistin Sulphate",
                tradeNames = "Colomycin",
                pharmClass = "آنتی‌بیوتیک پلی‌پپتیدی پلی‌میکسین (پلی‌میکسین E)",
                therapeuticClass = "آنتی‌بیوتیک باکتریوسید ضد گرم منفی‌های مقاوم",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "سوسپانسیون خوراکی 250,000 IU/5 mL؛ پودر جهت تهیه سوسپانسیون",
                indications = "عفونت‌های حاد گوارشی ناشی از باسیل‌های گرم منفی حساس (مانند اشریشیا کلی در گاستروانتریت نوزادان و کودکان)؛ استریل‌سازی انتخابی دستگاه گوارش.",
                adultDoseDisplay = "بزرگسالان: 1.5 تا 3 میلیون واحد بین‌المللی (IU) خوراکی هر 8 ساعت؛ کودکان: 100,000 تا 150,000 IU/kg/روز منقسم در 3 دوز. نیاز به تأیید پزشک.",
                contraindications = "سابقه حساسیت مفرط به کولیستین یا پلی‌میکسین B",
                precautions = "نقص شدید عملکرد کلیوی، میاستنی گراویس، مصرف طولانی‌مدت",
                sideEffects = "CNS: گزگز و پارستزی دهان و اندام‌ها، آتاکسی، سرگیجه، سردرد، اختلال تکلم، تاری دید. کلیه: در صورت جذب یا وجود آسیب مخاطی، افزایش BUN و کراتینین، پروتئینوری، هماچوری، نارسایی کلیه. گوارش: تهوع، اسهال خفیف.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با داروهای نفروتوکسیک (مانند آمینوگلیکوزیدها، آمفوتریسین B، ونکومایسین) خطر نارسایی کلیه را افزایش می‌دهد؛ با داروهای شل‌کننده عضلانی اثر بلوک عصبی-عضلانی تشدید می‌گردد.",
                nursingConsiderations = "داروی پرخطر؛ جذب خوراکی در مخاط سالم دستگاه گوارش ناچیز است اما در مخاط آسیب‌دیده یا نوزادان نارس ممکن است جذب سیستمیک و سمیت رخ دهد؛ پایش منظم برون‌ده ادراری و عملکرد کلیه؛ آموزش به بیمار جهت گزارش فوری گزگز، بی‌حسی دست و پا یا سرگیجه؛ تکمیل کامل دوره درمان.",
                calculationMethod = "fixed",
                doseValue = 1500000.0,
                concentrationMgMl = null,
                maxSafeDose = 9000000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 259. Conjugated Estrogen
            Drug(
                drugName = "استروژن کونژوگه",
                genericNameEn = "Conjugated Estrogen",
                tradeNames = "Premarin/Cenestin",
                pharmClass = "هورمون استروژن طبیعی مخلوط",
                therapeuticClass = "هورمون‌درمانی جایگزین (HRT)، ضد استئوپروز، نئوپلاسم‌های وابسته به هورمون",
                pregnancyCategory = "X",
                isHighRisk = true,
                availableForms = "قرص 0.625 و 1.25 mg؛ کرم واژینال 0.625 mg/g؛ ویال تزریقی 25 mg/5 mL",
                indications = "علائم وازوموتور متوسط تا شدید ناشی از یائسگی (گرگرفتگی)، واژینیت آتروفیک، هیپوگنادیسم اولیه زنان، پیشگیری از پوکی استخوان پس از یائسگی، خونریزی حاد رحمی اختلال‌یافته (فرم وریدی)، درمان تسکینی سرطان پروستات پیشرفته در مردان.",
                adultDoseDisplay = "علائم یائسگی: 0.3 تا 0.625 mg خوراکی روزانه به صورت مداوم یا چرخه‌ای (21 روز مصرف، 7 روز استراحت)؛ کرم واژینال: 0.5 تا 2 g روزانه؛ خونریزی حاد رحمی: 25 mg تزریق وریدی یا عضلانی آهسته. نیاز به تأیید پزشک.",
                contraindications = "حاملگی (رده X)، سرطان پستان مشکوک یا قطعی، نئوپلاسم‌های وابسته به استروژن (مانند سرطان آندومتر)، سابقه یا وجود حوادث ترومبوآمبولیک فعال (DVT، آمبولی ریه، سکته مغزی، MI)، خونریزی غیرعادی و تشخیص‌داده‌نشده واژینال، بیماری فعال شدید کبدی",
                precautions = "هیپرتانسیون، بیماری‌های کیسه صفرا، هایپرکلسترولمی، آسم، صرع، میگرن، نارسایی قلبی و کلیوی",
                sideEffects = "قلبی عروقی: حوادث ترومبوآمبولیک شریانی و وریدی، ترومبوفلبیت، افزایش فشار خون، ادم و احتباس آب و نمک. ژنیکولوژیک: خونریزی بین قاعدگی یا لکه‌بینی، ترشح پستان، تندرنس پستان، افزایش خطر هیپرپلازی و سرطان آندومتر (در صورت عدم مصرف همزمان پروژسترون). کبد: زردی کلستاتیک، بیماری سنگ کیسه صفرا. CNS: سردرد میگرنی، افسردگی، تغییرات خلقی.",
                antidote = "ندارد",
                drugInteractions = "ریفامپین، فنوباربیتال، کاربامازپین و فنی‌توئین متابولیسم استروژن را افزایش داده و اثر آن را کم می‌کنند؛ اثربخشی داروهای ضد دیابت و ضدانعقادهای خوراکی ممکن است دچار تغییر شود.",
                nursingConsiderations = "داروی پرخطر؛ در زنان دارای رحم سالم حتماً همراه با پروژستین تجویز شود تا از خطر هیپرپلازی و سرطان آندومتر پیشگیری گردد؛ پایش فشار خون، وزن، سطح لیپیدها و انجام معاینات دوره‌ای پستان و ماموگرافی؛ آموزش به بیمار جهت مراجعه فوری در صورت بروز درد ساق پا، تورم، تنگی نفس ناگهانی، درد قفسه سینه یا اختلال ناگهانی بینایی؛ از مصرف دخانیات اکیداً پرهیز شود (خطر ترومبوز به شدت تشدید می‌شود).",
                calculationMethod = "fixed",
                doseValue = 0.625,
                concentrationMgMl = 5.0,
                maxSafeDose = 25.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 260. DE-HD-LD Contraceptives
            Drug(
                drugName = "قرص‌های ترکیبی ضدبارداری DE-HD-LD",
                genericNameEn = "DE-HD-LD Contraceptives",
                tradeNames = "LD/HD/Triphasic/Marvelon/Yasmin",
                pharmClass = "ترکیب استروژن (اتینیل استرادیول) و پروژستین (لوونورژسترل/دزوژسترول)",
                therapeuticClass = "ضد بارداری هورمونی خوراکی، تنظیم‌کننده سیکل قاعدگی",
                pregnancyCategory = "X",
                isHighRisk = true,
                availableForms = "بسته‌های 21 عددی قرص‌های LD (اتینیل استرادیول 30 mcg + لوونورژسترل 150 mcg)، HD (اتینیل استرادیول 50 mcg + لوونورژسترل 250 mcg) و تری‌فازیک",
                indications = "پیشگیری مطمئن از بارداری؛ کنترل دیسمنوره شدید، منوراژی و بی‌نظمی‌های قاعدگی؛ آندومتریوز؛ درمان کمکی آکنه ولگاریس متوسط در زنان.",
                adultDoseDisplay = "روزانه 1 قرص در ساعت معین، به مدت 21 روز متوالی با شروع از روز اول تا پنجم سیکل قاعدگی، سپس 7 روز استراحت بدون قرص، و شروع بسته جدید در روز هشتم. نیاز به تأیید پزشک.",
                contraindications = "حاملگی (رده X)، ترومبوز وریدهای عمقی (DVT) یا آمبولی ریه فعال یا سابقه آن، حوادث عروق مغزی یا بیماری عروق کرونر، فشار خون بالای کنترل‌نشده، بیماری فعال کبدی، سابقه سرطان‌های وابسته به هورمون (پستان/آندومتر)، زنان سیگاری بالای 35 سال",
                precautions = "میگرن با اورا، دیابت با عوارض عروقی، افسردگی شدید، بیماری کیسه صفرا، هیپرلیپیدمی شدید",
                sideEffects = "عروقی: ترومبوآمبولی وریدی (VTE)، سکته مغزی، انفارکتوس میوکارد، افزایش فشار خون. گوارشی/کبدی: تهوع، استفراغ، دل‌پیچه، آدنوم خوش‌خیم کبد، سنگ کیسه صفرا. هورمونی: تندرنس و بزرگی پستان، لکه‌بینی بین دوره‌ها، آمنوره، تغییرات وزن و احتباس آب. پوست: ملاسما (لک‌های تیره صورت). روانی: نوسانات خلقی، افسردگی.",
                antidote = "ندارد",
                drugInteractions = "آنتی‌بیوتیک‌های وسیع‌الطیف (مانند آمپی‌سیلین، تتراسایکلین، ریفامپین) و ضدصرع‌های القاکننده آنزیم (کاربامازپین، فنی‌توئین، فنوباربیتال، پریمیدون) متابولیسم را تسریع کرده و اثربخشی پیشگیری از بارداری را به شدت کاهش می‌دهند (لزوم استفاده از روش مانع ثانویه مانند کاندوم).",
                nursingConsiderations = "داروی پرخطر؛ مصرف روزانه در ساعت ثابت؛ در صورت فراموشی 1 قرص بلافاصله پس از یادآوری مصرف شود و قرص بعدی در ساعت معمول میل گردد؛ در صورت فراموشی 2 قرص دستورالعمل پشتیبان با کاندوم رعایت شود؛ ترک سیگار اکیداً توصیه شود؛ پایش منظم فشار خون؛ آموزش علائم هشدار خطرساز با مخفف ACHES (درد شکم، درد قفسه سینه، سردرد شدید، تاری دید، درد شدید پا).",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 261. Copper Sulfate
            Drug(
                drugName = "کوپر سولفات",
                genericNameEn = "Copper Sulfate",
                tradeNames = "Metacuprol/Coppertarco",
                pharmClass = "نمک معدنی مس دوظرفیتی",
                therapeuticClass = "مکمل تغذیه‌ای عنصر کمیاب مس، قابض موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پودر حجیم، گرانول؛ محلول‌های تغذیه وریدی عناصر کمیاب (Trace Elements)",
                indications = "پیشگیری و درمان کمبود مس در بیماران تغذیه وریدی کامل (TPN) طولانی‌مدت؛ کم‌خونی میکروسیتیک مقاوم به آهن ناشی از فقدان مس؛ محلول‌های موضعی قابض و آنتی‌سپتیک در فرمولاسیون‌های سنتی.",
                adultDoseDisplay = "کمبود مس در تغذیه وریدی (TPN): 0.5 تا 1.5 mg مس عنصری روزانه در محلول TPN انفوزیون می‌شود؛ مصرف خوراکی دارویی در رژیم‌های درمانی اختصاصی طبق کتاب با نظارت دقیق پزشک. نیاز به تأیید پزشک.",
                contraindications = "بیماری ویلسون (دژنراسیون هپاتولنتیکولار و تجمع مس در کبد/مغز)، انسداد مجاری صفراوی، حساسیت مفرط به ترکیبات مس",
                precautions = "اختلال شدید عملکرد کبدی (مس اصولاً از طریق صفرا دفع می‌شود)، نارسایی کلیوی",
                sideEffects = "گوارش: در مصرف خوراکی غلیظ سوزش شدید مری و معده، تهوع، استفراغ با رنگ مشخص آبی-سبز، اسهال خونی، درد شدید اپی‌گاستر. سیستمیک: مسمومیت حاد با مس ممکن است منجر به همولیز شدید داخل عروقی، مت‌هموگلوبینمی، هپاتوتوکسیسیتی و نارسایی حاد کلیه گردد.",
                antidote = "پنی‌سیلامین (Penicillamine) یا دیمرکاپرول (BAL) به عنوان شلاتور اختصاصی مس",
                drugInteractions = "مکمل‌های روی (Zinc) جذب روده‌ای مس را به شدت مهار می‌کنند؛ شلاتورها مس را به دام می‌اندازند.",
                nursingConsiderations = "در بیماران دریافت‌کننده تغذیه وریدی پایش دوره‌ای سطح مس سرم و سرولوپلاسمین ضروری است؛ هرگز به صورت خوراکی غلیظ تجویز نشود به دلیل خاصیت نکروزدهنده مخاطی شدید؛ در صورت مسمومیت حاد خوراکی لاواژ معده با کربن فعال یا محلول قلیایی و تزریق فوری پنی‌سیلامین تحت نظر پزشک انجام گیرد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 262. Corticotropin (ACTH)
            Drug(
                drugName = "کورتیکوتروپین (ACTH)",
                genericNameEn = "Corticotropin (ACTH)",
                tradeNames = "Acthar/Cortrophin Gel",
                pharmClass = "هورمون پلی‌پپتیدی قدامی هیپوفیز",
                therapeuticClass = "آزمون تشخیصی نارسایی قشر آدرنال، محرک گلوکوکورتیکوئید آدرنال، ضد التهاب و سرکوب ایمنی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال تزریقی 40 IU/mL و 80 IU/mL؛ ژل تزریقی طولانی‌اثر",
                indications = "آزمون تشخیصی عملکرد و ارزیابی نارسایی قشر آدرنال؛ درمان حملات حاد تشدید مالتیپل اسکلروزیس (MS)؛ اسپاسم‌های شیرخوارگی (سندرم وست)؛ برخی موارد بیماری‌های روماتیسمی و آلرژیک شدید مقاوم.",
                adultDoseDisplay = "تست تشخیصی آدرنال: 10 تا 25 واحد در 500 mL دکستروز 5% به صورت انفوزیون وریدی طی 8 ساعت؛ درمان شعله‌وری MS: 80 تا 120 واحد عضلانی یا زیرجلدی روزانه برای 2 تا 3 هفته. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به پروتئین‌های خوکی، نارسایی اولیه آدرنال (بیماری آدیسون؛ پاسخ نخواهد داد)، عفونت‌های قارچی سیستمیک، هرپس سیمپلکس چشمی، زخم پپتیک فعال، نارسایی شدید قلبی و فشار خون بالا، واکسیناسیون اخیر با ویروس زنده",
                precautions = "دیابت قندی، پوکی استخوان، سل نهفته، میاستنی گراویس، بیماری‌های روانی شدید",
                sideEffects = "متابولیک/الکترولیت: احتباس سدیم و آب، ادم، هیپوکالمی، آلکالوز هیپوکالمیک، هیپرگلیسمی و فعال شدن دیابت. ایمنی: آنافیلاکسی و واکنش‌های ازدیاد حساسیت، افزایش خطر عفونت‌های شدید. استخوانی-عضلانی: پوکی استخوان، میوپاتی استروئیدی. هورمونی: کوشینگوئید شدن (صورت ماه، کوهان بوفالو، چاقی تنه).",
                antidote = "ندارد",
                drugInteractions = "با دیورتیک‌های دفع‌کننده پتاسیم (فوروزماید، تیازیدها) هیپوکالمی مرگبار رخ می‌دهد؛ اثربخشی انسولین و داروهای خوراکی قند کاهش می‌یابد؛ خطر خونریزی گوارشی همراه NSAIDها تشدید می‌شود.",
                nursingConsiderations = "داروی پرخطر؛ قبل از مصرف تست حساسیت پوستی در صورت سابقه آلرژی به پروتئین‌های خوکی؛ پایش دقیق قند خون، الکترولیت‌های سرم (پتاسیم)، وزن و فشار خون؛ رژیم کم‌سدیم و غنی از پتاسیم؛ قطع ناگهانی پس از درمان طولانی به علت آتروفی آدرنال نارسایی حاد آدرنال ایجاد می‌کند و باید تدریجی باشد.",
                calculationMethod = "fixed",
                doseValue = 40.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 120.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 263. Trimethoprim-Sulfamethoxazole (Co-trimoxazole)
            Drug(
                drugName = "کوتریموکسازول",
                genericNameEn = "Trimethoprim-Sulfamethoxazole",
                tradeNames = "Bactrim/Septra/Cotrim",
                pharmClass = "ترکیب آنتاگونیست دی‌هیدروفولات ردوکتاز (تری‌متوپریم) + سولفونامید (سولفامتوکسازول)",
                therapeuticClass = "آنتی‌بیوتیک باکتریوسید وسیع‌الطیف ضد فولات",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص بزرگسالان 400/80 mg؛ قرص فورت 800/160 mg؛ سوسپانسیون 200/40 mg/5 mL؛ آمپول انفوزیون وریدی 400/80 mg در 5 mL",
                indications = "عفونت‌های مجاری ادراری (UTI)، پنومونی ناشی از پنوموسیستیس جیرووسی (PCP/PJI) و پروفیلاکسی آن در نقص ایمنی، شیگلوز، تشدید برونشیت مزمن، اوتیت میانی کودکان، عفونت‌های استافیلوکوکی مقاوم به متی‌سیلین (MRSA) پوستی، نوکاردیوز.",
                adultDoseDisplay = "عفونت‌های ادراری و عمومی: 1 قرص فورت (800/160) یا 2 قرص معمولی هر 12 ساعت به مدت 10 تا 14 روز؛ پنومونی PCP درمانی: 15 تا 20 mg/kg/روز (بر اساس تری‌متوپریم) منقسم هر 6 ساعت وریدی؛ پروفیلاکسی PCP: 1 قرص فورت روزانه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به سولفونامیدها یا تری‌متوپریم، نارسایی شدید کلیوی (کلیرانس زیر 15 mL/min)، نارسایی شدید کبدی، پورفیری، آنمی مگالوبلاستیک ناشی از کمبود فولات، نوزادان زیر 2 ماه (خطر کرنیکتروس)، اواخر بارداری و شیردهی",
                precautions = "کمبود آنزیم G6PD (خطر آنمی همولیتیک حاد)، آسم، سالمندان، نارسایی خفیف تا متوسط کلیوی",
                sideEffects = "پوستی: راش‌های اریتماتوز، کهیر، حساسیت به نور؛ واکنش‌های شدید و کشنده شامل سندرم استیونز-جانسون (SJS) و نکرولیز اپیدرمال سمی (TEN). خونی: ترومبوسیتوپنی، لکوپنی، نوتروپنی، مگالوبلاستوزیس، آگرانولوسیتوز. کلیه: کریستالوری، هماچوری، نفریت بینابینی، هیپرکالمی (تری‌متوپریم عملکردی شبیه آمیلوراید دارد). گوارش: تهوع، استفراغ، اسهال.",
                antidote = "لوکوورین (کلسیم فولینات) در سمیت خونی ناشی از تری‌متوپریم",
                drugInteractions = "وارفارین: مهار شدید متابولیسم وارفارین و افزایش شدید و خطرناک INR؛ متوترکسات: جابجایی از پروتئین و مهار دفع کلیوی (سمیت شدید متوترکسات)؛ دیورتیک‌ها و مهارکننده‌های ACE: افزایش شدید پتاسیم سرم؛ فنی‌توئین: افزایش غلظت و سمیت فنی‌توئین.",
                nursingConsiderations = "بیمار باید روزانه حداقل 1.5 تا 2 لیتر مایعات مصرف کند تا از کریستالوری و رسوب در کلیه جلوگیری شود؛ در تزریق وریدی هر آمپول باید حداقل با 75 تا 125 mL محلول دکستروز 5% رقیق شده و طی 60 تا 90 دقیقه انفوزیون گردد؛ هرگز سریع یا بولوس تزریق نشود؛ با بروز اولین دانه پوستی یا علائم ضایعه مخاطی دارو فوراً قطع شود؛ پایش منظم CBC، الکترولیت‌ها (پتاسیم) و عملکرد کلیه.",
                calculationMethod = "fixed",
                doseValue = 960.0,
                concentrationMgMl = 96.0,
                maxSafeDose = 1920.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 264. Sodium Cromolyn
            Drug(
                drugName = "کرومولین سدیم",
                genericNameEn = "Sodium Cromolyn",
                tradeNames = "Intal/Nalcrom/Opticrom/Nasalcrom",
                pharmClass = "مشتق کرومون، مهارکننده آزادسازی مدیاتورهای شیمیایی",
                therapeuticClass = "تثبیت‌کننده غشای ماست‌سل‌ها، پیشگیری‌کننده از آسم و آلرژی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "اسپری استنشاقی دهانی (MDI) 800 mcg/puff؛ محلول نبولایزر 20 mg/2 mL؛ اسپری داخل بینی 4%؛ کپسول خوراکی 100 mg",
                indications = "پیشگیری و درمان نگهدارنده آسم برونشیال آلرژیک و غیرآلرجیک؛ پیشگیری از برونکواسپاسم ناشی از ورزش (EIB) یا هوای سرد؛ رینیت آلرژیک؛ ماستوسیتوز سیستمیک و آلرژی‌های غذایی (فرم خوراکی).",
                adultDoseDisplay = "نبولایزر: 20 mg (یک ویال) استنشاقی 4 بار در روز در فواصل منظم؛ اسپری تنفسی: 2 پاف 4 بار در روز؛ پیشگیری از برونکواسپاسم ناشی از ورزش: استنشاق 1 دوز 10 تا 15 دقیقه قبل از شروع فعالیت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کرومولین سدیم؛ حملات حاد آسم و وضعیت بحرانی برونکواسپاسم (داروی گشادکننده برونش نبوده و در حمله حاد کاملاً بی‌اثر است)",
                precautions = "نارسایی شدید کلیوی یا کبدی، بیماری‌های قلبی عروقی، سالمندان",
                sideEffects = "تنفسی: تحریک گلو و نای، سرفه، خشکی دهان، برونکواسپاسم متناقض گذرا، احتقان بینی. حساسیتی: راش پوستی، کهیر، آنژیوادم. گوارش: تهوع، طعم ناخوشایند در دهان.",
                antidote = "ندارد",
                drugInteractions = "تداخل دارویی بالینی قابل توجهی گزارش نشده است.",
                nursingConsiderations = "تاکید به بیمار که این دارو برای پیشگیری است نه درمان حمله حاد آسم و نباید در برونکواسپاسم حاد استفاده شود؛ اثربخشی کامل ممکن است 2 تا 4 هفته پس از مصرف مداوم ظاهر گردد؛ در صورت بروز برونکواسپاسم متناقض مصرف فوراً قطع و برونکودیلاتور سریع‌الاثر تجویز شود؛ قبل از تجویز استنشاقی دهان تمیز و تنفس تخلیه شود و پس از مصرف دهان با آب شسته شود.",
                calculationMethod = "fixed",
                doseValue = 20.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 160.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 265. Cromolyn Sodium (Ophthalmic)
            Drug(
                drugName = "کرومولین سدیم (افتالمیک)",
                genericNameEn = "Cromolyn Sodium (ophthalmic)",
                tradeNames = "Opticrom",
                pharmClass = "مشتق کرومون مهارکننده ماست‌سل",
                therapeuticClass = "تثبیت‌کننده ماست‌سل‌ها، ضد حساسیت و آلرژی چشمی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 4% (40 mg/mL) و 2% (20 mg/mL)",
                indications = "التهاب و کونژونکتیویت آلرژیک چشمی، کراتوکونژونکتیویت بهاره (VKC)، کراتوکونژونکتیویت آتوپیک، خارش و قرمزی فصلی چشم.",
                adultDoseDisplay = "1 تا 2 قطره در هر چشم 4 تا 6 بار در روز در فواصل زمانی منظم. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کرومولین سدیم یا کلرید بنزالکونیوم",
                precautions = "استفاده همزمان با لنزهای تماسی نرم چشمی، کودکان زیر 4 سال",
                sideEffects = "سوزش و سوزن‌سوزن شدن گذرا در چشم بلافاصله پس از ریختن قطره، احساس جسم خارجی، خشکی چشم، پف پلک‌ها و ریزش اشک.",
                antidote = "شستشوی چشم با نرمال سالین استریل",
                drugInteractions = "لنزهای تماسی نرم ماده نگهدارنده کلرید بنزالکونیوم موجود در قطره را جذب کرده و کدر می‌شوند.",
                nursingConsiderations = "قطره فقط برای پیشگیری و کنترل نگهدارنده آلرژی چشمی است و اثر درمانی ممکن است چند روز پس از مصرف منظم ظاهر شود؛ لنزهای نرم تماسی پیش از مصرف قطره خارج شده و حداقل 15 دقیقه پس از چکاندن دارو مجدداً گذاشته شوند؛ نوک قطره‌چکان نباید با چشم یا دست تماس پیدا کند تا آلوده نشود؛ با انگشت ملایم روی گوشه داخلی چشم (کیسه اشکی) برای 1 دقیقه فشار آورده شود تا جذب سیستمیک کاهش یابد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 12.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 266. Crotamiton
            Drug(
                drugName = "کروتامیتون",
                genericNameEn = "Crotamiton",
                tradeNames = "Eurax",
                pharmClass = "نمک صناعی کلروفورمات N-اتیل-o-کروتونوتولوئیدید",
                therapeuticClass = "ضد جرب (اسکابیسید)، داروی ضد خارش موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم و لوسیون موضعی 10%",
                indications = "ریشه‌کنی و درمان گال (اسکابیس، Sarcoptes scabiei)؛ درمان خارش‌های غیرعفونی خارش‌زای پوستی مختلف.",
                adultDoseDisplay = "در اسکابیس: استحمام کامل، خشک کردن پوست و مالیدن یکنواخت کرم بر تمام سطح بدن از گردن به پایین، تکرار همان مالش 24 ساعت بعد بدون استحمام بین دو بار؛ سپس حمام شستشو 48 ساعت پس از نوبت دوم؛ برای خارش پوستی: مالیدن موضعی 2 تا 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به کروتامیتون، پوست‌های ملتهب و تاول‌دار ترشحی، زخم‌های باز گسترده",
                precautions = "اجتناب از مصرف روی چشم، دهان، مجرای ادرار و مخاط‌ها؛ مصرف در شیردهی و کودکان کم‌سن با احتیاط",
                sideEffects = "تحریک موضعی پوست، احساس سوزش خفیف، درماتیت تماسی آلرژیک، قرمزی.",
                antidote = "شستشوی کامل پوست با آب ولرم و صابون",
                drugInteractions = "تداخل دارویی شناخته‌شده‌ای برای مصرف موضعی گزارش نشده است.",
                nursingConsiderations = "تمام لباس‌ها، ملحفه‌ها و حوله‌های بیمار باید با آب داغ شسته و ضدعفونی شوند؛ تمامی افراد خانواده و هم‌خانه‌ها باید همزمان درمان شوند تا از انتقال مجدد پیشگیری گردد؛ خارش ممکن است تا چند هفته پس از ریشه‌کنی انگل به دلیل واکنش آلرژیک به انگل مرده باقی بماند و نشانه شکست درمان نیست؛ از تماس با چشم و دهان اکیداً خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 267. Cumarin SR
            Drug(
                drugName = "کومارین SR",
                genericNameEn = "Cumarin SR",
                tradeNames = "Lysedem/Lodema/Venalot",
                pharmClass = "مشتق بنزوپیرون گیاهی و کومارینی",
                therapeuticClass = "داروی لنفوتراپیک، کاهنده لنف‌ادم و التهاب وریدی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص آهسته‌رهش (SR) 100 mg",
                indications = "درمان و کاهش لنف‌ادم بازو پس از عمل جراحی ماستکتومی رادیکال پستان؛ لنف‌ادم ناشی از فیلاریازیس لنفاوی؛ ادم مزمن نارسایی وریدی اندام تحتانی.",
                adultDoseDisplay = "شروع 200 تا 400 mg خوراکی روزانه منقسم در 2 تا 3 نوبت همراه غذا برای چند ماه؛ سپس کاهش به دوز نگهدارنده 100 mg روزانه بر اساس پاسخ بالینی. نیاز به تأیید پزشک.",
                contraindications = "بیماری فعال یا اختلال شدید کبدی، حساسیت مفرط، حاملگی، سابقه هپاتیت توکسیک ناشی از کومارین",
                precautions = "مصرف همزمان با سایر داروهای بالقوه هپاتوتوکسیک، مصرف الکل، سابقه بیماری‌های کبدی",
                sideEffects = "کبد: سمیت کبدی و افزایش آنزیم‌های AST و ALT، هپاتیت حاد سیتولیتیک نادر ولی جدی. گوارش: تهوع، اسهال خفیف، درد شکم، بی‌اشتهایی. CNS: سردرد، سرگیجه، اختلالات خواب.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با داروهای آسیب‌رسان به کبد ریسک سمیت حاد کبدی را افزایش می‌دهد؛ ممکن است اثرات ضدانعقادهای خوراکی دیگر را دستخوش تغییر کند.",
                nursingConsiderations = "داروی پرخطر به علت پتانسیل سمیت کبدی؛ تست‌های آنزیمی کبد (LFT) باید قبل از شروع درمان و سپس ماهانه تا 6 ماه و بعد هر 3 ماه به طور منظم اندازه‌گیری شود؛ به بیمار آموزش داده شود علائم سمیت کبد شامل خستگی مفرط، بی‌اشتهایی، ادرار تیره، مدفوع کم‌رنگ یا زردی چشم‌ها را فوراً گزارش دهد؛ قرص آهسته‌رهش باید بلعیده شود و نباید جویده یا خرد گردد.",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 268. Cyclopentolate Hydrochloride
            Drug(
                drugName = "سیکلوپنتولات هیدروکلراید",
                genericNameEn = "Cyclopentolate Hydrochloride",
                tradeNames = "Cyclogyl/Pentolair",
                pharmClass = "آنتی‌موسکارینیک و آنتی‌کولینرژیک چشمی سنتتیک",
                therapeuticClass = "میدرایتیک (گشادکننده مردمک)، سیکلوپلژیک (فلج‌کننده تطابق عضلات مژگانی)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.5%، 1% و 2%",
                indications = "ایجاد سیکلوپلژی و میدریازیس جهت رفرکشن و معاینات چشم‌پزشکی؛ درمان کمکی در التهاب عنبیه و جسم مژگانی (ایریدوسیکلیت) و کراتیت.",
                adultDoseDisplay = "1 تا 2 قطره از محلول 1% در چشم، در صورت لزوم تکرار 1 قطره 5 تا 10 دقیقه بعد؛ حداکثر فلج تطابق در عرض 25 تا 75 دقیقه حاصل می‌شود و تا 24 ساعت باقی می‌ماند. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه باریک و افراد مستعد بسته شدن زاویه، چسبندگی عنبیه به عدسی (سائنکی قدامی و خلفی)، حساسیت مفرط",
                precautions = "کودکان و شیرخواران (خطر بالای جذب سیستمیک و سمیت شدید CNS)، سالمندان با سابقه افزایش فشار داخل چشم",
                sideEffects = "چشمی: تاری دید، حساسیت شدید به نور (فتوفوبی)، افزایش شدید فشار داخل چشم (IOP)، سوزش موقت چشم. سیستمیک در اثر جذب: آتاکسی، بی‌قراری، کنفوزیون، دلیریوم، توهم و اختلال تکلم، تاکی‌کاردی، خشکی دهان، احتباس ادراری و تب.",
                antidote = "فیزوستیگمین (Physostigmine) در مسمومیت سیستمیک آنتی‌کولینرژیک شدید با دستور متخصص",
                drugInteractions = "اثرات داروهای ضد گلوکوم میوتیک (مانند پیلوکارپین و کارباکول) را معکوس و خنثی می‌کند.",
                nursingConsiderations = "برای به حداقل رساندن جذب سیستمیک و مسمومیت مغزی، بلافاصله پس از چکاندن قطره باید مجرای اشکی (گوشه داخلی چشم) با انگشت تمیز به مدت 2 تا 3 دقیقه فشرده شود؛ بیمار تا زمان برطرف شدن میدریاز و تاری دید از رانندگی و کارهای دقیق خودداری کرده و از عینک آفتابی برای محافظت چشم در برابر نور استفاده نماید؛ در اطفال به دلیل ریسک تشنج و توهم با احتیاط مضاعف و کمترین غلظت تجویز شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 269. Cyclophosphamide
            Drug(
                drugName = "سیکلوفسفاماید",
                genericNameEn = "Cyclophosphamide",
                tradeNames = "Endoxan/Cytoxan/Neosar",
                pharmClass = "داروی آلکیله‌کننده نیتروژن موستارد و مشتق اگزازافسفورین",
                therapeuticClass = "ضد نئوپلاسم سایتوتوکسیک، سرکوب‌کننده پرقدرت سیستم ایمنی",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 50 mg؛ ویال پودر تزریقی 200 mg، 500 mg و 1 g",
                indications = "انواع بدخیمی‌ها: لوسمی‌های حاد و مزمن، لنفوم‌های هوچکین و غیرهوچکین، مالتیپل میلوما، سرطان پستان، سرطان تخمدان، نوروبلاستوما، رتینوبلاستوما؛ بیماری‌های خودایمنی شدید: نفریت لوپوسی، سندرم نفروتیک مقاوم به استروئید، گرانولوماتوز وگنر و سرکوب ایمنی پیوند اعضا.",
                adultDoseDisplay = "رژیم تزریقی بر اساس پروتکل‌های انکولوژی: 400 تا 1000 mg/m2 وریدی منقسم یا تک‌دوز دوره‌ای؛ رژیم خوراکی: 1 تا 5 mg/kg/روز خوراکی مداوم. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید مفرط، تضعیف شدید مغز استخوان، سیستیت هموراژیک حاد، انسداد مجاری ادراری، بارداری و شیردهی",
                precautions = "نارسایی کلیوی و کبدی، عفونت‌های فعال، رادیوتراپی یا شیمی‌درمانی قبلی، نقرس",
                sideEffects = "خون: تضعیف شدید مغز استخوان، لوکوپنی (به‌ویژه افت شدید نوتروفیل‌ها با نادیر روزهای 8 تا 14)، ترومبوسیتوپنی و آنمی. ادراری: سیستیت هموراژیک حاد و شدید ناشی از متابولیت آکرولئین، فیبروز دیواره مثانه، افزایش خطر سرطان مثانه. گوارش: تهوع و استفراغ شدید حاد و تاخیری، استوماتیت. پوست: ریزش کامل موها (آلوپسی برگشت‌پذیر). قلب: سمیت حاد میوکارد در دوزهای بسیار بالا.",
                antidote = "مسنا (Mesna) برای پیشگیری و خنثی‌سازی اثر توکسیک آکرولئین در مثانه",
                drugInteractions = "آلوپورینول و دیورتیک‌های تیازیدی سمیت خونی را تشدید می‌کنند؛ فنی‌توئین، فنوباربیتال و کاربامازپین تبدیل سیکلوفسفاماید به متابولیت‌های فعال و سمی را تسریع می‌کنند؛ واکسن‌های زنده اکیداً ممنوع است.",
                nursingConsiderations = "داروی بسیار پرخطر انکولوژی؛ هیدراتاسیون شدید با تزریق سرم (حداقل 2 تا 3 لیتر روزانه) قبل و تا 48 ساعت پس از تجویز و تجویز همزمان مسنا (Mesna) جهت محافظت از مثانه و پیشگیری از سیستیت هموراژیک؛ بیمار تشویق شود مکرراً مثانه را تخلیه کند؛ پایش منظم آزمایش آنالیز ادرار از نظر هماچوری میکروسکوپی؛ پایش دقیق CBC روزانه؛ کنترل و پیشگیری از تهوع با آنتاگونیست‌های 5-HT3 و دگزامتازون؛ مصرف قرص‌های خوراکی صبح‌ها انجام شود و شب‌ها مصرف نشود تا دارو در طول خواب در مثانه تجمع نیابد.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 500.0,
                concentrationMgMl = 20.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 270. Cycloserine
            Drug(
                drugName = "سیکلوسرین",
                genericNameEn = "Cycloserine",
                tradeNames = "Seromycin/Closine",
                pharmClass = "آنالوگ ساختاری D-آلانین، ضد باکتری مشتق استرپتومایسس",
                therapeuticClass = "آنتی‌بیوتیک ضد سل خط دوم (Second-line Anti-TB)",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "کپسول و قرص 250 mg",
                indications = "درمان کمکی سل فعال ریوی و خارج‌ریوی ناشی از مایکوباکتریوم توبرکلوزیس مقاوم به داروهای خط اول (MDR-TB) همراه با سایر داروهای خط دوم ضد سل؛ برخی موارد عفونت‌های ادراری حاد مقاوم به سایر آنتی‌بیوتیک‌ها.",
                adultDoseDisplay = "شروع 250 mg خوراکی هر 12 ساعت به مدت 2 هفته، سپس بر اساس تحمل و غلظت خونی دارو به 500 mg تا 1000 mg روزانه منقسم در 2 تا 3 نوبت تنظیم می‌شود (غلظت هدف خونی 20 تا 35 mcg/mL). نیاز به تأیید پزشک.",
                contraindications = "صرع و اختلالات تشنجی، افسردگی شدید و تمایلات خودکشی، روان‌پریشی (سایکوز)، اضطراب حاد، نارسایی شدید کلیوی، اعتیاد شدید به الکل",
                precautions = "نارسایی کلیوی متوسط (تنظیم دوز ضروری)، بیماران با نارسایی قلبی و اختلالات روانی خفیف",
                sideEffects = "سیستم عصبی مرکزی (بسیار شایع و وابسته به دوز): سردرد، سرگیجه، ترمور، آتاکسی، اختلال تکلم، بی‌خوابی، تحریک‌پذیری، گیجی، اضطراب، سایکوز حاد با توهم و افکار گزند و آسیب، تشنج‌های صرعی و تمایلات خودکشی شدید. خونی: آنمی سیدروبلاستیک یا مگالوبلاستیک نادر. پوست: راش‌های حساسیتی.",
                antidote = "پیریدوکسین (ویتامین B6) با دوزهای 100 تا 300 mg روزانه برای درمان و پیشگیری از سمیت عصبی",
                drugInteractions = "ایزونیازید و اتیونامید سمیت مغزی و عصبی را به شدت تشدید می‌کنند؛ الکل خطر بروز تشنج و سمیت روانی را افزایش می‌دهد؛ فنی‌توئین ممکن است به سطح سمی برسد.",
                nursingConsiderations = "داروی پرخطر ضد سل با نوروتوکسیسیتی بارز؛ برای کاهش سمیت عصبی تجویز همزمان پیریدوکسین (ویتامین B6) با دوز 50 تا 100 mg به ازای هر 250 mg سیکلوسرین روتین است؛ پایش مداوم وضعیت روانی، رفتاری و عصبی بیمار و هشدار به همراهان جهت گزارش فوری افسردگی، افکار خودکشی یا تحریک‌پذیری؛ پایش غلظت سرمی دارو در صورت امکان (سمیت در سطوح بالای 30-35 mcg/mL شایع است)؛ پایش منظم آزمایشات عملکرد کلیه و کبد و CBC.",
                calculationMethod = "fixed",
                doseValue = 250.0,
                concentrationMgMl = null,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 271. Dapsone (DDS)
            Drug(
                drugName = "داپسون",
                genericNameEn = "Dapsone (DDS)",
                tradeNames = "Avlosulfon",
                pharmClass = "سولفون صناعی ضد باکتری (دی‌آمینو دی‌فنیل سولفون)",
                therapeuticClass = "ضد جذام (لپروستاتیک)، ضد باکتری و ضد پروتوزوآ، ضد درماتیت هرپتی‌فرم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 25، 50 و 100 mg",
                indications = "درمان انواع جذام (لپروسی ناشی از مایکوباکتریوم لپره) در رژیم چنددارویی WHO؛ درمان درماتیت هرپتی‌فرم؛ پیشگیری و درمان آلترناتیو پنومونی پنوموسیستیس جیرووسی (PCP) و توکسوپلاسموز در بیماران حساس به کوتریموکسازول؛ پیشگیری از مالاریا.",
                adultDoseDisplay = "جذام: 100 mg خوراکی یک بار در روز همراه با ریفامپین و کلوفازیمین طبق پروتکل WHO؛ درماتیت هرپتی‌فرم: شروع 50 mg روزانه و افزایش تدریجی تا 100 تا 300 mg روزانه تا کنترل ضایعات و سپس کاهش به کمترین دوز نگهدارنده. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید مفرط به سولفون‌ها، کمبود شدید مت‌هموگلوبین ردوکتاز، آنمی شدید درمان‌نشده، آمیلوئیدوز پیشرفته کلیوی",
                precautions = "کمبود آنزیم G6PD (خطر شدید آنمی همولیتیک حاد)، بیماری‌های شدید قلبی، ریوی، کبدی یا کلیوی",
                sideEffects = "خون (شایع و وابسته به دوز): همولیز و آنمی همولیتیک، مت‌هموگلوبینمی (سیانوز، سرگیجه، تنگی نفس)، آگرانولوسیتوز و آنمی آپلاستیک بالقوه کشنده. پوست: واکنش‌های شدید حساسیتی شامل سندرم جذام (Dapsone Syndrome با تب، راش، هپاتیت و لنفادنوپاتی)، سندرم استیونز-جانسون و نکرولیز اپیدرمال سمی (TEN). عصبی: نوروپاتی محیطی حرکتی، ضعف عضلانی دست و پا، سردرد و سرگیجه. کبد: یرقان، هپاتیت توکسیک.",
                antidote = "متیلن بلو (Methylene Blue) 1 تا 2 mg/kg وریدی برای درمان مت‌هموگلوبینمی شدید علامتی",
                drugInteractions = "ریفامپین کلیرانس داپسون را تسریع کرده و غلظت پلاسمایی آن را کاهش می‌دهد؛ پیریمتامین، تری‌متوپریم و سرکوب‌کننده‌های مغز استخوان سمیت‌های خونی را تشدید می‌کنند.",
                nursingConsiderations = "سنجش سطح آنزیم G6PD قبل از شروع درمان؛ پایش منظم آزمایش شمارش سلول‌های خونی (CBC) به صورت هفتگی در ماه اول، سپس ماهانه؛ ارزیابی از نظر علائم بالینی سیانوز، رنگ‌پریدگی، تنگی نفس و خستگی (مت‌هموگلوبینمی)؛ آموزش به بیمار جهت گزارش فوری هرگونه تب، گلودرد، زردی یا بروز دانه‌های پوستی؛ در صورت بروز نوروپاتی حرکتی و ضعف دست‌ها دارو فوراً قطع شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 272. Daunorubicin HCL
            Drug(
                drugName = "دانوروبیسین هیدروکلراید",
                genericNameEn = "Daunorubicin HCL",
                tradeNames = "Cerubidine/DNR",
                pharmClass = "آنتی‌بیوتیک سیتوتوکسیک آنتراسایکلین",
                therapeuticClass = "ضد نئوپلاسم سایتوتوکسیک (مهارکننده توپوایزومراز II و اینترکاله‌کننده DNA)",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "ویال پودر لیوفیلیزه 20 mg جهت تزریق وریدی",
                indications = "القای بهبودی در لوسمی میلوئیدی حاد (AML) در بزرگسالان؛ لوسمی لنفوبلاستیک حاد (ALL) در کودکان و بزرگسالان؛ نوروبلاستوما؛ سارکوم کاپوزی مرتبط با ایدز (فرم لیپوزومال).",
                adultDoseDisplay = "در لوسمی حاد: 30 تا 45 mg/m2 روزانه به صورت تزریق یا انفوزیون وریدی کوتاه در روزهای 1 تا 3 دوره شیمی‌درمانی طبق پروتکل؛ حداکثر دوز تجمعی تمام طول عمر 550 mg/m2 به دلیل خطر کاردیوتوکسیسیتی غیرقابل برگشت (در صورت سابقه رادیوتراپی قفسه سینه حداکثر 400 mg/m2). نیاز به تأیید پزشک.",
                contraindications = "سرکوب شدید قبلی مغز استخوان، نارسایی قلبی و بیماری شدید میوکارد، حساسیت مفرط، عفونت‌های سیستمیک کنترل‌نشده، بارداری و شیردهی، رسیدن به حداکثر دوز تجمعی تمام عمر",
                precautions = "اختلال عملکرد کبد یا کلیه (نیازمند تعدیل دوز بر اساس بیلی‌روبین و کراتینین)، سابقه نقرس و اسید اوریک بالا",
                sideEffects = "قلبی عروقی (بسیار مهم): کاردیوتوکسیسیتی حاد (تغییرات ECG، دیس‌ریتمی‌های بطنی) و کاردیومیوپاتی نارسایی احتقانی قلب (CHF) وابسته به دوز تجمعی و غیرقابل برگشت. خونی: سرکوب شدید مغز استخوان شامل لکوپنی، نوتروپنی عمیق و ترومبوسیتوپنی. بافتی: وزیکانت بسیار شدید؛ اکستراوازیشن و نشت دارو باعث زخم، درد طاقت‌فرسا و نکروز عمیق بافت می‌شود. گوارش: موکوزیت، استوماتیت اولسراتیو شدید، تهوع و استفراغ. ادراری: تغییر رنگ ادرار به قرمز بی‌خطر تا 48 ساعت. پوست: آلوپسی کامل.",
                antidote = "دکسرازوکسان (Dexrazoxane) به عنوان محافظت‌کننده قلبی و آنتی‌دوت نشت بافتی آنتراسایکلین‌ها",
                drugInteractions = "مصرف همزمان با سایر داروهای کاردیوتوکسیک (دوکسوروبیسین، تراستوزوماب، سیکلوفسفاماید) مسمومیت قلبی را تشدید می‌کند؛ سایر سرکوب‌کننده‌های مغز استخوان مسمومیت خونی را تشدید می‌نمایند؛ واکسن‌های زنده ممنوع است.",
                nursingConsiderations = "داروی بسیار پرخطر انکولوژی و وزیکانت قوی؛ فقط از طریق خط وریدی مطمئن با جریان آزاد سرم و ترجیحاً کاتتر ورید مرکزی (CV-Line) انفوزیون شود؛ در صورت احساس هرگونه سوزش یا درد در محل تزریق، انفوزیون فوراً قطع شود؛ ارزیابی دقیق عملکرد قلب (اکوکاردیوگرافی و اندازه‌گیری LVEF) قبل از شروع درمان و به طور دوره‌ای؛ ثبت دقیق دوزهای تجمعی در پرونده بیمار؛ پایش مداوم CBC و عفونت؛ اطلاع به بیمار که ادرار ممکن است به مدت 1 تا 2 روز قرمز رنگ شود و نشانه خونریزی نیست.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 45.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 45.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 273. Deferiprone
            Drug(
                drugName = "دفریپرون",
                genericNameEn = "Deferiprone",
                tradeNames = "Ferriprox/Kelfer",
                pharmClass = "عامل شلاتور صناعی خوراکی دوظرفیتی آهن (هیدروکسی پیریدینون)",
                therapeuticClass = "دفع‌کننده آهن، داروی شلاتور آهن در اضافه‌بار مزمن",
                pregnancyCategory = "D",
                isHighRisk = true,
                availableForms = "قرص 500 mg و 1000 mg؛ محلول خوراکی 100 mg/mL",
                indications = "درمان اضافه‌بار آهن (هموسیدروزیس و هموکروماتوزیس ناشی از تزریق مکرر خون) در بیماران مبتلا به تالاسمی ماژور، به ویژه زمانی که درمان با دفروکسامین نامناسب یا ناکافی باشد؛ درمان ترکیبی با سایر شلاتورها جهت تخلیه آهن رسوب‌کرده در میوکارد قلب.",
                adultDoseDisplay = "75 تا 100 mg/kg/روز خوراکی منقسم در 3 دوز (معمولاً 25 تا 33 mg/kg هر 8 ساعت) همراه با غذا؛ حداکثر دوز روزانه 100 mg/kg. نیاز به تأیید پزشک.",
                contraindications = "سابقه آگرانولوسیتوز یا نوتروپنی راجعه، حساسیت مفرط به دفریپرون، بارداری و شیردهی",
                precautions = "نارسایی کبدی یا کلیوی، اختلالات اولیه مغز استخوان",
                sideEffects = "خونی (بسیار خطرناک): نوتروپنی شدید (ANC زیر 1500) و آگرانولوسیتوز کشنده (ANC زیر 500) در حدود 1 تا 2 درصد بیماران. گوارش: تهوع، استفراغ، درد شکم، اسهال. اسکلتی عضلانی: آرتروپاتی و دردهای شدید مفاصل به ویژه در زانوها. ادرار: تغییر رنگ ادرار به قهوه‌ای مایل به قرمز ناشی از دفع کمپلکس آهن. کبد: افزایش گذرا در سطح آنزیم‌های ترانس‌آمیناز.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با سایر داروهای ایجادکننده نوتروپنی و سرکوب مغز استخوان (مانند کلوزاپین، کوتریموکسازول) اکیداً ممنوع است؛ آنتی‌اسیدهای حاوی آلومینیوم و مکمل‌های آهن با دفریپرون کمپلکس داده و نباید همزمان مصرف شوند (حداقل 4 ساعت فاصله).",
                nursingConsiderations = "داروی پرخطر با پایش اجباری خونی؛ شمارش مطلق نوتروفیل‌ها (ANC) باید هفتگی در سراسر طول دوره درمان ارزیابی شود؛ به بیمار و خانواده شدیداً آموزش داده شود در صورت بروز هرگونه تب، لرز، گلودرد، آفت دهانی یا هر نشانه عفونت، فوراً دارو را قطع کرده و به اورژانس مراجعه نمایند؛ در صورت کاهش ANC زیر 1500 درمان متوقف شود؛ تغییر رنگ ادرار به رنگ چای پررنگ یا قهوه‌ای مایل به قرمز طبیعی است؛ پایش دوره‌ای فریتین سرم و عملکرد کبد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 274. Deferoxamine Mesylate
            Drug(
                drugName = "دفروکسامین",
                genericNameEn = "Deferoxamin Mesylate",
                tradeNames = "Desferal",
                pharmClass = "عامل شلاته‌کننده اختصاصی سه‌ظرفیتی آهن مشتق استرپتومایسس پیلوسوس",
                therapeuticClass = "شلاته‌کننده آهن و آلومینیوم، آنتی‌دوت مسمومیت حاد آهن، دفع‌کننده آهن در هموسیدروز",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال پودر تزریقی 500 mg (و 2 g)",
                indications = "مسمومیت حاد و کشنده با قرص‌ها یا مکمل‌های آهن؛ اضافه‌بار مزمن آهن (هموسیدروز ناشی از ترانسفیوژن مکرر خون در تالاسمی و آنمی داسی‌شکل)؛ تجمع و اضافه‌بار آلومینیوم در استخوان و مغز در بیماران همودیالیزی مزمن.",
                adultDoseDisplay = "مسمومیت حاد آهن: دوز اولیه 1000 mg وریدی، سپس 500 mg هر 4 ساعت بر اساس پاسخ؛ سرعت انفوزیون وریدی نباید از 15 mg/kg/ساعت تجاوز کند؛ اضافه‌بار مزمن آهن: 20 تا 40 mg/kg/روز به صورت انفوزیون مداوم زیرجلدی آهسته طی 8 تا 12 ساعت شبانه با پمپ دسفرال. نیاز به تأیید پزشک.",
                contraindications = "بیماری شدید کلیوی و آنوری (دارو از طریق ادرار دفع می‌شود مگر همراه دیالیز باشد)، حساسیت مفرط، بارداری در ماه‌های اول مگر در مسمومیت حاد تهدیدکننده حیات",
                precautions = "بیماران قلبی، اختلالات بینایی و شنوایی، کودکان زیر 3 سال",
                sideEffects = "قلبی عروقی در تزریق سریع: افت فشار خون شدید و شوک، تاکی‌کاردی، سنکوپ، فلاشینگ. بینایی و شنوایی (در مصرف دوزهای بالا و طولانی): کاهش حدت بینایی، شب‌کوری، رتینوپاتی، کاتاراکت، آسیب عصب شنوایی حسی-عصبی و ناشنوایی با فرکانس بالا. تنفسی: سندرم زجر تنفسی حاد بزرگسالان (ARDS) در انفوزیون‌های طولانی و دوزهای بالا. عفونی: افزایش حساسیت به عفونت‌های فرصت‌طلب باکتری‌های سیدروفیلیک (مانند یرسینیا انتروکولیتیکا). ادراری: تغییر رنگ ادرار به قرمز مایل به نارنجی یا رنگ شراب گل رز (Vin rosé). موضعی: درد، سفتی و سوزش محل انفوزیون زیرجلدی.",
                antidote = "خود دارو آنتی‌دوت مسمومیت آهن است؛ در شوک ناشی از تزریق سریع قطع انفوزیون و تزریق مایعات",
                drugInteractions = "ویتامین C (اسید اسکوربیک) تحرک آهن را افزایش می‌دهد و نباید در نارسایی قلبی داده شود؛ پرفنازین ممکن است اختلال هوشیاری ایجاد کند.",
                nursingConsiderations = "داروی پرخطر؛ در انفوزیون وریدی حداکثر سرعت 15 mg/kg/ساعت به دقت با پمپ انفوزیون تنظیم شود تا از کلاپس عروقی و هیپوتانسیون کشنده پیشگیری شود؛ پایش منظم فشار خون؛ معاینات سالانه بینایی‌سنجی و شنوایی‌سنجی در مصرف‌کنندگان مزمن تالاسمی؛ رنگ گل رزی ادرار (Vin rosé) نشانه دفع شلات فرواکسامین است؛ در صورت بروز تب و درد شکم مشکوک به سپسیس یرسینیا فوراً ارزیابی شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 30.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 80.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 275. Dehydroemetine HCL
            Drug(
                drugName = "دهیدروامتین هیدروکلراید",
                genericNameEn = "Dehydroemetine HCL",
                tradeNames = "Mebadin",
                pharmClass = "مشتق صناعی آلکالوئید ایپکاکوآنا (امتین)",
                therapeuticClass = "آمیب‌کش بافتی قوی (Tissue Amebicide)، ضد فاسیولیازیس",
                pregnancyCategory = "X",
                isHighRisk = true,
                availableForms = "آمپول تزریقی 60 mg/2 mL",
                indications = "آمیبیاز شدید مهاجم بافتی (مانند آبسه چرکی کبدی آمیبی، دیسانتری حاد آمیبی مقاوم یا زمانی که مترونیدازول غیرقابل تحمل باشد)؛ درمان آلودگی به کرم کبد فاسیولا هپاتیکا (Fascioliasis).",
                adultDoseDisplay = "1 mg/kg/روز (حداکثر 60 mg در روز) به صورت تزریق عضلانی عمیق یا زیرجلدی به مدت حداکثر 4 تا 6 روز متوالی؛ تزریق داخل وریدی اکیداً ممنوع و بسیار خطرناک است. نیاز به تأیید پزشک.",
                contraindications = "بیماری‌های قلبی عروقی ساختاری یا آریتمی، میوکاردیت، بیماری‌های شدید کلیوی و کبدی، بارداری (رده X)، ضعف و لاغری مفرط، کودکان کوچک",
                precautions = "سالمندان، مصرف همزمان داروهای تضعیف‌کننده قلب، نارسایی قلبی پنهان",
                sideEffects = "قلبی عروقی (بسیار جدی و تهدیدکننده حیات): سمیت حاد قلبی، درد قفسه سینه شبیه ایسکمی، پریکاردیت، تاکی‌کاردی، افت فشار خون، تغییرات مشخص ECG (وارونگی موج T و طولانی شدن فاصله QT)، آریتمی‌های بطنی مرگبار، نارسایی قلبی و ایست قلبی. گوارش: تهوع، استفراغ، اسهال شدید، دردهای کرامپی شکمی. عصبی-عضلانی: ضعف عضلانی شدید پیشرونده، میالژی، سفتی اندام‌ها، خستگی مفرط. موضعی: درد شدید، آبسه استریل و نکروز در محل تزریق.",
                antidote = "ندارد؛ درمان علامتی آریتمی و قطع فوری دارو",
                drugInteractions = "مصرف همزمان با داروهای ضد آریتمی دیگر یا داروهای طولانی‌کننده فاصله QT ریسک ایست قلبی را به شدت افزایش می‌دهد.",
                nursingConsiderations = "داروی بسیار پرخطر با کاردیوتوکسیسیتی بارز؛ بیمار باید در سراسر دوره درمان در استراحت مطلق در بستر (Bed Rest) بماند؛ نوار قلب (ECG) باید روزانه پیش از هر نوبت تزریق کنترل شود؛ با اولین نشانه افت فشار خون، تاکی‌کاردی، تغییرات موج T یا ضعف عضلانی تزریق فوراً متوقف گردد؛ تزریق فقط به صورت عضلانی عمیق در باسن؛ هرگز وریدی تزریق نشود؛ دوره درمان نباید از 5 تا 6 روز تجاوز کند و تکرار دوره حداقل تا 6 هفته بعد ممنوع است.",
                calculationMethod = "weight_mg_kg",
                doseValue = 1.0,
                concentrationMgMl = 30.0,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 276. Desipramine Hydrochloride
            Drug(
                drugName = "دسیپرامین هیدروکلراید",
                genericNameEn = "Desipramine Hydrochloride",
                tradeNames = "Norpramin/Pertofrane",
                pharmClass = "داروی ضد افسردگی سه‌حلقه‌ای (TCA) آمین ثانویه، مهارکننده انتخابی بازجذب نوراپی‌نفرین",
                therapeuticClass = "ضد افسردگی، مهارکننده بازجذب نوراپی‌نفرین (NRI)، درمان کمکی دردهای نوروپاتیک و ADHD",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص و کپسول 10، 25، 50، 75، 100 و 150 mg",
                indications = "افسردگی اندوژنوس و دوره‌های افسردگی اساسی (MDD)؛ اختلال بیش‌فعالی و کمبود توجه (ADHD) مقاوم در کودکان و بزرگسالان؛ دردهای نوروپاتیک مزمن؛ ترک وابستگی به کوکائین و مواد.",
                adultDoseDisplay = "شروع 25 تا 50 mg خوراکی روزانه منقسم یا تک‌دوز شبانه، افزایش تدریجی هر چند روز تا 100 تا 200 mg روزانه بر اساس پاسخ بالینی؛ حداکثر 300 mg روزانه در بیماران بستری. نیاز به تأیید پزشک.",
                contraindications = "دوره بهبودی حاد پس از انفارکتوس میوکارد (MI اخیر)، مصرف همزمان یا تا 14 روز پس از قطع مهارکننده‌های MAO (خطر بحران فشار خون و سندرم سروتونین)، بلوک قلبی دوطرفه، حساسیت مفرط به TCAها",
                precautions = "سابقه تشنج و صرع، سابقه بیماری‌های قلبی عروقی و آریتمی، گلوکوم زاویه باریک، احتباس ادراری و هیپرتروفی پروستات، تمایلات خودکشی به ویژه در نوجوانان و جوانان",
                sideEffects = "قلبی عروقی (خطرناک در دوز بالا یا اوردوز): طولانی شدن فاصله QT و QRS، افت فشار خون وضعیتی (ارتوستاتیک)، تاکی‌کاردی سینوسی، دیس‌ریتمی بطنی، هدایت معیوب قلبی. آنتی‌کولینرژیک: خشکی دهان، تاری دید ناشی از میدریاز، یبوست، احتباس ادرار، تعریق بیش از حد. CNS: سردرد، سرگیجه، ترمور ریز دست‌ها، خواب‌آلودگی یا بی‌خوابی، کاهش آستانه تشنج، تشدید افکار خودکشی در شروع درمان.",
                antidote = "سدیم بیکربنات وریدی جهت اصلاح مسمومیت قلبی، پهن‌شدن QRS و اسیدوز در اوردوز TCAها",
                drugInteractions = "مهارکننده‌های MAO: بحران هیپرتانسیو کشنده و هایپرترمی؛ سایر مضعف‌های CNS و الکل سداسیون را تشدید می‌کنند؛ سایمتیدین و مهارکننده‌های CYP2D6 (مانند فلوکستین) سطح خونی دسیپرامین را به شدت افزایش می‌دهند؛ آگونیست‌های سمپاتومیمتیک پاسخ قلبی عروقی را تشدید می‌کنند.",
                nursingConsiderations = "داروی پرخطر با سمیت قلبی در مسمومیت؛ پایش دقیق نوار قلب (ECG) به ویژه فاصله QRS و QT در شروع و افزایش دوز؛ پایش فشار خون خوابیده و ایستاده جهت کنترل افت فشار وضعیتی؛ آموزش به بیمار جهت تغییر وضعیت آرام از حالت نشسته یا خوابیده؛ پایش بیمار از نظر تشدید افسردگی یا ظهور افکار خودکشی در هفته‌های ابتدایی شروع دارو؛ قطع مصرف پس از درمان طولانی باید تدریجی باشد تا از سندرم قطع دارو جلوگیری شود.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 277. Desmopressin Acetate
            Drug(
                drugName = "دسموپرسین استات",
                genericNameEn = "Desmopressin Acetate",
                tradeNames = "DDAVP/Minirin/Stimate",
                pharmClass = "آنالوگ سنتتیک هورمون وازوپرسین (هورمون ضد ادرار یا ADH)",
                therapeuticClass = "آنتی‌دیورتیک، ضد دیابت بی‌مزه، محرک ترشح فاکتورهای انعقادی VIII و فون‌ویلبراند",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "اسپری داخل بینی 0.1 mg/mL (10 mcg/spray)؛ قطره داخل بینی 0.1 mg/mL؛ آمپول تزریقی 4 mcg/mL؛ قرص خوراکی 0.1 و 0.2 mg",
                indications = "دیابت بی‌مزه مرکزی (نوروهیپوفیزیال) ناشی از تروما یا جراحی هیپوفیز؛ شب‌ادراری اولیه شبانه (PNE) در کودکان؛ درمان و پیشگیری از خونریزی در هموفیلی A خفیف تا متوسط و بیماری فون‌ویلبراند (نوع I)؛ خونریزی ناشی از اختلال عملکرد پلاکتی در اورمی.",
                adultDoseDisplay = "دیابت بی‌مزه: 10 تا 40 mcg (0.1 تا 0.4 mL) داخل بینی روزانه به صورت تک‌دوز یا منقسم در 2 تا 3 نوبت، یا 0.1 تا 0.4 mg خوراکی 3 بار در روز؛ خونریزی در هموفیلی/فون‌ویلبراند: 0.3 mcg/kg در 50 mL نرمال سالین به صورت انفوزیون وریدی طی 15 تا 30 دقیقه. نیاز به تأیید پزشک.",
                contraindications = "هیپوناترمی یا سابقه هیپوناترمی، نارسایی کلیوی متوسط تا شدید (کلیرانس زیر 50 mL/min)، نارسایی احتقانی قلب درمان‌نشده، بیماری فون‌ویلبراند نوع IIB (خطر تجمع پلاکتی و ترومبوسیتوپنی شدید)، دیابت بی‌مزه نفروژنیک",
                precautions = "بیماری عروق کرونر، پرفشاری خون، فیبروز سیستیک، سالمندان (ریسک بالای مسمومیت با آب)",
                sideEffects = "الکترولیتی/آب (بسیار خطرناک): احتباس آب، هیپوناترمی حاد رقیق‌شونده، ادم مغزی، سردرد شدید، گیجی، لتارژی، تشنج‌های مکرر و کما. قلبی عروقی: افزایش فشار خون گذرا، فلاشینگ، درد قفسه سینه، ترومبوز عروقی. گوارش: تهوع، دردهای کرامپی شکمی. موضعی در فرم بینی: احتقان مخاط بینی، رینیت، سوزش و خون‌دماغ (اپیستاکسی).",
                antidote = "محدودیت شدید مصرف مایعات و تجویز محلول سالین هیپرتونیک (NaCl 3%) همراه فوروزماید در هیپوناترمی حاد علامتی با نظر متخصص",
                drugInteractions = "کاربامازپین، کلرپروپامید، کلوفیبرات و SSRIها اثر آنتی‌دیورتیک دسموپرسین را تشدید کرده و ریسک هیپوناترمی را به شدت بالا می‌برند؛ دمکلوسایکلین، لیتیوم و نوراپی‌نفرین اثر ضدادراری آن را مهار می‌کنند.",
                nursingConsiderations = "داروی پرخطر به دلیل پتانسیل هیپوناترمی کشنده و تشنج؛ محدودیت دریافت مایعات به ویژه در ساعت‌های عصر و قبل از خواب به بیمار آموزش داده شود؛ اندازه‌گیری مکرر سطح سدیم سرم قبل و حین درمان؛ در صورت بروز سردرد شدید، تهوع، استفراغ، گیجی یا بی‌قراری مصرف دارو فوراً قطع و سطح سدیم بررسی شود؛ آموزش استفاده صحیح از اسپری بینی؛ ثبت دقیق مایعات ورودی و خروجی (I&O) و اسمولالیته ادرار و پلاسما.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = 0.1,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 278. Desoxycorticosterone
            Drug(
                drugName = "دزوکسی‌کورتیکوسترون",
                genericNameEn = "Desoxycorticosterone",
                tradeNames = "DOCA Acetate/Percorten",
                pharmClass = "مینرالوکورتیکوئید صناعی آدرنال",
                therapeuticClass = "هورمون جایگزین مینرالوکورتیکوئید، تنظیم‌کننده سدیم و پتاسیم در نارسایی آدرنال",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "آمپول تزریقی روغنی 5 mg/mL (DOCA Acetate)؛ سوسپانسیون تزریقی پلوات 25 mg/mL",
                indications = "درمان جایگزینی مینرالوکورتیکوئید در نارسایی اولیه مزمن قشر آدرنال (بیماری آدیسون) همراه با گلوکوکورتیکوئید؛ سندرم آدرنوژنیتال نوزادان همراه با اتلاف نمک (Salt-losing Adrenogenital Syndrome).",
                adultDoseDisplay = "1 تا 5 mg عضلانی روزانه (فرم استات روغنی)؛ پس از تثبیت دوز روزانه می‌توان از فرم سوسپانسیون پیوالات به میزان 25 تا 100 mg عضلانی عمیق هر 4 هفته یک بار استفاده کرد. نیاز به تأیید پزشک.",
                contraindications = "پرفشاری خون شدید، نارسایی احتقانی قلب (CHF)، بیماری‌های عروق کرونر، حساسیت مفرط به دارو یا حلال روغنی",
                precautions = "نارسایی کلیوی، بیماری کبدی، بیماران با رژیم‌های غنی از سدیم",
                sideEffects = "قلبی عروقی/مایعات: احتباس شدید آب و نمک، ادم محیطی و ریوی، افزایش شدید فشار خون، نارسایی احتقانی قلب، کاردیومگالی. الکترولیت‌ها: هیپوکالمی شدید، ضعف مفرط عضلانی ناشی از افت پتاسیم، پاراستزی، فلج صعودی گذرا، آلکالوز هیپوکالمیک. CNS: سردرد شدید، سرگیجه، افزایش فشار خون داخل جمجمه.",
                antidote = "ندارد؛ درمان حمایتی با دیورتیک‌های نگهدارنده پتاسیم (اسپیرونولاکتون) و مکمل پتاسیم",
                drugInteractions = "دیورتیک‌های دفع‌کننده پتاسیم (تیازیدها و لوپ) هیپوکالمی خطرناک ایجاد می‌کنند؛ باربیتورات‌ها، ریفامپین و فنی‌توئین با القای آنزیم اثر آن را کاهش می‌دهند.",
                nursingConsiderations = "داروی پرخطر هورمونی؛ پایش مداوم و منظم فشار خون و وزن روزانه؛ اندازه‌گیری مکرر الکترولیت‌های سرم به ویژه سدیم و پتاسیم؛ رژیم غذایی کنترل‌شده سدیم و مصرف کافی پتاسیم؛ تزریق عضلانی عمیق فرم روغنی در ربع فوقانی خارجی باسن با سرسوزن ضخیم؛ در صورت افزایش وزن ناگهانی بیش از 2 کیلوگرم در هفته یا تنگی نفس دارو باید بازنگری شود.",
                calculationMethod = "fixed",
                doseValue = 2.5,
                concentrationMgMl = 5.0,
                maxSafeDose = 10.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 279. Dexamethasone
            Drug(
                drugName = "دگزامتازون",
                genericNameEn = "Dexamethasone",
                tradeNames = "Decadron/Dexasone/Fortecortin",
                pharmClass = "گلوکوکورتیکوئید صناعی بسیار قوی طولانی‌اثر بدون اثر مینرالوکورتیکوئیدی",
                therapeuticClass = "ضد التهاب قوی، سرکوب‌کننده سیستم ایمنی، کاهنده ادم مغزی، ضد استفراغ در شیمی‌درمانی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 0.5، 1، 2 و 4 mg؛ الگزیر 0.5 mg/5 mL؛ آمپول تزریقی 8 mg/2 mL (4 mg/mL)",
                indications = "ادم مغزی ناشی از تومور، جراحی یا رادیوتراپی؛ شوک آنافیلاکسی و وضعیت‌های حساسیتی شدید حاد؛ درمان کمکی ضد تهوع و استفراغ ناشی از شیمی‌درمانی ضد سرطان؛ بیماری‌های روماتیسمی حاد؛ کروپ (لارنگوتراکئوبرونشیت حاد در اطفال)؛ آزمون سرکوب دگزامتازون در تشخیص سندرم کوشینگ.",
                adultDoseDisplay = "ضد التهاب عمومی: 0.75 تا 9 mg خوراکی یا تزریقی روزانه در دوزهای منقسم؛ ادم مغزی: دوز اولیه 10 mg وریدی، سپس 4 mg عضلانی یا وریدی هر 6 ساعت؛ ضد تهوع شیمی‌درمانی: 8 تا 20 mg وریدی یا خوراکی قبل از شیمی‌درمانی. نیاز به تأیید پزشک.",
                contraindications = "عفونت‌های قارچی سیستمیک درمان‌نشده، حساسیت مفرط، تزریق واکسن‌های زنده ویروسی در دوره درمان با دوز بالا، هرپس سیمپلکس چشمی فعال",
                precautions = "زخم پپتیک معده و دوازدهه، دیابت قندی (افزایش شدید قند خون)، پرفشاری خون، نارسایی قلبی، پوکی استخوان، سل نهفته، اختلالات سایکوتیک",
                sideEffects = "گوارش: زخم معده و پپتیک، خونریزی گوارشی، پانکراتیت، ازوفاژیت، کاندیدیاز دهانی. متابولیک/غدد: هیپرگلیسمی و فعال شدن دیابت، حالت کوشینگوئید (صورت ماه، کوهان بوفالو، چاقی بالاتنه)، آتروفی قشر آدرنال، تاخیر در رشد کودکان. عضلانی-استخوانی: میوپاتی استروئیدی، ضعف شدید عضلات پروگزیمال، پوکی استخوان و شکستگی فشاری مهره‌ها، نکروز آسپتیک سر استخوان ران. روانی: سرخوشی، بی‌خوابی، تحریک‌پذیری، اضطراب و سایکوز استروئیدی حاد. چشم: افزایش فشار داخل چشم، گلوکوم، کاتاراکت ساب‌کپسولار خلفی.",
                antidote = "ندارد",
                drugInteractions = "خطر زخم و خونریزی گوارشی با NSAIDها و آسپرین به شدت افزایش می‌یابد؛ فنی‌توئین، فنوباربیتال و ریفامپین متابولیسم دگزامتازون را تسریع کرده و اثربخشی آن را کاهش می‌دهند؛ نیاز به دوز انسولین و داروهای خوراکی کاهنده قند خون افزایش می‌یابد؛ دیورتیک‌های دفع‌کننده پتاسیم هیپوکالمی را تشدید می‌کنند.",
                nursingConsiderations = "قرص‌های خوراکی جهت کاهش تحریک معده همراه غذا یا شیر مصرف شوند؛ در بیماران تحت درمان، پایش روزانه قند خون (به‌ویژه در بیماران دیابتی)، وزن، فشار خون و علائم عفونت ضروری است؛ پس از مصرف طولانی‌مدت (بیش از 2 تا 3 هفته)، به دلیل مهار محور هیپوتالاموس-هیپوفیز-آدرنال (HPA) قطع دارو باید بسیار تدریجی و با تیپر کردن دوز انجام شود تا از نارسایی حاد آدرنال و کلاپس عروقی کشنده پیشگیری شود؛ آموزش به بیمار جهت عدم قطع خودسرانه دارو.",
                calculationMethod = "fixed",
                doseValue = 4.0,
                concentrationMgMl = 4.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 280. Dexamethasone Sodium Phosphate (Ophthalmic)
            Drug(
                drugName = "دگزامتازون سدیم فسفات",
                genericNameEn = "Dexamethasone phosphate sodium",
                tradeNames = "Maxidex/Decadron Ophthalmic",
                pharmClass = "کورتیکواستروئید موضعی چشمی-گوشی بسیار قوی",
                therapeuticClass = "ضد التهاب چشمی و گوشی، کورتیکواستروئید موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی/گوشی استریل 0.1% (1 mg/mL)؛ پماد چشمی استریل 0.05%",
                indications = "درمان التهاب‌های غیرعفونی ملتحمه، پلک، قرنیه و بخش قدامی کره چشم؛ التهاب ناشی از تروما، سوختگی‌های حرارتی یا شیمیایی چشم و بعد از عمل‌های جراحی چشم؛ التهاب کانال گوش خارجی.",
                adultDoseDisplay = "چشم: 1 تا 2 قطره در کیسه ملتحمه چشم مبتلا هر 1 ساعت در ساعات بیداری در موارد حاد و شدید، با بهبود علائم کاهش دوز به 1 قطره هر 4 تا 6 ساعت؛ گوش: 3 تا 4 قطره در مجرای گوش تمیز 2 تا 3 بار در روز. نیاز به تأیید پزشک.",
                contraindications = "کراتیت اپی‌تلیال حاد ناشی از هرپس سیمپلکس (کراتیت دندریتیک)، بیماری‌های ویروسی ملتحمه و قرنیه (واریسلا، واکسینیا)، عفونت‌های قارچی چشم، عفونت‌های مایکوباکتریایی چشمی (سل چشمی)، پارگی پرده تمپان (در مصرف گوشی)",
                precautions = "گلوکوم زاویه باز و سابقه خانوادگی گلوکوم، نازک شدن قرنیه یا صلبیه (خطر سوراخ شدن کره چشم)، مصرف طولانی‌تر از 10 روز",
                sideEffects = "چشمی: افزایش فشار داخل کره چشم (IOP) و احتمال ایجاد گلوکوم استروئیدی و آسیب عصب بینایی، تشکیل کاتاراکت ساب‌کپسولار خلفی، تاخیر در التیام زخم‌های قرنیه و سوراخ شدن کره چشم در حضور نازکی قرنیه، عفونت‌های ثانویه قارچی و ویروسی چشم، سوزش و قرمزی گذرا پس از چکاندن قطره.",
                antidote = "شستشوی چشم با نرمال سالین استریل",
                drugInteractions = "مصرف همزمان با داروهای ضد گلوکوم اثرات کاهنده فشار چشم را خنثی می‌کند.",
                nursingConsiderations = "در صورت مصرف طولانی‌تر از 10 روز، فشار داخل کره چشم (IOP) و قرنیه باید مرتباً توسط چشم‌پزشک معاینه و اندازه‌گیری شود؛ قبل از تجویز قطره از عدم وجود هرپس چشمی اطمینان حاصل شود (کورتیکواستروئید در کراتیت هرپسی می‌تواند به کوری سریع بیانجامد)؛ نوک قطره‌چکان به هیچ سطحی حتی مژه‌ها برخورد نکند؛ با انگشت ملایم روی گوشه داخلی چشم (کیسه اشکی) به مدت 1 تا 2 دقیقه فشار وارد شود تا جذب سیستمیک به حداقل برسد؛ لنزهای تماسی قبل از مصرف خارج شوند.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 12.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 281. Dihydroergotamine Mesylate
            Drug(
                drugName = "دی هیدروارگوتامین مسیلات",
                genericNameEn = "Dihydroergotamine Mesylate",
                tradeNames = "Miganal",
                pharmClass = "آلکالوئید ارگوت، آگونیست گیرنده‌های سروتونین (5-HT1D) و آگونیست آلفا-آدرنرژیک",
                therapeuticClass = "تنگ‌کننده عروق کرانیال، داروی ضد میگرن حاد",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص 1.5 و 2.5 mg؛ آمپول تزریقی 1 mg/mL؛ اسپری بینی 4 mg/mL",
                indications = "توقف و درمان حملات حاد میگرن با یا بدون آئورا، سردردهای عروقی خوشه‌ای (Cluster Headache).",
                adultDoseDisplay = "تزریق 1 mg عضلانی یا زیرجلدی یا وریدی در شروع سردرد، تکرار هر 1 ساعت در صورت نیاز تا حداکثر 3 mg عضلانی یا 2 mg وریدی در روز (حداکثر 6 mg در هفته)؛ اسپری بینی 1 پاف (0.5 mg) در هر سوراخ بینی، تکرار 15 دقیقه بعد تا حداکثر 4 پاف (2 mg). نیاز به تأیید پزشک.",
                contraindications = "بارداری و شیردهی (رده X - انقباض قوی عضلات رحم و سقط جنین)، بیماری انسدادی عروق محیطی، سپسیس، بیماری عروق کرونر یا آنژین صدری، پرفشاری خون کنترل‌نشده، میگرن همی‌پلژیک یا بازیلار، اختلال شدید کبدی یا کلیوی، مصرف همزمان با مهارکننده‌های قوی CYP3A4 (کلاریترومایسین، کتوکونازول، مهارکننده‌های پروتئاز).",
                precautions = "بیماران با ریسک فاکتورهای قلبی عروقی، سوءتغذیه، سالمندان",
                sideEffects = "قلبی عروقی: وازواسپاسم شدید شریانی و محیطی، ارگوتیسم، ایسکمی اندام‌ها با سردی و رنگ‌پریدگی دست و پا، درد قفسه سینه، آنژین، تاکی‌کاردی یا برادی‌کاردی، پرفشاری خون. گوارش: تهوع و استفراغ شدید، دردهای کرامپی شکم، اسهال. عصبی: پارستزی و گزگز انگشتان، سرگیجه، سردرد راجعه، ضعف عضلانی اندام‌ها.",
                antidote = "نیتروپروساید سدیم یا پنتولامین وریدی جهت رفع وازواسپاسم شدید محیطی و ارگوتیسم",
                drugInteractions = "مصرف همزمان با مهارکننده‌های قوی CYP3A4 (کتوکونازول، اریترومایسین، ریتوناویر) خطر ارگوتیسم کشنده و وازواسپاسم را به شدت افزایش می‌دهد؛ تریپتان‌ها (سوماتریپتان و غیره) نباید ظرف 24 ساعت با هم مصرف شوند؛ بتابلوکرها و سایر منقبض‌کننده‌های عروق خطر ایسکمی محیطی را تشدید می‌کنند.",
                nursingConsiderations = "دارو باید در اولین علائم هشداردهنده حمله حاد میگرن تجویز شود؛ نباید به عنوان درمان نگهدارنده یا پیشگیری روزانه مصرف شود؛ نبض‌های محیطی، فشار خون و پرفیوژن انگشتان از نظر ایسکمی، رنگ‌پریدگی، سردی یا کرختی دست و پا ارزیابی شوند؛ آموزش به بیمار جهت پرهیز از تماس با سرما؛ منع اکید در بارداری.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 3.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 282. Diloxanide Furoate
            Drug(
                drugName = "دلوکسانید فوروات",
                genericNameEn = "Diloxanide Furoate",
                tradeNames = "Furamide",
                pharmClass = "مشتق سنتتیک دی‌کلرواستامید",
                therapeuticClass = "ضد آمیب لومینال (Luminal Amebicide)، ریشه‌کن‌کننده کیست انتامبا هیستولیتیکا",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 500 mg",
                indications = "درمان افراد ناقل بدون علامت کیست انتامبا هیستولیتیکا (Asymptomatic Cyst Passers)؛ درمان ریشه‌کنی کیست در روده پس از اتمام درمان آمیبیاز مهاجم بافتی حاد و آبسه کبدی آمیبی همراه یا بعد از مترونیدازول یا تینیدازول.",
                adultDoseDisplay = "500 mg خوراکی هر 8 ساعت (3 بار در روز) همراه با غذا به مدت 10 روز؛ در کودکان 20 mg/kg/روز در 3 دوز منقسم برای 10 روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دلوکسانید فوروات، کودکان زیر 2 سال، بارداری در سه ماهه اول",
                precautions = "نارسایی کبدی، شیردهی",
                sideEffects = "گوارش (شایع‌ترین): نفخ شکم (Flatulence) در اکثر بیماران، کرامپ و اسپاسم شکمی، بی‌اشتهایی، تهوع، استفراغ، اسهال گذرا. سیستم عصبی: سرگیجه خفیف، سردرد. پوست: راش و کهیر موضعی.",
                antidote = "ندارد",
                drugInteractions = "در آمیبیاز حاد روده و کبد برای ریشه‌کنی کامل انگل همراه یا متعاقب مترونیدازول مصرف شود.",
                nursingConsiderations = "جهت کاهش عوارض گوارشی ترجیحاً همراه با وعده‌های غذایی مصرف شود؛ دوره درمان کامل 10 روزه حتی در صورت رفع علائم تکمیل گردد؛ آزمایش مدفوع جهت اطمینان از پاکسازی کیست‌های آمیبی حدود 2 تا 4 هفته پس از اتمام درمان انجام شود؛ آموزش بهداشت فردی و شستشوی مناسب دست‌ها جهت جلوگیری از انتقال کیست به دیگران.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 283. Diltiazem Hydrochloride
            Drug(
                drugName = "دیلتیازم هیدروکلراید",
                genericNameEn = "Diltiazem Hydrochloride",
                tradeNames = "Cardizem/Tiazac/Dilzem",
                pharmClass = "مسدودکننده کانال کلسیم نوع غیردی‌هیدروپیریدینی (بنزوتیازپین)",
                therapeuticClass = "ضد آنژین صدری، ضد هیپرتانسیون، داروی ضد آریتمی فوق‌بطنی کلاس IV",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 60 mg؛ کپسول و قرص آهسته‌رهش (SR/ER) 120 و 180 mg؛ ویال و آمپول تزریقی 10، 25 و 50 mg",
                indications = "آنژین صدری پایدار و واریانت (پرینزمتال)؛ درمان پرفشاری خون اساسی؛ کنترل سریع سرعت ضربان بطنی در فیبریلاسیون و فلوتر دهلیزی (AF/AFL)؛ درمان و تبدیل تاکی‌کاردی فوق‌بطنی پاروکسیسمال (PSVT).",
                adultDoseDisplay = "آنژین و پرفشاری خون خوراکی: شروع 30 تا 60 mg سه تا چهار بار در روز، یا کپسول پیوسته‌رهش 120 تا 240 mg روزانه؛ آریتمی وریدی اورژانس: بولوس 0.25 mg/kg (تقریباً 20 mg) طی 2 دقیقه، در صورت نیاز تکرار 0.35 mg/kg پس از 15 دقیقه، سپس انفوزیون مداوم 5 تا 15 mg/ساعت. نیاز به تأیید پزشک.",
                contraindications = "سندرم سینوس بیمار (Sick Sinus Syndrome) و بلوک AV درجه 2 یا 3 (بدون پیس‌میکر فعال)، شوک کاردیوژنیک، افت شدید فشار خون (سیستولیک زیر 90 mmHg)، انفارکتوس حاد میوکارد همراه با احتقان ریوی یا نارسایی شدید بطن چپ، سندرم ولف پارکینسون وایت (WPW) همراه با فیبریلاسیون دهلیزی.",
                precautions = "نارسایی احتقانی قلب جبران‌نشده، برادی‌کاردی شدید، اختلال عملکرد کبد یا کلیه، سالمندان",
                sideEffects = "قلبی عروقی: برادی‌کاردی سینوسی، بلوک‌های دهلیزی-بطنی، افت فشار خون علامت‌دار، سنکوپ، بدتر شدن نارسایی احتقانی قلب، ادم محیطی پاها و قوزک پا. سیستم عصبی: گیجی، سردرد، ضعف، خستگی، سرگیجه وضعیتی. گوارش: یبوست، تهوع، سوءهاضمه. کبد: افزایش آنزیم‌های کبدی. پوست: راش‌های جلدی، سندرم استیونز-جانسون.",
                antidote = "کلسیم کلراید یا گلوکونات وریدی، گلوکاگون، آتروپین برای برادی‌کاردی، مایعات و وازوپرسورها در مسمومیت حاد",
                drugInteractions = "مصرف همزمان با بتابلوکرها (پروپرانولول، متوپرولول) خطر برادی‌کاردی شدید، ایست قلبی و نارسایی قلبی را بسیار بالا می‌برد؛ دیلتیازم سطح سرمی دیگوکسین، سیکلوسپورین، کاربامازپین و استاتین‌ها را افزایش می‌دهد؛ سایمتیدین سطح دیلتیازم را بالا می‌برد؛ ناسازگاری فیزیکی شدید با فوروزماید در خط تزریق وریدی.",
                nursingConsiderations = "پایش مداوم فشار خون و نوار قلب (ECG) به ویژه فاصله PR در انفوزیون وریدی؛ قرص‌ها یا کپسول‌های آهسته‌رهش نباید جویده یا خرد شوند؛ تزریق وریدی دیلتیازم با فوروزماید رسوب می‌دهد و در یک لاین ممنوع است؛ ارزیابی ادم محیطی و سمع ریه‌ها از نظر کراکل ناشی از احتقان قلبی؛ آموزش به بیمار در مورد پرهیز از تغییر وضعیت ناگهانی جهت جلوگیری از سرگیجه ارتوستاتیک.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.25,
                concentrationMgMl = 5.0,
                maxSafeDose = 360.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 284. Dimenhydrinate
            Drug(
                drugName = "دیمن‌هیدرینات",
                genericNameEn = "Dimenhydrinate",
                tradeNames = "Triptone/Dramamine/Gravol",
                pharmClass = "آنتی‌هیستامین H1 نسل اول مشتق اتانول‌آمین با اثرات قوی آنتی‌کولینرژیک و ضد استفراغ مرکزی",
                therapeuticClass = "ضد تهوع و استفراغ، ضد سرگیجه، پیشگیری از بیماری مسافرت (Motion Sickness)",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 50 mg؛ آمپول تزریقی 50 mg/mL",
                indications = "پیشگیری و درمان علامتی تهوع، استفراغ، سرگیجه حقیقی ناشی از بیماری مسافرت و بیماری منییر (Ménière's disease) و سایر اختلالات وستیبولار گوش داخلی.",
                adultDoseDisplay = "50 تا 100 mg خوراکی یا عضلانی یا وریدی آهسته هر 4 تا 6 ساعت در صورت نیاز؛ جهت پیشگیری از بیماری مسافرت دوز اولیه 30 دقیقه تا 1 ساعت قبل از شروع سفر مصرف شود؛ حداکثر دوز روزانه 400 mg. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دیمن‌هیدرینات یا دیفن‌هیدرامین، نوزادان و شیرخواران نارس، آسم حاد شدید، گلوکوم زاویه باریک درمان‌نشده",
                precautions = "هیپرتروفی پروستات و احتباس ادرار، صرع و سابقه تشنج، بیماری‌های انسدادی گوارش، بیماری ایسکمیک قلب، سالمندان",
                sideEffects = "سیستم عصبی مرکزی: خواب‌آلودگی بارز، سداسیون، گیجی، سردرد، سرگیجه، خستگی مفرط، تحریک‌پذیری متناقض در کودکان (بی‌قراری و بی‌خوابی). آنتی‌کولینرژیک: خشکی دهان و بینی، تاری دید، دوبینی، یبوست، احتباس حاد ادرار، غلیظ شدن ترشحات برونش. قلبی عروقی: افت فشار خون وضعیتی، تپش قلب و تاکی‌کاردی گذرا. گوارش: تهوع و ناراحتی اپی‌گاستر.",
                antidote = "فیزوستیگمین در سمیت شدید آنتی‌کولینرژیک با احتیاط فراوان و تحت پایش مانیتورینگ",
                drugInteractions = "الکل، آرام‌بخش‌ها، بنزودیازپین‌ها و اپیوئیدها تضعیف CNS و خواب‌آلودگی را تشدید می‌کنند؛ داروهای آنتی‌کولینرژیک و ضد افسردگی‌های سه‌حلقه‌ای عوارض خشکی دهان و احتباس ادرار را تشدید می‌کنند؛ می‌تواند علائم اولیه سمیت گوشی ناشی از آمینوگلیکوزیدها را پنهان سازد.",
                nursingConsiderations = "مصرف اولین دوز 30 تا 60 دقیقه قبل از سوار شدن به وسیله نقلیه در بیماری سفر ضروری است؛ برای کاهش تحریک گوارشی همراه غذا یا شیر مصرف شود؛ به دلیل خواب‌آلودگی و تاری دید از رانندگی و کار با ماشین‌آلات حساس اجتناب شود؛ مصرف دارو باید حداقل 4 روز قبل از انجام تست‌های پوستی آلرژی قطع شود زیرا نتایج تست را منفی کاذب می‌کند؛ تزریق وریدی باید بسیار آهسته و پس از رقیق کردن با نرمال سالین طی حداقل 2 دقیقه انجام گیرد.",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 285. Dimercaprol
            Drug(
                drugName = "دیمرکاپرول",
                genericNameEn = "Dimercaprol",
                tradeNames = "BAL in oil/British Anti-Lewisite",
                pharmClass = "عامل شلاتور دی‌تیول با اتصالات گوگردی فعال (Dithiol Chelating Agent)",
                therapeuticClass = "آنتی‌دوت و خنثی‌کننده مسمومیت حاد با فلزات سنگین (آرسنیک، طلا، جیوه و سرب)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "آمپول تزریقی روغنی 300 mg/3 mL (100 mg/mL بر پایه روغن بادام‌زمینی)",
                indications = "مسمومیت حاد یا مزمن شدید با املاح آرسنیک، طلا و املاح معدنی غیرآلی جیوه؛ درمان ترکیبی با کلسیم دی‌سدیم ادتات (EDTA) در آنسفالوپاتی حاد ناشی از مسمومیت شدید با سرب.",
                adultDoseDisplay = "مسمومیت شدید با آرسنیک یا طلا: 2.5 تا 3 mg/kg عضلانی عمیق هر 4 ساعت در 2 روز اول، سپس هر 6 ساعت در روز سوم، و سپس هر 12 ساعت تا روز دهم؛ مسمومیت با سرب: 4 mg/kg عضلانی هر 4 ساعت همراه با EDTA؛ تزریق داخل وریدی اکیداً ممنوع است. نیاز به تأیید پزشک.",
                contraindications = "نارسایی شدید کبدی (به جز یرقان ناشی از آرسنیک)، نارسایی حاد کلیوی، مسمومیت با آهن، کادمیوم یا سلنیوم (کمپلکس دیمرکاپرول با این فلزات شدیداً نفروتوکسیک و سمی‌تر است)، حساسیت مفرط به روغن بادام‌زمینی.",
                precautions = "کمبود آنزیم G6PD (خطر همولیز)، پرفشاری خون، اسیدوز متابولیک، شیردهی",
                sideEffects = "قلبی عروقی: افزایش قابل توجه فشار خون شریانی همراه با تاکی‌کاردی سینوسی گذرا. سیستم عصبی: اضطراب شدید، سردرد، سرگیجه، لرزش، بی‌قراری، تب بالا (به ویژه در کودکان). چشم و مخاط: سوزش چشم، بلفارواسپاسم، ترشح بزاق و آبریزش بینی. گوارش: تهوع، استفراغ شدید، دردهای شکمی. عضلانی: اسپاسم عضلانی، درد و آبسه استریل در محل تزریق عضلانی.",
                antidote = "ندارد؛ تجویز آنتی‌هیستامین‌ها جهت کاهش عوارض جانبی اتونومیک",
                drugInteractions = "مصرف همزمان با مکمل‌های دارویی آهن، کادمیوم یا سلنیوم مطلقاً ممنوع است؛ باید حداقل 24 ساعت بین قطع دیمرکاپرول و شروع آهن فاصله باشد.",
                nursingConsiderations = "دارو فرمولاسیون روغنی با بوی نامطبوع گوگردی قوی دارد؛ فقط و فقط به صورت تزریق عضلانی عمیق در ربع فوقانی خارجی باسن تزریق شود؛ تزریق وریدی کشنده است؛ شروع درمان باید در سریع‌ترین زمان ممکن پس از مسمومیت صورت گیرد تا از تثبیت سم در بافت‌ها جلوگیری شود؛ قلیایی نگه داشتن ادرار با تجویز بیکربنات سدیم جهت محافظت از کلیه‌ها در برابر رسوب کمپلکس شلاته فلز توصیه می‌شود؛ پایش مداوم فشار خون و ضربان قلب پس از تزریق.",
                calculationMethod = "weight_mg_kg",
                doseValue = 3.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 286. Dimethicone (Activated)
            Drug(
                drugName = "دایمتیکون (اکتیو)",
                genericNameEn = "Dimethicone (Activated)",
                tradeNames = "Simethicone/Gas-X/Mylanta Gas/Carminative",
                pharmClass = "پلی‌دی‌متیل‌سیلوکسان فعال‌شده با سیلیکون دی‌اکسید (پلیمر ارگانوسیلیکون دیسپرس‌کننده)",
                therapeuticClass = "ضد نفخ، کاهنده کشش سطحی حباب‌های گاز دستگاه گوارش",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص جویدنی 40 mg و 80 mg؛ قطره خوراکی 40 mg/mL",
                indications = "تسکین درد، اتساع و احساس فشار شکمی ناشی از احتباس گاز و نفخ در دستگاه گوارش؛ رفع گاز و شفاف‌سازی میدان دید در آندوسکوپی، کولونوسکوپی و رادیوگرافی شکم؛ نفخ بعد از اعمال جراحی.",
                adultDoseDisplay = "40 تا 125 mg خوراکی 4 بار در روز پس از وعده‌های غذایی و هنگام خواب در صورت نیاز؛ حداکثر 500 mg در 24 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده، مشکوک بودن به انسداد مکانیکی یا سوراخ‌شدگی روده",
                precautions = "استفاده روزمره طولانی بدون بررسی علت زمینه‌ای گوارشی",
                sideEffects = "فاقد عوارض سیستمیک بالینی است زیرا از دستگاه گوارش جذب نمی‌شود؛ به ندرت آروغ زدن مکرر، اسهال خفیف گذرا، حالت تهوع خفیف.",
                antidote = "ندارد",
                drugInteractions = "جذب داروی لووتیروکسین را ممکن است کاهش دهد (حداقل 4 ساعت فاصله رعایت شود).",
                nursingConsiderations = "قرص‌های جویدنی باید به طور کامل جویده شوند و با بزاق یا کمی آب بلعیده شوند و هرگز به صورت درسته بلعیده نشوند تا حداکثر سطح اثر ضد حباب حاصل شود؛ قطره خوراکی قبل از مصرف به خوبی تکان داده شود و می‌توان آن را با آب سرد یا شیر خشک نوزاد مخلوط کرد؛ اصلاح رژیم غذایی و خودداری از تند غذا خوردن و مصرف نوشابه‌های گازدار به بیمار آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 80.0,
                concentrationMgMl = 40.0,
                maxSafeDose = 500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 287. Dimethyl Sulfoxide
            Drug(
                drugName = "دایمتیل سولفوکساید",
                genericNameEn = "Dimethyl Sulfoxide",
                tradeNames = "Rimso-50/DMSO",
                pharmClass = "حلال آپروتیک دوقطبی، ضد التهاب و مسکن نفوذکننده بافتی",
                therapeuticClass = "ضد التهاب غیرباکتریایی مخاط مثانه، درمان علامتی سیستیت بینابینی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "محلول آبی استریل 50% جهت شستشو و ریختن داخل مثانه (Instillation)",
                indications = "تسکین علامتی درد، سوزش و تکرر ادرار در بیماران مبتلا به سیستیت بینابینی مزمن اولسراتیو یا غیر اولسراتیو (Interstitial Cystitis).",
                adultDoseDisplay = "50 mL از محلول 50% مستقیماً از طریق سوند یا کاتتر ادراری استریل به داخل مثانه تخلیه شده ریخته می‌شود؛ محلول باید به مدت 15 دقیقه در داخل مثانه نگه داشته شده و سپس دفع گردد؛ این روش هر 2 هفته یک بار تا بهبود علائم تکرار می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دایمتیل سولفوکساید، بارداری و شیردهی، بدخیمی‌های دستگاه ادراری",
                precautions = "اختلال عملکرد کبد یا کلیه، سابقه آب مروارید یا اختلالات چشمی",
                sideEffects = "ادراری موضعی: سوزش شدید مجرا و مثانه، احساس اسپاسم و درد لگنی موقت، هماچوری ملایم. حسی/تنفسی: بوی مشخص و ماندگار شبیه بوی سیر یا صدف خوراکی در تنفس و روی پوست بیمار به مدت 24 تا 72 ساعت به دلیل متابولیت فرار دی‌متیل سولفید. سیستمیک: سردرد، گیجی، تهوع، اسهال و به ندرت واکنش‌های حساسیتی و آنافیلاکتوئید.",
                antidote = "تخلیه فوری مثانه و شستشو با نرمال سالین در صورت درد و اسپاسم غیرقابل تحمل",
                drugInteractions = "به عنوان یک حامل و حلال قوی می‌تواند نفوذپذیری و جذب سایر مواد شیمیایی و داروها را از طریق پوست و مخاط به شدت افزایش دهد.",
                nursingConsiderations = "تجویز دارو از طریق کاتتریزاسیون ادراری استریل انجام گیرد؛ قبل از ریختن دارو، مثانه باید کاملاً تخلیه شود؛ به دلیل ایجاد سوزش شدید، ممکن است از ژل لیدوکائین موضعی پیش از کاتتریزاسیون استفاده شود؛ به بیمار اطلاع داده شود که احساس طعم و بوی سیر در دهان و تنفس کاملاً طبیعی و موقت است؛ معاینات بینایی‌سنجی دوره‌ای در درمان‌های طولانی‌مدت توصیه می‌شود.",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = 500.0,
                maxSafeDose = 50.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 288. Diphenhydramine Compound
            Drug(
                drugName = "دیفن هیدرامین کامپاند",
                genericNameEn = "Diphenhydramine Compound",
                tradeNames = "Diphenhydramine Co/Benylin Expectorant",
                pharmClass = "ترکیب آنتی‌هیستامین نسل اول به همراه سدیم سیترات و آمونیوم کلراید اکسپکتورانت",
                therapeuticClass = "ضد سرفه، اکسپکتورانت خلط‌آور، ضد احتقان مجاری تنفسی و ضد حساسیت",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "شربت خوراکی (حاوی 12.5 تا 14 mg دیفن هیدرامین HCl، سدیم سیترات و آمونیوم کلراید در هر 5 mL)",
                indications = "تسکین سرفه‌های ناشی از سرماخوردگی، برونشیت حاد و آلرژی‌های تنفسی همراه با تسهیل خروج ترشحات موکوسی غلیظ ریه.",
                adultDoseDisplay = "5 تا 10 mL خوراکی هر 4 تا 6 ساعت در صورت نیاز؛ حداکثر 40 mL در 24 ساعت. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، بحران حاد آسم، مصرف همزمان با مهارکننده‌های MAO، کودکان زیر 2 سال",
                precautions = "گلوکوم زاویه بسته، هیپرتروفی پروستات، زخم پپتیک تنگی‌دهنده، بیماری‌های قلبی عروقی، اختلال کبدی یا کلیوی",
                sideEffects = "سیستم عصبی: خواب‌آلودگی، گیجی، رخوت، کاهش هماهنگی حرکتی، سردرد، بی‌قراری در اطفال. گوارش: تهوع، استفراغ، تحریک معده ناشی از کلرید آمونیوم، خشکی دهان. ادراری: سوزش یا اشکال در دفع ادرار.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با داروهای آرام‌بخش، خواب‌آور، بنزودیازپین‌ها و الکل خطر سداسیون عمیق و تضعیف تنفس را افزایش می‌دهد؛ اثرات آنتی‌کولینرژیک با داروهای TCA تشدید می‌شود.",
                nursingConsiderations = "به دلیل خواب‌آلودگی بیمار از رانندگی و کارهای نیازمند دقت پرهیز کند؛ نوشیدن مایعات فراوان در طول روز به رقیق شدن ترشحات و عملکرد بهتر اکسپکتورانت کمک می‌کند؛ شربت به علت وجود کلرید آمونیوم در مقادیر بالا در بیماران با نارسایی شدید کبد یا کلیه با احتیاط مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = 2.5,
                maxSafeDose = 40.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 289. Diphenoxylate
            Drug(
                drugName = "دیفنوکسیلات",
                genericNameEn = "Diphenoxylate",
                tradeNames = "Lomotil/Lonox",
                pharmClass = "اوپیوئید صناعی مهارکننده موتیلیته روده به همراه دوز ساب‌تراپوتیک آتروپین سولفات",
                therapeuticClass = "ضد اسهال حاد غیراختصاصی، مهارکننده حرکات دودی دستگاه گوارش",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص (حاوی 2.5 mg دیفنوکسیلات هیدروکلراید + 0.025 mg آتروپین سولفات)",
                indications = "درمان کمکی علامتی اسهال‌های حاد غیراختصاصی و اسهال‌های مزمن عملکردی روده.",
                adultDoseDisplay = "شروع 5 mg (دو قرص) 3 تا 4 بار در روز خوراکی؛ پس از کنترل اسهال دوز کاهش یابد (معمولاً دوز نگهدارنده 5 mg در روز)؛ حداکثر 20 mg در 24 ساعت. نیاز به تأیید پزشک.",
                contraindications = "اسهال ناشی از ارگانیسم‌های مهاجم نفوذکننده به روده (سالمونلا، شیگلا) و مسمومیت‌های غذایی با باکتری‌های سم‌زا، کولیت سودوممبرانوس ناشی از آنتی‌بیوتیک‌ها، یرقان انسدادی، کودکان زیر 2 سال، حساسیت مفرط.",
                precautions = "بیماری‌های التهابی روده (IBD) به دلیل خطر مگاکولون توکسیک، بیماری‌های پیشرفته کبدی و سیروز (خطر آنسفالوپاتی پورتوسیستمیک)، گلوکوم و هیپرتروفی پروستات به دلیل آتروپین، سابقه وابستگی دارویی",
                sideEffects = "سیستم عصبی مرکزی: سرگیجه، خواب‌آلودگی، سرخوشی خفیف، گیجی، افسردگی، تضعیف تنفسی خطرناک در اوردوز یا کودکان. گوارش: خشکی دهان، یبوست، درد و کرامپ شکمی، تهوع، ایلئوس فلجی، پانکراتیت حاد. آنتی‌کولینرژیک (آتروپین): تاکی‌کاردی، تاری دید، برافروختگی صورت، احتباس ادرار.",
                antidote = "نالوکسان وریدی به عنوان آنتاگونیست اختصاصی برای مهار تضعیف تنفسی ناشی از اثر اوپیوئیدی دیفنوکسیلات",
                drugInteractions = "الکل، باربیتورات‌ها، بنزودیازپین‌ها و اپیوئیدها اثر سداتیو را تشدید می‌کنند؛ مهارکننده‌های MAO خطر بحران افزایش فشار خون را ایجاد می‌کنند.",
                nursingConsiderations = "داروی پرخطر و تحت کنترل با پتانسیل سوءمصرف و مسمومیت تنفسی شدید؛ در اسهال‌های عفونی خونی تب‌دار هرگز مصرف نشود زیرا با مهار دفع میکروب باعث عفونت شدید خون می‌شود؛ آتروپین موجود در ترکیب به منظور جلوگیری از سوءمصرف اضافه شده اما در دوز بالا سمیت آنتی‌کولینرژیک می‌دهد؛ پایش وضعیت تنفسی به ویژه در موارد مصرف بیش از حد؛ پایش هیدراتاسیون و الکترولیت‌ها؛ در کودکان به دلیل حساسیت شدید به آپنه به ندرت مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 290. Diphtheria Antitoxin, Equine
            Drug(
                drugName = "دیفتریا آنتی توکسین",
                genericNameEn = "Diphtheria Antitoxin, Equine",
                tradeNames = "DAT/Diphtheria Antitoxin",
                pharmClass = "ایمونوگلوبولین اختصاصی خنثی‌کننده اگزوتوکسین کورینه‌باکتریوم دیفتریا مشتق از سرم اسب",
                therapeuticClass = "پادزهر و ایمنی‌بخش غیرفعال علیه دیفتری، آنتی‌توکسین خنثی‌کننده سم در گردش دیفتری",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال تزریقی حاوی 10,000 تا 20,000 واحد بین‌المللی (IU) سرم منجمد یا محلول",
                indications = "درمان قطعی و فوری دیفتری تنفسی (حلقی، حنجره‌ای یا نازوفارنژیال) بر اساس شک بالینی؛ پیشگیری پس از مواجهه نزدیک در افراد غیرایمن پرخطر.",
                adultDoseDisplay = "دیفتری حلقی یا حنجره‌ای زودرس: 20,000 تا 40,000 واحد وریدی؛ دیفتری نازوفارنژیال: 40,000 تا 60,000 واحد؛ بیماری شدید پیشرفته با غشای گسترده یا گردن متورم (Bull neck): 80,000 تا 120,000 واحد به صورت انفوزیون آهسته وریدی در 250 تا 500 mL نرمال سالین. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف مطلق در دیفتری تهدیدکننده حیات وجود ندارد، اما در افراد حساس به سرم اسب باید تحت پروتکل حساسیت‌زدایی سریع اورژانس با آمادگی کامل احیا تزریق شود.",
                precautions = "سابقه آلرژی به فرآورده‌های اسبی، آسم و آتوپی شدید",
                sideEffects = "واکنش‌های آلرژیک حاد: شوک آنافیلاکسی کشنده، هیپوتانسیون شدید، کهیر وسیع، برونکواسپاسم و لارنگواسپاسم. بیماری سرم (Serum Sickness): تب، بثورات جلدی کهیری، آرترالژی و آرتریت، لنفادنوپاتی، پروتئینوری و نارسایی حاد کلیه که 7 تا 14 روز پس از تزریق رخ می‌دهد.",
                antidote = "اپی‌نفرین (آدرنالین) تزریقی، هیدروکورتیزون وریدی و آنتی‌هیستامین‌ها جهت کنترل آنافیلاکسی",
                drugInteractions = "آنتی‌توکسین صرفاً سم در گردش آزاد را خنثی می‌کند و سمی را که وارد سلول‌ها شده مهار نمی‌کند؛ درمان همزمان با اریترومایسین یا پنی‌سیلین G جهت ریشه‌کنی باکتری الزامی است.",
                nursingConsiderations = "آزمون حساسیت پوستی یا ملتحمه با سرم رقیق‌شده اسب قبل از تزریق دوز کامل الزامی است؛ آمپول اپی‌نفرین 1:1000، کورتیکواستروئید و تجهیزات لوله‌گذاری و اکسیژن باید بر بالین بیمار آماده باشد؛ انفوزیون وریدی با سرعت بسیار آهسته در 30 تا 60 دقیقه انجام شود؛ بیمار حداقل تا 2 ساعت پس از تزریق از نظر شوک و تا 2 هفته بعد از نظر بیماری سرم پیگیری شود.",
                calculationMethod = "units",
                doseValue = 40000.0,
                concentrationMgMl = 1000.0,
                maxSafeDose = 120000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 291. Diphtheria and Tetanus Toxoids, Adsorbed
            Drug(
                drugName = "توکسوئید تتانوس و دیفتریا",
                genericNameEn = "Diphtheria and Tetanus Toxoids, Adsorbed",
                tradeNames = "DT/dT/Td/Decavac",
                pharmClass = "واکسن توکسوئید باکتریایی جذب‌شده روی ادجوانت املاح آلومینیوم",
                therapeuticClass = "واکسن ایمن‌سازی فعال علیه دیفتری و کزاز",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "سوسپانسیون تزریقی 0.5 mL (فرم DT کودکان با دوز بالای دیفتری و فرم Td یا dT بزرگسالان با دوز کاهش‌یافته دیفتری)",
                indications = "ایمن‌سازی فعال اولیه و تقویتی در برابر بیماری‌های دیفتری و کزاز در افرادی که واکسن سیاه‌سرفه برای آنها منع مصرف دارد یا در بزرگسالان (واکسن توأم).",
                adultDoseDisplay = "0.5 mL به صورت تزریق عضلانی عمیق؛ دوزهای یادآور هر 10 سال یک بار یا در آسیب‌ها و زخم‌های پرخطر طبق راهنما. نیاز به تأیید پزشک.",
                contraindications = "سابقه واکنش آنافیلاکسی حاد شدید یا آنسفالوپاتی متعاقب دوز قبلی، بیماری حاد تب‌دار شدید (واکسیناسیون تا رفع تب به تعویق افتد)",
                precautions = "سابقه سندرم گیلن‌باره ظرف 6 هفته پس از واکسن قبلی کزاز، ترومبوسیتوپنی و اختلالات انعقادی",
                sideEffects = "موضعی (بسیار شایع): درد، قرمزی، تورم، سفتی و ندول بدون درد در محل تزریق. عمومی: تب خفیف تا متوسط، سردرد، ضعف، بی‌حالی، دردهای عضلانی و مفاصل، سنکوپ وازوواگال پس از تزریق. نادر: واکنش‌های حساسیتی کهیر و آنافیلاکسی.",
                antidote = "ندارد",
                drugInteractions = "داروهای سرکوب‌کننده سیستم ایمنی و کورتیکواستروئیدهای با دوز بالا ممکن است پاسخ ایمنی و تولید آنتی‌بادی به واکسن را کاهش دهند.",
                nursingConsiderations = "ویال قبل از کشیدن دارو کاملاً تکان داده شود تا سوسپانسیون یکنواخت حاصل گردد؛ فقط به صورت عضلانی عمیق در عضله دلتوئید بازو (یا قدامی-خارجی ران در شیرخواران) تزریق شود؛ هرگز در باسن تزریق نشود؛ تاریخچه واکسیناسیون قبلی و واکنش‌های آلرژیک به دقت ثبت شود؛ اپی‌نفرین 1:1000 در دسترس باشد؛ ثبت نوبت بعدی واکسن در کارت واکسیناسیون بیمار.",
                calculationMethod = "fixed",
                doseValue = 0.5,
                concentrationMgMl = 1.0,
                maxSafeDose = 0.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 292. Dipyridamole
            Drug(
                drugName = "دی پیریدامول",
                genericNameEn = "Dipyridamole",
                tradeNames = "Persantine/Cardoxin",
                pharmClass = "مهارکننده فسفودی‌استراز و مهارکننده بازجذب آدنوزین، مشتق پیریمیدوپیرمیدین",
                therapeuticClass = "مهارکننده تجمع پلاکت‌ها، گشادکننده عروق کرونر، داروی تست استرس دارویی میوکارد",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص 25 mg و 75 mg؛ آمپول تزریقی 10 mg/2 mL (5 mg/mL)",
                indications = "پیشگیری از ترومبوآمبولی در بیماران دارای دریچه‌های مصنوعی مکانیکی قلب (به عنوان داروی کمکی همراه وارفارین)؛ پیشگیری ثانویه از سکته مغزی ایسکمیک و TIA (همراه با آسپرین)؛ انجام تست استرس تصویربرداری پرفیوژن میوکارد (MPI) در بیماران ناتوان از ورزش.",
                adultDoseDisplay = "ضد پلاکت خوراکی: 75 تا 100 mg خوراکی 4 بار در روز (همراه وارفارین در دریچه مکانیکی) با معده خالی؛ تست استرس قلبی وریدی: 0.142 mg/kg/دقیقه به صورت انفوزیون مداوم طی 4 دقیقه (مجموع دوز 0.57 mg/kg). نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، پرفشاری خون کنترل‌نشده، بیماری شدید انسدادی برونش یا آسم حاد (در فرم تست استرس وریدی)",
                precautions = "افت فشار خون، بیماری شدید عروق کرونر ناپایدار (خطر سندرم دزدی کرونری Coronary Steal)، میاستنی گراویس",
                sideEffects = "قلبی عروقی: برافروختگی صورت (Flushing)، سرگیجه، تپش قلب، افت فشار خون، سنکوپ، تشدید آنژین صدری ناشی از استیل کرونری. سیستم عصبی: سردرد شایع ضربان‌دار. گوارش: تهوع، استفراغ، اسهال، درد شکم. سایر: برونکواسپاسم در بیماران آسمی با تزریق وریدی.",
                antidote = "آمینوفیلین وریدی (50 تا 250 mg آهسته) به عنوان آنتاگونیست اختصاصی گیرنده‌های آدنوزین جهت رفع عوارض تست استرس دی‌پیریدامول",
                drugInteractions = "دی‌پیریدامول اثرات آدنوزین تزریقی را به شدت تقویت و طولانی می‌کند (در صورت نیاز به آدنوزین، دوز آن باید به یک‌چهارم کاهش یابد)؛ متیل‌گزانتین‌ها (تئوفیلین، کافئین) اثرات دی‌پیریدامول در تست اسکن قلب را خنثی می‌کنند؛ همراهی با سایر ضدپلاکت‌ها و ضد انعقادها ریسک خونریزی را بالا می‌برد.",
                nursingConsiderations = "قرص‌های خوراکی ترجیحاً با یک لیوان پر آب حداقل 1 ساعت قبل یا 2 ساعت بعد از غذا مصرف شوند (در صورت ناراحتی شدید معده همراه شیر)؛ در تست استرس وریدی آمپینوفیلین وریدی و نیتروگلیسیرین در دسترس باشد؛ به بیمار آموزش داده شود حداقل 24 تا 48 ساعت قبل از تست اسکن قلب از مصرف قهوه، چای، نوشابه، شکلات و داروهای حاوی کافئین خودداری کند؛ پایش فشار خون و علائم آنژین.",
                calculationMethod = "fixed",
                doseValue = 75.0,
                concentrationMgMl = 5.0,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 293. Disopyramide Phosphate
            Drug(
                drugName = "دیسوپیرامید فسفات",
                genericNameEn = "Disopyramide Phosphate",
                tradeNames = "Norpace/Rythmodan",
                pharmClass = "داروی ضد آریتمی کلاس IA (مسدودکننده کانال سدیم و پتاسیم) با خواص قوی آنتی‌کولینرژیک و اینوتروپیک منفی",
                therapeuticClass = "ضد آریتمی قلبی بطنی و فوق‌بطنی، کاهنده شیب انسداد خروجی در کاردیومیوپاتی هیپرتروفیک (HOCM)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول 100 mg و 150 mg",
                indications = "مهار و درمان آریتمی‌های بطنی تهدیدکننده حیات (مانند تاکی‌کاردی بطنی پایدار)؛ حفظ ریتم سینوسی پس از کاردیوورژن فیبریلاسیون یا فلوتر دهلیزی؛ درمان علامتی کاردیومیوپاتی هیپرتروفیک انسدادی (HOCM).",
                adultDoseDisplay = "150 mg خوراکی هر 6 ساعت (مجموع دوز معمول 400 تا 600 mg در روز منقسم در 4 دوز)؛ در نارسایی کلیه یا وزن زیر 50 کیلوگرم 100 mg هر 6 ساعت؛ حداکثر 800 mg در روز. نیاز به تأیید پزشک.",
                contraindications = "شوک کاردیوژنیک، بلوک دهلیزی-بطنی درجه 2 یا 3 (بدون پیس‌میکر)، سندرم مادرزادی طولانی شدن فاصله QT، نارسایی احتقانی قلبی شدید کنترل‌نشده، سندرم سینوس بیمار، حساسیت مفرط.",
                precautions = "گلوکوم زاویه باریک، هیپرتروفی پروستات و احتباس ادرار، میاستنی گراویس، نارسایی کلیوی و کبدی، هیپوکالمی",
                sideEffects = "آنتی‌کولینرژیک (بسیار شایع): خشکی شدید دهان، احتباس حاد ادراری، تاری دید ناشی از فلج تطابق، یبوست شدید، تشدید گلوکوم. قلبی عروقی: طولانی شدن فاصله QT، القای آریتمی‌های کشنده تورساد دی پوینت (TdP) و فیبریلاسیون بطنی، بدتر شدن شدید نارسایی احتقانی قلب به علت اثر اینوتروپیک منفی قوی، افت فشار خون، بلوک‌های هدایتی AV. متابولیک: هیپوگلیسمی گذرا به ویژه در بیماران مسن نارسایی کلیه.",
                antidote = "ندارد؛ ایزوپروترنول یا منیزیوم سولفات و پیس‌میکر موقت در صورت بروز Torsades de pointes",
                drugInteractions = "مصرف همزمان با سایر داروهای طولانی‌کننده فاصله QT (کینیدین، آمیودارون، سوتالول، اریترومایسین) خطر آریتمی‌های مرگبار بطنی را چند برابر می‌کند؛ اریترومایسین و کلاریترومایسین متابولیسم آن را مهار و سطح سرمی آن را بالا می‌برند؛ مهارکننده‌های کولین‌استراز اثرشان تضعیف می‌شود.",
                nursingConsiderations = "پایش مداوم ECG (اندازه‌گیری فاصله QTc و پهن شدن QRS بیش از 25%)؛ کنترل برون‌ده ادراری و معاینه مثانه به ویژه در آقایان مسن از نظر احتباس ادرار؛ توزین روزانه و بررسی ادم و سمع ریه‌ها جهت تشخیص زودهنگام نارسایی قلبی؛ اصلاح هیپوکالمی و هیپومنیزیمی قبل از شروع دارو؛ آموزش به بیمار در مورد خشکی دهان و رفع آن با آدامس بدون قند.",
                calculationMethod = "fixed",
                doseValue = 150.0,
                concentrationMgMl = null,
                maxSafeDose = 800.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 294. Dithranol (Anthralin)
            Drug(
                drugName = "دیترانول (آنترالین)",
                genericNameEn = "Dithranol (Anthralin)",
                tradeNames = "Lasan/Micanol/Anthraforte/Drithocreme",
                pharmClass = "مشتق صناعی هیدروکسی آنترون (مهارکننده سنتز DNA و میتوز اپیدرم)",
                therapeuticClass = "داروی ضد پسوریازیس موضعی، مهارکننده تکثیر کراتینوسیت‌ها، محرک رشد مو در آلوپسی آره‌آتا",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم و پماد موضعی 0.1%، 0.25%، 0.5% و 1%",
                indications = "درمان پسوریازیس مزمن و پلاک‌مانند ساکن (Plaque Psoriasis)؛ درمان کمکی طاسی منطقه‌ای (Alopecia Areata).",
                adultDoseDisplay = "روش تماس کوتاه (Short Contact Therapy): مالیدن لایه نازکی از کرم 0.1% تا 0.5% فقط بر روی ضایعات به مدت 10 تا 30 دقیقه در روز، سپس شستشوی کامل با آب ولرم؛ دوز و زمان ماندگاری را می‌توان تدریجاً بر اساس تحمل بیمار افزایش داد. نیاز به تأیید پزشک.",
                contraindications = "پسوریازیس حاد، اریترودرمیک یا پسوریازیس تاول‌دار و چرکی (Pustular Psoriasis)، ضایعات پوستی عفونی، پوست آسیب‌دیده یا دارای زخم باز، حساسیت مفرط.",
                precautions = "پرهیز از مصرف در نواحی چین‌دار پوستی (زیر بغل، کشاله ران)، پوست صورت و نزدیک چشم‌ها و مخاط",
                sideEffects = "پوستی موضعی: تحریک، اریتم، سوزش شدید و التهاب پوست سالم اطراف ضایعه. تغییر رنگ ماندگار: لکه قهوه‌ای مایل به قرمز تیره روی پوست، ناخن‌ها، موهای روشن، البسه و رختخواب و وسایل منزل که پاک نمی‌شود.",
                antidote = "شستشوی فوری با آب ولرم و صابون ملایم و استفاده از وازلین یا کرم کورتیکواستروئیدی در صورت تحریک شدید",
                drugInteractions = "مصرف همزمان با سایر داروهای موضعی تحریک‌کننده پوست واکنش‌های التهابی را تشدید می‌کند.",
                nursingConsiderations = "دیترانول به عنوان درمان تماس کوتاه ارجح است؛ پوست سالم اطراف پلاک پسوریازیس باید ابتدا با وازلین یا خمیر اکسید دوزنگ پوشانده شود تا از سوختگی و تحریک پوست سالم جلوگیری گردد؛ در حین مالیدن کرم حتماً از دستکش یک‌بار مصرف استفاده شود؛ پس از سپری شدن زمان مقرر، موضع کاملاً با آب ولرم شسته شود؛ به بیمار اطلاع داده شود که تغییر رنگ روی پوست پس از قطع دارو به تدریج برطرف می‌گردد اما لکه‌های روی لباس پاک نمی‌شوند؛ از تماس دارو با چشم‌ها اکیداً خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 0.25,
                concentrationMgMl = 2.5,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 295. Docusate Sodium and Sorbitol
            Drug(
                drugName = "دوکوزات سدیم و سوربیتول",
                genericNameEn = "Docusate Sodium and Sorbitol",
                tradeNames = "Diocto/Cloace/Colace/DulcoEase",
                pharmClass = "ترکیب سورفاکتانت آنیونی نرم‌کننده مدفوع (دوکوزات) و ملین هایپراسموتیک (سوربیتول)",
                therapeuticClass = "ملین، نرم‌کننده مدفوع، درمان و پیشگیری از یبوست و فکال ایمپکشن",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "انما تنقیه رکتال (تنقیه حاوی دوکوزات سدیم + سوربیتول)؛ کپسول و شربت خوراکی دوکوزات",
                indications = "تسکین سریع یبوست؛ پیشگیری و درمان فکال ایمپکشن (توده‌های فشرده سفت مدفوع)؛ تخلیه رکتوم قبل از رکتوسکوپی و معاینات اندورکتال؛ جلوگیری از زور زدن هنگام دفع در بیماران پس از انفارکتوس قلبی، جراحی‌های شکمی یا آنورکتال.",
                adultDoseDisplay = "انما: تجویز یک تیوب انما به صورت رکتال یک بار در روز در صورت نیاز؛ کپسول خوراکی دوکوزات: 50 تا 200 mg خوراکی روزانه با آب فراوان. نیاز به تأیید پزشک.",
                contraindications = "درد حاد شکمی با علت نامشخص، تهوع و استفراغ حاد، انسداد مکانیکی روده یا مشکوک بودن به سوراخ‌شدگی و پارگی گوارشی، آپاندیسیت، خونریزی رکتال درمان‌نشده، حساسیت مفرط.",
                precautions = "استفاده مزمن و مداوم بیش از 1 هفته بدون نظارت پزشک، بیماران با رژیم‌های محدودیت سدیم",
                sideEffects = "گوارش: دردهای کرامپی شکمی خفیف، دل‌پیچه، اسهال در مصرف بیش از حد، تهوع. موضعی در انما: تحریک مخاط رکتال، سوزش موضعی مقعد. مصرف مزمن: وابستگی به ملین، تنبلی روده.",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با روغن‌های معدنی (پارافین مایع) ممنوع است؛ دوکوزات باعث افزایش جذب سیستمیک روغن معدنی و تجمع آن در کبد و طحال و گرانولوم روغنی می‌شود.",
                nursingConsiderations = "برای تجویز انما بیمار در وضعیت خوابیده به پهلوی چپ با زانوی خم‌شده (Sims position) قرار گیرد؛ نازل انما به آرامی وارد رکتوم شده و محتویات خالی شود؛ بیمار تشویق شود مایع انما را تا زمان احساس تمایل قوی به دفع (حداقل 5 تا 15 دقیقه) نگه دارد؛ آموزش مصرف مایعات فراوان و فیبر کافی در رژیم غذایی؛ از مصرف طولانی‌مدت به دلیل خطر ایجاد روده وابسته به ملین پرهیز شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 296. Donepezil Hydrochloride
            Drug(
                drugName = "دونپزیل هیدروکلراید",
                genericNameEn = "Donepezil Hydrochloride",
                tradeNames = "Aricept/Yasnal",
                pharmClass = "مهارکننده برگشت‌پذیر و غیررقابتی استیل‌کولین‌استراز مرکزی مشتق پیپریدین",
                therapeuticClass = "داروی تقویت‌کننده عملکرد شناختی در آلزایمر، مقلد کولینرژیک غیرمستقیم",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص 5 mg و 10 mg (و 23 mg)؛ قرص بازشونده در دهان (ODT) 5 و 10 mg",
                indications = "درمان علامتی زوال عقل (دمانس) خفیف، متوسط تا شدید ناشی از بیماری آلزایمر.",
                adultDoseDisplay = "شروع 5 mg خوراکی یک بار در روز شب‌ها قبل از خواب؛ پس از حداقل 4 تا 6 هفته در صورت تحمل می‌توان دوز را به 10 mg روزانه افزایش داد؛ حداکثر 10 تا 23 mg در روز. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده به دونپزیل یا مشتقات پیپریدین",
                precautions = "بیماری‌های هدایتی قلب (سندرم سینوس بیمار، بلوک‌های AV)، آسم یا بیماری مزمن انسدادی ریه (COPD)، سابقه زخم پپتیک یا مصرف همزمان با NSAIDها، سابقه تشنج یا انسداد مجاری ادرار",
                sideEffects = "گوارش (بسیار شایع در شروع): تهوع، استفراغ، اسهال، بی‌اشتهایی، کاهش وزن، زخم گوارشی و خونریزی پنهان. سیستم عصبی: رویاهای غیرطبیعی و کابوس‌های شبانه، بی‌خوابی، خستگی، سرگیجه، سردرد، سنکوپ، افسردگی. قلبی عروقی: برادی‌کاردی سینوسی، بلوک‌های قلبی، افت فشار خون. عضلانی: کرامپ‌های دردناک عضلانی.",
                antidote = "آتروپین سولفات وریدی (1 تا 2 mg وریدی) جهت درمان بحران کولینرژیک شدید و برادی‌کاردی علامتی ناشی از اوردوز",
                drugInteractions = "داروهای آنتی‌کولینرژیک (دیفن‌هیدرامین، ترای‌هگزی‌فنیدیل) اثر دونپزیل را خنثی می‌کنند؛ NSAIDها ریسک خونریزی گوارشی و زخم پپتیک را تشدید می‌کنند؛ القاکننده‌های CYP3A4 و CYP2D6 (فنی‌توئین، کاربامازپین، ریفامپین) سطح خونی آن را کاهش می‌دهند؛ مهارکننده‌ها (کتوکونازول، کینیدین) سطح دارو را افزایش می‌دهند؛ شل‌کننده‌های عضلانی سوکسینیل‌کولین اثرشان تقویت می‌شود.",
                nursingConsiderations = "دارو دقیقاً هر شب پیش از خواب مصرف شود؛ در صورت بروز بی‌خوابی یا کابوس‌های شبانه شدید با دستور پزشک می‌توان نوبت مصرف را به صبح‌ها منتقل کرد؛ پایش ضربان قلب و نبض جهت غربالگری برادی‌کاردی و علائم سنکوپ؛ پایش مداوم وزن و اشتها؛ ارزیابی مدفوع از نظر خونریزی گوارشی پنهان (تیره شدن رنگ مدفوع)؛ به همراهان بیمار آموزش داده شود که دونپزیل روند دمانس را متوقف نمی‌کند بلکه عملکرد شناختی و توانمندی‌های روزمره را بهبود می‌بخشد.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 10.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 297. Digoxin Immune Fab
            Drug(
                drugName = "ایمنوفاب دیگوکسین",
                genericNameEn = "Digoxin Immune Fab",
                tradeNames = "DigiFab/Digibind",
                pharmClass = "قطعات متصل‌شونده به آنتی‌ژن (Fab) آنتی‌بادی منوکلونال اختصاصی ضد دیگوکسین مشتق از سرم گوسفند",
                therapeuticClass = "پادزهر اختصاصی، آنتی‌دوت نجات‌بخش مسمومیت حاد و کشنده با دیگوکسین و گلیکوزیدهای قلبی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "ویال پودر لیوفیلیزه 38 mg یا 40 mg جهت تزریق وریدی (هر ویال تقریباً 0.5 mg دیگوکسین یا دیژیتوکسین را خنثی می‌کند)",
                indications = "مسمومیت شدید، حاد یا مزمن و تهدیدکننده حیات با دیگوکسین همراه با آریتمی‌های بطنی مرگبار، برادی‌آریتمی شدید مقاوم به آتروپین، یا هیپرکالمی شدید ناشی از دیگوکسین (پتاسیم سرم بالای 5.0 تا 5.5 mEq/L)؛ مصرف مقادیر بیش از 10 mg دیگوکسین در بزرگسالان یا بالای 4 mg در کودکان.",
                adultDoseDisplay = "تعداد ویال = (غلظت سرمی دیگوکسین به ng/mL ضربدر وزن به kg) تقسیم بر 100؛ یا تعداد ویال = مقدار داروی مصرف‌شده به mg تقسیم بر 0.5؛ در مسمومیت حاد نامشخص با ایست قلبی قریب‌الوقوع 10 تا 20 ویال به صورت تزریق وریدی سریع یا انفوزیون در 30 دقیقه. نیاز به تأیید پزشک.",
                contraindications = "منع مصرف مطلق در مسمومیت حاد تهدیدکننده زندگی وجود ندارد، اما در صورت حساسیت به پروتئین‌های گوسفندی یا واکنش قبلی با احتیاط شدید مصرف شود.",
                precautions = "نارسایی احتقانی قلب (خطر بدتر شدن نارسایی قلب پس از خنثی‌سازی اثر اینوتروپیک دیگوکسین)، نارسایی کلیوی",
                sideEffects = "الکترولیت‌ها: هیپوکالمی حاد ناشی از ورود مجدد پتاسیم به درون سلول‌ها پس از فعال شدن پمپ Na/K ATPase. قلبی عروقی: بدتر شدن ناگهانی نارسایی احتقانی قلب و کاهش کسر تخلیه بطنی، تسریع ضربان بطنی در بیماران با AF. آلرژیک: واکنش‌های حساسیتی، راش، تب، شوک آنافیلاکسی در افراد حساس به پروتئین گوسفند.",
                antidote = "خود دارو آنتی‌دوت دیگوکسین است",
                drugInteractions = "سطح اندازه‌گیری‌شده دیگوکسین در آزمایشگاه تا چند روز پس از تجویز DigiFab به دلیل تداخل کیت‌های آزمایشگاهی با کمپلکس آنتی‌بادی به طور کاذب بسیار بالا گزارش می‌شود و نباید مبنای تصمیم‌گیری درمانی قرار گیرد؛ در صورت نیاز به درمان مجدد با دیگوکسین باید تا دفع کامل آنتی‌بادی (حداقل چند روز) صبر کرد.",
                nursingConsiderations = "پادزهر حیات‌بخش در اورژانس مسمومیت‌ها؛ پایش مداوم و فشرده نوار قلب (ECG) و مانیتورینگ قلبی؛ کنترل مکرر سطح پتاسیم سرم هر 1 تا 2 ساعت پس از تزریق زیرا هیپوکالمی ناگهانی خطرناک است؛ پودر با آب مقطر حل شده و در نرمال سالین رقیق گردد و طی 30 دقیقه انفوزیون شود (در ایست قلبی بولوس مستقیم)؛ سرم‌های اندازه‌گیری دیگوکسین پس از تجویز دارو غیرقابل اعتماد هستند.",
                calculationMethod = "fixed",
                doseValue = 38.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 760.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 298. Docetaxel
            Drug(
                drugName = "دوکتاکسل",
                genericNameEn = "Docetaxel",
                tradeNames = "Taxotere/Docecad",
                pharmClass = "آلکالوئید سیتوتوکسیک نیمه‌صناعی تاکسان (تثبیت‌کننده میکروتوبول‌ها)",
                therapeuticClass = "داروی ضد نئوپلاسم و ضد تومور سایتوتوکسیک در شیمی‌درمانی انکولوژی",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "ویال تزریقی غلیظ 20 mg/mL و 80 mg/4 mL به همراه حلال اختصاصی جهت انفوزیون وریدی",
                indications = "سرطان پیشرفته یا متاستاتیک پستان؛ سرطان ریه سلول غیرکوچک (NSCLC) موضعاً پیشرفته یا متاستاتیک؛ سرطان پروستات متاستاتیک مقاوم به اخته‌سازی (همراه پردنیزون)؛ آدنوکارسینوم پیشرفته معده؛ سرطان سلول سنگفرشی سر و گردن.",
                adultDoseDisplay = "60 تا 100 mg/m2 به صورت انفوزیون وریدی یک‌ساعته هر 3 هفته یک بار بر اساس پروتکل درمانی و اندیکاسیون تومورال؛ پیش‌درمانی با دگزامتازون الزامی است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت شدید به دوکتاکسل یا پلی‌سوربات 80، نوتروپنی اولیه شدید (شمارش نوتروفیل کمتر از 1500/mm3)، اختلال عملکرد شدید کبد (بیلی‌روبین بالاتر از حد طبیعی یا ترانس‌آمینازهای بالای 1.5 برابر نرمال همراه آلکالن فسفاتاز)، بارداری و شیردهی.",
                precautions = "بیماری‌های قلبی عروقی، نوروپاتی محیطی، احتباس مایعات و ادم",
                sideEffects = "خونی (دوز محدودکننده): نوتروپنی شدید و عمیق، لکوپنی، تب نوتروپنیک، ترومبوسیتوپنی، آنمی. مایعات و ایمنی: سندرم احتباس شدید مایعات (Fluid Retention Syndrome با ادم محیطی ژنرالیزه، پلورال افیوژن، آسیت و افزایش وزن)، واکنش‌های ازدیاد حساسیت شدید حاد (افت فشار خون، برونکواسپاسم، راش). پوستی و ناخن: آلوپسی کامل، سندرم دست و پا، تغییر رنگ، هیپرپیگمانتاسیون و افتادن ناخن‌ها (اونیکولیز). عصبی: نوروپاتی حسی محیطی (پارستزی و بی‌حسی دست و پا). گوارش: موکوزیت دهانی، اسهال، تهوع و استفراغ.",
                antidote = "ندارد; فاکتور محرک کلنی گرانولوسیتی (G-CSF) در نوتروپنی شدید",
                drugInteractions = "مهارکننده‌های قوی CYP3A4 (کتوکونازول، ایتراکونازول، کلاریترومایسین، ریتوناویر) متابولیسم دوکتاکسل را مهار و سمیت آن را به شدت افزایش می‌دهند؛ سایر داروهای سرکوب‌کننده مغز استخوان سمیت خونی را تشدید می‌کنند.",
                nursingConsiderations = "داروی بسیار سمی انکولوژی؛ پیش‌درمانی با دگزامتازون خوراکی (8 mg دو بار در روز از یک روز قبل از انفوزیون به مدت 3 روز متوالی) جهت پیشگیری یا به حداقل رساندن سندرم احتباس مایعات و واکنش‌های حساسیتی شدید کاملاً الزامی است؛ بیمار طی دقایق ابتدایی انفوزیون از نظر علائم آنافیلاکسی، افت فشار خون و تنگی نفس به دقت مانیتور شود؛ پایش منظم آزمایش شمارش سلول‌های خونی (CBC) و آنزیم‌های کبدی؛ آموزش به بیمار در مورد گزارش هرگونه تب بالای 38 درجه، تنگی نفس یا تورم دست و پا.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 75.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 299. Doxepin Hydrochloride
            Drug(
                drugName = "دوکسپین هیدروکلراید",
                genericNameEn = "Doxepin Hydrochloride",
                tradeNames = "Adapin/Sinequan/Triadapin/Zonalon/Silenor",
                pharmClass = "داروی ضد افسردگی سه‌حلقه‌ای (TCA) مشتق دی‌بنزوکسپین با اثرات قوی آنتی‌هیستامینی و آرام‌بخش",
                therapeuticClass = "ضد افسردگی، ضد اضطراب، خواب‌آور در بی‌خوابی اولیه، ضد خارش موضعی در درماتیت آتوپیک",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول 10، 25، 50، 75، 100 و 150 mg؛ کرم موضعی 5%",
                indications = "درمان اختلال افسردگی اساسی (MDD) همراه با اضطراب شدید یا بی‌خوابی؛ درمان اختلالات خواب و بی‌خوابی ناشی از اشکال در تداوم خواب؛ درمان کمکی خارش‌های شدید اگزمایی و اگزمای مزمن.",
                adultDoseDisplay = "افسردگی و اضطراب خوراکی: شروع 25 تا 50 mg شب‌ها قبل از خواب، افزایش تدریجی تا دوز معمول 75 تا 150 mg در روز به صورت تک‌دوز شبانه یا منقسم؛ حداکثر 300 mg در روز در بیماران بستری؛ بی‌خوابی: 3 تا 6 mg شب‌ها. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه باریک درمان‌نشده، احتباس ادرار، دوره بهبودی حاد پس از انفارکتوس میوکارد (MI اخیر)، مصرف همزمان یا ظرف 14 روز از قطع مهارکننده‌های MAO، حساسیت مفرط به ترکیبات دی‌بنزوکسپین.",
                precautions = "بیماری‌های قلبی عروقی و آریتمی، سابقه تشنج، هایپرتروفی پروستات، نارسایی شدید کبدی، بیماران با خطر بالای خودکشی",
                sideEffects = "سیستم عصبی مرکزی: خواب‌آلودگی و سداسیون عمیق، خستگی، سرگیجه، سردرد، کاهش آستانه تشنج، گیجی در سالمندان، تشدید افکار خودکشی در آغاز درمان. آنتی‌کولینرژیک: خشکی شدید دهان، تاری دید، یبوست، احتباس حاد ادرار. قلبی عروقی: افت فشار خون وضعیتی، تاکی‌کاردی سینوسی، طولانی شدن فاصله QT و هدایت بطنی، آریتمی قلبی. متابولیک: افزایش اشتها و افزایش وزن بارز.",
                antidote = "سدیم بیکربنات وریدی در اوردوز و مسمومیت حاد قلبی جهت معکوس کردن مسمومیت کانال سدیم و رفع پهن‌شدگی QRS",
                drugInteractions = "مصرف همزمان با مهارکننده‌های MAO می‌تواند باعث سندرم سروتونین، تشنج و بحران فشار خون مرگبار شود؛ الکل و سایر داروهای تضعیف‌کننده CNS سداسیون و آپنه را به شدت افزایش می‌دهند؛ سایمتیدین سطح خونی دوکسپین را بالا می‌برد؛ داروهای سمپاتومیمتیک اثرات قلبی را تشدید می‌کنند.",
                nursingConsiderations = "جهت به حداقل رساندن خواب‌آلودگی روزانه دوز اصلی یا تک‌دوز ترجیحاً شب‌ها موقع خواب تجویز شود؛ پایش فشار خون نشسته و ایستاده و آموزش به بیمار جهت برخواستن آهسته برای جلوگیری از سرگیجه و سقوط؛ پایش دقیق نوار قلب (ECG) در دوزهای بالا؛ پایش تغییرات رفتاری و افکار خودکشی به ویژه در نوجوانان و جوانان؛ قطع مصرف پس از درمان طولانی باید به صورت تدریجی باشد تا از علائم ترک ممانعت به عمل آید.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 300. Doxorubicin HCl
            Drug(
                drugName = "دوکسوروبیسین",
                genericNameEn = "Doxorubicin HCl",
                tradeNames = "Adriamycin/Rubex/ADR",
                pharmClass = "آنتی‌بیوتیک سیتوتوکسیک آنتراسایکلین (اینترکاله‌کننده DNA و مهارکننده توپوایزومراز II)",
                therapeuticClass = "داروی ضد نئوپلاسم سایتوتوکسیک با طیف اثر گسترده، داروی شیمی‌درمانی سرطان",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "ویال تزریقی 10 mg و 50 mg پودر لیوفیلیزه یا محلول آماده قرمز رنگ",
                indications = "سرطان پستان، لنفوم‌های هوچکین و غیرهوچکین، لوسمی‌های حاد لنفوبلاستیک و میلوئیدی، سارکوم‌های استخوان و بافت نرم (اوستئوسارکوما)، سرطان تخمدان، سرطان ریه سلول کوچک، تومور ویلمز، نوروبلاستوما، سرطان مثانه و تیروئید.",
                adultDoseDisplay = "60 تا 75 mg/m2 به صورت تزریق یا انفوزیون وریدی کوتاه در یک روز هر 21 روز یک بار، یا 20 تا 30 mg/m2 روزانه برای 2 تا 3 روز متوالی هر 3 تا 4 هفته؛ حداکثر دوز تجمعی تمام طول عمر 450 تا 550 mg/m2 به دلیل خطر نارسایی احتقانی قلب غیرقابل برگشت. نیاز به تأیید پزشک.",
                contraindications = "سرکوب شدید و پایدار مغز استخوان، نارسایی شدید میوکارد و نارسایی احتقانی قلب، انفارکتوس حاد میوکارد اخیر، آریتمی‌های شدید، رسیدن به حداکثر دوز تجمعی مادام‌العمر آنتراسایکلین‌ها، بیماری شدید کبدی، حساسیت مفرط، بارداری.",
                precautions = "رادیوتراپی قبلی مدیاستن و قفسه سینه، مصرف همزمان داروهای کاردیوتوکسیک دیگر، نارسایی کبد (تعدیل دوز بر اساس بیلی‌روبین)، نقرس",
                sideEffects = "قلبی عروقی (بسیار حیاتی): کاردیومیوپاتی اتساعی کشنده و غیرقابل برگشت و CHF وابسته به دوز تجمعی، تغییرات حاد ECG، آریتمی‌های قلبی. بافتی موضعی: وزیکانت بسیار شدید؛ نشت دارو به بافت اطراف رگ باعث سوزش شدید، نکروز عمیق، زخم‌های مزمن و از دست رفتن عضو می‌شود. خونی: سرکوب شدید مغز استخوان با نوتروپنی و لکوپنی عمیق (افت سلولی در روز 10 تا 14)، ترومبوسیتوپنی و کم‌خونی. ادراری: قرمز شدن رنگ ادرار تا 48 ساعت پس از تزریق (بی‌خطر). گوارش: موکوزیت و استوماتیت شدید، تهوع و استفراغ بارز. پوستی: ریزش کامل موها (آلوپسی)، تیره شدن بستر ناخن‌ها.",
                antidote = "دکسرازوکسان (Dexrazoxane) به عنوان محافظت‌کننده قلبی و آنتی‌دوت اختصاصی نشت خارج عروقی آنتراسایکلین‌ها؛ کمپرس سرد در نشت عروقی",
                drugInteractions = "تراستوزوماب، پاکلی‌تاکسل و سایر داروهای کاردیوتوکسیک خطر نارسایی شدید قلب را چند برابر می‌کنند؛ سیکلوفسفاماید سمیت قلبی را تشدید می‌کند؛ وراپامیل غلظت دوکسوروبیسین را بالا می‌برد؛ واکسن‌های زنده اکیداً ممنوع است.",
                nursingConsiderations = "داروی با سمیت بالا و وزیکانت فوق‌العاده قوی؛ انفوزیون ترجیحاً از طریق خط ورید مرکزی (CV-Line) یا خط وریدی مطمئن با جریان آزاد سرم و کنترل دائم بازگشت خون انجام شود؛ در صورت کوچک‌ترین احساس سوزش یا درد در موضع، انفوزیون فوراً قطع شود؛ ارزیابی دقیق کسر جهشی بطن چپ (LVEF) با اکوکاردیوگرافی یا MUGA اسکن قبل از شروع و به طور دوره‌ای؛ ثبت مداوم دوزهای تجمعی در پرونده بیمار جهت جلوگیری از عبور از سقف 550 mg/m2؛ اطلاع به بیمار که تغییر رنگ ادرار به قرمز ناشی از رنگ طبیعی داروست و خونریزی نیست.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 60.0,
                concentrationMgMl = 2.0,
                maxSafeDose = 75.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 301. Doxycycline
            Drug(
                drugName = "داکسی‌سیکلین",
                genericNameEn = "Doxycycline",
                tradeNames = "Doryx/Vibramycin/Vibra-Tabs/Monodox",
                pharmClass = "آنتی‌بیوتیک تتراسایکلین نیمه‌صناعی طولانی‌اثر و بسیار محلول در چربی",
                therapeuticClass = "آنتی‌بیوتیک وسیع‌الطیف، ضد باکتری‌های درون‌سلولی، ریکتزیا، کلامیدیا و مایکوپلاسما",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کپسول و قرص 50 mg و 100 mg؛ سوسپانسیون خوراکی 25 mg/5 mL؛ ویال تزریقی 100 mg",
                indications = "عفونت‌های کلامیدیایی ادراری تناسلی (اورتریت، سرویسیت، لنفوگرانولوم ونروم)؛ بیماری‌های ریکتزیایی (تیفوس، تب لکه‌دار کوه‌های راکی)؛ پنومونی ناشی از مایکوپلاسما و کلامیدیا؛ تشدید حاد برونشیت مزمن؛ آکنه ولگاریس التهابی متوسط تا شدید؛ پیشگیری و درمان مراحل اولیه بیماری لایم (Lyme disease)؛ پیشگیری از مالاریای مقاوم به کلروکین؛ درمان جایگزین در سیفلیس و سیاه زخم (Anthrax).",
                adultDoseDisplay = "روز اول 100 mg هر 12 ساعت (200 mg در روز)، سپس دوز نگهدارنده 100 mg یک بار در روز (یا 100 mg هر 12 ساعت در عفونت‌های شدید) خوراکی یا انفوزیون آهسته وریدی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به تتراسایکلین‌ها، زنان باردار (به ویژه نیمه دوم بارداری) و مادران شیرده، کودکان زیر 8 سال به دلیل خطر رسوب در دندان‌ها و استخوان‌ها، هیپوپلازی مینا و تغییر رنگ دائمی زرد تا قهوه‌ای دندان‌ها.",
                precautions = "نارسایی کبدی، سابقه ازوفاژیت و اولسر مری، میاستنی گراویس",
                sideEffects = "گوارش: اولسر و ازوفاژیت شدید مری (در صورت بلعیدن بدون آب کافی یا خوابیدن بلافاصله پس از مصرف)، تهوع، استفراغ، اسهال، انتروکولیت ناشی از کلستریدیوم دیفیسیل. پوستی: واکنش‌های شدید حساسیت به نور (Phototoxicity با سوختگی شدید در آفتاب)، راش. سیستم عصبی: افزایش فشار خون داخل جمجمه‌ای خوش‌خیم (Pseudotumor Cerebri با سردرد و تاری دید). خونی: نوتروپنی، ترومبوسیتوپنی و آنمی همولیتیک نادر.",
                antidote = "ندارد",
                drugInteractions = "آنتی‌اسیدهای حاوی آلومینیوم، منیزیم، کلسیم، مکمل‌های آهن و بیسموت جذب گوارشی داکسی‌سیکلین را به شدت مهار می‌کنند (حداقل 2 تا 3 ساعت فاصله رعایت شود)؛ باربیتورات‌ها، کاربامازپین و فنی‌توئین نیمه‌عمر آن را کاهش می‌دهند؛ اثر وارفارین را تقویت می‌کند؛ اثر داروهای ضد بارداری خوراکی (OCP) ممکن است کاهش یابد.",
                nursingConsiderations = "برای پیشگیری قطعی از زخم و آسیب شدید مخاط مری، دارو باید با یک لیوان کامل آب (حداقل 240 mL) در وضعیت کاملاً نشسته یا ایستاده مصرف شود و بیمار حداقل تا 30 دقیقه پس از مصرف دراز نکشد؛ بر خلاف سایر تتراسایکلین‌ها داکسی‌سیکلین همراه با غذا یا شیر نیز قابل مصرف است و جذب آن کمتر مختل می‌شود؛ آموزش به بیمار جهت استفاده از ضدآفتاب و پرهیز از قرار گرفتن در معرض تابش مستقیم نور خورشید؛ پایش آزمایشات عملکرد کبد در دوره‌های طولانی درمان.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 302. Droperidol
            Drug(
                drugName = "دروپریدول",
                genericNameEn = "Droperidol",
                tradeNames = "Inapsine/Droleptan",
                pharmClass = "آرام‌بخش قوی مشتق بوتیروفنون، مهارکننده قوی گیرنده‌های دوپامینی D2 مرکزی",
                therapeuticClass = "آرام‌بخش پیش‌بیهوشی و جراحی، ضد تهوع و استفراغ بعد از عمل (PONV)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 2.5 mg/mL (و 5 mg/2 mL)",
                indications = "پیشگیری و درمان تهوع و استفراغ بعد از عمل جراحی (PONV)؛ آرام‌بخشی و القای سداسیون در اقدامات تشخیصی و مداخله‌ای؛ پیش‌بیهوشی؛ کنترل بی‌قراری‌های حاد سایکوتیک در اورژانس.",
                adultDoseDisplay = "ضد تهوع بعد از عمل: 0.625 تا 1.25 mg وریدی یا عضلانی در پایان بیهوشی یا جراحی؛ آرام‌بخشی قبل عمل: 2.5 تا 5 mg عضلانی؛ به دلیل خطر آریتمی قلبی مانیتورینگ ECG الزامی است. نیاز به تأیید پزشک.",
                contraindications = "طولانی بودن شناخته‌شده یا مشکوک فاصله QT در نوار قلب (QTc بالای 440 میلی‌ثانیه در مردان یا 450 میلی‌ثانیه در زنان)، حساسیت مفرط به بوتیروفنون‌ها، بیماری پارکینسون، افت شدید فشار خون، کما ناشی از مضعف‌های CNS.",
                precautions = "سالمندان، مصرف همزمان داروهای طولانی‌کننده QT، نارسایی احتقانی قلب، برادی‌کاردی، اختلالات الکترولیتی (هیپوکالمی یا هیپومنیزیمی)، الکلیسم",
                sideEffects = "قلبی عروقی (هشدار جعبه سیاه FDA): طولانی شدن شدید فاصله QT، دیس‌ریتمی‌های بطنی کشنده شامل تورساد دی پوینت (Torsades de pointes)، ایست قلبی، افت شدید فشار خون ناشی از بلوک آلفا و تاکی‌کاردی رفلکسی. سیستم عصبی: عوارض خارج هرمی حاد (EPS) شامل واکنش‌های دیستونیک حاد، اکاتیزیا (بی‌قراری حرکتی طاقت‌فرسا)، پارکینسونیسم دارویی، سرگیجه، دیسفوریا (احساس ناخوشی روانی)، سندرم بدخیم نورولپتیک (NMS).",
                antidote = "دیفن‌هیدرامین یا بی‌پریدین تزریقی جهت درمان عوارض خارج هرمی و دیستونی؛ سولفات منیزیم وریدی در تورساد دی پوینت",
                drugInteractions = "مصرف همزمان با داروهای طولانی‌کننده فاصله QT (آمیودارون، متادون، اندانسترون، آنتی‌سایکوتیک‌ها، آنتی‌بیوتیک‌های کینولونی و ماکرولیدی) خطر ایست قلبی را به شدت بالا می‌برد؛ داروهای مضعف CNS اثر خواب‌آلودگی و تضعیف تنفسی را تشدید می‌کنند؛ ناسازگاری فیزیکی با فوروزماید، هپارین، پنتوباربیتال و باربیتورات‌ها در یک سرنگ.",
                nursingConsiderations = "داروی دارای هشدار جعبه سیاه در خصوص آریتمی‌های کشنده قلبی؛ نوار قلب (ECG) قبل از تزریق جهت ارزیابی فاصله QTc الزامی است و بیمار باید تا 2 تا 3 ساعت پس از تزریق تحت مانیتورینگ قلبی بماند؛ الکترولیت‌های پتاسیم و منیزیم سرم قبل از تجویز چک و اصلاح شوند؛ داروی تزریقی برای جلوگیری از افت فشار خون وضعیتی به صورت آهسته تزریق گردد؛ آمپول دیفن‌هیدرامین یا بی‌پریدین جهت درمان فوری واکنش‌های دیستونی حاد در دسترس باشد.",
                calculationMethod = "fixed",
                doseValue = 1.25,
                concentrationMgMl = 2.5,
                maxSafeDose = 2.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 303. Compound Droperidol
            Drug(
                drugName = "دروپریدول کامپاند",
                genericNameEn = "Compound Droperidol",
                tradeNames = "Innovar",
                pharmClass = "ترکیب آرام‌بخش بوتیروفنون (دروپریدول) و ضد درد اپیوئیدی قوی (فنتانیل سیترات)",
                therapeuticClass = "داروی ایجاد نورولپت‌آنالژزی (Neuroleptanalgesia)، پیش‌بیهوشی و کمکی بیهوشی عمومی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "آمپول تزریقی 2 mL و 5 mL (هر میلی‌لیتر حاوی 2.5 mg دروپریدول + 0.05 mg فنتانیل)",
                indications = "ایجاد وضعیت نورولپت‌آنالژزی (آرامش عمیق، بی‌تفاوتی روانی و بی‌دردی شدید بدون بیهوشی کامل) در جراحی‌ها و اقدامات تشخیصی مداخله‌ای؛ پیش‌داروی بیهوشی؛ درمان کمکی جهت القا و حفظ بیهوشی عمومی یا منطقه‌ای.",
                adultDoseDisplay = "پیش‌بیهوشی: 0.5 تا 2 mL عضلانی 45 تا 60 دقیقه قبل از عمل؛ القای بیهوشی: 1 mL به ازای هر 10 تا 12 کیلوگرم وزن بدن به صورت انفوزیون آهسته وریدی همراه اکسیژن و تنفس کمکی. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط شناخته‌شده به فنتانیل یا دروپریدول، میاستنی گراویس، مصرف مهارکننده‌های MAO ظرف 14 روز اخیر، فواصل QT طولانی، عدم دسترسی به تجهیزات احیا و لوله‌گذاری تراشه.",
                precautions = "بیماری‌های مزمن انسدادی ریه (خطر آپنه شدید)، سالمندان، نارسایی کبدی یا کلیوی، آسیب‌های تروماتیک سر و افزایش ICP",
                sideEffects = "تنفسی (بسیار خطرناک): تضعیف شدید تنفسی، آپنه، لارنگواسپاسم، سفتی عضلات جدار قفسه سینه و قفسه سینه چوبی (Wooden Chest Syndrome) ناشی از فنتانیل. قلبی عروقی: آریتمی‌های بطنی، طولانی شدن QT، برادی‌کاردی و افت شدید فشار خون. سیستم عصبی: واکنش‌های خارج هرمی و اکاتیزیا ناشی از دروپریدول، توهم و هذیان بعد از عمل، گیجی.",
                antidote = "نالوکسان جهت معکوس کردن اثرات اوپیوئیدی و تضعیف تنفسی؛ شل‌کننده‌های عضلانی در قفسه سینه چوبی؛ دیفن‌هیدرامین برای دیستونی",
                drugInteractions = "مصرف همزمان با آرام‌بخش‌ها، باربیتورات‌ها و بیهوش‌کننده‌ها تضعیف تنفس و کما را تسریع می‌کند؛ داروهای آریتمی‌زا سمیت قلبی دروپریدول را تشدید می‌نمایند.",
                nursingConsiderations = "داروی فوق‌العاده پرخطر اتاق عمل؛ فقط توسط متخصصین بیهوشی و در محیط‌های مجهز به وسایل تهویه مکانیکی، اکسیژن و ساکشن تزریق شود؛ پایش پیوسته اشباع اکسیژن (SpO2)، نبض، فشار خون و ریتم قلبی؛ آمادگی کامل جهت درمان احتمالی ریجیدیتی عضلات تنفسی با نالوکسان و داروهای مسدودکننده عصبی-عضلانی؛ تغییر پوزیشن بیمار پس از جراحی با احتیاط فراوان انجام گیرد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 2.5,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 304. Drotrecogin alfa (Activated)
            Drug(
                drugName = "دروترکوگین آلفا",
                genericNameEn = "Drotrecogin alfa (Activated)",
                tradeNames = "Xigris",
                pharmClass = "پروتئین C فعال‌شده نوترکیب انسانی (rhAPC)، داروی مهارکننده ترومبین با خواص ضد ترومبوز، پروفیبرینولیتیک و ضد التهاب",
                therapeuticClass = "داروی کمکی در درمان سپسیس شدید همراه با اختلال عملکرد چند ارگان و خطر مرگ بالا",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "ویال پودر لیوفیلیزه تزریقی 5 mg و 20 mg جهت انفوزیون وریدی",
                indications = "کاهش مورتالیتی در بیماران بزرگسال مبتلا به سپسیس شدید با شوک سپتیک و نارسایی حاد چند ارگان با نمره آپاچی (APACHE II) مساوی یا بالاتر از 25.",
                adultDoseDisplay = "24 mcg/kg/ساعت به صورت انفوزیون مداوم وریدی پیوسته به مدت دقیق 96 ساعت متوالی. نیاز به تأیید پزشک.",
                contraindications = "خونریزی داخلی فعال، سکته مغزی هموراژیک ظرف 3 ماه اخیر، جراحی مغز یا نخاع یا تروما به سر ظرف 2 ماه اخیر، وجود تومور یا بدخیمی داخل جمجمه‌ای یا آنوریسم عروق مغزی، حضور کاتتر اپیدورال فعال، ترومبوسیتوپنی شدید (پلاکت زیر 30,000)، تمایل شدید به خونریزی مادرزادی.",
                precautions = "مصرف همزمان با هپارین یا ضد انعقادها، INR بالاتر از 3.0، جراحی بزرگ ظرف 12 ساعت اخیر، بیماری فعال زخم پپتیک",
                sideEffects = "سیستم خونی و انعقادی (بسیار خطرناک و شایع‌ترین): خونریزی‌های شدید ماژور تهدیدکننده حیات شامل خونریزی داخل جمجمه‌ای (ICH)، خونریزی دستگاه گوارش، هماتوم خلف صفاق، خونریزی محل جراحی یا کاتترهای وریدی.",
                antidote = "ندارد؛ قطع فوری انفوزیون و در صورت لزوم تجویز پلاکت، پلاسمای تازه منجمد (FFP) و فاکتورهای انعقادی",
                drugInteractions = "مصرف همزمان با ضد انعقادها (هپارین، انوکساپارین، وارفارین) و داروهای ضد پلاکت (آسپرین، کلوپیدوگرل) و ترومبولیتیک‌ها خطر خونریزی‌های مرگبار را به شدت افزایش می‌دهد.",
                nursingConsiderations = "داروی بسیار پرخطر ICU؛ ارزیابی دقیق و مداوم بیمار از نظر هرگونه شواهد خونریزی پنهان یا آشکار، افت ناگهانی هموگلوبین یا فشار خون، هماچوری، تغییر در سطح هوشیاری و خونریزی از محل کاتترها؛ در صورت انجام اعمال تهاجمی یا جراحی اورژانس، انفوزیون باید حداقل 2 ساعت قبل قطع شود و پس از برقراری هموستاز کامل مجدداً شروع گردد؛ محلول نباید تکان داده شود؛ ویال حل‌شده بلافاصله در نرمال سالین رقیق گردد.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.024,
                concentrationMgMl = 0.2,
                maxSafeDose = 0.024,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 305. Dydrogesterone
            Drug(
                drugName = "دیدروژسترون",
                genericNameEn = "Dydrogesterone",
                tradeNames = "Duphaston",
                pharmClass = "پروژستین صناعی استروئیدی صناعی آنالوگ رتروپروژسترون",
                therapeuticClass = "هورمون درمانی جایگزین پروژسترونی، تنظیم‌کننده چرخه قاعدگی و نگهدارنده بارداری",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص 10 mg",
                indications = "درمان آمنوره ثانویه، دیسمنوره شدید، سندرم پیش از قاعدگی (PMS)، اندومتریوزیس، خونریزی‌های فونکسیونل و غیرطبیعی رحم (DUB)، پیشگیری از سقط عادتی یا سقط مکرر به علت نارسایی فاز لوتئال، درمان کمکی جایگزینی هورمونی (HRT) همراه با استروژن جهت محافظت از اندومتر رحم.",
                adultDoseDisplay = "دیسمنوره: 10 mg دو بار در روز از روز 5 تا 25 سیکل قاعدگی؛ اندومتریوز: 10 mg دو تا سه بار در روز از روز 5 تا 25 سیکل یا مداوم؛ تنظیم سیکل و DUB: 10 mg دو بار در روز در نیمه دوم سیکل (روز 11 تا 25). نیاز به تأیید پزشک.",
                contraindications = "خونریزی واژینال با علت تشخیص‌داده‌نشده، سرطان پستان یا تومورهای وابسته به پروژسترون، ترومبوآمبولی وریدی فعال یا سابقه آن، سقط جنین فراموش‌شده یا ناقص، اختلال شدید کبدی، حساسیت مفرط.",
                precautions = "آسم، دیابت قندی، میگرن، اختلال عملکرد قلب یا کلیه، سابقه افسردگی، صرع",
                sideEffects = "سیستم تناسلی: خونریزی‌های لکه‌بینی نامنظم بین دوره‌ای (Breakthrough Bleeding)، درد و حساسیت پستان‌ها، تغییر تمایلات جنسی، ترشحات واژینال. سیستم عصبی: سردرد، میگرن، سرگیجه، افسردگی و نوسانات خلقی. عمومی/متابولیک: تهوع، نفخ، احتباس مایعات و ادم، افزایش وزن، آکنه و کهیر.",
                antidote = "ندارد",
                drugInteractions = "القاکننده‌های آنزیمی CYP3A4 مانند فنوباربیتال، فنی‌توئین، کاربامازپین و ریفامپین متابولیسم دیدروژسترون را تسریع کرده و اثربخشی آن را کاهش می‌دهند.",
                nursingConsiderations = "دارو باید بر اساس تقویم دقیق سیکل قاعدگی و طبق روزهای مشخص‌شده توسط پزشک مصرف شود؛ در صورت بروز خونریزی لکه‌بینی شدید با پزشک مشورت گردد؛ در بیماران مبتلا به دیابت قند خون به دقت پایش شود زیرا پروژستین‌ها ممکن است مقاومت به انسولین ایجاد کنند؛ به بیمار آموزش انجام معاینات منظم دوره‌ای پستان داده شود؛ در صورت مشکوک شدن به ترومبوآمبولی یا تنگی نفس ناگهانی دارو فوراً قطع شود.",
                calculationMethod = "fixed",
                doseValue = 10.0,
                concentrationMgMl = null,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 306. Echothiophate Iodide
            Drug(
                drugName = "اکوتیوفات یدیدا",
                genericNameEn = "Echothiophate Iodide",
                tradeNames = "Phospholine Iodide",
                pharmClass = "مهارکننده ارگانوفسفره غیرقابل برگشت و بسیار طولانی‌اثر آنزیم کولین‌استراز (آلکالوئید ممانعت‌کننده کولین‌استراز چشمی)",
                therapeuticClass = "تنگ‌کننده بسیار قوی مردمک چشم (میوتیک)، داروی ضد گلوکوم زاویه باز پیشرفته، درمان کمکی استرابیسم تطابقی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پودر استریل جهت تهیه قطره چشمی 0.03%، 0.06%، 0.125% و 0.25% همراه با حلال",
                indications = "درمان گلوکوم زاویه باز مزمن و گلوکوم آفاکیک مقاوم به سایر داروها؛ تشخیص و درمان انحراف لوچی چشم تطابقی همگرا (Accommodative Esotropia).",
                adultDoseDisplay = "1 قطره در چشم مبتلا یک بار در روز هنگام خواب یا حداکثر دو بار در روز (صبح و شب)؛ پایین‌ترین غلظت موثر باید استفاده شود. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه بسته حاد، التهاب فعال داخل چشمی (یووئیت قدامی، ایریت)، برادی‌کاردی شدید، آسم فعال کنترل‌نشده، حساسیت مفرط به ترکیبات ید یا ارگانوفسفره‌ها.",
                precautions = "سابقه کندگی شبکیه (Retinal Detachment)، زخم پپتیک معده، صرع، هیپوتانسیون، پارکینسونیسم، بیمارانی که در معرض حشره‌کش‌های ارگانوفسفره هستند",
                sideEffects = "چشمی موضعی: اسپاسم شدید تطابقی (Ciliary Spasm) با سردرد فرونتال، درد ابرو و تاری دید، نزدیک‌بینی القاشده، میوز شدید، افزایش خطر کندگی شبکیه، تشکیل و تسریع آب مروارید ساب‌کپسولار قدامی در مصرف طولانی، کیست‌های لبه عنبیه. سیستمیک (جذب سیستمیک مهارکننده کولین‌استراز): اسهال، کرامپ‌های شدید شکمی، ترشح بیش از حد بزاق، تعریق، تهوع، برادی‌کاردی و تنگی نفس.",
                antidote = "آتروپین سولفات چشمی و سیستمیک و در مسمومیت سیستمیک پرالیدوکسیم (Pralidoxime)",
                drugInteractions = "همراهی با سوکسینیل‌کولین در بیهوشی عمومی باعث فلج طولانی تنفسی، آپنه و کلاپس قلبی عروقی می‌شود (قطره باید حداقل 2 تا 4 هفته قبل از جراحی با بیهوشی عمومی قطع شود)؛ سایر قطره‌های کولینرژیک اثرات سمی را تشدید می‌کنند.",
                nursingConsiderations = "داروی ارگانوفسفره پرقدرت چشمی؛ پس از تهیه محلول در یخچال نگهداری شود و پایداری آن رعایت گردد؛ هنگام چکاندن قطره گوشه داخلی چشم (کیسه اشکی) به مدت 1 تا 2 دقیقه محکم فشرده شود تا از ورود دارو به مجرای اشکی و جذب سیستمیک کولینرژیک پیشگیری گردد؛ به دلیل تاری دید شدید و اختلال دید در تاریکی ناشی از میوز از رانندگی در شب اکیداً خودداری شود؛ در صورت بروز اسهال یا ضعف عضلانی مصرف دارو فوراً قطع شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.25,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 307. Edetate Calcium Disodium (Calcium Edta)
            Drug(
                drugName = "کلسیم دی‌سدیم ادتات",
                genericNameEn = "Edetate Calcium Disodium (Calcium Edta)",
                tradeNames = "Calcium Disodium Versenate/Calcium EDTA",
                pharmClass = "عامل شلاته‌کننده اختصاصی فلزات سنگین دو و سه‌ظرفیتی (ترکیب کلسیم با اتیلن دی‌آمین تترا استیک اسید)",
                therapeuticClass = "آنتی‌دوت و درمان مسمومیت حاد و مزمن با سرب و آنسفالوپاتی ناشی از سرب",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 1000 mg/5 mL (200 mg/mL)",
                indications = "درمان مسمومیت حاد یا مزمن با سرب (Lead Poisoning)؛ درمان آنسفالوپاتی ناشی از سرب همراه با دیمرکاپرول (BAL)؛ مسمومیت با سایر فلزات سنگین رادیواکتیو مانند پلوتونیوم و روی.",
                adultDoseDisplay = "1000 mg/m2 روزانه به صورت انفوزیون مداوم وریدی آهسته در 250 تا 500 mL دکستروز 5% یا نرمال سالین طی 8 تا 12 ساعت به مدت 5 روز متوالی؛ در آنسفالوپاتی حاد سرب همراه با تزریق عضلانی دیمرکاپرول مصرف شود؛ پس از یک دوره 5 روزه حداقل 2 تا 4 روز استراحت الزامی است. نیاز به تأیید پزشک.",
                contraindications = "آنوری، نارسایی حاد کلیوی شدید، بیماری فعال و شدید توبولار کلیه، حساسیت مفرط شناخته‌شده به EDTA.",
                precautions = "اختلال عملکرد خفیف کلیوی، دهیدراتاسیون (خطر رسوب در توبول‌های کلیه و نکروز حاد لوله‌ای)، نارسایی احتقانی قلب",
                sideEffects = "کلیوی (مهم‌ترین و محدودکننده دوز): سمیت حاد توبولار کلیوی، نکروز حاد لوله‌ای (ATN)، پروتئینوری، هماچوری مکرر، اولیگوری و افزایش BUN و کراتینین. عمومی: تب بالا، سردرد شدید، خستگی، لرز، میالژی و آرترالژی. قلبی عروقی: افت فشار خون در انفوزیون سریع، آریتمی و تغییرات ECG. خونی: سرکوب گذرا و برگشت‌پذیر مغز استخوان، لکوپنی.",
                antidote = "ندارد; هیدراتاسیون فراوان و دیالیز در نارسایی حاد کلیه",
                drugInteractions = "تزریق همزمان در یک لاین با نمک‌های سایر فلزات سنگین و محلول‌های حاوی کلسیم یا سایر کاتیون‌ها نامناسب است؛ با انسولین زینک تداخل دارد.",
                nursingConsiderations = "شلاتور اختصاصی سرب؛ در مسمومیت‌های حاد با آنسفالوپاتی ابتدا باید جریان ادرار با تجویز مایعات وریدی برقرار شود (برقراری حداقل برون‌ده ادراری پیش‌شرط شروع است)؛ دارو نباید به صورت بولوس و سریع تزریق شود زیرا خطر شوک و آسیب شدید توبولار کلیه دارد؛ آزمایش‌های ادرار روزانه از نظر پروتئین و سیلندر و پایش روزانه کراتینین و BUN؛ مایعات کافی جهت تسهیل دفع کلیوی شلات سرب تجویز شود؛ تزریق عضلانی با اضافه کردن لیدوکائین جهت کاهش درد شدید انجام شود.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 1000.0,
                concentrationMgMl = 200.0,
                maxSafeDose = 1500.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 308. Dicobalt Edetate
            Drug(
                drugName = "دتات کلسیم-کبالت",
                genericNameEn = "Dicobalt Edetate",
                tradeNames = "Kelocyanor",
                pharmClass = "عامل کی‌لیتور کمپلکس کبالت خنثی‌کننده یون‌های سیانید",
                therapeuticClass = "پادزهر و آنتی‌دوت اورژانس مسمومیت حاد کشنده با سیانور (Cyanide Antidote)",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 300 mg/20 mL (15 mg/mL)",
                indications = "درمان فوری و اختصاصی مسمومیت حاد تأیید‌شده و تهدیدکننده حیات با گاز هیدروژن سیانید یا نمک‌های سیانور.",
                adultDoseDisplay = "300 mg (یک آمپول 20 mL) به صورت تزریق وریدی طی حداقل یک دقیقه، بلافاصله به دنبال آن 50 mL گلوکز 50% تزریق شود؛ در صورت عدم پاسخ بالینی کافی می‌توان دوز دوم 300 mg را تکرار کرد. نیاز به تأیید پزشک.",
                contraindications = "در شرایطی که مسمومیت با سیانور قطعی نیست یا مسمومیت خفیف است به هیچ وجه نباید تجویز شود (خود کبالت در غیاب سیانور سمیت شدیدی دارد).",
                precautions = "بیماری‌های قلبی عروقی، آسم، ادم ریوی، عدم وجود تشخیص قطعی مسمومیت با سیانید",
                sideEffects = "قلبی عروقی/تنفسی (بسیار خطرناک به ویژه در غیاب سیانور): کلاپس شدید عروقی و هیپوتانسیون حاد، آریتمی‌های بطنی مرگبار، ادم حاد ریه، درد قفسه سینه. آلرژیک: واکنش‌های شدید آنافیلاکتوئید، ادم صورت و حنجره، برافروختگی شدید، کهیر. گوارش: تهوع و استفراغ شدید.",
                antidote = "سدیم کلسیم ادتات (EDTA) در صورت سمیت شدید ناشی از کبالت اضافی",
                drugInteractions = "تجویز سریع گلوکز هیپرتونیک (دکستروز 50%) بلافاصله پس از تزریق جهت کاهش سمیت کبالت ضروری است.",
                nursingConsiderations = "آنتی‌دوت بسیار سمّی که صرفاً در مسمومیت‌های قطعی و اثبات‌شده سیانور در بیماران در حال اغما یا شوک شدید کاربرد دارد؛ بیمار باید تحت مانیتورینگ مداوم نوار قلب و فشار خون باشد؛ تزریق دکستروز 50% بلافاصله بعد از آمپول جهت کاهش سمیت کبالت انجام شود؛ اکسیژن 100% همراه با لوله‌گذاری و تهویه مکانیکی همزمان برقرار گردد؛ آمپول اپی‌نفرین و هیدروکورتیزون بر بالین بیمار آماده باشد.",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = 15.0,
                maxSafeDose = 600.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 309. Edetate Disodium (EDTA)
            Drug(
                drugName = "دی‌ادتات سدیم",
                genericNameEn = "Edetate Disodium (EDTA)",
                tradeNames = "Endrate/Disotate",
                pharmClass = "عامل شلاتور اختصاصی کلسیم دوظرفیتی خون (Disodium EDTA)",
                therapeuticClass = "کاهنده اورژانسی سطح کلسیم خون، آنتی‌دوت آریتمی‌های بطنی ناشی از دیگوکسین",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "آمپول تزریقی 150 mg/mL (ویال 20 mL)",
                indications = "درمان اورژانسی هیپرکلسمی شدید علامت‌دار تهدیدکننده حیات؛ درمان تاکی‌آریتمی‌های بطنی شدید ناشی از مسمومیت با دیگوکسین.",
                adultDoseDisplay = "50 mg/kg/روز (حداکثر 3000 mg در روز) در 500 mL دکستروز 5% یا نرمال سالین به صورت انفوزیون وریدی بسیار آهسته طی حداقل 3 تا 4 ساعت؛ انفوزیون سریع به شدت ممنوع است. نیاز به تأیید پزشک.",
                contraindications = "آنوری یا نارسایی شدید کلیه، هیپوکلسمی یا مشکوک بودن به آن، سابقه تشنج کنترل‌نشده، بیماری فعال سل، حساسیت مفرط.",
                precautions = "نارسایی احتقانی قلب (خطر اضافه‌بار سدیم و مایعات)، هیپوکالمی، سالمندان",
                sideEffects = "الکترولیتی (بسیار خطرناک): افت ناگهانی و شدید کلسیم سرم (هیپوکلسمی حاد)، تتانی، تشنج‌های صرعی مکرر، آریتمی‌های قلبی، کما و ایست قلبی تنفسی. کلیوی: آسیب حاد توبولار کلیه و نکروز لوله‌ای. عضلانی/عصبی: پارستزی دور دهان و سر انگشتان، اسپاسم کارپوپدال، ضعف شدید عضلانی. عروقی: ترومبوفلبیت و درد شدید در طول مسیر ورید ناشی از تزریق.",
                antidote = "کلسیم گلوکونات وریدی 10% در صورت بروز تتانی حاد و هیپوکلسمی ناشی از اوردوز",
                drugInteractions = "مصرف همزمان با گلیکوزیدهای قلبی (دیگوکسین) اثر اینوتروپیک دیگوکسین را خنثی می‌کند اما در درمان آریتمی ناشی از سمیت آن به کار می‌رود؛ با انسولین زینک تداخل دارد.",
                nursingConsiderations = "داروی بسیار خطرناک با خطر مرگ در صورت تزریق سریع؛ انفوزیون باید منحصراً به صورت رقیق‌شده در سرم و طی 3 تا 4 ساعت با پمپ انفوزیون انجام شود؛ اندازه‌گیری مکرر سطح کلسیم سرم حین انفوزیون؛ مانیتورینگ قلبی مداوم؛ آمپول کلسیم گلوکونات 10% آماده بر بالین بیمار باشد تا در صورت بروز علائم هیپوکلسمی و تتانی فوراً تزریق شود؛ پایش برون‌ده ادراری و عملکرد کلیه.",
                calculationMethod = "weight_mg_kg",
                doseValue = 50.0,
                concentrationMgMl = 150.0,
                maxSafeDose = 50.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 310. Sodium Edetate Ophthalmic
            Drug(
                drugName = "ادتات سدیم چشمی",
                genericNameEn = "Sodium Edetate Ophthalmic",
                tradeNames = "Disodium EDTA Ophthalmic",
                pharmClass = "شلاته‌کننده موضعی املاح کلسیم",
                therapeuticClass = "شفاف‌کننده قرنیه، درمان کمکی رسوب کلسیم در قرنیه و سوختگی‌های چشمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل 0.35% تا 1.5%",
                indications = "درمان کمکی کراتوپاتی نواری (Band Keratopathy) و کدورت قرنیه ناشی از رسوب سطحی املاح کلسیم در غشای بومن؛ درمان کمکی سوختگی‌های شیمیایی چشم با آهک و ترکیبات سوزاننده کلسیم.",
                adultDoseDisplay = "شستشو یا دبریدمان سطحی قرنیه پس از برداشتن اپی‌تلیوم سطحی توسط چشم‌پزشک با محلول 1% تا 1.5% به مدت 10 تا 15 دقیقه. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات EDTA، سوراخ‌شدگی یا نازکی شدید قرنیه",
                precautions = "عفونت‌های فعال قرنیه",
                sideEffects = "تحریک موضعی، سوزش و اشک‌ریزش شدید، اریتم ملتحمه، درد چشمی گذرا.",
                antidote = "شستشوی فراوان چشم با سرم نمکی استریل (نرمال سالین)",
                drugInteractions = "ممکن است اثرات ضد باکتریایی نگهدارنده‌های جیوه‌ای موجود در سایر قطره‌ها را کاهش دهد.",
                nursingConsiderations = "معمولاً تحت بی‌حسی موضعی توسط چشم‌پزشک در اتاق عمل یا کلینیک استفاده می‌شود؛ پس از خاتمه دبریدمان، چشم کاملاً با نرمال سالین شستشو داده شود؛ استفاده از لنز پانسمان و قطره آنتی‌بیوتیک طبق دستور پزشک جهت تسریع بازسازی اپی‌تلیوم قرنیه.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 10.0,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 311. Ferrous Glycine Sulfate - Folic Acid
            Drug(
                drugName = "فروس سولفات گلیسین - فولیک اسید",
                genericNameEn = "Ferrous Glycine Sulfate - Folic Acid",
                tradeNames = "Cofol-Ferfol-Ferfolice",
                pharmClass = "مکمل آهن و اسید فولیک",
                therapeuticClass = "هماتینیک",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "کپسول",
                indications = "پیشگیری از فقر آهن و کمبود اسید فولیک",
                adultDoseDisplay = "مصرف خوراکی به‌صورت روزانه؛ کتاب برای پیشگیری از فقر آهن و کمبود اسید فولیک یک رژیم روزانه را ذکر کرده است. نیاز به تأیید پزشک.",
                contraindications = "هموسیدروز، هموکروماتوز، آنمی همولیتیک",
                precautions = "زخم پپتیک فعال، انترواسکلروزیس",
                sideEffects = "گوارش: تهوع، استفراغ، یبوست، اسهال، مدفوع تیره، کرامپ شکمی",
                antidote = "دفروکسامین در مسمومیت حاد با آهن",
                drugInteractions = "تتراسایکلین‌ها، کینولون‌ها و آنتی‌اسیدها جذب آهن را کاهش می‌دهند.",
                nursingConsiderations = "برای اطلاعات بیشتر به بخش فروس سولفات و فولیک اسید کتاب مراجعه شود؛ با معده خالی یا در صورت بروز تهوع همراه غذا بدون چای و قهوه مصرف شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 312. Fexofenadine Hydrochloride
            Drug(
                drugName = "فکسوفنادین هیدروکلراید",
                genericNameEn = "Fexofenadine Hydrochloride",
                tradeNames = "Allegra",
                pharmClass = "آنتاگونیست گیرنده H1",
                therapeuticClass = "آنتی‌هیستامین",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کپسول؛ قرص",
                indications = "رینیت آلرژیک فصلی؛ کهیر مزمن ایدیوپاتیک",
                adultDoseDisplay = "مصرف خوراکی یک یا دو نوبت در روز بسته به اندیکاسیون؛ در اختلال عملکرد کلیه فاصله تجویز افزایش می‌یابد. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو یا اجزای آن",
                precautions = "اختلال عملکرد کلیه؛ کودکان زیر سن ذکر‌شده در کتاب",
                sideEffects = "CNS: سرگیجه، خواب‌آلودگی؛ GI: تهوع، استفراغ، درد اپی‌گاستر، یبوست، اسهال، مدفوع سیاه، بی‌اشتهایی",
                antidote = "ندارد",
                drugInteractions = "اریترومایسین و کتوکونازول سطح سرمی را افزایش می‌دهند؛ آنتی‌اسیدهای حاوی منیزیم یا آلومینیوم جذب را کاهش می‌دهند؛ سیب، پرتقال و گریپ‌فروت جذب و اثر را کاهش می‌دهند.",
                nursingConsiderations = "بین دارو و آنتی‌اسیدهای منیزیم/آلومینیوم فاصله مناسب رعایت شود؛ در صورت نیاز برای کاهش تحریک گوارشی همراه غذا مصرف شود؛ بیمار از نظر وضعیت تنفسی و ترشحات برونشی پایش شود.",
                calculationMethod = "fixed",
                doseValue = 60.0,
                concentrationMgMl = null,
                maxSafeDose = 180.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 313. Fibrinogen
            Drug(
                drugName = "فیبرینوژن",
                genericNameEn = "Fibrinogen",
                tradeNames = "Human Fibrinogen",
                pharmClass = "مشتقات خون",
                therapeuticClass = "عامل انعقاد خون",
                pregnancyCategory = "B",
                isHighRisk = true,
                availableForms = "پودر برای تزریق",
                indications = "کنترل خونریزی همراه DIC و کمبود اکتسابی یا مادرزادی فیبرینوژن، از جمله برخی عوارض مامایی و اعمال جراحی بزرگ.",
                adultDoseDisplay = "انفوزیون وریدی محلول آماده‌شده؛ مقدار مصرف بر اساس علت خونریزی و نتایج تست‌های انعقادی تعیین می‌شود. نیاز به تأیید پزشک.",
                contraindications = "ترومبوز یا آمبولی فعال، مگر در DIC حاد با خونریزی ماژور کنترل‌نشده",
                precautions = "بیماری‌های ترومبوآمبولیک، انفارکتوس میوکارد اخیر",
                sideEffects = "سایر: هپاتیت، تاکی‌کاردی، سیانوز، تشکیل لخته داخل عروق در انفوزیون سریع",
                antidote = "ندارد",
                drugInteractions = "ناسازگاری فیزیکی با محلول‌های حاوی سایر داروها؛ فقط در آب استریل مخصوص حل شود.",
                nursingConsiderations = "محلول آماده‌شده برای مدت محدودی پایدار است؛ از انفوزیون خیلی سریع پرهیز شود زیرا ممکن است لخته داخل عروقی ایجاد شود.",
                calculationMethod = "fixed",
                doseValue = 1000.0,
                concentrationMgMl = 20.0,
                maxSafeDose = 4000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 314. Fibrinolysin
            Drug(
                drugName = "فیبرینولیزین",
                genericNameEn = "Fibrinolysin",
                tradeNames = "Elase",
                pharmClass = "آنزیم پروتئولیتیک",
                therapeuticClass = "ترکیب دبریده‌کننده موضعی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پماد موضعی حاوی Fibrinolysin و Desoxyribonuclease",
                indications = "دبریدمان ضایعات پوستی ملتهب و عفونی و زخم‌ها؛ درمان داخل‌واژنی سرویسیت یا واژینیت",
                adultDoseDisplay = "مصرف موضعی یا داخل‌واژنی طبق شدت ضایعه و برنامه درمانی کتاب؛ در زخم معمولاً چند بار در روز و برای کاربرد داخل‌واژنی دوره چندروزه ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به فرآورده‌های حاوی ترکیبات جیوه",
                precautions = "تماس با چشم و مخاطات سالم",
                sideEffects = "هیپرترمی، تحریک",
                antidote = "ندارد",
                drugInteractions = "نباید همزمان با مواد ضدعفونی‌کننده حاوی فلزات سنگین استفاده شود چون آنزیم غیرفعال می‌شود.",
                nursingConsiderations = "پیش از استعمال زخم تمیز و به‌آرامی خشک شود؛ آموزش صحیح استفاده از اپلیکاتور و باقی ماندن در وضعیت درازکش پس از مصرف داخل‌واژنی؛ در واکنش حساسیتی دارو قطع شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 315. Filgrastim (GCSF)
            Drug(
                drugName = "فیلگراستیم",
                genericNameEn = "Filgrastim (GCSF)",
                tradeNames = "Neopogen",
                pharmClass = "تعدیل‌کننده پاسخ بیولوژیک، هماتوپویتیک",
                therapeuticClass = "فاکتور تحریک‌کننده کلنی گرانولوسیتی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "کاهش بروز عفونت پس از شیمی‌درمانی در بدخیمی‌های غیرمیلوئید، نوتروپنی شدید و مزمن، بعد از پیوند مغز استخوان، آگرانولوسیتوز، برخی نوتروپنی‌ها و اختلالات خونی ذکر‌شده در کتاب.",
                adultDoseDisplay = "تزریق زیرجلدی یا وریدی با رژیم‌های وابسته به وزن و اندیکاسیون؛ برنامه‌های متفاوت برای شیمی‌درمانی، ایدز، آنمی آپلاستیک و برخی اختلالات خونی در کتاب آمده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به پروتئین‌های اشریشیاکلی و سایر ترکیبات دارو",
                precautions = "لوسمی میلوئیدی، بیماری سلول داسی شکل",
                sideEffects = "CNS: سردرد، خستگی، ضعف؛ GI: تهوع، استفراغ، اسهال، موکوزیت، استوماتیت، یبوست؛ CV: انفارکتوس میوکارد، آریتمی، درد قفسه سینه، هیپوتانسیون گذرا؛ Hem: ترومبوسیتوپنی، لکوسیتوز؛ Derm: آلوپسی، راش، واسکولیت پوستی؛ سایر: تنگی نفس، تب، درد عضلانی، سرفه، واکنش حساسیتی",
                antidote = "ندارد",
                drugInteractions = "همزمانی با شیمی‌درمانی می‌تواند اثرات میلوپرولیفراتیو و سمیت را افزایش دهد؛ لیتیوم اثر میلوپرولیفراتیو را تقویت می‌کند.",
                nursingConsiderations = "با شیمی‌درمانی سیتوتوکسیک در فاصله زمانی منع‌شده توسط کتاب مصرف نشود؛ CBC و پلاکت به‌طور منظم پایش شود؛ دارو تکان شدید داده نشود و در دمای توصیه‌شده نگهداری شود؛ دمای بیمار و درد استخوانی پایش شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.005,
                concentrationMgMl = 0.3,
                maxSafeDose = 0.01,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 316. Finasteride
            Drug(
                drugName = "فیناستراید",
                genericNameEn = "Finasteride",
                tradeNames = "Proscar/Propecia",
                pharmClass = "مشتق استروئیدی، 4-آزاستروئید صناعی",
                therapeuticClass = "مهارکننده سنتز آندروژن",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص روکش‌دار",
                indications = "هیپرپلازی خوش‌خیم پروستات، درمان کمکی پس از پروستاتکتومی رادیکال، برخی موارد سرطان پروستات طبق کتاب، آکنه و هیرسوتیسم طبق متن؛ آلوپسی آندروژنیک مردانه.",
                adultDoseDisplay = "مصرف خوراکی روزانه و بسته به اندیکاسیون با رژیم‌های متفاوت؛ برای آلوپسی آندروژنیک مردانه و BPH برنامه‌های جداگانه در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ حاملگی",
                precautions = "نارسایی کبدی",
                sideEffects = "GU: ناتوانی جنسی، کاهش حجم انزال، کاهش لیبیدو",
                antidote = "ندارد",
                drugInteractions = "ممکن است کلیرانس تئوفیلین را اندکی افزایش و نیمه‌عمر آن را کاهش دهد.",
                nursingConsiderations = "پایش PSA؛ بررسی وضعیت پروستات و علائم انسدادی پیش از درمان؛ تست‌های کبدی قبل از شروع درمان؛ زنان باردار نباید با قرص خردشده تماس داشته باشند؛ احتمال عوارض جنسی و ترشح دارو در مایع منی به بیمار توضیح داده شود.",
                calculationMethod = "fixed",
                doseValue = 5.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 317. Flecainide
            Drug(
                drugName = "فلکاینید",
                genericNameEn = "Flecainide",
                tradeNames = "Tambocor",
                pharmClass = "ضدآریتمی از مشتقات بنزامید",
                therapeuticClass = "ضدآریتمی بطنی",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "قرص",
                indications = "تاکی‌کاردی مخاطره‌آمیز بطنی و PVC؛ تاکی‌کاردی پاروکسیسمال فوق‌بطنی؛ فلوتر و فیبریلاسیون دهلیزی پاروکسیسمال.",
                adultDoseDisplay = "مصرف خوراکی معمولاً در دو نوبت و با افزایش تدریجی بر اساس پاسخ؛ در نارسایی کلیه تنظیم جداگانه و محتاطانه در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ شوک کاردیوژنیک؛ بلوک قلبی درجه دو یا سه؛ RBBB همراه با همی‌بلوک چپ",
                precautions = "نارسایی قلبی، کاردیومیوپاتی، اختلال شدید کبد و کلیه، سندرم سینوس بیمار، دیسکرازی‌های خونی",
                sideEffects = "CNS: سرگیجه، سردرد، ضعف، ترمور، اضطراب، بی‌خوابی، افسردگی، پارستزی، آتاکسی، سنکوپ؛ GI: تهوع، درد شکم، یبوست، بی‌اشتهایی، اسهال، استفراغ، سوءهاضمه؛ CV: آریتمی جدید یا تشدید آریتمی، درد قفسه سینه، ادم، نارسایی قلبی، ایست قلبی، تپش قلب؛ EENT: تاری دید و اختلال بینایی؛ Derm: راش؛ سایر: تنگی نفس، تب",
                antidote = "ندارد",
                drugInteractions = "دیگوکسین سطح سرمی بالاتری پیدا می‌کند؛ بتابلوکرها می‌توانند اثرات اینوتروپیک منفی را تشدید کنند؛ همراه سایر ضدآریتمی‌ها اثرات قلبی ممکن است افزایش یا تغییر کند؛ تغییر pH ادرار دفع دارو را تغییر می‌دهد؛ سایمتیدین کلیرانس را کاهش می‌دهد.",
                nursingConsiderations = "الکترولیت‌های پتاسیم پیش از شروع درمان اصلاح شوند؛ ECG در طول درمان پایش شود؛ در اختلال کلیه یا نارسایی شدید قلبی سطح سرمی دارو پایش شود؛ در مسمومیت ECG، فشار خون و تنفس کنترل گردد.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 318. Fluocinolone Acetonide
            Drug(
                drugName = "فلوئوسینولون استوناید",
                genericNameEn = "Fluocinolone Acetonide",
                tradeNames = "Fluoderm/Fluolar/Fluonid/Fluorosyn/Fungifin/Synalar/Synamol/Synandone/Synemol",
                pharmClass = "آدرنوکورتیکوئید موضعی",
                therapeuticClass = "ضدالتهاب استروئیدی با قدرت متوسط",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "کرم موضعی؛ پماد موضعی",
                indications = "التهاب در درماتوزهای حساس به کورتیکواستروئید",
                adultDoseDisplay = "مصرف موضعی چند نوبت در روز بر اساس شدت ضایعه؛ در ضایعات شدید یا مقاوم امکان پانسمان بسته در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ ضایعات پوستی ویروسی یا قارچی",
                precautions = "اختلال گردش خون",
                sideEffects = "Local: سوزش، خارش، تحریک، خشکی، فولیکولیت، هیپرتریکوز، ضایعات آکنه‌ای، هیپوپیگمانتاسیون، درماتیت اطراف دهان، درماتیت تماسی آلرژیک، عفونت ثانویه، آتروفی و استریا",
                antidote = "ندارد",
                drugInteractions = "مورد قابل توجهی گزارش نشده است.",
                nursingConsiderations = "در صورت تحریک موضعی، عفونت، حساسیت یا علائم جذب سیستمیک دارو قطع شود؛ از پانسمان ناحیه درمان طبق توصیه کتاب خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 0.025,
                concentrationMgMl = null,
                maxSafeDose = 0.1,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 319. Sodium Fluorescein
            Drug(
                drugName = "فلورسئین سدیم",
                genericNameEn = "Sodium Fluorescein",
                tradeNames = "Funduscein/Fluorescite/Ak-Fluor",
                pharmClass = "رنگ زرد",
                therapeuticClass = "داروی تشخیصی در چشم‌پزشکی",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "تزریقی؛ نوار چشمی",
                indications = "تشخیص خراشیدگی قرنیه و جسم خارجی، سنجش برخی وضعیت‌های سطح چشم، آنژیوگرافی شبکیه.",
                adultDoseDisplay = "برای کاربرد چشمی به‌صورت موضعی و برای آنژیوگرافی به‌صورت تزریق وریدی طبق روش تشخیصی کتاب استفاده می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ استفاده از لنز تماسی نرم",
                precautions = "آسم یا سابقه آلرژی",
                sideEffects = "GI: تهوع، استفراغ و ناراحتی گوارشی؛ Derm: تغییر زرد پوست، کهیر، خارش، آنژیوادم؛ سایر: اسپاسم راه‌های هوایی، آنافیلاکسی، تنگی نفس، ترومبوفلبیت، شوک و تشنج",
                antidote = "ندارد",
                drugInteractions = "تغییر رنگ ادرار ممکن است با برخی آزمایش‌های ادرار تداخل ایجاد کند.",
                nursingConsiderations = "تجهیزات مقابله با آنافیلاکسی هنگام تزریق آماده باشد؛ از تماس نوار با پلک یا سطوح دیگر جلوگیری شود؛ پس از مصرف محلول چشمی بیمار مدتی پلک‌ها را ببندد؛ تا برگشت دید از فعالیت‌های خطرناک خودداری شود.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 320. Fluoride (as Sodium Salt)
            Drug(
                drugName = "فلوراید",
                genericNameEn = "Fluoride (as Sodium Salt)",
                tradeNames = "Fluocal/Zymafluor/Duraphat",
                pharmClass = "ماده معدنی",
                therapeuticClass = "جلوگیری‌کننده از پوسیدگی دندان‌ها",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص؛ ژل دندانی؛ دهان‌شویه",
                indications = "پیشگیری از پوسیدگی دندان؛ مصرف ژل دندانی؛ در متن کتاب برای استئوپوروز نیز کاربرد ذکر شده است.",
                adultDoseDisplay = "نحوه مصرف بسته به فرآورده و اندیکاسیون متفاوت است؛ برای ژل، مصرف روزانه و پرهیز از خوردن و نوشیدن برای مدتی پس از آن در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "حاملگی، شیردهی، زخم پپتیک، نارسایی کلیوی",
                sideEffects = "تحریک معده در بلع ناخواسته، فلوئوروزیس دندان در مسمومیت مزمن",
                antidote = "نمک‌های کلسیم خوراکی جهت رسوب دادن فلوئوراید در مسمومیت حاد",
                drugInteractions = "شیر و فرآورده‌های کلسیمی جذب گوارشی فلوئوراید را کاهش می‌دهند.",
                nursingConsiderations = "ژل بلع نشود؛ در سنین پایین‌تر از سن ذکر‌شده در کتاب مصرف ژل توصیه نشده است؛ در مصرف خوراکی، رعایت دستور و عدم دوبرابر کردن دوز فراموش‌شده آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 2.2,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 321. Fluorometholone
            Drug(
                drugName = "فلورومتولون",
                genericNameEn = "Fluorometholone",
                tradeNames = "Flucort/Fluor-Op Ophthalmic/FML Forte/FML Liquifilm Ophthalmic/FML S.O.P",
                pharmClass = "کورتیکواستروئید",
                therapeuticClass = "ضدالتهاب چشمی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی استریل",
                indications = "التهاب و حالات آلرژیک قرنیه، ملتحمه و صلبیه",
                adultDoseDisplay = "قطره چشمی بر اساس شدت بیماری؛ در موارد شدید دفعات بیشتر و در موارد خفیف تا متوسط دفعات کمتر طبق رژیم کتاب. نیاز به تأیید پزشک.",
                contraindications = "عفونت‌های قارچی یا ویروسی چشم، سل چشم، عفونت‌های حاد و چرکی درمان‌نشده چشم",
                precautions = "خراشیدگی قرنیه",
                sideEffects = "EENT: افزایش فشار داخل چشم، تأخیر ترمیم زخم قرنیه، افزایش احتمال عفونت ویروسی یا قارچی، تشدید گلوکوم، ترشح و درد چشم، احساس جسم خارجی، کاتاراکت، کاهش میدان بینایی و آسیب عصب بینایی؛ سایر: مهار آدرنال در مصرف زیاد و طولانی",
                antidote = "ندارد",
                drugInteractions = "مورد خاصی گزارش نشده است.",
                nursingConsiderations = "پس از چکاندن قطره برای کاهش جذب سیستمیک فشار ملایم بر مجرای اشکی اعمال شود؛ مصرف طولانی‌مدت چشمی مناسب نیست؛ در کاهش میدان یا حدت بینایی دارو قطع و پزشک مطلع شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 322. Fluorouracil (Systemic)
            Drug(
                drugName = "فلوئورواوراسیل سیستمیک",
                genericNameEn = "Fluorouracil (Systemic)",
                tradeNames = "Adrucil/Efudex/Fluroplex",
                pharmClass = "آنتی‌متابولیت",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "محلول تزریقی",
                indications = "سرطان‌های کولورکتال، پستان، تخمدان، سرویکس، معده، مری، مثانه، کبد، پانکراس و برخی سرطان‌های با منشأ نامشخص؛ رژیم‌های مختلف سیستمیک در کتاب ذکر شده است.",
                adultDoseDisplay = "دوز و اندیکاسیون متغیر است؛ کتاب چندین رژیم و برنامه تکرار را بر اساس وزن و پاسخ/سمیت ذکر می‌کند. نیاز به تأیید پزشک.",
                contraindications = "سوءتغذیه، دپرسیون عملکرد مغز استخوان، جراحی بزرگ، عفونت‌های خطرناک",
                precautions = "اختلال کلیوی و کبدی؛ درگیری گسترده مغز استخوان",
                sideEffects = "CNS: سندرم مخچه‌ای، خواب‌آلودگی، سرخوشی؛ GI: بی‌اشتهایی، پروکتیت، ایلئوس پارالیتیک، استوماتیت، اسهال، تهوع و استفراغ؛ CV: آنژین و تغییرات ECG؛ Hem: دپرسیون مغز استخوان، لکوپنی، آنمی؛ Derm: راش، خشکی، اریتم، هیپرپیگمانتاسیون، تغییر ناخن، خارش، سوزش و تورم؛ سایر: حساسیت به نور، اشک‌ریزش، آلوپسی برگشت‌پذیر، ضعف و بی‌حالی",
                antidote = "ندارد",
                drugInteractions = "داروهای ضدسرطان دیگر و رادیوتراپی می‌توانند دپرسیون مغز استخوان را تشدید کنند.",
                nursingConsiderations = "در تماس با دارو از دستکش استفاده شود؛ در نشت، انفوزیون فوراً قطع و طبق دستور کتاب کمپرس یخ اعمال شود؛ پیش از هر تجویز شمارش لکوسیت انجام شود؛ هموگلوبین و عملکرد کلیه و کبد و مخاط دهان پایش شوند؛ محلول تغییررنگ‌داده یا دارای رسوب استفاده نشود.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 400.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 323. Fluorouracil (Topical)
            Drug(
                drugName = "فلوئورواوراسیل موضعی",
                genericNameEn = "Fluorouracil (Topical)",
                tradeNames = "Adrucil/Efudex/Fluroplex",
                pharmClass = "آنتی‌متابولیت",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کرم موضعی",
                indications = "کراتوز آکتینیک و برخی ضایعات سطحی کراتوتیک؛ کارسینوم سلول بازال سطحی",
                adultDoseDisplay = "مصرف موضعی معمولاً دو بار در روز و با غلظت متناسب با محل/نوع ضایعه طبق کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به ترکیبات دارو",
                precautions = "پرهیز از تماس با چشم‌ها، گوشه‌ها و مخاطات",
                sideEffects = "قرمزی، پوسته‌ریزی، تاول، خارش و سوزش موضعی؛ در صورت سائیدگی، زخم یا نکروز طبق بازه‌های ذکر‌شده در کتاب درمان باید قطع شود.",
                antidote = "ندارد",
                drugInteractions = "سایر داروهای محرک پوستی موضعی نباید همزمان استفاده شوند.",
                nursingConsiderations = "روش صحیح استعمال و شست‌وشوی دست‌ها آموزش داده شود؛ از تماس با چشم جلوگیری شود؛ استعمال اطراف دهان و بینی با دقت انجام شود؛ در واکنش شدید موضعی طبق دستور کتاب درمان قطع گردد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 324. Flucytosine
            Drug(
                drugName = "فلوستیوزین",
                genericNameEn = "Flucytosine",
                tradeNames = "Ancobon",
                pharmClass = "پیریمیدین فلورینه",
                therapeuticClass = "ضد قارچ",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص",
                indications = "عفونت‌های قارچی شدید ناشی از گونه‌های حساس کاندیدا و کریپتوکوکوس",
                adultDoseDisplay = "مصرف خوراکی منقسم در طول شبانه‌روز؛ در عفونت‌های شدید ممکن است رژیم بالاتر نیاز باشد و در نارسایی کلیه فاصله یا مقدار مصرف باید تنظیم شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "دپرسیون مغز استخوان؛ اختلال عملکرد کلیه",
                sideEffects = "CNS: سرگیجه، خواب‌آلودگی، کنفوزیون، سردرد، ورتیگو، توهم؛ GI: تهوع، استفراغ، اسهال، نفخ؛ Hep: افزایش SGOT/SGPT؛ Hem: آنمی، لکوپنی، دپرسیون مغز استخوان، ترومبوسیتوپنی؛ Met: افزایش آلکالین فسفاتاز، BUN و کراتینین؛ Derm: راش",
                antidote = "ندارد",
                drugInteractions = "ضدسرطان‌ها و رادیوتراپی دپرسیون مغز استخوان را تشدید می‌کنند؛ آمفوتریسین B سمیت را افزایش می‌دهد؛ سیتارابین اثر ضدقارچی را کاهش می‌دهد.",
                nursingConsiderations = "کشت و تست حساسیت قبل و حین درمان؛ پایش عملکرد کلیه، کبد و خون؛ کنترل جذب و دفع؛ در صورت امکان سطح سرمی دارو پایش شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 25.0,
                concentrationMgMl = null,
                maxSafeDose = 150.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 325. Fludarabine Phosphate
            Drug(
                drugName = "فلودارابین فسفات",
                genericNameEn = "Fludarabine Phosphate",
                tradeNames = "Fludara",
                pharmClass = "آنتی‌متابولیت",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "ویال برای انفوزیون",
                indications = "لوسمی لنفوسیتیک مزمن سلول B در بیماران مقاوم به برخی رژیم‌های استاندارد؛ مایکوزیس فونگوئیدس، لوسمی hairy-cell، هوچکین و لنفوم بدخیم طبق کتاب.",
                adultDoseDisplay = "انفوزیون وریدی در دوره‌های پنج‌روزه با فاصله‌های چند هفته‌ای؛ مقدار مصرف با اندیکاسیون و پاسخ و تحمل بیمار تعیین می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "نارسایی کلیه",
                sideEffects = "CNS: ضعف، بی‌حالی، خستگی، پارستزی، نوروپاتی، سردرد، اختلال خواب، افسردگی، سندرم مخچه‌ای، CVA، آژیتاسیون، کما و کنفوزیون؛ GI: تهوع، استفراغ، اسهال، یبوست، بی‌اشتهایی، استوماتیت، GIB، ازوفاژیت و موکوزیت؛ CV: ادم، آنژین، TIA، فلبیت، آریتمی، نارسایی قلبی، تاکی‌کاردی فوق‌بطنی، DVT و خونریزی؛ EENT: اختلال دید و کاهش شنوایی؛ Hep: نارسایی کبد؛ GU: عفونت و نارسایی کلیه و هماچوری؛ Hem: ساپرسیون مغز استخوان؛ Resp: سرفه، پنومونی و تنگی نفس؛ Derm: راش و خارش؛ سایر: تب، عفونت، آلوپسی، آنافیلاکسی و سمیت شدید CNS",
                antidote = "ندارد",
                drugInteractions = "همراهی با سایر داروهای میلو‌ساپرسیو سمیت و سرکوب مغز استخوان را افزایش می‌دهد.",
                nursingConsiderations = "فقط توسط انکولوژیست تجویز شود؛ CBC و پلاکت به‌طور منظم پایش گردد؛ محلول شفاف باید استفاده شود؛ در آماده‌سازی و تجویز احتیاطات ایمنی رعایت شود؛ در سمیت شدید عصبی دارو متوقف و درمان حمایتی انجام شود.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 25.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 326. Fludrocortisone Acetate
            Drug(
                drugName = "فلودروکورتیزون استات",
                genericNameEn = "Fludrocortisone Acetate",
                tradeNames = "Florinet",
                pharmClass = "مینرالوکورتیکوئید، گلوکوکورتیکوئید",
                therapeuticClass = "درمان جایگزینی مینرالوکورتیکوئید",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص",
                indications = "نارسایی آدرنال و سندرم آدرنوژنیتال همراه با از دست دادن نمک؛ هیپوتانسیون ارتواستاتیک ناشی از لوودوپا؛ هیپوتانسیون ارتواستاتیک در بیماران دیابتی.",
                adultDoseDisplay = "مصرف خوراکی روزانه با تنظیم بر اساس پاسخ بالینی؛ اندیکاسیون‌های مختلف در کتاب رژیم‌های متفاوت دارند. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "هیپرتانسیون، نارسایی احتقانی قلب؛ در افزایش شدید وزن، فشار خون، ادم یا بزرگی قلب مصرف باید قطع شود.",
                sideEffects = "CNS: سردرد و سرگیجه؛ MS: آرترالژی و ضعف اندام‌ها در ارتباط با هیپوکالمی؛ CV: احتباس آب و سدیم، افزایش حجم خون، ادم، هیپرتانسیون، CHF، دیس‌آریتمی و کاردیومگالی؛ Met: هیپوکالمی",
                antidote = "ندارد",
                drugInteractions = "دیورتیک‌ها، کاربنی‌سیلین، پیپراسیلین و آمفوتریسین B هیپوکالمی را تشدید می‌کنند؛ هیپوکالمی خطر سمیت گلیکوزیدهای قلبی را افزایش می‌دهد؛ بلوک عصبی‌عضلانی غیر دپلاریزان ممکن است طولانی شود؛ فنوباربیتال و ریفامپین متابولیسم را افزایش و اثر درمانی را کم می‌کنند.",
                nursingConsiderations = "فشار خون روزانه پایش شود؛ الکترولیت‌ها در درمان طولانی‌مدت کنترل شوند؛ وزن و دریافت/دفع مایعات بررسی شود؛ از قطع ناگهانی دارو جلوگیری و خطر بحران آدیسونی آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 0.1,
                concentrationMgMl = null,
                maxSafeDose = 0.2,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 327. Flupenthixol
            Drug(
                drugName = "فلوپنتیکسول",
                genericNameEn = "Flupenthixol",
                tradeNames = "Fluanxol",
                pharmClass = "مشتقات تیوگزانتین",
                therapeuticClass = "آرام‌بخش، ضدسایکوز",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص؛ تزریق عضلانی دکانوآت",
                indications = "اسکیزوفرنی و سایر اختلالات سایکوتیک",
                adultDoseDisplay = "مصرف خوراکی یا تزریق عضلانی عمیق؛ برنامه دوزدهی بر اساس پاسخ بیمار و گاهی با فواصل چند هفته‌ای برای فرم دکانوآت تنظیم می‌شود. نیاز به تأیید پزشک.",
                contraindications = "پارکینسونیسم؛ اختلال شدید عملکرد کلیه، کبد و قلبی‌عروقی؛ آترواسکلروز پیشرفته",
                precautions = "سالمندان و افراد ناتوان؛ حاملگی؛ شیردهی",
                sideEffects = "CNS: عوارض اکستراپیرامیدال، افسردگی، دیسکینزی دیررس؛ Derm: اریتم و ادم",
                antidote = "ندارد",
                drugInteractions = "آتروپین و ضدافسردگی‌های سه‌حلقه‌ای اثر آنتی‌کولینرژیک را افزایش می‌دهند؛ داروهای بیهوشی و ضد فشار خون مرکزی ممکن است هیپوتانسیون را تشدید کنند؛ همراه ضدآریتمی‌ها، ترفنادین و بتابلوکرها خطر آریتمی بطنی افزایش می‌یابد.",
                nursingConsiderations = "تزریق عضلانی باید عمیق باشد؛ در فرآورده روغنی آسپیراسیون پیش از تزریق انجام شود؛ پاسخ درمانی و عوارض اکستراپیرامیدال پایش شود؛ از الکل و سایر مضعف‌های CNS پرهیز شود.",
                calculationMethod = "fixed",
                doseValue = 3.0,
                concentrationMgMl = 20.0,
                maxSafeDose = 18.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 328. Fluphenazine
            Drug(
                drugName = "فلوفنازین",
                genericNameEn = "Fluphenazine",
                tradeNames = "Modecate-Decanoate/Permitil Hydrochloride/Prolixin",
                pharmClass = "فنوتیازین از مشتقات پی‌پرازین",
                therapeuticClass = "ضدسایکوز",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص؛ تزریق دکانوآت",
                indications = "اختلالات سایکوتیک",
                adultDoseDisplay = "مصرف خوراکی در دوزهای منقسم یا تزریق عضلانی/زیرجلدی فرم طولانی‌اثر؛ مقدار مصرف بر اساس پاسخ بیمار و فرم فرآورده در کتاب تنظیم می‌شود. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، دیسکرازی‌های خونی، دپرسیون مغز استخوان، کوما، ضایعات مغزی، کلاپس عروقی، بیماری عروق مغزی، همراهی با برخی بلوکرهای آدرنرژیک یا بی‌حس‌کننده‌های نخاعی/اپیدورال",
                precautions = "بیماری‌های قلبی و دیس‌آریتمی، CHF، آنژین، بیماری دریچه‌ای و بلوک قلبی، بیماری‌های ریوی، صرع و تشنج، هیپرتروفی پروستات، احتباس ادرار، اختلال کلیه یا کبد، پارکینسون، فئوکروموسیتوم و هیپرکلسمی",
                sideEffects = "CNS: عوارض اکستراپیرامیدال، شبه‌پارکینسونیسم، خواب‌آلودگی، سرگیجه، سردرد، سندرم نورولپتیک بدخیم؛ GI: خشکی دهان، یبوست، تهوع و استفراغ، بی‌اشتهایی، اسهال؛ CV: آریتمی، هیپوتانسیون وضعیتی، تاکی‌کاردی، تغییرات ECG؛ EENT: تاری دید، وزوز، میدریاز و افزایش فشار داخل چشم؛ GU: احتباس ادراری و اختلالات جنسی؛ Hem: لکوپنی، آگرانولوسیتوز، ترومبوسیتوپنی و آنمی؛ Derm: درماتیت تماسی و حساسیت به نور؛ سایر: هیپرپرولاکتینمی و افزایش اشتها",
                antidote = "ندارد",
                drugInteractions = "سیگار و فنوباربیتال متابولیسم را افزایش می‌دهند؛ آنتی‌اسیدها جذب را کم می‌کنند؛ ضد فشار خون‌ها و نیتراتها هیپوتانسیون را تشدید می‌کنند؛ مضعف‌های CNS اثر تضعیف‌کننده را افزایش می‌دهند؛ داروهای آنتی‌کولینرژیک اثرات مشابه را تشدید می‌کنند؛ لیتیوم خطر آنسفالوپاتی را افزایش می‌دهد؛ سایمتیدین احتمال سمیت را بالا می‌برد.",
                nursingConsiderations = "در تزریق عضلانی از سوزن مناسب فرآورده ویسکوز استفاده شود؛ محصولات دور از نور و یخ‌زدگی نگهداری شوند؛ از نظر دپرسیون CNS و علائم اکستراپیرامیدال پایش شود؛ در مصرف طولانی CBC، عملکرد کلیه و کبد و معاینه چشمی انجام شود؛ فشار خون و وضعیت اجابت مزاج کنترل شود.",
                calculationMethod = "fixed",
                doseValue = 2.5,
                concentrationMgMl = 25.0,
                maxSafeDose = 20.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 329. Flurazepam (as HCl)
            Drug(
                drugName = "فلورازپام",
                genericNameEn = "Flurazepam (as HCl)",
                tradeNames = "Apo-Flurazepam/Dalmane/Durapam/Fluzepam/Noro Flupam/Sam-Pam/Somnol",
                pharmClass = "بنزودیازپین",
                therapeuticClass = "آرام‌بخش-خواب‌آور",
                pregnancyCategory = "X",
                isHighRisk = true,
                availableForms = "کپسول",
                indications = "بی‌خوابی",
                adultDoseDisplay = "مصرف خوراکی قبل از خواب؛ رژیم جداگانه برای سالمندان در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ گلوکوم حاد با زاویه باریک؛ گلوکوم زاویه باز درمان‌نشده؛ شوک؛ کوما؛ مسمومیت با الکل",
                precautions = "پارکینسون، میاستنی گراویس، سایکوز، اختلال کلیوی یا کبدی، سالمندان و افراد ناتوان",
                sideEffects = "CNS: لتارژی، خواب‌آلودگی، دپرسیون، کنفوزیون، آرامش بیش از حد، عدم آگاهی زمان/مکان، سرگیجه، سنکوپ، آتاکسی، خستگی، اختلال گفتار، ترمور، ورتیگو، سردرد، کابوس؛ CV: درد قفسه سینه، تپش قلب، هیپوتانسیون و تاکی‌کاردی؛ EENT: دوبینی، تاری دید، نیستاگموس؛ GU: بی‌اختیاری یا احتباس ادرار؛ Hem: لکوپنی و گرانولوسیتوپنی؛ Derm: راش، برافروختگی، تعریق و کهیر؛ سایر: دپرسیون تنفسی، اختلال کبدی، تغییر لیبیدو، دیزآرتری",
                antidote = "فلومازنیل در مسمومیت با بنزودیازپین‌ها طبق شرایط بالینی",
                drugInteractions = "سایمتیدین و والپروئیک اسید متابولیسم را کاهش و اثر را افزایش می‌دهند؛ مضعف‌های CNS اثرات را تشدید می‌کنند؛ لوودوپا ممکن است اثر کمتری داشته باشد؛ ریفامپین و باربیتورات‌ها متابولیسم را افزایش می‌دهند.",
                nursingConsiderations = "در محیط مناسب خواب و با احتیاط در سالمندان مصرف شود؛ در مصرف طولانی CBC و عملکرد کلیه و کبد بررسی شود؛ از الکل و سایر مضعف‌های CNS پرهیز شود؛ در مسمومیت حمایت تنفسی و همودینامیک انجام شود.",
                calculationMethod = "fixed",
                doseValue = 15.0,
                concentrationMgMl = null,
                maxSafeDose = 30.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 330. Flutamide
            Drug(
                drugName = "فلوتامید",
                genericNameEn = "Flutamide",
                tradeNames = "Eulexin",
                pharmClass = "آنتی‌آندروژن غیر استروئیدی",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "قرص",
                indications = "درمان کارسینوم متاستاتیک پروستات همراه با آنالوگ‌های LHRH",
                adultDoseDisplay = "مصرف خوراکی به‌صورت چند نوبت در روز همراه با درمان هورمونی طبق رژیم کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ نارسایی شدید کبد",
                precautions = "بیماری‌های قلبی عروقی، پایش آنزیم‌های کبدی",
                sideEffects = "CNS: خواب‌آلودگی، کنفوزیون، افسردگی و اضطراب؛ GI: اسهال، تهوع، استفراغ؛ CV: ادم محیطی و هیپرتانسیون؛ GU: ناتوانی جنسی و کاهش لیبیدو؛ Hem: آنمی، لکوپنی، ترومبوسیتوپنی و آنمی همولیتیک؛ Derm: راش و حساسیت به نور؛ سایر: گرگرفتگی و ژنیکوماستی",
                antidote = "ندارد",
                drugInteractions = "مصرف همزمان با داروهای ضدانعقاد خطر خونریزی را افزایش می‌دهد.",
                nursingConsiderations = "بیمار از نظر پاسخ درمانی و کاهش درد استخوان پایش شود؛ در بروز ژنیکوماستی یا گالاکتوره طبق کتاب تنظیم درمان لازم است؛ دارو دور از نور و در ظرف دربسته نگهداری شود.",
                calculationMethod = "fixed",
                doseValue = 250.0,
                concentrationMgMl = null,
                maxSafeDose = 750.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 331. Fluticasone (as propionate)
            Drug(
                drugName = "فلوتیکازون",
                genericNameEn = "Fluticasone (as propionate)",
                tradeNames = "Cutivate, Flixotide, Evohaler 125, Flonase, Flovest",
                pharmClass = "کورتیکواستروئید",
                therapeuticClass = "ضدالتهاب استنشاقی",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "اسپری؛ اسپری بینی",
                indications = "رینیت آلرژیک",
                adultDoseDisplay = "اسپری بینی روزانه بر اساس شدت علائم؛ رژیم‌های متفاوت برای شروع، تشدید و کاهش پس از بهبود در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ عفونت‌های ویروسی و قارچی؛ اختلال شدید کبد",
                precautions = "حاملگی، شیردهی، کودکان زیر سن ذکر‌شده در کتاب",
                sideEffects = "CNS: سرگیجه؛ GU: دیسمنوره؛ Resp: برونشیت؛ سایر: سرکوب محور آدرنال، سندرم کوشینگ، هیپرگلیسمی، گلوکوزوری، تب",
                antidote = "ندارد",
                drugInteractions = "کتوکونازول می‌تواند سطح فلوتیکازون را افزایش دهد.",
                nursingConsiderations = "در برونکواسپاسم حاد استفاده نشود؛ محل تجویز از نظر تحریک بررسی شود؛ دارو دور از نور و در دمای توصیه‌شده نگهداری شود؛ روش صحیح مصرف و پرهیز از تماس با چشم آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 200.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 332. Fluvoxamine Maleate
            Drug(
                drugName = "فلووکسامین مالئات",
                genericNameEn = "Fluvoxamine Maleate",
                tradeNames = "Alfa-Fluroxamine, Luvox-Voxam",
                pharmClass = "مهارکننده انتخابی بازجذب سروتونین",
                therapeuticClass = "ضد وسواس",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص روکش‌دار",
                indications = "اختلال وسواسی-اجباری",
                adultDoseDisplay = "مصرف خوراکی با شروع از مقدار پایین و افزایش تدریجی هر چند روز بر اساس پاسخ و تحمل؛ رژیم کامل در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ مصرف همزمان با مهارکننده‌های مونوآمین اکسیداز",
                precautions = "اختلال عملکرد کبد، سابقه مانیا، تشنج",
                sideEffects = "CNS: سردرد، بی‌خوابی، عصبی‌شدن، سرگیجه، خواب‌آلودگی، ترمور، اضطراب، آژیتاسیون، افسردگی؛ GI: تهوع، استفراغ، یبوست، سوءهاضمه، بی‌اشتهایی، اسهال، نفخ و خشکی دهان؛ CV: تپش قلب و وازودیلاتاسیون؛ GU: کاهش لیبیدو، اختلال انزال، تکرر ادرار، ایمپوتانس، از بین رفتن ارگاسم و احتباس ادرار؛ Derm: تعریق؛ سایر: علائم شبه آنفلوانزا، تنگی نفس و لرز",
                antidote = "ندارد",
                drugInteractions = "با لیتیوم و تریپتوفان احتیاط؛ ممکن است با دیلتیازم برادی‌کاردی ایجاد کند؛ سطح کاربامازپین، کلوزاپین، متادون، پروپرانولول و برخی ضدافسردگی‌ها را افزایش می‌دهد؛ کلیرانس بنزودیازپین‌ها، تئوفیلین و وارفارین را کاهش می‌دهد؛ با MAOI ممنوع است.",
                nursingConsiderations = "در مصرف همزمان با وارفارین PT دقیق کنترل شود؛ در درمان، از نظر واکنش حساسیتی و راش پایش شود؛ در اختلال کبدی یا بیماری‌های همراه مطابق متن کتاب تنظیم و پایش انجام شود.",
                calculationMethod = "fixed",
                doseValue = 50.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 333. Folic Acid
            Drug(
                drugName = "فولیک اسید",
                genericNameEn = "Folic Acid",
                tradeNames = "Folvite",
                pharmClass = "اسید فولیک",
                therapeuticClass = "ویتامین محلول در آب",
                pregnancyCategory = "A",
                isHighRisk = false,
                availableForms = "قرص؛ فرآورده خوراکی/تزریقی ذکر‌شده در کتاب",
                indications = "کم‌خونی مگالوبلاستیک یا میکروسیتیک ناشی از کمبود فولات، پیشگیری از کمبود فولات در بارداری، اسپرُوی تروپیکال",
                adultDoseDisplay = "مصرف خوراکی با رژیم‌های متفاوت بر اساس اندیکاسیون؛ کتاب برنامه‌های جداگانه برای درمان کمبود، بارداری و اسپرُوی تروپیکال ذکر کرده است. نیاز به تأیید پزشک.",
                contraindications = "آنمی پرنیشیوز، آپلاستیک و نرموسیتیک",
                precautions = "آنمی فقر ویتامین B12 تشخیص‌داده‌نشده",
                sideEffects = "Derm: راش، خارش، اریتم؛ سایر: برونکواسپاسم، ضعف عمومی، آنافیلاکسی",
                antidote = "ندارد",
                drugInteractions = "سولفاسالازین جذب فولات را کاهش می‌دهد؛ سولفونامیدها، متوترکسات و تریامترن فعالیت فولات را مهار می‌کنند؛ نیاز به فولات با استروژن‌ها، فنی‌توئین و گلوکوکورتیکوئیدها ممکن است افزایش یابد.",
                nursingConsiderations = "دارو در ظرف دربسته و مقاوم به نور نگهداری شود؛ می‌تواند به محلول‌های IV یا TPN اضافه شود؛ رژیم غذایی متعادل و منابع غذایی فولات آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = null,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 334. Follitropin Alfa
            Drug(
                drugName = "فولیتروپین آلفا",
                genericNameEn = "Follitropin Alfa",
                tradeNames = "F-Gonal",
                pharmClass = "هورمون محرک فولیکول (FSH)",
                therapeuticClass = "محرک تخمک‌گذاری، درمان ناباروری",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "درمان ناباروری در الیگواوولاسیون/آن‌اوولاسیون؛ تحریک تخمک‌گذاری در روش‌های ART",
                adultDoseDisplay = "تزریق زیرجلدی با دوز فردی و بر اساس پاسخ بیمار؛ در کتاب برنامه‌های جداگانه برای ناباروری و ART و افزایش تدریجی آمده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، FSH بالا، اختلال کنترل‌نشده تیروئید یا آدرنال، تومورهای وابسته به هورمون‌های جنسی، تومور هیپوفیز، خونریزی رحمی با علت ناشناخته",
                precautions = "آسم، بیماری قلبی و ریوی، اختلالات همراه با تشنج، میگرن، PCOS، اختلال شدید عملکرد کلیه",
                sideEffects = "CNS: سردرد، سرگیجه؛ GI: درد شکم، تهوع، اسهال، سوءهاضمه، یبوست؛ CV: ترومبوفلبیت، ترومبوآمبولی و آمبولی ریه؛ GU: تحریک بیش از حد تخمدان، درد پستان، خونریزی واژینال/رحمی و درد لگن؛ Resp: سینوزیت، فارنژیت، رینیت، سرفه؛ Skin: درد و التهاب محل تزریق، آکنه؛ سایر: درد پشت، تب، گرگرفتگی، ضعف",
                antidote = "ندارد",
                drugInteractions = "مورد خاصی گزارش نشده است.",
                nursingConsiderations = "فقط زیرجلدی تزریق شود؛ پیش از درمان بررسی متخصص زنان و غدد و هیستروسالپنگوگرام انجام شود؛ رشد فولیکول و استرادیول پایش شود؛ در سندرم تحریک بیش از حد تخمدان دارو قطع و بیمار بستری شود.",
                calculationMethod = "fixed",
                doseValue = 75.0,
                concentrationMgMl = null,
                maxSafeDose = 450.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 335. Follitropin Beta
            Drug(
                drugName = "فولیتروپین بتا",
                genericNameEn = "Follitropin Beta",
                tradeNames = "Follistim",
                pharmClass = "هورمون محرک فولیکول (FSH)",
                therapeuticClass = "محرک تخمک‌گذاری، درمان ناباروری",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "تحریک تخمک‌گذاری در روش‌های ART برای ایجاد فولیکول‌های متعدد؛ تحریک تخمک‌گذاری",
                adultDoseDisplay = "تزریق زیرجلدی یا عضلانی با مقدار اولیه و تنظیم بعدی بر اساس پاسخ تخمدان؛ رژیم‌های چندروزه و محدودیت‌های مصرف در کتاب آمده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، FSH بالا، اختلال کنترل‌نشده تیروئید یا آدرنال، تومورهای وابسته به هورمون‌های جنسی، تومور هیپوفیز، خونریزی رحمی با علت ناشناخته",
                precautions = "آسم، بیماری‌های قلبی و ریوی، اختلالات همراه تشنج، میگرن، PCOS، اختلال شدید کلیه",
                sideEffects = "CNS: سردرد و سرگیجه؛ GI: درد شکم، تهوع، اسهال، سوءهاضمه، یبوست؛ CV: ترومبوفلبیت، ترومبوآمبولی، آمبولی ریه؛ GU: تحریک بیش از حد تخمدان، درد پستان، خونریزی واژینال/رحمی، درد لگنی؛ Skin: درد/التهاب محل تزریق و آکنه؛ Resp: سینوزیت، فارنژیت، رینیت و سرفه؛ سایر: درد پشت، تب، گرگرفتگی و ضعف",
                antidote = "ندارد",
                drugInteractions = "مورد خاصی گزارش نشده است.",
                nursingConsiderations = "محلول پس از رقیق‌سازی باید بلافاصله مصرف شود؛ از تکان شدید خودداری شود؛ در دمای ۲–۸ درجه و دور از نور نگهداری گردد؛ پایش تخمدان و علائم تحریک بیش از حد انجام شود.",
                calculationMethod = "fixed",
                doseValue = 75.0,
                concentrationMgMl = null,
                maxSafeDose = 450.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 336. Fomepizole
            Drug(
                drugName = "فومپیزول",
                genericNameEn = "Fomepizole",
                tradeNames = "Antizol",
                pharmClass = "مهارکننده آنزیم الکل دهیدروژناز",
                therapeuticClass = "آنتی‌دوت مسمومیت با اتیلن گلیکول و متانول",
                pregnancyCategory = "C",
                isHighRisk = true,
                availableForms = "تزریقی",
                indications = "مسمومیت با اتیلن گلیکول یا متانول",
                adultDoseDisplay = "انفوزیون وریدی با دوز آغازین و سپس فواصل منظم؛ در همودیالیز فاصله تجویز تغییر می‌کند. رژیم کامل در کتاب بر اساس سطح سم و دیالیز توضیح داده شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به دارو یا پیرازول‌ها",
                precautions = "کودکان، سالمندان",
                sideEffects = "CNS: سردرد، سرگیجه، خواب‌آلودگی، تشنج، آژیتاسیون، نیستاگموس، اضطراب؛ GI: تهوع، اسهال، استفراغ، سوءهاضمه، افزایش اشتها، درد شکم و سکسکه؛ CV: برادی‌کاردی، تاکی‌کاردی، فلبیت، هیپوتانسیون، شوک؛ EENT: طعم فلزی و تاری موقت دید؛ Hem: ائوزینوفیلی، آنمی و DIC",
                antidote = "ندارد",
                drugInteractions = "مورد خاصی گزارش نشده است.",
                nursingConsiderations = "دارو باید رقیق و طی انفوزیون مناسب تجویز شود؛ محلول تغییررنگ‌داده، کدر یا حاوی ذرات استفاده نشود؛ گازهای خون، BUN، کراتینین، الکترولیت‌ها و سطح مواد سمی پایش شوند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 15.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 337. Formoterol Fumarate
            Drug(
                drugName = "فورموترول فومارات",
                genericNameEn = "Formoterol Fumarate",
                tradeNames = "Oxis-Foradil",
                pharmClass = "ترکیب سمپاتومیمتیک، آگونیست بتا۲ طولانی‌اثر",
                therapeuticClass = "گشادکننده برونش",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "پودر استنشاقی؛ کپسول استنشاقی",
                indications = "آسم و پیشگیری از برونکواسپاسم، پیشگیری از برونکواسپاسم ناشی از ورزش، COPD",
                adultDoseDisplay = "استنشاق از راه دهانی در فواصل منظم؛ برای پیشگیری ناشی از ورزش قبل از فعالیت و برای آسم/COPD با برنامه منظم طبق کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "نارسایی عروق کرونر، آریتمی، هیپرتانسیون و اختلالات قلبی‌عروقی",
                sideEffects = "CNS: سردرد، ترمور، آژیتاسیون؛ GI: سوزش سردل، تهوع، استفراغ و اسهال؛ CV: تاکی‌کاردی، تپش قلب و آریتمی بطنی؛ EENT/Resp: عفونت راه‌های تنفسی، سرفه و برونکواسپاسم پارادوکسیکال؛ سایر: حساسیت، درد پشت و مفاصل، میالژی",
                antidote = "ندارد",
                drugInteractions = "آگونیست‌های بتا‌آدرنرژیک و تئوفیلین ممکن است عوارض قلبی را افزایش دهند؛ زانتین‌ها، استروئیدها و دیورتیک‌ها هیپوکالمی را تشدید می‌کنند؛ MAOI و ضدافسردگی سه‌حلقه‌ای خطر عوارض قلبی را افزایش می‌دهند.",
                nursingConsiderations = "برای حمله حاد آسم استفاده نشود؛ قبل از مصرف وسیله را طبق دستور آماده/تکان دهید؛ ضربان قلب پایش شود؛ در برونکواسپاسم پارادوکسیکال دارو فوراً قطع شود.",
                calculationMethod = "fixed",
                doseValue = 0.012,
                concentrationMgMl = null,
                maxSafeDose = 0.024,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 338. Fosfestrol (as Tetrasodium Salt)
            Drug(
                drugName = "فوسفسترول",
                genericNameEn = "Fosfestrol (as Tetrasodium Salt)",
                tradeNames = "Stilphostrol, Honvol",
                pharmClass = "استروژن",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "X",
                isHighRisk = false,
                availableForms = "قرص؛ تزریقی",
                indications = "سرطان پروستات",
                adultDoseDisplay = "مصرف خوراکی یا وریدی با رژیم‌های متفاوت؛ کتاب برنامه‌های خوراکی و انفوزیون وریدی و نگهدارنده را ذکر کرده است. نیاز به تأیید پزشک.",
                contraindications = "ترومبوفلبیت، سرطان‌های وابسته به استروژن، خونریزی ژنیتال غیرطبیعی تشخیص‌داده‌نشده، حاملگی، شیردهی",
                precautions = "میگرن، تشنج، آسم، اختلال کلیه، کبد یا قلب، ندول یا بیماری فیبروکیستیک پستان و سابقه خانوادگی سرطان پستان",
                sideEffects = "CNS: سردرد، سرگیجه، افسردگی، لتارژی؛ GI: تهوع، استفراغ، کرامپ، نفخ، اسهال، یبوست، تغییر اشتها؛ CV: ترومبوفلبیت، ترومبوآمبولی، هیپرتانسیون، ادم و افزایش خطر آمبولی ریه/MI؛ EENT: تشدید میوپی و آستیگماتیسم؛ GU: تغییر خونریزی قاعدگی، آمنوره، کاندیدیاز واژینال، کاهش لیبیدو، ژنیکوماستی و ناتوانی جنسی؛ Derm: کهیر، آکنه، ملاسما، چربی پوست، هیرسوتیسم، سبوره و ریزش مو؛ سایر: یرقان کلستاتیک، هیپرگلیسمی، هیپرکلسمی",
                antidote = "ندارد",
                drugInteractions = "باربیتورات‌ها و ریفامپین اثر درمانی را کاهش می‌دهند؛ نیاز به ضدانعقادهای خوراکی و داروهای کاهنده قند و انسولین ممکن است افزایش یابد.",
                nursingConsiderations = "از نظر احتباس مایع، ترومبوآمبولی و اختلال عملکرد کبد پایش شود؛ در افسردگی شدید یا اختلال ترومبوآمبولیک دارو قطع شود؛ حساسیت به نور به بیمار آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 300.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 339. Furazolidone
            Drug(
                drugName = "فورازولیدون",
                genericNameEn = "Furazolidone",
                tradeNames = "Furoxone",
                pharmClass = "مشتقات نیتروفورازون",
                therapeuticClass = "ضدباکتری و ضد تک‌یاخته",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص؛ سوسپانسیون",
                indications = "گاستروآنتریت و درمان کمکی وبا",
                adultDoseDisplay = "مصرف خوراکی به‌صورت چند نوبت در روز و برای دوره کوتاه؛ رژیم‌های سنی مختلف در کتاب ذکر شده‌اند. نیاز به تأیید پزشک.",
                contraindications = "شیرخوار زیر یک ماه؛ حساسیت مفرط",
                precautions = "کمبود G6PD",
                sideEffects = "CNS: سردرد، ضعف؛ GI: تهوع، استفراغ، کولیت و خارش مقعد؛ Hem: همولیز در کمبود G6PD",
                antidote = "ندارد",
                drugInteractions = "همراه سمپاتومیمتیک‌ها یا غذاهای حاوی تیرامین می‌تواند حمله فشار خون ایجاد کند؛ ضدافسردگی‌های سه‌حلقه‌ای خطر سایکوز توکسیک دارند؛ اثر کاهنده قند انسولین و سولفونیل‌اوره‌ها ممکن است افزایش یابد؛ پتیدین می‌تواند واکنش‌های وخیم و غیرقابل پیش‌بینی ایجاد کند.",
                nursingConsiderations = "در ظرف مقاوم به نور نگهداری شود؛ تهوع و استفراغ پایش شود؛ آب و الکترولیت جایگزین شوند؛ در علائم آنمی همولیتیک مصرف قطع شود؛ از غذاهای حاوی تیرامین پرهیز آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 100.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 340. Glycerol (Glycerine)
            Drug(
                drugName = "گلیسیرین",
                genericNameEn = "Glycerol (Glycerine)",
                tradeNames = "Fleet Babylax/Glycerol/Glyrol",
                pharmClass = "تری‌هیدریک الکل",
                therapeuticClass = "ملین اسموتیک",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "شیاف؛ فرآورده فله",
                indications = "یبوست در بزرگسالان و کودکان",
                adultDoseDisplay = "استفاده رکتال به‌صورت شیاف یا تنقیه بر اساس سن و فرآورده؛ کتاب رژیم‌های جداگانه سنی دارد. نیاز به تأیید پزشک.",
                contraindications = "دهیدراتاسیون شدید، درد شکمی با علت نامعلوم، استفراغ، علائم آپاندیسیت، گیرکردن مدفوع، شکم حاد، انسداد روده",
                precautions = "بیماران با پارگی رکتوم یا شقاق مقعد",
                sideEffects = "GI: پرخونی مخاط رکتوم، ناراحتی رکتوم",
                antidote = "ندارد",
                drugInteractions = "اطلاعاتی موجود نیست.",
                nursingConsiderations = "مصرف بیش از نیاز و استفاده طولانی‌مدت ارزیابی شود؛ در فرآورده‌های رکتال جذب سیستمیک ناچیز است.",
                calculationMethod = "fixed",
                doseValue = 2.0,
                concentrationMgMl = null,
                maxSafeDose = 4.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 341. Gold Sodium Thiomalate
            Drug(
                drugName = "گلد سدیم تیومالات",
                genericNameEn = "Gold Sodium Thiomalate",
                tradeNames = "Aurolate",
                pharmClass = "املاح طلا",
                therapeuticClass = "ضد آرتریت",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "آرتریت روماتوئید، آرتریت پسوریاتیک، روماتیسم پالندرومیک، پمفیگوس طبق کتاب",
                adultDoseDisplay = "تزریق عضلانی با رژیم آغازین و افزایش تدریجی و سپس نگهدارنده با فواصل طولانی‌تر؛ برنامه درمان بر اساس پاسخ و سمیت در کتاب آمده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، هپاتیت، درماتیت اکسفولیاتیو، سابقه مسمومیت شدید با طلا/فلزات سنگین، دیابت شدید کنترل‌نشده، بیماری کلیوی، اختلال کبدی، نارسایی قلبی کنترل‌نشده، هیپرتانسیون واضح، SLE، کولیت، سندرم شوگرن، کهیر یا اگزما و بیماری‌های خونریزی‌دهنده",
                precautions = "سابقه راش دارویی، سن بالای ۵۰ سال",
                sideEffects = "CNS: کنفوزیون، توهم، تشنج؛ GI: کرامپ، بی‌اشتهایی، اسهال، طعم فلزی، تهوع و استفراغ، استوماتیت؛ CV: برادی‌کاردی، هیپوتانسیون؛ EENT: رسوب طلا در قرنیه و زخم قرنیه؛ GU: نارسایی حاد کلیه، نفریت، سندرم نفروتیک و پروتئینوری؛ Hem: زردی؛ Derm: درماتیت و تعریق",
                antidote = "کورتیکواستروئیدها، دیمرکاپرول یا پنی‌سیلامین در واکنش‌های شدید طبق متن کتاب",
                drugInteractions = "همراه داروهای مولد دیسکرازی خونی سمیت خونی را افزایش می‌دهد؛ نور خورشید و UV خطر حساسیت به نور را افزایش می‌دهند.",
                nursingConsiderations = "تزریق عضلانی در عضله گلوتئال؛ پس از تزریق بیمار مدتی درازکش و تحت نظر باشد؛ پیش از درمان تست بارداری انجام شود؛ پایش خون و کلیه و کبد و توجه به استوماتیت و راش ضروری است.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 50.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 342. Gonadorelin
            Drug(
                drugName = "گونادورلین",
                genericNameEn = "Gonadorelin",
                tradeNames = "Factrel/Lutrepulse",
                pharmClass = "هورمون آزادکننده گنادوتروپین‌ها",
                therapeuticClass = "محرک باروری",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "آمنوره و ناباروری ناشی از آزادشدن غیرطبیعی GnRH",
                adultDoseDisplay = "انفوزیون پالسی زیرجلدی یا وریدی با تکرارهای منظم تا دستیابی به بارداری یا طبق حداکثر دوره ذکر‌شده در کتاب. نیاز به تأیید پزشک.",
                contraindications = "پرولاکتینومای هیپوفیز، کیست تخمدان، سایر علل آنوولاسیون غیرهیپوتالاموسی، تومورهای وابسته به هورمون",
                precautions = "سندرم تخمدان پلی‌کیستیک",
                sideEffects = "CNS: سردرد، سبکی سر، تغییرات خلق؛ GI: تهوع و ناراحتی شکم؛ GU: سندرم تحریک بیش از حد تخمدان، خشکی واژن",
                antidote = "ندارد",
                drugInteractions = "همزمانی با داروهای محرک تخمک‌گذاری توصیه نشده؛ هورمون‌های جنسی و گلوکوکورتیکوئیدها ممکن است ترشح گنادوتروپین را مهار کنند.",
                nursingConsiderations = "پیش و حین درمان تخمدان‌ها با سونوگرافی بررسی شوند؛ محل تزریق هر ۴۸ ساعت تغییر کند؛ علائم تحریک بیش از حد تخمدان پایش شود.",
                calculationMethod = "fixed",
                doseValue = 0.1,
                concentrationMgMl = 0.1,
                maxSafeDose = 0.5,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 343. Granisetron Hydrochloride
            Drug(
                drugName = "گرانیسترون هیدروکلراید",
                genericNameEn = "Granisetron Hydrochloride",
                tradeNames = "Kytril",
                pharmClass = "آنتاگونیست انتخابی گیرنده 5-HT3",
                therapeuticClass = "ضد تهوع و ضد استفراغ",
                pregnancyCategory = "B",
                isHighRisk = false,
                availableForms = "قرص؛ تزریقی",
                indications = "پیشگیری تهوع و استفراغ ناشی از شیمی‌درمانی؛ تهوع و استفراغ بعد از عمل جراحی",
                adultDoseDisplay = "مصرف خوراکی یا تزریق وریدی بر اساس نوع اندیکاسیون و زمان‌بندی نسبت به شیمی‌درمانی یا جراحی؛ رژیم‌های مختلف در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "انسداد روده، اختلالات ریتم قلب و طولانی بودن QT",
                sideEffects = "CNS: اضطراب، ضعف، تحریک CNS، گیجی، تب، سردرد، بی‌خوابی، درد و خواب‌آلودگی؛ GI: درد شکمی، یبوست، کاهش اشتها، اسهال، سوءهاضمه، نفخ، تهوع، اختلال چشایی، استفراغ؛ CV: برادی‌کاردی، هیپرتانسیون، هیپوتانسیون؛ GU: UTI و الیگوری؛ Hem: آنمی، لکوسیتوز، ترومبوسیتوپنی؛ Resp: سرفه و افزایش خلط؛ Derm: آلوپسی، درماتیت و راش",
                antidote = "ندارد",
                drugInteractions = "ترکیبات گیاهی حاوی Horehound ممکن است اثرات سروتونرژیک را تقویت کنند.",
                nursingConsiderations = "با داروهای دیگر مخلوط نشود مگر سازگاری مشخص باشد؛ محلول رقیق‌شده طبق شرایط کتاب نگهداری شود؛ در اختلال کبدی یا کلیوی طبق متن نیاز به تنظیم دوز ندارد.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 344. Griseofulvin
            Drug(
                drugName = "گریزئوفولوین",
                genericNameEn = "Griseofulvin",
                tradeNames = "Grifulvin V",
                pharmClass = "آنتی‌بیوتیک پنی‌سیلیوم",
                therapeuticClass = "ضد قارچ",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص",
                indications = "عفونت‌های قارچی تینه‌آی بدن، سر و کشاله ران؛ عفونت‌های قارچی کچلی پا؛ طبق کتاب درمان برخی عفونت‌های ناخن",
                adultDoseDisplay = "مصرف خوراکی بر اساس محل عفونت و وزن/سن؛ دوره درمان بسته به محل درگیری از چند هفته تا چند ماه تغییر می‌کند. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط، حاملگی، نارسایی کلیوی",
                precautions = "پورفیری، اختلال عملکرد کبد",
                sideEffects = "CNS: گیجی، خستگی، سردرد، بی‌خوابی و کنفوزیون؛ GI: خونریزی، اسهال، درد اپی‌گاستر، نفخ، تهوع و استفراغ؛ EENT: برفک دهان و کاهش موقت شنوایی؛ Hep: سمیت کبدی؛ GU: بی‌نظمی قاعدگی و پروتئینوری؛ Hem: گرانولوسیتوپنی و لکوپنی؛ Derm: حساسیت به نور، کهیر و راش",
                antidote = "ندارد",
                drugInteractions = "باربیتورات‌ها جذب را مختل می‌کنند؛ سیکلوسپورین و سالیسیلات‌ها ممکن است سطحشان کاهش یابد؛ غذای چرب جذب را افزایش می‌دهد.",
                nursingConsiderations = "درمان حتی پس از رفع سریع علائم کامل شود؛ از نور شدید خورشید و الکل در طول درمان پرهیز شود؛ CBC و عملکرد کبد و کلیه به‌طور دوره‌ای پایش شود.",
                calculationMethod = "fixed",
                doseValue = 500.0,
                concentrationMgMl = null,
                maxSafeDose = 1000.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 345. Hepatitis B Immune Globulin
            Drug(
                drugName = "ایمنوگلوبولین B هپاتیت",
                genericNameEn = "Hepatitis B Immune Globulin",
                tradeNames = "Bay Hep B/Nabi-HB",
                pharmClass = "سرم ایمنی",
                therapeuticClass = "پروفیلاکسی هپاتیت B",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "پیشگیری پس از مواجهه با هپاتیت B",
                adultDoseDisplay = "تزریق عضلانی پس از مواجهه و تکرار طبق برنامه زمانی کتاب. نیاز به تأیید پزشک.",
                contraindications = "سابقه واکنش آنافیلاکتیک به سرم ایمنی یا واکنش حساسیتی شدید",
                precautions = "ترومبوسیتوپنی شدید یا اختلالات انعقادی",
                sideEffects = "Derm: درد و حساسیت محل تزریق، کهیر",
                antidote = "ندارد",
                drugInteractions = "می‌تواند با پاسخ به واکسن‌های ویروسی زنده تداخل کند؛ طبق کتاب واکسن زنده باید با فاصله زمانی مناسب داده شود.",
                nursingConsiderations = "اپی‌نفرین برای درمان آنافیلاکسی در دسترس باشد؛ تزریق وریدی می‌تواند واکنش شدید و حتی کشنده ایجاد کند؛ در صورت تزریق همزمان با واکسن هپاتیت B، محل‌ها جدا باشند.",
                calculationMethod = "weight_mg_kg",
                doseValue = 0.06,
                concentrationMgMl = 1.0,
                maxSafeDose = 5.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 346. Hepatitis B Vaccine
            Drug(
                drugName = "واکسن هپاتیت B",
                genericNameEn = "Hepatitis B Vaccine",
                tradeNames = "Engerix-B/Recombivax HB",
                pharmClass = "واکسن",
                therapeuticClass = "پروفیلاکسی هپاتیت B",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "تزریقی",
                indications = "ایمن‌سازی فعال علیه عفونت ناشی از ساب‌تایپ‌های هپاتیت B و پیشگیری قبل و بعد از مواجهه",
                adultDoseDisplay = "تزریق عضلانی در برنامه چندمرحله‌ای با فواصل ماهانه مشخص در کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط به مخمر",
                precautions = "عفونت فعال، بیماری یا نارسایی شدید قلبی یا ریوی",
                sideEffects = "CNS: گیجی، سردرد، بی‌خوابی، نوروپاتی، پارستزی و تب خفیف؛ GI: بی‌اشتهایی، تهوع و استفراغ؛ EENT: فارنژیت",
                antidote = "ندارد",
                drugInteractions = "کورتیکواستروئیدها، داروهای سرکوب‌کننده ایمنی و پرتودرمانی ممکن است پاسخ ایمنی واکسن را مختل کنند.",
                nursingConsiderations = "اپی‌نفرین برای آنافیلاکسی در دسترس باشد؛ تزریق دلتوئید طبق کتاب پاسخ بهتری دارد؛ واکنش‌های بعد از تزریق و وضعیت عمومی بیمار پایش شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 1.0,
                maxSafeDose = 1.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 347. Hexamethylmelamine
            Drug(
                drugName = "هگزامتیل‌ملامین",
                genericNameEn = "Hexamethylmelamine",
                tradeNames = "Hexalen",
                pharmClass = "مشتق تریازین",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کپسول",
                indications = "درمان تسکینی سرطان تخمدان مقاوم به سیس‌پلاتین و سایر داروهای آلکیله‌کننده یا بیماری عودکننده",
                adultDoseDisplay = "مصرف خوراکی منقسم در طول روز و به‌صورت دوره‌های چند هفته‌ای طبق برنامه کتاب. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط",
                precautions = "حاملگی و کودکان",
                sideEffects = "CNS: تشنج، ترمور، نوروپاتی محیطی، آتاکسی؛ GI: تهوع و استفراغ؛ Hep: افزایش آنزیم‌های کبدی؛ Hem: لکوپنی، ترومبوسیتوپنی و آنمی؛ Derm: راش و خارش",
                antidote = "ندارد",
                drugInteractions = "با مهارکننده‌های MAO از مصرف خودداری شود.",
                nursingConsiderations = "در صورت تداوم سمیت عصبی با وجود کاهش دوز، دارو متوقف شود؛ بعد از غذا مصرف شود؛ CBC، پلاکت و آزمایش‌های کبدی به‌طور منظم پایش شوند.",
                calculationMethod = "bsa_mg_m2",
                doseValue = 260.0,
                concentrationMgMl = null,
                maxSafeDose = 300.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 348. Homatropine HBr
            Drug(
                drugName = "هوماتروپین HBr",
                genericNameEn = "Homatropine HBr",
                tradeNames = "AK-Homatropine/Homatrine/Homatrocel/Isopto Homatropine",
                pharmClass = "آنتی‌کولینرژیک",
                therapeuticClass = "گشادکننده مردمک، سیکلوپلژیک",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قطره چشمی",
                indications = "میدریاز برای معاینات چشمی، سیکلوپلژی برای تعیین عیب انکساری، وضعیت‌های التهابی عنبیه/جسم مژگانی/مشیمیه و برخی کاربردهای قبل و بعد از عمل",
                adultDoseDisplay = "قطره چشمی چند بار در فواصل کوتاه یا چندساعته بسته به اندیکاسیون؛ رژیم‌های متفاوت برای تعیین عیب انکساری و یووئیت در کتاب آمده است. نیاز به تأیید پزشک.",
                contraindications = "گلوکوم زاویه باریک و افراد مستعد؛ کودکان زیر سن ذکر‌شده در کتاب",
                precautions = "افزایش فشار داخل چشم، کودکان، سالمندان یا ناتوان، هیپرتانسیون، هیپرتیروئیدی، دیابت، بیماری قلبی",
                sideEffects = "CNS/EENT: افزایش فشار داخل چشم، تاری دید و فوتوفوبیا؛ مصرف طولانی: تحریک، احتقان، ادم و اگزما؛ مصرف بیش از حد: علائم مسمومیت آتروپین شامل خشکی، برافروختگی، تاکی‌کاردی، توهم و اغتشاش شعور",
                antidote = "فیزوستیگمین برای بلوک اثرات ضد موسکارینی طبق متن کتاب",
                drugInteractions = "با کاربا کول، مهارکننده‌های کولین‌استراز و پیلوکارپین می‌تواند از اثرات ضدگلوکوم آنها بکاهد.",
                nursingConsiderations = "برای کاهش جذب سیستمیک پس از چکاندن بر مجرای اشکی فشار ملایم داده شود؛ دوز از حد توصیه‌شده بیشتر نشود؛ تاری دید و فوتوفوبیا پایش شود.",
                calculationMethod = "fixed",
                doseValue = 1.0,
                concentrationMgMl = 20.0,
                maxSafeDose = 2.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 349. Hydroxychloroquine Sulfate
            Drug(
                drugName = "هیدروکسی‌کلروکین سولفات",
                genericNameEn = "Hydroxychloroquine Sulfate",
                tradeNames = "Plaquenil",
                pharmClass = "۴-آمینوکینولین",
                therapeuticClass = "ضد مالاریا، ضدالتهاب",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "قرص",
                indications = "پروفیلاکسی و درمان مالاریا؛ درمان آرتریت روماتوئید و لوپوس اریتماتوز؛ برخی کاربردهای پوستی طبق کتاب",
                adultDoseDisplay = "مصرف خوراکی با رژیم‌های متفاوت بر اساس بیماری؛ برای مالاریا، لوپوس و آرتریت روماتوئید برنامه‌های جداگانه در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت به ترکیبات کینولین، تغییرات شبکیه یا میدان بینایی ناشی از آنها، پسوریازیس، پورفیری، درمان طولانی‌مدت در کودکان",
                precautions = "بیماری کبدی، الکلیسم، داروهای هپاتوتوکسیک، اختلال کلیوی، اسیدوز متابولیک و استعداد درماتیت",
                sideEffects = "CNS: ضعف عضلانی، ورتیگو، وزوز، کری عصبی، سردرد، تغییرات خلق و رتینوپاتی؛ GI: بی‌اشتهایی، تهوع، استفراغ، اسهال، کرامپ و کاهش وزن؛ Hem: آگرانولوسیتوز، ترومبوسیتوپنی و آنمی آپلاستیک؛ Skin: سفیدشدن یا ریزش مو، پیگمانتاسیون، راش و خارش",
                antidote = "ندارد",
                drugInteractions = "آنتی‌اسیدهای آلومینیوم/منیزیم و ملین‌ها جذب را کاهش می‌دهند؛ فاصله چندساعته توصیه‌شده در کتاب رعایت شود؛ ممکن است با پاسخ به واکسن هاری تداخل کند.",
                nursingConsiderations = "همراه غذا یا شیر برای کاهش ناراحتی گوارشی؛ معاینه پایه و دوره‌ای چشم و شمارش سلول‌های خونی در درمان طولانی؛ در بروز علائم بینایی، شنوایی یا خونریزی/کبودی غیرطبیعی ارزیابی فوری.",
                calculationMethod = "fixed",
                doseValue = 200.0,
                concentrationMgMl = null,
                maxSafeDose = 400.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 350. Hydroxyurea
            Drug(
                drugName = "هیدروکسی‌اوره",
                genericNameEn = "Hydroxyurea",
                tradeNames = "Hydrea",
                pharmClass = "آنتی‌متابولیت",
                therapeuticClass = "ضد نئوپلاسم",
                pregnancyCategory = "D",
                isHighRisk = false,
                availableForms = "کپسول",
                indications = "سرطان تخمدان عودکننده/متاستاتیک یا غیرقابل جراحی؛ کمک به رادیوتراپی برای برخی سرطان‌های سلول سنگفرشی؛ برخی کاربردهای ذکر‌شده در کتاب مانند پسوریازیس",
                adultDoseDisplay = "مصرف خوراکی با رژیم وزن‌محور و فواصل متغیر طبق نوع بیماری؛ کتاب رژیم‌های متفاوت برای درمان تسکینی ذکر کرده است. نیاز به تأیید پزشک.",
                contraindications = "حاملگی، کودکان، سرکوب مغز استخوان",
                precautions = "مصرف اخیر داروهای سیتوتوکسیک یا پرتودرمانی، اختلال کلیوی، سالمندان، سابقه نقرس",
                sideEffects = "CNS: سردرد، سرگیجه، اختلال جهت‌یابی، خواب‌آلودگی، توهم و تشنج؛ GI: استوماتیت، بی‌اشتهایی، تهوع، استفراغ، اسهال، یبوست؛ Hem: سرکوب مغز استخوان؛ Skin: راش، اریتم و آلوپسی؛ سایر: اختلال توبولی کلیه، افزایش BUN/کراتینین، هیپراوریسمی، تب و اختلال آنزیم‌های کبدی",
                antidote = "ندارد",
                drugInteractions = "با دیدانوزین، ایندیناویر و استاوودین ممکن است پانکراتیت کشنده ایجاد شود.",
                nursingConsiderations = "CBC، پلاکت و عملکرد کلیه و کبد پیش از درمان و به‌طور دوره‌ای بررسی شود؛ در صورت کاهش شدید سلول‌های خونی درمان طبق معیارهای کتاب قطع شود؛ به بیمار توصیه به دریافت مایعات کافی و گزارش تب، خونریزی و علائم گوارشی شود.",
                calculationMethod = "weight_mg_kg",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 80.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            // 351. Hydroxyzine HCl
            Drug(
                drugName = "هیدروکسی‌زین HCl",
                genericNameEn = "Hydroxyzine HCl",
                tradeNames = "Atarax/Atozine/Durra/E-uista/Hyzine-50/Orgatra/Uistacon/Uistaject",
                pharmClass = "آنتی‌هیستامین",
                therapeuticClass = "ضدخارش، ضداضطراب، ضد استفراغ",
                pregnancyCategory = "C",
                isHighRisk = false,
                availableForms = "تزریقی؛ قرص روکش‌دار؛ شربت",
                indications = "تسکین اضطراب، کنترل تهوع و استفراغ، کاهش نیاز به نارکوتیک پیش/پس از جراحی یا زایمان، خارش ناشی از وضعیت‌های آلرژیک، و برخی موارد علائم محرومیت الکل",
                adultDoseDisplay = "مصرف خوراکی یا عضلانی در چند نوبت روزانه بر اساس اندیکاسیون؛ رژیم‌های جداگانه برای اضطراب، خارش و تهوع در کتاب ذکر شده است. نیاز به تأیید پزشک.",
                contraindications = "حساسیت مفرط؛ استفاده به‌تنهایی برای درمان سایکوز یا افسردگی",
                precautions = "سابقه آلرژی‌ها، سالمندان",
                sideEffects = "CNS: خواب‌آلودگی، تسکین، سرگیجه، سردرد، بی‌قراری حرکتی، لرزش و تشنج؛ Hypersensitivity: کهیر، دیسپنه، فشار قفسه سینه، ویزینگ و بثورات؛ سایر: فلبیت، همولیز، ترومبوز و گانگرن در تزریق تصادفی داخل عروقی",
                antidote = "ندارد",
                drugInteractions = "الکل و سایر مضعف‌های CNS اثر تضعیف CNS را افزایش می‌دهند؛ ضدافسردگی‌های سه‌حلقه‌ای و سایر آنتی‌کولینرژیک‌ها اثر جمع‌شونده دارند؛ ممکن است اثرات منقبض‌کنندگی اپی‌نفرین را مهار کند.",
                nursingConsiderations = "تزریق باید عمیق عضلانی باشد؛ از تزریق زیرجلدی، داخل‌شریانی یا داخل‌وریدی خودداری شود؛ محل ترجیحی در بالغین طبق کتاب گلوتئال یا ران است؛ خواب‌آلودگی و خشکی دهان پایش شود؛ از الکل و فعالیت‌های خطرناک پرهیز آموزش داده شود.",
                calculationMethod = "fixed",
                doseValue = 25.0,
                concentrationMgMl = 25.0,
                maxSafeDose = 100.0,
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = "2026-09-04",
                source = "داروهای ژنریک.pdf"
            ),

            Drug(
                drugName = "ونکومایسین هیدروکلراید",
                genericNameEn = "Vancomycin HCl",
                tradeNames = "Vancocin",
                pharmClass = "گلیکوپپتید",
                therapeuticClass = "آنتی‌بیوتیک ضد باکتری‌های گرم مثبت",
                pregnancyCategory = "C",
                calculationMethod = "weight_mg_kg",
                doseValue = 15.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 2000.0,
                adultDoseDisplay = "15-20 mg/kg IV Q8-12H (Max 2g/dose)",
                indications = "MRSA infections, severe Gram-positive bacterial sepsis, endocarditis",
                contraindications = "Known hypersensitivity to vancomycin",
                antidote = "None (TDM / Hemodialysis in toxic levels)",
                drugInteractions = "Aminoglycosides, Loop diuretics, Cisplatin (increased nephrotoxicity)",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                isHighRisk = true,
                renalAdjustmentsJson = vancRenalJson,
                source = sourceRef
            ),
            Drug(
                drugName = "مروپنم",
                genericNameEn = "Meropenem",
                tradeNames = "Merrem",
                pharmClass = "کارباپنم",
                therapeuticClass = "آنتی‌بیوتیک وسیع‌الطیف",
                pregnancyCategory = "B",
                calculationMethod = "weight_mg_kg",
                doseValue = 20.0,
                concentrationMgMl = 50.0,
                maxSafeDose = 2000.0,
                adultDoseDisplay = "1000 mg IV Q8H (20 mg/kg in pediatrics)",
                indications = "Complicated intra-abdominal infections, bacterial meningitis, febrile neutropenia",
                contraindications = "Anaphylactic reactions to beta-lactams",
                antidote = "None (Hemodialysis removes ~30%)",
                drugInteractions = "Valproic acid (drastically decreases valproic acid levels), Probenecid",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                isHighRisk = false,
                renalAdjustmentsJson = meroRenalJson,
                source = sourceRef
            ),
            Drug(
                drugName = "انوکساپارین سدیم",
                genericNameEn = "Enoxaparin Sodium",
                tradeNames = "Lovenox, Clexane",
                pharmClass = "هپارین با وزن مولکولی پایین (LMWH)",
                therapeuticClass = "ضد انعقاد",
                pregnancyCategory = "B",
                calculationMethod = "weight_mg_kg",
                doseValue = 1.0,
                concentrationMgMl = 100.0,
                maxSafeDose = 150.0,
                adultDoseDisplay = "1 mg/kg SC Q12H for therapeutic anticoagulation",
                indications = "DVT/PE treatment and prophylaxis, unstable angina, NSTEMI",
                contraindications = "Active major bleeding, history of HIT, severe thrombocytopenia",
                antidote = "Protamine Sulfate (1 mg per 1 mg enoxaparin)",
                drugInteractions = "NSAIDs, Antiplatelets, Warfarin, Thrombolytics",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                isHighRisk = true,
                renalAdjustmentsJson = enoxRenalJson,
                source = sourceRef
            ),
            Drug(
                drugName = "فنتانیل سیترات",
                genericNameEn = "Fentanyl Citrate IV",
                tradeNames = "Sublimaze",
                pharmClass = "مخدر سنتتیک",
                therapeuticClass = "ضد درد مخدر و بیهوشی",
                pregnancyCategory = "C",
                calculationMethod = "infusion_mcg_kg_min",
                doseValue = 0.02,
                concentrationMgMl = 0.05,
                maxSafeDose = 0.1,
                adultDoseDisplay = "25-100 mcg IV Q1-2H or 0.01-0.05 mcg/kg/min continuous infusion",
                indications = "Analgesia for mechanically ventilated ICU patients, procedural sedation",
                contraindications = "Severe respiratory depression, known hypersensitivity",
                antidote = "Naloxone HCl",
                drugInteractions = "CYP3A4 inhibitors, CNS depressants",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                drugClass = "opioid",
                mmeFactor = 100.0,
                isHighRisk = true,
                source = sourceRef
            ),
            Drug(
                drugName = "نوراپی‌نفرین",
                genericNameEn = "Norepinephrine Bitartrate",
                tradeNames = "Levophed",
                pharmClass = "آدرنرژیک آلفا و بتا-۱",
                therapeuticClass = "وازوپرسور و تنگ‌کننده عروق",
                pregnancyCategory = "C",
                calculationMethod = "infusion_mcg_kg_min",
                doseValue = 0.1,
                concentrationMgMl = 0.016,
                maxSafeDose = 0.5,
                adultDoseDisplay = "0.05 - 0.5 mcg/kg/min IV continuous infusion",
                indications = "Severe septic shock, neurogenic shock, profound hypotension",
                contraindications = "Vascular thrombosis, hypoxia, uncorrected hypovolemia",
                antidote = "Phentolamine (for extravasation tissue necrosis)",
                drugInteractions = "Tricyclic antidepressants, Beta-blockers, MAOIs",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                isHighRisk = true,
                source = sourceRef
            ),
            Drug(
                drugName = "دوپامین",
                genericNameEn = "Dopamine HCl",
                tradeNames = "Intropin",
                pharmClass = "اینودیلاتور / وازوپرسور آدرنرژیک",
                therapeuticClass = "محرک قلبی و وازوپرسور",
                pregnancyCategory = "C",
                calculationMethod = "infusion_mcg_kg_min",
                doseValue = 5.0,
                concentrationMgMl = 1.6,
                maxSafeDose = 20.0,
                adultDoseDisplay = "5 mcg/kg/min IV continuous infusion (Titrate 2-20 mcg/kg/min)",
                indications = "Hemodynamic support in shock, hypotension, symptomatic bradycardia",
                contraindications = "Pheochromocytoma, uncorrected tachyarrhythmias, ventricular fibrillation",
                antidote = "Phentolamine (for extravasation / alpha-adrenergic overload)",
                drugInteractions = "MAO inhibitors, Ergot alkaloids, Halogenated anesthetics",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                isHighRisk = true,
                source = sourceRef
            ),
            Drug(
                drugName = "پتاسیم کلراید (KCl)",
                genericNameEn = "Potassium Chloride",
                tradeNames = "K-Dur, Micro-K",
                pharmClass = "مکمل الکترولیتی",
                therapeuticClass = "جبران‌کننده الکترولیت",
                pregnancyCategory = "C",
                calculationMethod = "mEq",
                doseValue = 20.0,
                concentrationMgMl = null,
                maxSafeDose = 40.0,
                adultDoseDisplay = "20 mEq IV infusion in 100mL over 1 hr (Max 40 mEq/dose)",
                indications = "Hypokalemia treatment and prevention",
                contraindications = "Hyperkalemia, severe renal failure, tissue trauma, Addison's disease",
                antidote = "Calcium gluconate, Insulin + Dextrose, Sodium polystyrene sulfonate",
                drugInteractions = "ACE inhibitors, ARBs, Potassium-sparing diuretics (Spironolactone)",
                verifiedBy = verifier,
                approvalDate = appDate,
                fileLastUpdated = lastUpdated,
                isHighRisk = true,
                source = sourceRef
            )
        ) + DrugBatch19To20.getDrugs() + DrugBatch21To22.getDrugs() + DrugBatch23To24.getDrugs() + DrugBatch25To26.getDrugs() + DrugBatch27To28.getDrugs() + DrugBatch29.getDrugs() + DrugBatch30.getDrugs() + DrugBatch31.getDrugs() + DrugBatch32.getDrugs() + DrugBatch33.getDrugs()
    }

    fun parseJson(jsonString: String): List<Drug> {
        val drugs = mutableListOf<Drug>()
        try {
            var fileLastUpdated = ""
            var fileSource = ""

            val jsonArray: JSONArray = if (jsonString.trim().startsWith("{")) {
                val rootObj = JSONObject(jsonString)
                fileLastUpdated = rootObj.optString("file_last_updated", "")
                fileSource = rootObj.optString("source", "")
                if (rootObj.has("drugs")) {
                    rootObj.getJSONArray("drugs")
                } else {
                    JSONArray()
                }
            } else {
                JSONArray(jsonString)
            }

            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val renalArr = if (obj.has("renal_adjustment") && !obj.isNull("renal_adjustment")) {
                    obj.getJSONArray("renal_adjustment").toString()
                } else if (obj.has("renal_adjustments") && !obj.isNull("renal_adjustments")) {
                    obj.getJSONArray("renal_adjustments").toString()
                } else null

                val highRisk = obj.optBoolean("is_high_risk", obj.optBoolean("isHighRisk", false))
                val drugName = obj.optString("drug_name", obj.optString("drugName", "نامشخص"))
                val genericEn = obj.optString("generic_name_en", obj.optString("genericNameEn", ""))
                val tradeNames = obj.optString("trade_names", obj.optString("tradeNames", ""))
                val pharmClass = obj.optString("pharm_class", obj.optString("pharmClass", ""))
                val therapeuticClass = obj.optString("therapeutic_class", obj.optString("therapeuticClass", ""))
                val pregnancyCat = obj.optString("pregnancy_category", obj.optString("pregnancyCategory", ""))
                val availableForms = obj.optString("available_forms", obj.optString("availableForms", ""))
                val adultDose = obj.optString("adult_dose_display", obj.optString("adultDoseDisplay", ""))
                val indications = obj.optString("indications", "")
                val contraindications = obj.optString("contraindications", "")
                val precautions = obj.optString("precautions", "")
                val sideEffects = when {
                    obj.optJSONObject("side_effects") != null -> {
                        val so = obj.getJSONObject("side_effects")
                        so.keys().asSequence().map { k -> "$k: ${so.getString(k)}" }.joinToString("؛ ")
                    }
                    obj.optJSONObject("sideEffects") != null -> {
                        val so = obj.getJSONObject("sideEffects")
                        so.keys().asSequence().map { k -> "$k: ${so.getString(k)}" }.joinToString("؛ ")
                    }
                    else -> obj.optString("side_effects", obj.optString("sideEffects", ""))
                }
                val antidote = obj.optString("antidote", "")
                val interactions = obj.optString("drug_interactions", obj.optString("drugInteractions", ""))
                val nursing = obj.optString("nursing_considerations", obj.optString("nursingConsiderations", ""))

                val itemLastUpd = obj.optString("file_last_updated", obj.optString("fileLastUpdated", fileLastUpdated))
                val itemSource = obj.optString("source", fileSource)

                // Deduce calculation method if not provided
                val providedMethod = obj.optString("calculation_method", obj.optString("calculationMethod", "")).trim()
                val (method, defaultDose, defaultConc, defaultMax) = deduceCalculationParams(
                    providedMethod = providedMethod,
                    drugName = "$drugName $genericEn",
                    providedDose = if (obj.has("dose_value")) obj.optDouble("dose_value", 0.0) else null,
                    providedConc = if (obj.has("concentration_mg_ml") && !obj.isNull("concentration_mg_ml")) obj.getDouble("concentration_mg_ml") else null,
                    providedMax = if (obj.has("max_safe_dose") && !obj.isNull("max_safe_dose")) obj.getDouble("max_safe_dose") else null
                )

                drugs.add(
                    Drug(
                        drugName = drugName,
                        genericNameEn = genericEn,
                        tradeNames = tradeNames,
                        pharmClass = pharmClass,
                        therapeuticClass = therapeuticClass,
                        pregnancyCategory = pregnancyCat,
                        availableForms = availableForms,
                        adultDoseDisplay = adultDose,
                        indications = indications,
                        contraindications = contraindications,
                        precautions = precautions,
                        sideEffects = sideEffects,
                        antidote = antidote,
                        drugInteractions = interactions,
                        nursingConsiderations = nursing,
                        calculationMethod = method,
                        doseValue = defaultDose,
                        concentrationMgMl = defaultConc,
                        verifiedBy = obj.optString("verified_by", obj.optString("verifiedBy", ""))
                            .let { if (it.contains("سارا") || it.contains("علوی")) "" else it },
                        approvalDate = obj.optString("approval_date", obj.optString("approvalDate", itemLastUpd)),
                        fileLastUpdated = itemLastUpd,
                        drugClass = if (obj.has("drug_class") && !obj.isNull("drug_class")) obj.optString("drug_class") else if (pharmClass.contains("مخدر") || drugName.contains("مورفین")) "opioid" else null,
                        mmeFactor = if (obj.has("mme_factor") && !obj.isNull("mme_factor")) obj.optDouble("mme_factor") else if (drugName.contains("مورفین")) 1.0 else null,
                        isHighRisk = highRisk,
                        renalAdjustmentsJson = renalArr,
                        source = itemSource,
                        needsHumanReview = obj.optBoolean("needs_human_review", obj.optBoolean("needsHumanReview", false))
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return drugs
    }

    private fun deduceCalculationParams(
        providedMethod: String,
        drugName: String,
        providedDose: Double?,
        providedConc: Double?,
        providedMax: Double?
    ): Tuple4<String, Double, Double?, Double?> {
        if (providedMethod.isNotBlank()) {
            return Tuple4(
                providedMethod,
                providedDose ?: 1.0,
                providedConc,
                providedMax
            )
        }

        val nameLower = drugName.lowercase()
        return when {
            nameLower.contains("انسولین") || nameLower.contains("insulin") -> {
                Tuple4("units", providedDose ?: 10.0, providedConc, providedMax ?: 50.0)
            }
            nameLower.contains("هپارین") || nameLower.contains("heparin") -> {
                Tuple4("units", providedDose ?: 5000.0, providedConc, providedMax ?: 40000.0)
            }
            nameLower.contains("سفتریاکسون") || nameLower.contains("ceftriaxone") -> {
                Tuple4("weight_mg_kg", providedDose ?: 50.0, providedConc ?: 100.0, providedMax ?: 4000.0)
            }
            nameLower.contains("آمیکاسین") || nameLower.contains("amikacin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 50.0, providedMax ?: 1500.0)
            }
            nameLower.contains("جنتامایسین") || nameLower.contains("gentamicin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 3.0, providedConc ?: 40.0, providedMax ?: 400.0)
            }
            nameLower.contains("آمینوفیلین") || nameLower.contains("aminophylline") -> {
                Tuple4("weight_mg_kg", providedDose ?: 6.0, providedConc ?: 25.0, providedMax ?: 500.0)
            }
            nameLower.contains("مترونیدازول") || nameLower.contains("metronidazole") -> {
                Tuple4("weight_mg_kg", providedDose ?: 7.5, providedConc ?: 5.0, providedMax ?: 4000.0)
            }
            nameLower.contains("میدازولام") || nameLower.contains("midazolam") -> {
                Tuple4("weight_mg_kg", providedDose ?: 0.07, providedConc ?: 5.0, providedMax ?: 10.0)
            }
            nameLower.contains("فنیتوئین") || nameLower.contains("phenytoin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 50.0, providedMax ?: 1500.0)
            }
            nameLower.contains("دوبوتامین") || nameLower.contains("dobutamine") -> {
                Tuple4("infusion_mcg_kg_min", providedDose ?: 5.0, providedConc ?: 12.5, providedMax ?: 20.0)
            }
            nameLower.contains("دوپامین") || nameLower.contains("dopamine") -> {
                Tuple4("infusion_mcg_kg_min", providedDose ?: 5.0, providedConc ?: 1.6, providedMax ?: 20.0)
            }
            nameLower.contains("نوراپی") || nameLower.contains("norepinephrine") -> {
                Tuple4("infusion_mcg_kg_min", providedDose ?: 0.1, providedConc ?: 0.016, providedMax ?: 0.5)
            }
            nameLower.contains("ونوکومایسین") || nameLower.contains("وانکومایسین") || nameLower.contains("vancomycin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 50.0, providedMax ?: 2000.0)
            }
            nameLower.contains("انوکساپارین") || nameLower.contains("enoxaparin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 1.0, providedConc ?: 100.0, providedMax ?: 150.0)
            }
            nameLower.contains("اپینفرین") || nameLower.contains("آدرنالین") || nameLower.contains("epinephrine") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 1.0, providedMax ?: 1.0)
            }
            nameLower.contains("آدنوزین") || nameLower.contains("adenosine") -> {
                Tuple4("fixed", providedDose ?: 6.0, providedConc ?: 3.0, providedMax ?: 12.0)
            }
            nameLower.contains("آمیودارون") || nameLower.contains("amiodarone") -> {
                Tuple4("fixed", providedDose ?: 200.0, providedConc ?: 50.0, providedMax ?: 800.0)
            }
            nameLower.contains("آتنولول") || nameLower.contains("atenolol") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc, providedMax ?: 100.0)
            }
            nameLower.contains("آزیترومایسین") || nameLower.contains("azithromycin") -> {
                Tuple4("fixed", providedDose ?: 500.0, providedConc, providedMax ?: 500.0)
            }
            nameLower.contains("کلسیم") || nameLower.contains("calcium") -> {
                Tuple4("fixed", providedDose ?: 970.0, providedConc ?: 100.0, providedMax ?: 2000.0)
            }
            nameLower.contains("سیپروفلوکساسین") || nameLower.contains("ciprofloxacin") -> {
                Tuple4("fixed", providedDose ?: 500.0, providedConc ?: 2.0, providedMax ?: 1500.0)
            }
            nameLower.contains("دیگوکسین") || nameLower.contains("digoxin") -> {
                Tuple4("fixed", providedDose ?: 0.25, providedConc ?: 0.25, providedMax ?: 1.0)
            }
            nameLower.contains("آلفنتانیل") || nameLower.contains("alfentanil") -> {
                Tuple4("weight_mcg_kg", providedDose ?: 20.0, providedConc ?: 0.5, providedMax ?: 250.0)
            }
            nameLower.contains("سوفنتانیل") || nameLower.contains("sufentanil") -> {
                Tuple4("weight_mcg_kg", providedDose ?: 1.0, providedConc ?: 0.05, providedMax ?: 10.0)
            }
            nameLower.contains("فنتانیل") || nameLower.contains("fentanyl") -> {
                Tuple4("fixed", providedDose ?: 0.05, providedConc ?: 0.05, providedMax ?: 0.2)
            }
            nameLower.contains("هالوپریدول") || nameLower.contains("haloperidol") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc ?: 5.0, providedMax ?: 20.0)
            }
            nameLower.contains("کتورولاک") || nameLower.contains("ketorolac") -> {
                Tuple4("fixed", providedDose ?: 30.0, providedConc ?: 30.0, providedMax ?: 120.0)
            }
            nameLower.contains("لورازپام") || nameLower.contains("lorazepam") -> {
                Tuple4("fixed", providedDose ?: 2.0, providedConc ?: 2.0, providedMax ?: 6.0)
            }
            nameLower.contains("منیزیوم") || nameLower.contains("منیزیم") || nameLower.contains("magnesium") -> {
                Tuple4("fixed", providedDose ?: 4000.0, providedConc ?: 500.0, providedMax ?: 10000.0)
            }
            nameLower.contains("متوپرولول") || nameLower.contains("metoprolol") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc ?: 1.0, providedMax ?: 200.0)
            }
            nameLower.contains("نیتروگلیسیرین") || nameLower.contains("nitroglycerin") -> {
                Tuple4("fixed", providedDose ?: 0.4, providedConc ?: 1.0, providedMax ?: 5.0)
            }
            nameLower.contains("رانیتیدین") || nameLower.contains("ranitidine") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc ?: 25.0, providedMax ?: 300.0)
            }
            nameLower.contains("سالبوتامول") || nameLower.contains("آلبوترول") || nameLower.contains("salbutamol") || nameLower.contains("albuterol") -> {
                Tuple4("fixed", providedDose ?: 2.0, providedConc, providedMax ?: 16.0)
            }
            nameLower.contains("وراپامیل") || nameLower.contains("verapamil") -> {
                Tuple4("fixed", providedDose ?: 80.0, providedConc ?: 2.5, providedMax ?: 360.0)
            }
            nameLower.contains("وارفارین") || nameLower.contains("warfarin") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc, providedMax ?: 15.0)
            }
            nameLower.contains("سدیم بیکربنات") || nameLower.contains("bicarbonate") -> {
                Tuple4("mEq", providedDose ?: 50.0, providedConc, providedMax ?: 300.0)
            }
            nameLower.contains("مورفین") || nameLower.contains("morphine") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc ?: 10.0, providedMax ?: 30.0)
            }
            nameLower.contains("فوروزماید") || nameLower.contains("furosemide") -> {
                Tuple4("fixed", providedDose ?: 40.0, providedConc ?: 10.0, providedMax ?: 120.0)
            }
            nameLower.contains("متوکلوپرامید") || nameLower.contains("metoclopramide") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc ?: 5.0, providedMax ?: 20.0)
            }
            nameLower.contains("اندانسترون") || nameLower.contains("ondansetron") -> {
                Tuple4("fixed", providedDose ?: 4.0, providedConc ?: 2.0, providedMax ?: 16.0)
            }
            nameLower.contains("استامینوفن") || nameLower.contains("پاراستامول") || nameLower.contains("acetaminophen") || nameLower.contains("paracetamol") -> {
                Tuple4("fixed", providedDose ?: 500.0, providedConc, providedMax ?: 4000.0)
            }
            nameLower.contains("پتاسیم") || nameLower.contains("kcl") -> {
                Tuple4("mEq", providedDose ?: 20.0, providedConc, providedMax ?: 40.0)
            }
            nameLower.contains("کاپتوپریل") || nameLower.contains("captopril") -> {
                Tuple4("fixed", providedDose ?: 25.0, providedConc, providedMax ?: 450.0)
            }
            nameLower.contains("کلرپرومازین") || nameLower.contains("chlorpromazine") -> {
                Tuple4("fixed", providedDose ?: 25.0, providedConc ?: 25.0, providedMax ?: 400.0)
            }
            nameLower.contains("کلیندامایسین") || nameLower.contains("clindamycin") -> {
                Tuple4("fixed", providedDose ?: 300.0, providedConc ?: 150.0, providedMax ?: 2700.0)
            }
            nameLower.contains("کدئین") || nameLower.contains("codeine") -> {
                Tuple4("fixed", providedDose ?: 30.0, providedConc, providedMax ?: 120.0)
            }
            nameLower.contains("دیفن‌هیدرامین") || nameLower.contains("diphenhydramine") -> {
                Tuple4("fixed", providedDose ?: 25.0, providedConc ?: 50.0, providedMax ?: 400.0)
            }
            nameLower.contains("انالاپریل") || nameLower.contains("اِنالاپریل") || nameLower.contains("enalapril") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc, providedMax ?: 40.0)
            }
            nameLower.contains("فلوکونازول") || nameLower.contains("fluconazole") -> {
                Tuple4("fixed", providedDose ?: 200.0, providedConc, providedMax ?: 400.0)
            }
            nameLower.contains("هیدرالازین") || nameLower.contains("hydralazine") -> {
                Tuple4("fixed", providedDose ?: 20.0, providedConc ?: 20.0, providedMax ?: 200.0)
            }
            nameLower.contains("کتامین") || nameLower.contains("ketamine") -> {
                Tuple4("weight_mg_kg", providedDose ?: 2.0, providedConc ?: 50.0, providedMax ?: 500.0)
            }
            nameLower.contains("لووتیروکسین") || nameLower.contains("levothyroxine") -> {
                Tuple4("fixed", providedDose ?: 0.05, providedConc, providedMax ?: 0.2)
            }
            nameLower.contains("متفورمین") || nameLower.contains("metformin") -> {
                Tuple4("fixed", providedDose ?: 500.0, providedConc, providedMax ?: 2500.0)
            }
            nameLower.contains("نئوستیگمین") || nameLower.contains("neostigmine") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 0.5, providedMax ?: 5.0)
            }
            nameLower.contains("پردنیزولون") || nameLower.contains("prednisolone") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc, providedMax ?: 60.0)
            }
            nameLower.contains("پروپرانولول") || nameLower.contains("propranolol") -> {
                Tuple4("fixed", providedDose ?: 40.0, providedConc ?: 1.0, providedMax ?: 640.0)
            }
            nameLower.contains("ساکسینیلکولین") || nameLower.contains("ساکسینیل کولین") || nameLower.contains("succinylcholine") -> {
                Tuple4("weight_mg_kg", providedDose ?: 1.0, providedConc ?: 20.0, providedMax ?: 150.0)
            }
            nameLower.contains("آمیتریپتیلین") || nameLower.contains("amitriptyline") -> {
                Tuple4("fixed", providedDose ?: 75.0, providedConc, providedMax ?: 300.0)
            }
            nameLower.contains("کاربامازپین") || nameLower.contains("carbamazepine") -> {
                Tuple4("fixed", providedDose ?: 200.0, providedConc, providedMax ?: 1200.0)
            }
            nameLower.contains("سفوتاکسیم") || nameLower.contains("cefotaxime") -> {
                Tuple4("fixed", providedDose ?: 1000.0, providedConc ?: 100.0, providedMax ?: 12000.0)
            }
            nameLower.contains("اریترومایسین") || nameLower.contains("erythromycin") -> {
                Tuple4("fixed", providedDose ?: 400.0, providedConc ?: 50.0, providedMax ?: 4000.0)
            }
            nameLower.contains("فلومازنیل") || nameLower.contains("flumazenil") -> {
                Tuple4("fixed", providedDose ?: 0.2, providedConc ?: 0.1, providedMax ?: 3.0)
            }
            nameLower.contains("فلوکستین") || nameLower.contains("fluoxetine") -> {
                Tuple4("fixed", providedDose ?: 20.0, providedConc, providedMax ?: 80.0)
            }
            nameLower.contains("گلیبنکلامید") || nameLower.contains("glibenclamide") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc, providedMax ?: 20.0)
            }
            nameLower.contains("لیتیوم") || nameLower.contains("lithium") -> {
                Tuple4("fixed", providedDose ?: 300.0, providedConc, providedMax ?: 2400.0)
            }
            nameLower.contains("لوزارتان") || nameLower.contains("losartan") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc, providedMax ?: 100.0)
            }
            nameLower.contains("مروپنم") || nameLower.contains("meropenem") -> {
                Tuple4("fixed", providedDose ?: 1000.0, providedConc ?: 50.0, providedMax ?: 6000.0)
            }
            nameLower.contains("ناپروکسن") || nameLower.contains("naproxen") -> {
                Tuple4("fixed", providedDose ?: 500.0, providedConc, providedMax ?: 1250.0)
            }
            nameLower.contains("پردنیزون") || nameLower.contains("prednisone") -> {
                Tuple4("fixed", providedDose ?: 20.0, providedConc, providedMax ?: 80.0)
            }
            nameLower.contains("سرترالین") || nameLower.contains("sertraline") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc, providedMax ?: 200.0)
            }
            nameLower.contains("والپروات") || nameLower.contains("valproate") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 100.0, providedMax ?: 3000.0)
            }
            nameLower.contains("ویتامین k") || nameLower.contains("فیتونادیون") || nameLower.contains("vitamin k") || nameLower.contains("phytonadione") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc ?: 10.0, providedMax ?: 25.0)
            }
            nameLower.contains("ترفنادین") || nameLower.contains("terfenadine") -> {
                Tuple4("fixed", providedDose ?: 60.0, providedConc, providedMax ?: 120.0)
            }
            nameLower.contains("تستوسترون") || nameLower.contains("testosterone") -> {
                Tuple4("fixed", providedDose ?: 200.0, providedConc ?: 250.0, providedMax ?: 400.0)
            }
            nameLower.contains("تتراکائین") || nameLower.contains("tetracaine") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 5.0, providedMax ?: 20.0)
            }
            nameLower.contains("تتراسایکلین") || nameLower.contains("tetracycline") -> {
                Tuple4("fixed", providedDose ?: 250.0, providedConc, providedMax ?: 2000.0)
            }
            nameLower.contains("تئوفیلین بی‌آب") || nameLower.contains("theophylline") -> {
                Tuple4("fixed", providedDose ?: 200.0, providedConc, providedMax ?: 800.0)
            }
            nameLower.contains("تئوفیلین-جی") || nameLower.contains("g-theophylline") -> {
                Tuple4("fixed", providedDose ?: 15.0, providedConc ?: 3.33, providedMax ?: 60.0)
            }
            nameLower.contains("ترموراب") || nameLower.contains("thermorub") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 3.0)
            }
            nameLower.contains("تیابندازول") || nameLower.contains("thiabendazole") -> {
                Tuple4("weight_mg_kg", providedDose ?: 25.0, providedConc, providedMax ?: 3000.0)
            }
            nameLower.contains("تیامین") || nameLower.contains("thiamine") -> {
                Tuple4("fixed", providedDose ?: 100.0, providedConc, providedMax ?: 300.0)
            }
            nameLower.contains("تی‌اتیل‌پرازین") || nameLower.contains("thiethylperazine") -> {
                Tuple4("fixed", providedDose ?: 6.5, providedConc ?: 6.5, providedMax ?: 30.0)
            }
            nameLower.contains("تیوگوانین") || nameLower.contains("thioguanine") -> {
                Tuple4("weight_mg_kg", providedDose ?: 2.0, providedConc, providedMax ?: 200.0)
            }
            nameLower.contains("تیوپنتال") || nameLower.contains("thiopental") -> {
                Tuple4("weight_mg_kg", providedDose ?: 4.0, providedConc ?: 25.0, providedMax ?: 500.0)
            }
            nameLower.contains("تیوریدازین") || nameLower.contains("thioridazine") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc, providedMax ?: 800.0)
            }
            nameLower.contains("تیوتپا") || nameLower.contains("thiotepa") -> {
                Tuple4("weight_mg_kg", providedDose ?: 0.3, providedConc ?: 10.0, providedMax ?: 60.0)
            }
            nameLower.contains("تیوتیکسین") || nameLower.contains("thiothixene") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc, providedMax ?: 60.0)
            }
            nameLower.contains("تیروئید") || nameLower.contains("thyroid") -> {
                Tuple4("fixed", providedDose ?: 60.0, providedConc, providedMax ?: 180.0)
            }
            nameLower.contains("تیروتروپین") || nameLower.contains("thyrotropin") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc, providedMax ?: 30.0)
            }
            nameLower.contains("تیمولول") || nameLower.contains("timolol") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 5.0, providedMax ?: 2.0)
            }
            nameLower.contains("توبرامایسین") || nameLower.contains("tobramycin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 1.5, providedConc ?: 40.0, providedMax ?: 350.0)
            }
            nameLower.contains("تولازامید") || nameLower.contains("tolazamide") -> {
                Tuple4("fixed", providedDose ?: 250.0, providedConc, providedMax ?: 1000.0)
            }
            nameLower.contains("تولازولین") || nameLower.contains("tolazoline") -> {
                Tuple4("fixed", providedDose ?: 25.0, providedConc ?: 10.0, providedMax ?: 200.0)
            }
            nameLower.contains("تولمتین") || nameLower.contains("tolmetin") -> {
                Tuple4("fixed", providedDose ?: 400.0, providedConc, providedMax ?: 2000.0)
            }
            nameLower.contains("تولنفتات") || nameLower.contains("tolnaftate") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 10.0, providedMax ?: 2.0)
            }
            nameLower.contains("ترانکسامیک") || nameLower.contains("tranexamic") -> {
                Tuple4("weight_mg_kg", providedDose ?: 10.0, providedConc ?: 100.0, providedMax ?: 4000.0)
            }
            nameLower.contains("ترانیل‌سیپرومین") || nameLower.contains("tranylcypromine") -> {
                Tuple4("fixed", providedDose ?: 20.0, providedConc, providedMax ?: 60.0)
            }
            nameLower.contains("ترتینوئین") || nameLower.contains("tretinoin") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 0.5, providedMax ?: 1.0)
            }
            nameLower.contains("تریامسینولون") || nameLower.contains("triamcinolone") || nameLower.contains("triiamcinolonea") || nameLower.contains("kenacomb") -> {
                Tuple4("fixed", providedDose ?: 40.0, providedConc ?: 40.0, providedMax ?: 100.0)
            }
            nameLower.contains("تریامترن") || nameLower.contains("triamterene") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 2.0)
            }
            nameLower.contains("تریکلوکاربان") || nameLower.contains("triclocarban") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 2.0)
            }
            nameLower.contains("تری‌فلوئوپرازین") || nameLower.contains("trifluoperazine") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc ?: 1.0, providedMax ?: 40.0)
            }
            nameLower.contains("تری‌فلوریدین") || nameLower.contains("trifluridine") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 10.0, providedMax ?: 9.0)
            }
            nameLower.contains("تری‌هگزی‌فنیدیل") || nameLower.contains("trihexyphenidyl") -> {
                Tuple4("fixed", providedDose ?: 2.0, providedConc, providedMax ?: 15.0)
            }
            nameLower.contains("تری‌متافان") || nameLower.contains("trimethaphan") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 50.0, providedMax ?: 1000.0)
            }
            nameLower.contains("تری‌میپرامین") || nameLower.contains("trimipramine") -> {
                Tuple4("fixed", providedDose ?: 75.0, providedConc, providedMax ?: 300.0)
            }
            nameLower.contains("تریپل") || nameLower.contains("triple sulf") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 2.0)
            }
            nameLower.contains("تروپیکامید") || nameLower.contains("tropicamide") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 10.0, providedMax ?: 4.0)
            }
            nameLower.contains("اوروکیناز") || nameLower.contains("urokinase") -> {
                Tuple4("weight_mg_kg", providedDose ?: 4400.0, providedConc, providedMax ?: 300000.0)
            }
            nameLower.contains("اورسودزوکسی‌کولیک") || nameLower.contains("ursodeoxycholic") || nameLower.contains("urso") -> {
                Tuple4("weight_mg_kg", providedDose ?: 10.0, providedConc, providedMax ?: 1500.0)
            }
            nameLower.contains("والپرات") || nameLower.contains("valproat") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 100.0, providedMax ?: 3000.0)
            }
            nameLower.contains("والسارتان") || nameLower.contains("valsartan") -> {
                Tuple4("fixed", providedDose ?: 80.0, providedConc, providedMax ?: 320.0)
            }
            nameLower.contains("وانکومایسین") || nameLower.contains("ونکومایسین") || nameLower.contains("vancomycin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 50.0, providedMax ?: 2000.0)
            }
            nameLower.contains("واریسلا") || nameLower.contains("varicella") -> {
                Tuple4("fixed", providedDose ?: 0.5, providedConc, providedMax ?: 0.5)
            }
            nameLower.contains("وازوپرسین") || nameLower.contains("vasopressin") -> {
                Tuple4("fixed", providedDose ?: 0.03, providedConc ?: 20.0, providedMax ?: 0.04)
            }
            nameLower.contains("وراپامیل") || nameLower.contains("verapamil") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc ?: 2.5, providedMax ?: 480.0)
            }
            nameLower.contains("ونلافاکسین") || nameLower.contains("venlafaxin") -> {
                Tuple4("fixed", providedDose ?: 75.0, providedConc, providedMax ?: 375.0)
            }
            nameLower.contains("ویدارابین") || nameLower.contains("vidarabin") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 200.0, providedMax ?: 1500.0)
            }
            nameLower.contains("وین‌بلاستین") || nameLower.contains("vinblastine") -> {
                Tuple4("bsa_mg_m2", providedDose ?: 6.0, providedConc ?: 1.0, providedMax ?: 18.5)
            }
            nameLower.contains("وین‌کریستین") || nameLower.contains("vincristine") -> {
                Tuple4("bsa_mg_m2", providedDose ?: 1.4, providedConc ?: 1.0, providedMax ?: 2.0)
            }
            nameLower.contains("ویندزین") || nameLower.contains("vindesine") -> {
                Tuple4("bsa_mg_m2", providedDose ?: 3.0, providedConc ?: 1.0, providedMax ?: 4.0)
            }
            nameLower.contains("ویتامین a") || nameLower.contains("vitamin a") || nameLower.contains("رتینول") -> {
                Tuple4("fixed", providedDose ?: 50000.0, providedConc ?: 50000.0, providedMax ?: 100000.0)
            }
            nameLower.contains("ویتامین آ-د") || nameLower.contains("d+a vitamin") || nameLower.contains("ویتامین آ + د") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 4.0)
            }
            nameLower.contains("ویتامین e") || nameLower.contains("vitamin e") || nameLower.contains("tocopherol") -> {
                Tuple4("fixed", providedDose ?: 400.0, providedConc ?: 100.0, providedMax ?: 1000.0)
            }
            nameLower.contains("ویتامین k") || nameLower.contains("vitamin k") || nameLower.contains("phytonadione") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc ?: 10.0, providedMax ?: 25.0)
            }
            nameLower.contains("وارفارین") || nameLower.contains("warfarin") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc, providedMax ?: 10.0)
            }
            nameLower.contains("یلوفیور") || nameLower.contains("yellow fever") -> {
                Tuple4("fixed", providedDose ?: 0.5, providedConc, providedMax ?: 0.5)
            }
            nameLower.contains("یوهیمبین") || nameLower.contains("yohimbine") -> {
                Tuple4("fixed", providedDose ?: 5.4, providedConc, providedMax ?: 16.2)
            }
            nameLower.contains("زافیرلوکاست") || nameLower.contains("zafirlukast") -> {
                Tuple4("fixed", providedDose ?: 20.0, providedConc, providedMax ?: 40.0)
            }
            nameLower.contains("زیدوودین") || nameLower.contains("zidovudine") || nameLower.contains("azt") -> {
                Tuple4("fixed", providedDose ?: 300.0, providedConc ?: 10.0, providedMax ?: 600.0)
            }
            nameLower.contains("زینک اکسید") || nameLower.contains("zinc oxide") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 200.0, providedMax ?: 4.0)
            }
            nameLower.contains("زینک سولفات") || nameLower.contains("zinc salfate") || nameLower.contains("zinc sulfate") -> {
                Tuple4("fixed", providedDose ?: 220.0, providedConc, providedMax ?: 660.0)
            }
            nameLower.contains("زینک آندسیلنات") || nameLower.contains("zinc undecylenate") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 200.0, providedMax ?: 2.0)
            }
            nameLower.contains("آدالت کلد") || nameLower.contains("adalt cold") || nameLower.contains("adult cold") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 8.0)
            }
            nameLower.contains("آلبندازول") || nameLower.contains("albendazole") -> {
                Tuple4("weight_mg_kg", providedDose ?: 15.0, providedConc ?: 40.0, providedMax ?: 800.0)
            }
            nameLower.contains("آلبومین") || nameLower.contains("albumin") -> {
                Tuple4("fixed", providedDose ?: 25.0, providedConc ?: 200.0, providedMax ?: 100.0)
            }
            nameLower.contains("آلندرونات") || nameLower.contains("alendronate") -> {
                Tuple4("fixed", providedDose ?: 70.0, providedConc, providedMax ?: 70.0)
            }
            nameLower.contains("آلفنتانیل") || nameLower.contains("alfentanil") -> {
                Tuple4("weight_mcg_kg", providedDose ?: 20.0, providedConc ?: 0.5, providedMax ?: 250.0)
            }
            nameLower.contains("عصاره آلرژن") || nameLower.contains("allergen extract") -> {
                Tuple4("fixed", providedDose ?: 0.1, providedConc, providedMax ?: 1.0)
            }
            nameLower.contains("آلوپورینول") || nameLower.contains("allopurinol") -> {
                Tuple4("fixed", providedDose ?: 300.0, providedConc, providedMax ?: 800.0)
            }
            nameLower.contains("آلپرازولام") || nameLower.contains("alprazolam") -> {
                Tuple4("fixed", providedDose ?: 0.5, providedConc, providedMax ?: 4.0)
            }
            nameLower.contains("آلپرنولول") || nameLower.contains("alprenolol") -> {
                Tuple4("fixed", providedDose ?: 50.0, providedConc, providedMax ?: 400.0)
            }
            nameLower.contains("آلپروستادیل") || nameLower.contains("آلپروستادین") || nameLower.contains("alprostadil") || nameLower.contains("alprostadin") -> {
                Tuple4("weight_mcg_kg", providedDose ?: 0.05, providedConc ?: 0.5, providedMax ?: 0.1)
            }
            nameLower.contains("آلومینیوم کلراید") || nameLower.contains("aluminum chloride") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc ?: 200.0, providedMax ?: 1.0)
            }
            nameLower.contains("آلومینیوم ام‌جی‌اس") || nameLower.contains("aluminium mgs") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc, providedMax ?: 60.0)
            }
            nameLower.contains("آلومینیوم-منیزیم") || nameLower.contains("aluminium-magnesium") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc, providedMax ?: 80.0)
            }
            nameLower.contains("آلومینیوم هیدروکساید") || nameLower.contains("aluminum hydroxide") || nameLower.contains("alumium hydroxide") -> {
                Tuple4("fixed", providedDose ?: 500.0, providedConc ?: 64.0, providedMax ?: 3000.0)
            }
            nameLower.contains("آمانتادین") || nameLower.contains("amantadine") || nameLower.contains("amamtadine") -> {
                Tuple4("fixed", providedDose ?: 100.0, providedConc, providedMax ?: 400.0)
            }
            nameLower.contains("آمبنونیوم") || nameLower.contains("ambenonium") -> {
                Tuple4("fixed", providedDose ?: 10.0, providedConc, providedMax ?: 100.0)
            }
            nameLower.contains("آمیلوراید/هیدروکلروتیازید") || (nameLower.contains("amiloride") && nameLower.contains("hydrochlorothiazide")) -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 2.0)
            }
            nameLower.contains("آمیلوراید") || nameLower.contains("amiloride") -> {
                Tuple4("fixed", providedDose ?: 5.0, providedConc, providedMax ?: 20.0)
            }
            nameLower.contains("آمینواسید") || nameLower.contains("aminoacid") || nameLower.contains("amino acid") -> {
                Tuple4("weight_mg_kg", providedDose ?: 1200.0, providedConc ?: 100.0, providedMax ?: 2500.0)
            }
            nameLower.contains("آمینوکاپروئیک") || nameLower.contains("aminocaproic") -> {
                Tuple4("fixed", providedDose ?: 4000.0, providedConc ?: 250.0, providedMax ?: 30000.0)
            }
            nameLower.contains("آ.اس.آ کدئین") || nameLower.contains("a.s.a codeine") || nameLower.contains("asa codeine") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 8.0)
            }
            nameLower.contains("آسپاراژیناز") || nameLower.contains("asparginase") || nameLower.contains("asparaginase") -> {
                Tuple4("bsa_mg_m2", providedDose ?: 6000.0, providedConc ?: 1000.0, providedMax ?: 10000.0)
            }
            nameLower.contains("آمرینون") || nameLower.contains("amrinone") || nameLower.contains("inamrinone") -> {
                Tuple4("weight_mg_kg", providedDose ?: 0.75, providedConc ?: 5.0, providedMax ?: 10.0)
            }
            nameLower.contains("آمیل نیتریت") || nameLower.contains("amyl nitrite") -> {
                Tuple4("fixed", providedDose ?: 0.3, providedConc, providedMax ?: 0.6)
            }
            nameLower.contains("آنتوسیانوزید") || nameLower.contains("anthocyanoside") -> {
                Tuple4("fixed", providedDose ?: 3.0, providedConc, providedMax ?: 6.0)
            }
            nameLower.contains("ایمنوگلوبولین ضد d") || nameLower.contains("anti-d immune globulin") || nameLower.contains("rhogam") -> {
                Tuple4("fixed", providedDose ?: 300.0, providedConc, providedMax ?: 300.0)
            }
            nameLower.contains("فاکتور ضدهموفیلی") || nameLower.contains("antihemophilic factor") || nameLower.contains("factor viii") -> {
                Tuple4("weight_mg_kg", providedDose ?: 30.0, providedConc ?: 50.0, providedMax ?: 50.0)
            }
            nameLower.contains("آنتی‌هموروئید") || nameLower.contains("antihemorrhoid") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 3.0)
            }
            nameLower.contains("آنتی‌هیستامین دکونژستانت اس‌آر") || nameLower.contains("antihistauin decongestant sr") || nameLower.contains("antihistamine decongestant sr") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 2.0)
            }
            nameLower.contains("آنتی‌هیستامین دکونژستانت") || nameLower.contains("antihistamin decongestant") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 4.0)
            }
            nameLower.contains("آنتی‌اسکورپیون") || nameLower.contains("antiscorpion") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 5.0)
            }
            nameLower.contains("آنتی‌اسنک") || nameLower.contains("antisnak") || nameLower.contains("antisnake") -> {
                Tuple4("fixed", providedDose ?: 2.0, providedConc, providedMax ?: 15.0)
            }
            nameLower.contains("آپومورفین") || nameLower.contains("apomorphine") -> {
                Tuple4("fixed", providedDose ?: 2.0, providedConc ?: 10.0, providedMax ?: 6.0)
            }
            nameLower.contains("آپروتینین") || nameLower.contains("aprotinin") -> {
                Tuple4("fixed", providedDose ?: 2000000.0, providedConc ?: 10000.0, providedMax ?: 6000000.0)
            }
            nameLower.contains("آرژینین") || nameLower.contains("arginine") -> {
                Tuple4("weight_mg_kg", providedDose ?: 500.0, providedConc ?: 100.0, providedMax ?: 30000.0)
            }
            nameLower.contains("آرسنیک") || nameLower.contains("arsenic") -> {
                Tuple4("weight_mg_kg", providedDose ?: 0.15, providedConc ?: 1.0, providedMax ?: 20.0)
            }
            nameLower.contains("بزاق مصنوعی") || nameLower.contains("artificial saliva") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 10.0)
            }
            nameLower.contains("اشک مصنوعی") || nameLower.contains("artificial tears") -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax ?: 8.0)
            }
            nameLower.contains("آزاتیوپرین") || nameLower.contains("azathioprine") -> {
                Tuple4("weight_mg_kg", providedDose ?: 2.0, providedConc ?: 10.0, providedMax ?: 250.0)
            }
            else -> {
                Tuple4("fixed", providedDose ?: 1.0, providedConc, providedMax)
            }
        }
    }

    private data class Tuple4<A, B, C, D>(val a: A, val b: B, val c: C, val d: D)

    fun parseCsv(csvString: String): List<Drug> {
        val drugs = mutableListOf<Drug>()
        val lines = csvString.lines().filter { it.isNotBlank() }
        if (lines.size <= 1) return drugs

        val header = lines[0].split(",").map { it.trim().lowercase().removeSurrounding("\"") }
        
        for (i in 1 until lines.size) {
            val line = lines[i]
            val cols = parseCsvLine(line)
            if (cols.isEmpty()) continue

            fun getCol(name: String): String {
                val idx = header.indexOf(name)
                return if (idx >= 0 && idx < cols.size) cols[idx].trim().removeSurrounding("\"") else ""
            }

            val name = getCol("drug_name")
            if (name.isBlank()) continue

            val method = getCol("calculation_method").ifBlank { "fixed" }
            val doseVal = getCol("dose_value").toDoubleOrNull() ?: 0.0
            val conc = getCol("concentration_mg_ml").toDoubleOrNull()
            val maxSafe = getCol("max_safe_dose").toDoubleOrNull()
            val adultDose = getCol("adult_dose_display")
            val ind = getCol("indications")
            val contra = getCol("contraindications")
            val anti = getCol("antidote")
            val inter = getCol("drug_interactions")
            val rawVerifier = getCol("verified_by")
            val verifier = if (rawVerifier.contains("سارا") || rawVerifier.contains("علوی")) "" else rawVerifier
            val date = getCol("approval_date")
            val lastUpd = getCol("file_last_updated")
            val dClass = getCol("drug_class").ifBlank { null }
            val mme = getCol("mme_factor").toDoubleOrNull()
            val highRiskStr = getCol("is_high_risk")
            val isHighRisk = highRiskStr.equals("true", ignoreCase = true) || highRiskStr == "1"
            val renalJson = getCol("renal_adjustment").ifBlank { null }
            val needsReviewStr = getCol("needs_human_review")
            val needsReview = needsReviewStr.equals("true", ignoreCase = true) || needsReviewStr == "1"

            drugs.add(
                Drug(
                    drugName = name,
                    calculationMethod = method,
                    doseValue = doseVal,
                    concentrationMgMl = conc,
                    maxSafeDose = maxSafe,
                    adultDoseDisplay = adultDose,
                    indications = ind,
                    contraindications = contra,
                    antidote = anti,
                    drugInteractions = inter,
                    verifiedBy = verifier,
                    approvalDate = date,
                    fileLastUpdated = lastUpd,
                    drugClass = dClass,
                    mmeFactor = mme,
                    isHighRisk = isHighRisk,
                    renalAdjustmentsJson = renalJson,
                    needsHumanReview = needsReview
                )
            )
        }
        return drugs
    }

    private fun parseCsvLine(line: String): List<String> {
        val tokens = mutableListOf<String>()
        var inQuotes = false
        val sb = StringBuilder()
        for (ch in line) {
            if (ch == '\"') {
                inQuotes = !inQuotes
            } else if (ch == ',' && !inQuotes) {
                tokens.add(sb.toString())
                sb.clear()
            } else {
                sb.append(ch)
            }
        }
        tokens.add(sb.toString())
        return tokens
    }

    fun exportToJson(drugs: List<Drug>): String {
        val rootObj = JSONObject()
        rootObj.put("file_last_updated", "2026-08-15")
        rootObj.put("source", "کتاب مرجع داروهای ژنریک (۱۰۰۷ صفحه)")
        val jsonArray = JSONArray()
        for (d in drugs) {
            val obj = JSONObject()
            obj.put("drug_name", d.drugName)
            if (d.genericNameEn.isNotBlank()) obj.put("generic_name_en", d.genericNameEn)
            if (d.tradeNames.isNotBlank()) obj.put("trade_names", d.tradeNames)
            if (d.pharmClass.isNotBlank()) obj.put("pharm_class", d.pharmClass)
            if (d.therapeuticClass.isNotBlank()) obj.put("therapeutic_class", d.therapeuticClass)
            if (d.pregnancyCategory.isNotBlank()) obj.put("pregnancy_category", d.pregnancyCategory)
            if (d.availableForms.isNotBlank()) obj.put("available_forms", d.availableForms)
            obj.put("calculation_method", d.calculationMethod)
            obj.put("dose_value", d.doseValue)
            d.concentrationMgMl?.let { obj.put("concentration_mg_ml", it) }
            d.maxSafeDose?.let { obj.put("max_safe_dose", it) }
            obj.put("adult_dose_display", d.adultDoseDisplay)
            obj.put("indications", d.indications)
            obj.put("contraindications", d.contraindications)
            if (d.precautions.isNotBlank()) obj.put("precautions", d.precautions)
            if (d.sideEffects.isNotBlank()) obj.put("side_effects", d.sideEffects)
            obj.put("antidote", d.antidote)
            obj.put("drug_interactions", d.drugInteractions)
            if (d.nursingConsiderations.isNotBlank()) obj.put("nursing_considerations", d.nursingConsiderations)
            obj.put("verified_by", d.verifiedBy)
            obj.put("approval_date", d.approvalDate)
            obj.put("file_last_updated", d.fileLastUpdated)
            if (d.source.isNotBlank()) obj.put("source", d.source)
            d.drugClass?.let { obj.put("drug_class", it) }
            d.mmeFactor?.let { obj.put("mme_factor", it) }
            obj.put("is_high_risk", d.isHighRisk)
            obj.put("needs_human_review", d.needsHumanReview)
            d.renalAdjustmentsJson?.let {
                try {
                    obj.put("renal_adjustment", JSONArray(it))
                } catch (e: Exception) {
                    // fallback
                }
            }
            jsonArray.put(obj)
        }
        rootObj.put("drugs", jsonArray)
        return rootObj.toString(2)
    }

    fun exportToCsv(drugs: List<Drug>): String {
        val sb = StringBuilder()
        sb.append("drug_name,generic_name_en,trade_names,pharm_class,therapeutic_class,pregnancy_category,calculation_method,dose_value,concentration_mg_ml,max_safe_dose,adult_dose_display,indications,contraindications,precautions,side_effects,antidote,drug_interactions,nursing_considerations,verified_by,approval_date,file_last_updated,drug_class,mme_factor,is_high_risk,needs_human_review,renal_adjustment\n")
        for (d in drugs) {
            fun esc(v: String): String = "\"${v.replace("\"", "\"\"")}\""
            sb.append(
                "${esc(d.drugName)}," +
                        "${esc(d.genericNameEn)}," +
                        "${esc(d.tradeNames)}," +
                        "${esc(d.pharmClass)}," +
                        "${esc(d.therapeuticClass)}," +
                        "${esc(d.pregnancyCategory)}," +
                        "${esc(d.calculationMethod)}," +
                        "${d.doseValue}," +
                        "${d.concentrationMgMl ?: ""}," +
                        "${d.maxSafeDose ?: ""}," +
                        "${esc(d.adultDoseDisplay)}," +
                        "${esc(d.indications)}," +
                        "${esc(d.contraindications)}," +
                        "${esc(d.precautions)}," +
                        "${esc(d.sideEffects)}," +
                        "${esc(d.antidote)}," +
                        "${esc(d.drugInteractions)}," +
                        "${esc(d.nursingConsiderations)}," +
                        "${esc(d.verifiedBy)}," +
                        "${esc(d.approvalDate)}," +
                        "${esc(d.fileLastUpdated)}," +
                        "${esc(d.drugClass ?: "")}," +
                        "${d.mmeFactor ?: ""}," +
                        "${d.isHighRisk}," +
                        "${d.needsHumanReview}," +
                        "${esc(d.renalAdjustmentsJson ?: "")}\n"
            )
        }
        return sb.toString()
    }
}
