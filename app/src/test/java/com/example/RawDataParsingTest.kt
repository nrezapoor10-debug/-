package com.example

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import com.example.data.backup.BackupManager
import com.example.data.parser.DrugDataParser
import com.example.data.parser.ReportGuideParser
import com.example.ui.reports.ReportViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RawDataParsingTest {

    @Test
    fun testPersianMonographDrugsPayloadParsing() {
        val userJsonPayload = """
        {
          "file_last_updated": "2026-08-15",
          "source": "کتاب مرجع داروهای ژنریک (۱۰۰۷ صفحه) - دسته اول استخراج از ۳۰۰-۵۰۰+ داروی موجود",
          "drugs": [
            {
              "drug_name": "استامینوفن (پاراستامول)",
              "generic_name_en": "Acetaminophen (Paracetamol)",
              "trade_names": "Tylenol, Panadol, Acephen",
              "pharm_class": "مشتق پاراآمینوفنل",
              "therapeutic_class": "ضد درد غیرمخدر، ضد تب",
              "pregnancy_category": "B",
              "is_high_risk": false,
              "available_forms": "قطره خوراکی 100mg/ml، شربت 120mg/5ml، شیاف 125/325mg، قرص 325/500mg",
              "indications": "درد خفیف و تب در بالغین و کودکان",
              "adult_dose_display": "بالغین: 325-650mg خوراکی/رکتال هر 4-6 ساعت، حداکثر 4g روزانه (2.6g در مصرف طولانی‌مدت). کودکان: 10-15mg/kg هر 4-6 ساعت. نیاز به تأیید پزشک.",
              "contraindications": "منع مصرف شناخته‌شده‌ای ندارد",
              "precautions": "بیماران الکلی، کبدی، قلبی‌عروقی، اختلال کلیوی، عفونت ویروسی",
              "side_effects": "کبد: آسیب شدید در مصرف زیاد. خون: آنمی همولیتیک، نوتروپنی نادر. پوست: کهیر، خارش",
              "antidote": "N-acetylcysteine در مسمومیت",
              "drug_interactions": "آنتی‌اسیدها جذب را کم می‌کنند؛ با ایزونیازید خطر سمیت کبدی؛ کافئین اثر را تقویت می‌کند",
              "nursing_considerations": "حداکثر روزانه بهتر است از 2g بیشتر نشود؛ در مصرف مداوم PT/INR پایش شود؛ تب بالای 39 یا بیش از 3 روز → مراجعه پزشک"
            },
            {
              "drug_name": "سفتریاکسون",
              "generic_name_en": "Ceftriaxone",
              "trade_names": "Rocephin",
              "pharm_class": "سفالوسپورین نسل سوم",
              "therapeutic_class": "آنتی‌بیوتیک",
              "pregnancy_category": "B",
              "is_high_risk": false,
              "available_forms": "تزریقی 250mg، 500mg، 1g (به‌صورت سدیم)",
              "indications": "باکتریمی، سپتی‌سمی، عفونت‌های شدید تنفسی/استخوان/مفصل/ادراری/شکمی/پوستی، مننژیت، پروفیلاکسی قبل از جراحی",
              "adult_dose_display": "بالغین: 1-2g عضلانی/وریدی یک یا دو بار در روز (حداکثر 4g/روز). کودکان زیر 12 سال: 50-75mg/kg در دو دوز (حداکثر 2g/روز). نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط به سفتریاکسون یا سایر سفالوسپورین‌ها",
              "precautions": "دوران شیردهی، حساسیت به پنیسیلین",
              "side_effects": "گوارش: اسهال، کولیت. خون: ائوزینوفیلی، لکوپنی. پوست: راش",
              "antidote": "ندارد؛ درمان حمایتی",
              "drug_interactions": "با آمینوگلیکوزیدها اثر تقویتی علیه سودوموناس؛ پروبنسید کلیرانس را افزایش می‌دهد",
              "nursing_considerations": "هر گرم دارو حاوی 3.6mEq سدیم است؛ در نارسایی کلیوی/کبدی مراقب سطح دارو باشید"
            },
            {
              "drug_name": "اپینفرین (آدرنالین)",
              "generic_name_en": "Epinephrine",
              "trade_names": "Adrenalin",
              "pharm_class": "آدرنرژیک",
              "therapeutic_class": "گشادکننده برونش، وازوپرسور، محرک قلب در احیا",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "تزریقی 1mg/ml (1:1000)، قطره چشمی 1%",
              "indications": "برونکواسپاسم، آنافیلاکسی، ایست قلبی (احیا)، هموستاز موضعی",
              "adult_dose_display": "آنافیلاکسی: 0.1-0.5mg زیرجلدی/عضلانی از محلول 1:10,000، تکرار هر 10-15 دقیقه در صورت نیاز. ایست قلبی: 0.5-1mg بولوس وریدی هر 3-5 دقیقه. نیاز به تأیید پزشک.",
              "contraindications": "بیهوشی با هیدروکربن‌های هالوژنه، گلوکوم زاویه بسته، شوک (به‌جز آنافیلاکسی)",
              "precautions": "آسم برونشیال طولانی‌مدت، هیپرتیروئیدی، بیماری قلبی، سالمندان",
              "side_effects": "قلبی: آریتمی، هیپرتانسیون، طپش قلب. CNS: اضطراب، سردرد، ترمور. متابولیک: هیپرگلیسمی",
              "antidote": "ندارد؛ درمان علامتی",
              "drug_interactions": "با آنتی‌هیستامین‌ها و ضدافسردگی سه‌حلقه‌ای خطر تشدید واکنش قلبی؛ بتابلوکرها اثر آن را آنتاگونیزه می‌کنند",
              "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ دوز و رقت را دوبار چک کنید"
            },
            {
              "drug_name": "فوروزماید",
              "generic_name_en": "Furosemide",
              "trade_names": "Lasix",
              "pharm_class": "دیورتیک",
              "therapeutic_class": "دیورتیک، ضد هیپرتانسیون",
              "pregnancy_category": "C",
              "is_high_risk": false,
              "available_forms": "قرص 40mg، تزریقی 10mg/ml، انفوزیون 250mg/25ml",
              "indications": "ادم حاد ریه، ادم، هیپرتانسیون، هیپرکلسمی، نارسایی کلیوی",
              "adult_dose_display": "ادم حاد ریه: ابتدا 40mg وریدی آهسته، سپس در صورت نیاز 80mg طی یک ساعت. ادم: 20-80mg خوراکی صبح. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط، کومای هپاتیک، آنوری",
              "precautions": "حساسیت به سولفونامیدها، سیروز کبدی و آسیت",
              "side_effects": "قلبی‌عروقی: هیپوتانسیون ارتوستاتیک، کاهش حجم. متابولیک: هیپوکالمی، هیپوناترمی. شنوایی: کری گذرا با تزریق سریع",
              "antidote": "ندارد؛ جبران مایع/الکترولیت",
              "drug_interactions": "اثر ضدانعقادهای خوراکی را افزایش می‌دهد؛ با آمینوگلیکوزیدها خطر اتوتوکسیسیتی؛ هیپوکالمی ناشی از آن خطر مسمومیت با دیگوکسین را بالا می‌برد",
              "nursing_considerations": "تزریق وریدی باید آهسته (طی 1-2 دقیقه) باشد تا از کری گذرا جلوگیری شود؛ در صورت دهیدراتاسیون یا افزایش BUN/کراتینین قطع شود"
            },
            {
              "drug_name": "هپارین سدیم",
              "generic_name_en": "Heparin Sodium",
              "trade_names": "Hep-Lock, Liquaemin",
              "pharm_class": "ضد انعقاد",
              "therapeutic_class": "ضد انعقاد",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "محلول تزریقی 5000-10000 U/ml",
              "indications": "پروفیلاکسی و درمان ترومبوز وریدی، DIC، ضد انعقاد در دیالیز و ترانسفوزیون",
              "adult_dose_display": "ترومبوآمبولی: بولوس 5000U وریدی، سپس انفوزیون 20000-40000U طی 24 ساعت (بر اساس PTT تنظیم می‌شود). نیاز به تأیید پزشک.",
              "contraindications": "خونریزی فعال، هموفیلی، ترومبوسیتوپنی، زخم باز، جراحی اخیر چشم/مغز/نخاع",
              "precautions": "الکلیسم، سابقه آلرژی، حاملگی (به‌ویژه سه‌ماهه آخر)",
              "side_effects": "خونریزی خودبه‌خودی، ترومبوسیتوپنی، واکنش‌های محل تزریق",
              "antidote": "پروتامین سولفات",
              "drug_interactions": "آسپرین و NSAIDs خطر خونریزی را افزایش می‌دهند؛ نیتروگلیسیرین وریدی ممکن است اثر ضدانعقادی را کاهش دهد",
              "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ قبل از تجویز آزمون انعقادی چک شود؛ عضلانی تزریق نشود؛ قطع ناگهانی خطرناک است"
            },
            {
              "drug_name": "انسولین رگولار (کریستال)",
              "generic_name_en": "Regular Insulin (Human)",
              "trade_names": "Humulin R, Novolin R",
              "pharm_class": "هورمون پانکراس",
              "therapeutic_class": "ضد دیابت",
              "pregnancy_category": "B",
              "is_high_risk": true,
              "available_forms": "تزریقی 100 IU/ml",
              "indications": "کتواسیدوز دیابتی، دیابت وابسته به انسولین",
              "adult_dose_display": "دیابت ملیتوس: 5-10U زیرجلدی 30-15 دقیقه قبل غذا و خواب (بر اساس گلوکز خون تنظیم می‌شود). کتواسیدوز: بولوس اولیه سپس انفوزیون وریدی. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط به پروتئین انسولین",
              "precautions": "-",
              "side_effects": "هیپوگلیسمی: تعریق، گرسنگی، لرزش، تاکیکاردی، اغتشاش شعور، تشنج. حساسیت موضعی در محل تزریق",
              "antidote": "گلوکز/گلوکاگون در هیپوگلیسمی",
              "drug_interactions": "الکل، استروئیدهای آنابولیک اثر هیپوگلیسمیک را تشدید می‌کنند؛ کورتیکواستروئیدها و اپینفرین آن را خنثی می‌کنند",
              "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ انسولین رگولار انسانی نباید با انسولین دیگری مخلوط شود"
            },
            {
              "drug_name": "متوکلوپرامید",
              "generic_name_en": "Metoclopramide HCl",
              "trade_names": "Reglan, Plasil",
              "pharm_class": "آنتاگونیست دوپامین",
              "therapeutic_class": "ضد استفراغ، محرک گوارشی",
              "pregnancy_category": "B",
              "is_high_risk": false,
              "available_forms": "قرص 10mg، قطره 60mg/15ml، تزریقی 10mg/2ml",
              "indications": "تهوع و استفراغ ناشی از شیمی‌درمانی یا جراحی، ریفلاکس معده-مری",
              "adult_dose_display": "تهوع بعد از جراحی: 10-20mg عضلانی، تکرار هر 4-6 ساعت در صورت نیاز. ریفلاکس: 10-15mg خوراکی چهار بار در روز. نیاز به تأیید پزشک.",
              "contraindications": "خونریزی گوارشی، انسداد مکانیکی، فئوکروموسیتوم، صرع",
              "precautions": "سابقه افسردگی، پارکینسون، هیپرتانسیون",
              "side_effects": "CNS: اکاتیزی، بی‌قراری، واکنش دیستونیک، علائم خارج‌هرمی. قلبی: برادی/تاکیکاردی",
              "antidote": "دیفن‌هیدرامین برای واکنش‌های خارج‌هرمی",
              "drug_interactions": "با دیازپام، لیتیوم جذب افزایش می‌یابد؛ با فنوتیازین‌ها خطر واکنش خارج‌هرمی تشدید می‌شود",
              "nursing_considerations": "بیش از 12 هفته مصرف نشود؛ تزریق وریدی رقیق‌شده و طی 1-2 دقیقه انجام شود؛ دارو در برابر نور تخریب می‌شود"
            },
            {
              "drug_name": "مورفین سولفات",
              "generic_name_en": "Morphine Sulfate",
              "trade_names": "Avinza",
              "pharm_class": "مخدر",
              "therapeutic_class": "ضد درد مخدر",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "تزریقی 10mg/ml، قرص 10mg",
              "indications": "درد شدید، درد مزمن سرطانی، ادم حاد ریوی (کمکی)، درد آنژین مقاوم",
              "adult_dose_display": "درد شدید: 10mg زیرجلدی/عضلانی هر 4 ساعت یا 2.5-15mg تزریق آهسته وریدی طی 4-5 دقیقه. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط، تزریق وریدی در آسم حاد برونشیال یا انسداد راه هوایی فوقانی",
              "precautions": "سالمندان، صدمه به سر، افزایش فشار داخل جمجمه، بیماری تنفسی، هیپرپلازی پروستات",
              "side_effects": "تنفسی: تضعیف تنفسی، آپنه (خطرناک‌ترین عارضه). CNS: خواب‌آلودگی، سرخوشی. گوارش: یبوست، تهوع",
              "antidote": "نالوکسان",
              "drug_interactions": "با بنزودیازپین‌ها، آرام‌بخش‌ها، آنتی‌هیستامین‌ها تشدید تضعیف تنفسی و CNS",
              "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ وضعیت تنفسی مرتب پایش شود؛ نالوکسان آماده در دسترس باشد"
            },
            {
              "drug_name": "اندانسترون",
              "generic_name_en": "Ondansetron HCl",
              "trade_names": "Zofran",
              "pharm_class": "آنتاگونیست گیرنده 5-HT3 سروتونین",
              "therapeutic_class": "ضد استفراغ",
              "pregnancy_category": "B",
              "is_high_risk": false,
              "available_forms": "قرص 4mg، تزریقی 2mg/cc، شربت 4mg/5ml",
              "indications": "پیشگیری تهوع/استفراغ ناشی از شیمی‌درمانی و جراحی",
              "adult_dose_display": "تهوع/استفراغ: 8mg خوراکی 30 دقیقه قبل شیمی‌درمانی، سپس هر 8 ساعت تا دو دوز دیگر؛ یا 4mg وریدی هر 8 ساعت در صورت نیاز بعد از جراحی. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط به اندانسترون",
              "precautions": "حاملگی، مادران شیرده، کودکان زیر 3 سال",
              "side_effects": "سردرد، سرگیجه، یبوست، خشکی دهان؛ افزایش نادر آنزیم‌های کبدی",
              "antidote": "ندارد؛ درمان حمایتی",
              "drug_interactions": "با ترکیبات گیاهی حاوی Horehound احتمال تشدید اثرات سروتونرژیک",
              "nursing_considerations": "وضعیت قلبی-عروقی را خصوصاً در بیماران با سابقه بیماری کرونر کنترل کنید؛ محلول تزریقی رقیق‌شده تا 48 ساعت پایدار است"
            }
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(userJsonPayload)
        assertEquals(9, parsed.size)

        val acetaminophen = parsed.first { it.drugName.contains("استامینوفن") }
        assertEquals("Acetaminophen (Paracetamol)", acetaminophen.genericNameEn)
        assertEquals("Tylenol, Panadol, Acephen", acetaminophen.tradeNames)
        assertEquals("B", acetaminophen.pregnancyCategory)
        assertFalse(acetaminophen.isHighRisk)
        assertEquals("N-acetylcysteine در مسمومیت", acetaminophen.antidote)

        val morphine = parsed.first { it.drugName.contains("مورفین") }
        assertEquals("Morphine Sulfate", morphine.genericNameEn)
        assertEquals("Avinza", morphine.tradeNames)
        assertEquals("C", morphine.pregnancyCategory)
        assertTrue(morphine.isHighRisk)
        assertEquals("نالوکسان", morphine.antidote)
        assertEquals("opioid", morphine.drugClass)

        val heparin = parsed.first { it.drugName.contains("هپارین") }
        assertTrue(heparin.isHighRisk)
        assertEquals("units", heparin.calculationMethod)
        assertEquals("پروتامین سولفات", heparin.antidote)

        val ceftriaxone = parsed.first { it.drugName.contains("سفتریاکسون") }
        assertEquals("weight_mg_kg", ceftriaxone.calculationMethod)
        assertEquals("Rocephin", ceftriaxone.tradeNames)
    }

    @Test
    fun testBatch2PersianMonographDrugsPayloadParsing() {
        val batch2JsonPayload = """
        {
          "file_last_updated": "2026-08-15",
          "source": "کتاب مرجع داروهای ژنریک (۱۰۰۷ صفحه) - دسته دوم",
          "drugs": [
            {"drug_name": "آدنوزین", "generic_name_en": "Adenosine", "trade_names": "Adenocard", "pharm_class": "نوکلئوزید", "therapeutic_class": "ضد آریتمی", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی 3mg/mL", "indications": "تاکیکاردی حملهای فوقبطنی (PSVT)، سندرم WPW", "adult_dose_display": "6mg تزریق سریع وریدی طی 1-2 ثانیه؛ در صورت نیاز 12mg تکرار شود. نیاز به تأیید پزشک.", "contraindications": "بلوک قلبی درجه II/III، سندرم سینوس بیمار، فیبریلاسیون/فلوتر دهلیزی", "precautions": "آسم", "side_effects": "قلبی: درد قفسه سینه، افت فشار. تنفسی: تنگی نفس", "antidote": "ندارد؛ نیمهعمر زیر 10 ثانیه", "drug_interactions": "دیپیریدامول اثر را تشدید میکند؛ تئوفیلین اثر را کاهش میدهد", "nursing_considerations": "باید گرم تزریق شود؛ سریع تزریق شود؛ EKG مانیتور شود"},
            {"drug_name": "آمیکاسین", "generic_name_en": "Amikacin", "trade_names": "Amikin", "pharm_class": "آمینوگلیکوزید", "therapeutic_class": "آنتیبیوتیک", "pregnancy_category": "C/D", "is_high_risk": false, "available_forms": "تزریقی 250mg/mL، 50mg/mL", "indications": "عفونتهای شدید، مننژیت، سل", "adult_dose_display": "15mg/kg روزانه عضلانی یا انفوزیون وریدی هر 8-12 ساعت (حداکثر 1.5g/روز). نیاز به تأیید پزشک.", "contraindications": "حساسیت به آمینوگلیکوزیدها", "precautions": "اختلال کلیوی، کاهش شنوایی، سالمندان، نوزادان", "side_effects": "شنوایی: وزوز گوش، کاهش شنوایی. کلیوی: سمیت کلیه", "antidote": "ندارد", "drug_interactions": "خطر فلج تنفسی با بیحسکنندههای عمومی", "nursing_considerations": "وزن بیمار قبل از درمان اندازهگیری شود؛ بیمار باید کاملاً هیدراته باشد"},
            {"drug_name": "آمینوفیلین", "generic_name_en": "Aminophylline", "trade_names": "Phyllocontin", "pharm_class": "مشتق گزانتین", "therapeutic_class": "گشادکننده برونش", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی 25mg/mL", "indications": "برونکواسپاسم حاد، آپنه", "adult_dose_display": "دوز اولیه 6mg/kg تزریق آهسته وریدی، سپس انفوزیون نگهدارنده 0.5-0.7mg/kg/ساعت. نیاز به تأیید پزشک.", "contraindications": "حساسیت به گزانتینها، زخم فعال گوارشی", "precautions": "نارسایی قلبی، COPD، دیابت، هیپوکسی", "side_effects": "CNS: تشنج، بیخوابی. قلبی: آریتمی. تنفسی: ایست تنفسی در مسمومیت", "antidote": "ندارد؛ بنزودیازپین برای تشنج", "drug_interactions": "سایمتیدین، اریترومایسین سطح دارو را بالا میبرند", "nursing_considerations": "سطح درمانی 20mg/mL؛ کلیرانس در نارسایی قلبی/کبدی کاهش مییابد"},
            {"drug_name": "آمیودارون", "generic_name_en": "Amiodarone HCl", "trade_names": "Cordarone", "pharm_class": "مشتق بنزوفوران", "therapeutic_class": "ضد آریتمی بطنی و فوقبطنی", "pregnancy_category": "D", "is_high_risk": true, "available_forms": "قرص 200mg، تزریقی 50mg/mL", "indications": "آریتمی بطنی/فوقبطنی مقاوم، فیبریلاسیون بطنی", "adult_dose_display": "خوراکی: 600-800mg/روز اولیه، نگهدارنده 200-600mg/روز. نیاز به تأیید پزشک.", "contraindications": "برادیکاردی شدید، بلوک AV درجه 2-3", "precautions": "مصرف همزمان با بتابلوکر یا بلوککننده کانال کلسیم", "side_effects": "ریوی: پنومونی، فیبروز. کبدی: نارسایی کبد. تیروئید: هیپر/هیپوتیروئیدی. چشمی: رسوب قرنیه", "antidote": "ندارد؛ حمایتی", "drug_interactions": "دیگوکسین، وارفارین، فنیتوئین سطحشان افزایش مییابد", "nursing_considerations": "طولانیترین نیمهعمر بین ضدآریتمیها؛ تست کبد/تیروئید/چشم دورهای لازم است"},
            {"drug_name": "کلسیم گلوکونات", "generic_name_en": "Calcium Gluconate", "trade_names": "Kalcinate", "pharm_class": "جانشین کلسیم", "therapeutic_class": "تعادل الکترولیت", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی کلسیم 10%", "indications": "هیپوکلسمی، هیپرکالمی، احیای قلبی-ریوی، آنتیدوت سولفات منیزیم", "adult_dose_display": "هیپوکلسمی حاد: 970mg وریدی آهسته (حداکثر 5cc/min). نیاز به تأیید پزشک.", "contraindications": "فیبریلاسیون بطنی، هیپرکلسمی، تزریق عضلانی ممنوع", "precautions": "بیماران دیژیتالیزه، نارسایی کلیوی", "side_effects": "قلبی: برادیکاردی، آریتمی با تزریق سریع. موضعی: نکروز بافتی", "antidote": "-", "drug_interactions": "اثرات دیگوکسین را تشدید میکند", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تزریق سریع خطرناک است"},
            {"drug_name": "دوبوتامین", "generic_name_en": "Dobutamine HCl", "trade_names": "Dobutrex", "pharm_class": "آگونیست بتا-آدرنرژیک", "therapeutic_class": "اینوتروپیک", "pregnancy_category": "B", "is_high_risk": true, "available_forms": "تزریقی 12.5mg/mL", "indications": "نارسایی جبرانی قلب کوتاهمدت", "adult_dose_display": "2-20mcg/kg/دقیقه انفوزیون وریدی. نیاز به تأیید پزشک.", "contraindications": "تنگی تحتآئورتی هیپرتروفیک", "precautions": "MI اخیر، حساسیت به سولفیت", "side_effects": "قلبی: آنژین، آریتمی، تپش قلب. تنفسی: حمله آسم", "antidote": "ندارد؛ کاهش دوز در مسمومیت", "drug_interactions": "بتابلوکرها اثر را آنتاگونیزه میکنند؛ با هپارین/بیکربنات ناسازگار است", "nursing_considerations": "قبل از تجویز هیپوولمی اصلاح شود"},
            {"drug_name": "وارفارین", "generic_name_en": "Warfarin Sodium", "trade_names": "Coumadin", "pharm_class": "مشتق کومارین", "therapeutic_class": "ضد انعقاد خوراکی", "pregnancy_category": "D", "is_high_risk": true, "available_forms": "قرص 2.5/5mg", "indications": "پروفیلاکسی/درمان ترومبوز وریدی، آمبولی ریوی، فیبریلاسیون دهلیزی", "adult_dose_display": "10-15mg روزانه برای 2-5 روز، نگهدارنده بر اساس PT/INR. نیاز به تأیید پزشک.", "contraindications": "تمایلات هموراژیک، حاملگی، خونریزی فعال", "precautions": "الکلیسم، سالمندان", "side_effects": "خونریزی از هر بافت (اصلیترین خطر)", "antidote": "ویتامین K", "drug_interactions": "استامینوفن، آمیودارون، سایمتیدین PT را افزایش میدهند", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ PT/INR روزانه چک شود"}
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(batch2JsonPayload)
        assertEquals(7, parsed.size)

        val adenosine = parsed.first { it.drugName.contains("آدنوزین") }
        assertEquals("Adenosine", adenosine.genericNameEn)
        assertEquals("Adenocard", adenosine.tradeNames)
        assertEquals("C", adenosine.pregnancyCategory)
        assertTrue(adenosine.isHighRisk)
        assertEquals("fixed", adenosine.calculationMethod)

        val amikacin = parsed.first { it.drugName.contains("آمیکاسین") }
        assertEquals("weight_mg_kg", amikacin.calculationMethod)
        assertEquals(15.0, amikacin.doseValue, 0.01)

        val dobutamine = parsed.first { it.drugName.contains("دوبوتامین") }
        assertEquals("infusion_mcg_kg_min", dobutamine.calculationMethod)
        assertTrue(dobutamine.isHighRisk)

        val warfarin = parsed.first { it.drugName.contains("وارفارین") }
        assertEquals("Coumadin", warfarin.tradeNames)
        assertEquals("ویتامین K", warfarin.antidote)
        assertEquals("D", warfarin.pregnancyCategory)
        assertTrue(warfarin.isHighRisk)
    }

    @Test
    fun testBatch3PersianMonographDrugsPayloadParsing() {
        val batch3JsonPayload = """
        {
          "file_last_updated": "2026-08-20",
          "source": "کتاب مرجع داروهای ژنریک - دسته سوم (دستی و کامل خواندهشده)",
          "drugs": [
            {"drug_name": "کاپتوپریل", "generic_name_en": "Captopril", "trade_names": "Capoten", "pharm_class": "مهارکننده ACE", "therapeutic_class": "ضد هیپرتانسیون، کمکی در نارسایی قلبی", "pregnancy_category": "C", "is_high_risk": false, "available_forms": "قرص 25/50mg", "indications": "هیپرتانسیون، نارسایی احتقانی قلب", "adult_dose_display": "هیپرتانسیون: 6.25-25mg خوراکی سه بار در روز، تا 50mg قابل افزایش (حداکثر 450mg/روز). نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط", "precautions": "نقص عملکرد کلیه، تککلیه، بیماری کلاژن-عروقی (SLE/اسکلرودرمی)", "side_effects": "CNS: سردرد، سرگیجه. گوارش: تهوع، اختلال طعم. قلبی: افت فشار دوز اول. خون: نوتروپنی، آگرانولوسیتوز", "antidote": "درمان علامتی/حمایتی", "drug_interactions": "دیورتیکهای نگهدارنده پتاسیم سطح K را بالا میبرند؛ آسپرین/NSAIDs اثر را کم میکنند", "nursing_considerations": "بهترین زمان مصرف یک ساعت قبل از غذاست؛ در بیماران دیورتیکمصرف احتمال افت فشار شدید دوز اول"},
            {"drug_name": "کلرپرومازین", "generic_name_en": "Chlorpromazine HCl", "trade_names": "Largactil, Thorazine", "pharm_class": "فنوتیازین آلیفاتیک", "therapeutic_class": "ضد سایکوز، ضد استفراغ", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی 50mg/2ml، قرص 25/100mg", "indications": "اختلالات سایکوتیک، تهوع/استفراغ، سکسکه مقاوم", "adult_dose_display": "سایکوز: 25mg عضلانی، تکرار تا 400mg هر 4-6 ساعت؛ یا 25mg خوراکی 3 بار در روز. نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط، ضعف تنفسی، سرکوب مغز استخوان، کوما", "precautions": "سالمندان، اختلال کبدی/کلیوی، گلوکوم، هیپرپلازی پروستات", "side_effects": "CNS: خوابآلودگی، علائم خارجهرمی، سندرم بدخیم نورولپتیک. قلبی: افت فشار", "antidote": "ندارد؛ درمان علامتی", "drug_interactions": "با سایر مضعفهای CNS تشدید اثر", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد"},
            {"drug_name": "کتامین", "generic_name_en": "Ketamine HCl", "trade_names": "Katalar", "pharm_class": "مشتق فنسیکلیدین", "therapeutic_class": "بیهوشکننده عمومی سریعالاثر", "pregnancy_category": "D", "is_high_risk": true, "available_forms": "تزریقی 500mg/10ml", "indications": "القای بیهوشی برای جراحیهای کوتاهمدت", "adult_dose_display": "القای بیهوشی: 1-4.5mg/kg وریدی یا 6.5-13mg/kg عضلانی. نیاز به تأیید پزشک.", "contraindications": "بیماری شدید کرونری، افزایش فشار داخل جمجمه، افزایش BP شدید، سابقه حادثه عروقی", "precautions": "اختلالات تشنجی، الکلیسم مزمن", "side_effects": "CNS: توهم، دلیریوم، تشنجمانند. تنفسی: آپنه، لارنگواسپاسم. قلبی: هیپرتانسیون، آریتمی", "antidote": "درمان حمایتی تنفسی", "drug_interactions": "باربیتوراتها و نارکوتیکها ریکاوری را طولانی میکنند؛ ناسازگار با باربیتوراتها/دیازپام در سرنگ", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تزریق وریدی آهسته طی یک دقیقه انجام شود"},
            {"drug_name": "لووتیروکسین سدیم", "generic_name_en": "Levothyroxine Sodium", "trade_names": "Synthroid, Levothroid", "pharm_class": "هورمون تیروئید (T4)", "therapeutic_class": "جایگزین هورمون تیروئید", "pregnancy_category": "A", "is_high_risk": false, "available_forms": "قرص 50/100mg", "indications": "هیپوتیروئیدیسم، کرتینیسم", "adult_dose_display": "هیپوتیروئیدیسم خفیف: شروع 50mcg روزانه خوراکی، افزایش تدریجی 25-50mcg هر 2-4 هفته. نیاز به تأیید پزشک.", "contraindications": "تیروتوکسیکوز، انفارکتوس میوکارد، درمان چاقی", "precautions": "آنژین و بیماری قلبی-عروقی، دیابت ملیتوس", "side_effects": "CNS: بیخوابی، ترمور. قلبی: تاکیکاردی، آنژین، ایست قلبی در مصرف بیشازحد", "antidote": "ندارد", "drug_interactions": "-", "nursing_considerations": "دوز باید بهتدریج افزایش یابد؛ در بیماران قلبی احتیاط ویژه لازم است"},
            {"drug_name": "نئوستیگمین", "generic_name_en": "Neostigmine", "trade_names": "Prostigmin", "pharm_class": "مهارکننده کولیناستراز", "therapeutic_class": "محرک عضله، آنتیدوت شلکننده عضلانی", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی 0.5/2.5mg/mL، قرص 15mg", "indications": "آنتیدوت مسدودکنندههای عصبی-عضلانی، آتونی مثانه بعد از عمل، میاستنی گراویس", "adult_dose_display": "آنتیدوت: 0.5-2mg وریدی آهسته (حداکثر 5mg) همراه آتروپین. میاستنی: 0.5-2.5mg زیرجلدی/وریدی/عضلانی. نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط، پریتونیت یا انسداد مکانیکی روده/ادراری", "precautions": "آسم برونشیال، برادیکاردی، اختلالات تشنجی، هیپرتیروئیدی", "side_effects": "CNS: گیجی، ضعف عضلانی، تشنج، سنکوپ", "antidote": "آتروپین سولفات برای واکنش کولینرژیک", "drug_interactions": "-", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ آتروپین همیشه در دسترس باشد"},
            {"drug_name": "ساکسینیلکولین کلراید", "generic_name_en": "Succinylcholine Chloride", "trade_names": "Anectine", "pharm_class": "شلکننده عصبی-عضلانی دپولاریزان", "therapeutic_class": "شلکننده عضلات اسکلتی", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی 20/500/1000mg", "indications": "شلکردن عضلات برای لولهگذاری، تهویه مکانیکی، جراحی کوتاهمدت", "adult_dose_display": "0.6-1.1mg/kg وریدی، تکرار عضلانی 3-4mg/kg در صورت نیاز (حداکثر 150mg). نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط، سابقه هیپرترمی بدخیم، گلوکوم زاویه باریک", "precautions": "سوختگی شدید، صدمات نخاعی، دهیدراتاسیون", "side_effects": "قلبی: تاکی/برادیکاردی، هیپرتانسیون. چشمی: افزایش فشار داخل چشم. تنفسی: تضعیف تنفسی طولانی", "antidote": "ندارد؛ حمایت تنفسی", "drug_interactions": "-", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ فقط باید توسط فرد آموزشدیده مدیریت راه هوایی تجویز شود"}
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(batch3JsonPayload)
        assertEquals(6, parsed.size)

        val captopril = parsed.first { it.drugName.contains("کاپتوپریل") }
        assertEquals("Captopril", captopril.genericNameEn)
        assertEquals("Capoten", captopril.tradeNames)
        assertEquals("C", captopril.pregnancyCategory)
        assertFalse(captopril.isHighRisk)
        assertEquals("fixed", captopril.calculationMethod)

        val ketamine = parsed.first { it.drugName.contains("کتامین") }
        assertEquals("weight_mg_kg", ketamine.calculationMethod)
        assertTrue(ketamine.isHighRisk)
        assertEquals("D", ketamine.pregnancyCategory)

        val levothyroxine = parsed.first { it.drugName.contains("لووتیروکسین") }
        assertEquals("A", levothyroxine.pregnancyCategory)
        assertFalse(levothyroxine.isHighRisk)

        val neostigmine = parsed.first { it.drugName.contains("نئوستیگمین") }
        assertEquals("آتروپین سولفات برای واکنش کولینرژیک", neostigmine.antidote)
        assertTrue(neostigmine.isHighRisk)

        val succinylcholine = parsed.first { it.drugName.contains("ساکسینیلکولین") }
        assertEquals("weight_mg_kg", succinylcholine.calculationMethod)
        assertTrue(succinylcholine.isHighRisk)
    }

    @Test
    fun testBatch4PersianMonographDrugsPayloadParsing() {
        val batch4JsonPayload = """
        {
          "file_last_updated": "2026-08-20",
          "source": "کتاب مرجع داروهای ژنریک - دسته چهارم (دستی و کامل خواندهشده)",
          "drugs": [
            {"drug_name": "آمیتریپتیلین", "generic_name_en": "Amitriptyline HCl", "trade_names": "Elavil", "pharm_class": "ضد افسردگی سهحلقهای", "therapeutic_class": "ضد افسردگی", "pregnancy_category": "D", "is_high_risk": false, "available_forms": "قرص 10/25/50/100mg", "indications": "افسردگی", "adult_dose_display": "شروع 75-100mg خوراکی روزانه منقسم یا 50-150mg موقع خواب. نیاز به تأیید پزشک.", "contraindications": "فاز حاد بهبودی MI، حساسیت مفرط، مصرف مهارکننده MAO طی ۱۴ روز اخیر", "precautions": "MI اخیر، بیماری قلبی ناپایدار، افکار خودکشی", "side_effects": "CNS: خوابآلودگی، تشنج. قلبی: آریتمی، تغییرات EKG. گوارش: خشکی دهان، یبوست", "antidote": "درمان علامتی/حمایتی", "drug_interactions": "با باربیتوراتها اثر کم میشود؛ با الکل اثر تشدید میشود", "nursing_considerations": "خطر بروز افکار خودکشی خصوصاً در شروع درمان پایش شود"},
            {"drug_name": "کاربامازپین", "generic_name_en": "Carbamazepine", "trade_names": "Tegretol", "pharm_class": "ضد تشنج", "therapeutic_class": "ضد تشنج، ضد درد", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "قرص 200/400mg", "indications": "صرع گراندمال، درد عصب سهقلو", "adult_dose_display": "200mg خوراکی دو بار در روز، تدریجاً تا 800-1200mg/روز. نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط، سابقه سرکوب مغز استخوان، بیماری قلب/کبد/کلیه", "precautions": "سالمندان، سابقه بیماری قلبی", "side_effects": "CNS: سرگیجه، خوابآلودگی، تضعیف تنفسی. کبدی: یرقان، هپاتیت", "antidote": "درمان علامتی/حمایتی", "drug_interactions": "-", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ CBC دورهای لازم است"},
            {"drug_name": "فلومازنیل", "generic_name_en": "Flumazenil", "trade_names": "Anexate", "pharm_class": "آنتاگونیست بنزودیازپین", "therapeutic_class": "آنتیدوت بنزودیازپینها", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "تزریقی 0.5g/5mL", "indications": "بازگرداندن اثر آرامبخشی بنزودیازپینها، مسمومیت با بنزودیازپین", "adult_dose_display": "شروع 0.2mg وریدی طی 15 ثانیه، تکرار تا مجموع 1mg (حداکثر 3mg در ساعت). نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط، مسمومیت شدید با ضدافسردگی سهحلقهای، بنزودیازپین برای استاتوس اپیلپتیکوس", "precautions": "اختلالات روانی، خطر تشنج، تروما به سر", "side_effects": "CNS: سرگیجه، تشنج، آژیتاسیون. قلبی: آریتمی، طپش قلب", "antidote": "-", "drug_interactions": "موردی گزارش نشده", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ اثرش کوتاهتر از بیشتر بنزودیازپینهاست، امکان بازگشت خوابآلودگی وجود دارد"},
            {"drug_name": "مروپنم", "generic_name_en": "Meropenem", "trade_names": "Merrem", "pharm_class": "مشتق کارباپنم", "therapeutic_class": "آنتیبیوتیک", "pregnancy_category": "B", "is_high_risk": true, "available_forms": "تزریقی 500mg/1g", "indications": "آپاندیسیت و پریتونیت عارضهدار، مننژیت باکتریایی", "adult_dose_display": "1g وریدی هر 8 ساعت (2g هر 8 ساعت برای مننژیت). نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط به دارو یا بتالاکتامها/پنیسیلین/سفالوسپورین", "precautions": "سابقه اختلال تشنجی یا کارکرد کلیوی", "side_effects": "گوارش: اسهال. تنفسی: آپنه. پوست: التهاب محل تزریق", "antidote": "قابل حذف با همودیالیز", "drug_interactions": "پروبنسید دفع کلیوی را کاهش میدهد", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ در بیماران با سابقه تشنج/نارسایی کلیه احتیاط بیشتر"},
            {"drug_name": "والپروات سدیم", "generic_name_en": "Valproate Sodium", "trade_names": "Depacon", "pharm_class": "مشتق اسید کربوکسیلیک", "therapeutic_class": "ضد تشنج", "pregnancy_category": "D", "is_high_risk": true, "available_forms": "قرص 200/500mg، شربت 40mg", "indications": "پیشگیری میگرن، درمان مانیا، تشنجهای میکس", "adult_dose_display": "تشنج: شروع 15mg/kg خوراکی/وریدی روزانه، افزایش هفتگی 5-10mg/kg (حداکثر 60mg/kg/روز). نیاز به تأیید پزشک.", "contraindications": "حساسیت مفرط، اختلالات چرخه اوره", "precautions": "سابقه اختلال کبدی", "side_effects": "کبدی: سمیت کبدی. خون: سرکوب مغز استخوان، خونریزی. CNS: آتاکسی، خوابآلودگی", "antidote": "درمان علامتی/حمایتی", "drug_interactions": "با دیازپام متابولیزم آن را مهار میکند؛ با کاربامازپین سطح کاربامازپین کاهش مییابد", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ عملکرد کبد پایش شود"},
            {"drug_name": "ویتامین K (فیتونادیون)", "generic_name_en": "Vitamin K (Phytonadione)", "trade_names": "Aquamephyton, Konakion", "pharm_class": "ویتامین محلول در چربی", "therapeutic_class": "ویتامین صناعی، آنتیدوت", "pregnancy_category": "C", "is_high_risk": true, "available_forms": "قرص 10mg، تزریقی 1mg/0.5cc، 10mg/1cc", "indications": "آنتیدوت مصرف بیشازحد وارفارین/کومارین، بیماری هموراژیک نوزادان", "adult_dose_display": "مصرف بیش از حد ضدانعقاد: 2.5-10mg خوراکی/عضلانی/زیرجلدی. فوریت: 10-15mg وریدی آهسته (حداکثر 1mg/دقیقه). نیاز به تأیید پزشک.", "contraindications": "بیماری شدید کبد", "precautions": "-", "side_effects": "گوارش: ناراحتی معده. تزریق وریدی: واکنش شبهآنافیلاکسی، شوک، ایست قلبی/تنفسی (نادر ولی جدی)", "antidote": "-", "drug_interactions": "اثرات وارفارین را خنثی میکند", "nursing_considerations": "داروی پرخطر - نیاز به تأیید دو نفره دارد؛ تزریق وریدی سریع میتواند واکنش شدید ایجاد کند، همیشه آهسته تزریق شود"}
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(batch4JsonPayload)
        assertEquals(6, parsed.size)

        val amitriptyline = parsed.first { it.drugName.contains("آمیتریپتیلین") }
        assertEquals("Amitriptyline HCl", amitriptyline.genericNameEn)
        assertEquals("Elavil", amitriptyline.tradeNames)
        assertEquals("D", amitriptyline.pregnancyCategory)
        assertFalse(amitriptyline.isHighRisk)
        assertEquals("fixed", amitriptyline.calculationMethod)

        val carbamazepine = parsed.first { it.drugName.contains("کاربامازپین") }
        assertTrue(carbamazepine.isHighRisk)
        assertEquals("C", carbamazepine.pregnancyCategory)

        val flumazenil = parsed.first { it.drugName.contains("فلومازنیل") }
        assertTrue(flumazenil.isHighRisk)
        assertEquals("Anexate", flumazenil.tradeNames)

        val meropenem = parsed.first { it.drugName.contains("مروپنم") }
        assertTrue(meropenem.isHighRisk)
        assertEquals("Merrem", meropenem.tradeNames)

        val valproate = parsed.first { it.drugName.contains("والپروات") }
        assertEquals("weight_mg_kg", valproate.calculationMethod)
        assertTrue(valproate.isHighRisk)
        assertEquals("D", valproate.pregnancyCategory)

        val vitaminK = parsed.first { it.drugName.contains("ویتامین K") }
        assertTrue(vitaminK.isHighRisk)
        assertEquals("Aquamephyton, Konakion", vitaminK.tradeNames)
    }

    @Test
    fun testBatch5GenericDrugsParsing() {
        val rawJson = """
        {
          "file_last_updated": "2026-08-21",
          "source": "داروهای ژنریک.pdf",
          "drugs": [
            {
              "drug_name": "ترفنادین",
              "generic_name_en": "Terfenadine",
              "trade_names": "Ieldane/Seldane",
              "pharm_class": "مشتق بوتیروفنون",
              "therapeutic_class": "آنتی‌هیستامین، آنتاگونیست گیرنده H1",
              "pregnancy_category": "C",
              "is_high_risk": false,
              "available_forms": "قرص 60 mg",
              "indications": "تسکین علائم رینیت آلرژیک فصلی و دائمی مانند عطسه، آبریزش بینی و اشک‌ریزش.",
              "adult_dose_display": "برای رینیت آلرژیک بالغین: 60 میلی‌گرم خوراکی هر 12 ساعت. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط شناخته‌شده به ترفنادین",
              "precautions": "حاملگی و شیردهی؛ ایمنی و اثربخشی در کودکان کمتر از 12 سال ثابت نشده است.",
              "side_effects": "CNS: خواب‌آلودگی، سردرد، سرگیجه، ضعف، خستگی. GI: تهوع، استفراغ، ناراحتی شکمی، یبوست، اسهال، خشکی دهان/بینی/گلو، سرفه، خون‌دماغ. قلبی: آریتمی. سایر: راش، خارش.",
              "antidote": "ندارد",
              "drug_interactions": "کتوکونازول، اریترومایسین و سایر ضدقارچ‌های آزول با افزایش خطر آریتمی همراه‌اند.",
              "nursing_considerations": "دارو در دمای کمتر از 40 درجه و ترجیحاً 15 تا 30 درجه و دور از نور نگهداری شود."
            },
            {
              "drug_name": "تستوسترون انانتات",
              "generic_name_en": "Testosterone enanthate",
              "trade_names": "Androl.A/Andryl/Delatest/Malogex",
              "pharm_class": "آندروژن",
              "therapeutic_class": "هورمون، استروئید آندروژن/آنابولیک، ضد نئوپلاسم",
              "pregnancy_category": "X",
              "is_high_risk": false,
              "available_forms": "تزریقی 100 mg/mL و 250 mg/mL",
              "indications": "درمان جایگزینی آندروژن، بلوغ دیررس در مردان، تسکین سرطان پستان زنان پس از یائسگی.",
              "adult_dose_display": "جایگزینی آندروژن: 50 تا 400 میلی‌گرم عضلانی هر 2 تا 4 هفته. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط یا واکنش سمی به آندروژن‌ها؛ بارداری؛ سرطان پروستات.",
              "precautions": "بیماری قلبی، کبدی یا کلیوی.",
              "side_effects": "CNS: هیجان، بی‌خوابی. GI: تهوع، یرقان. پوستی: آکنه.",
              "antidote": "ندارد",
              "drug_interactions": "ضدانعقادهای خوراکی ممکن است هیپوپروترومبینمی را تشدید کنند.",
              "nursing_considerations": "فرآورده عضلانی عمیقاً در عضله گلوتئال تزریق شود."
            },
            {
              "drug_name": "تئوفیلین بی‌آب",
              "generic_name_en": "Theophylline (Anhydrous)",
              "trade_names": "Bronkodyl/Duraphyl/Elixcon/Elixophyllin",
              "pharm_class": "مشتق گزانتین",
              "therapeutic_class": "گشادکننده برونش، شل‌کننده عضله صاف تنفسی، محرک تنفسی و مغزی",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "قرص آهسته‌رهش 100 و 200 mg",
              "indications": "پروفیلاکسی و تسکین علائم آسم برونشی و برونکواسپاسم.",
              "adult_dose_display": "دوز در برونکواسپاسم: 200 تا 400 میلی‌گرم در روز. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت به گزانتین‌ها؛ بیماری شریان کرونری.",
              "precautions": "کودکان، ضعف قلبی/گردش خون، پرفشاری خون.",
              "side_effects": "تحریک‌پذیری، تاکی‌کاردی، تهوع.",
              "antidote": "ندارد",
              "drug_interactions": "سایمتیدین و سیپروفلوکسازین سطح تئوفیلین را بالا می‌برند.",
              "nursing_considerations": "داروی با پنجره درمانی باریک - پایش سطح سرمی الزامی است."
            },
            {
              "drug_name": "تیوپنتال سدیم",
              "generic_name_en": "Sodium Thiopental",
              "trade_names": "Pentothal",
              "pharm_class": "باربیتورات",
              "therapeutic_class": "بیهوش‌کننده عمومی، آرامبخش، خواب‌آور",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "ویال تزریقی 500 mg و 1 g",
              "indications": "ایجاد بیهوشی و خواب مصنوعی پیش از سایر بیهوش‌کننده‌ها.",
              "adult_dose_display": "القای بیهوشی در بالغین: 3 تا 5 میلی‌گرم به ازای هر کیلوگرم. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت به باربیتورات‌ها؛ استاتوس آسماتیکوس.",
              "precautions": "بیماری عروق کرونر، شوک، اختلال کبدی.",
              "side_effects": "دپرسیون تنفسی، آپنه، آریتمی.",
              "antidote": "ندارد",
              "drug_interactions": "تضعیف‌کننده‌های CNS اثرات را تشدید می‌کنند.",
              "nursing_considerations": "داروی پرخطر بیهوشی - تزریق آهسته وریدی و پایش راه هوایی."
            },
            {
              "drug_name": "تیروئید",
              "generic_name_en": "Thyroid",
              "trade_names": "Armour Thyroid/Thyrar/Westhroid",
              "pharm_class": "هورمون",
              "therapeutic_class": "هورمون تیروئید",
              "pregnancy_category": "A",
              "is_high_risk": false,
              "available_forms": "قرص دوخط‌دار 120 mg",
              "indications": "درمان جایگزینی در هیپوتیروئیدیسم اولیه.",
              "adult_dose_display": "شروع با 15 تا 30 میلی‌گرم خوراکی روزانه. نیاز به تأیید پزشک.",
              "contraindications": "تیروتوکسیکوز، انفارکتوس حاد میوکارد.",
              "precautions": "آنژین صدری، پرفشاری خون.",
              "side_effects": "علائم تیروتوکسیکوز: تب، تاکی‌کاردی، عصبی شدن.",
              "antidote": "ندارد",
              "drug_interactions": "ضدانعقادهای خوراکی تشدید می‌شوند.",
              "nursing_considerations": "ترجیحاً یک بار در روز و ناشتا مصرف شود."
            }
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(rawJson)
        assertEquals(5, parsed.size)

        val terfenadine = parsed.first { it.drugName.contains("ترفنادین") }
        assertEquals("Terfenadine", terfenadine.genericNameEn)
        assertEquals("Ieldane/Seldane", terfenadine.tradeNames)
        assertEquals("C", terfenadine.pregnancyCategory)
        assertFalse(terfenadine.isHighRisk)

        val testosterone = parsed.first { it.drugName.contains("تستوسترون") }
        assertEquals("X", testosterone.pregnancyCategory)
        assertEquals(200.0, testosterone.doseValue, 0.001)

        val theophylline = parsed.first { it.drugName.contains("تئوفیلین") }
        assertEquals("Theophylline (Anhydrous)", theophylline.genericNameEn)
        assertTrue(theophylline.isHighRisk)

        val thiopental = parsed.first { it.drugName.contains("تیوپنتال") }
        assertEquals("weight_mg_kg", thiopental.calculationMethod)
        assertTrue(thiopental.isHighRisk)

        val thyroid = parsed.first { it.drugName.contains("تیروئید") }
        assertEquals("A", thyroid.pregnancyCategory)
        assertEquals(60.0, thyroid.doseValue, 0.001)
    }

    @Test
    fun testBatch6GenericDrugsParsing() {
        val rawJson = """
        {
          "file_last_updated": "2026-08-21",
          "source": "داروهای ژنریک.pdf",
          "drugs": [
            {
              "drug_name": "تیروتروپین",
              "generic_name_en": "Thyrotropin",
              "trade_names": "Thytropar",
              "pharm_class": "هورمون محرک تیروئید",
              "therapeutic_class": "هورمون محرک تیروئید، داروی تشخیصی، ضد نئوپلاسم",
              "pregnancy_category": "C",
              "is_high_risk": false,
              "available_forms": "ویال تزریقی 10 U",
              "indications": "تشخیص کم‌کاری تحت‌بالینی تیروئید و ذخیره پایین تیروئید.",
              "adult_dose_display": "10 IU عضلانی یا زیرجلدی. نیاز به تأیید پزشک.",
              "contraindications": "ترومبوز کرونری",
              "precautions": "آنژین صدری، نارسایی قلبی",
              "side_effects": "تب، سردرد، تهوع، آریتمی",
              "antidote": "ندارد",
              "drug_interactions": "",
              "nursing_considerations": "ویال با نرمال سالین رقیق شود."
            },
            {
              "drug_name": "توبرامایسین",
              "generic_name_en": "Tobramycinsulfate",
              "trade_names": "Tobre Nebcin",
              "pharm_class": "آمینوگلیکوزید",
              "therapeutic_class": "ضد عفونت، آنتی‌بیوتیک",
              "pregnancy_category": "D",
              "is_high_risk": true,
              "available_forms": "محلول تزریقی 20 mg/2 mL و 80 mg/2 mL",
              "indications": "درمان عفونت‌های شدید ناشی از ارگانیسم‌های حساس.",
              "adult_dose_display": "دوز بر اساس وزن وریدی یا عضلانی. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت به آمینوگلیکوزیدها",
              "precautions": "نارسایی کلیه",
              "side_effects": "نفروتوکسیسیتی و اتوتوکسیسیتی",
              "antidote": "نمک کلسیم و همودیالیز",
              "drug_interactions": "وانکومایسین و فوروزماید سمیت کلیوی را بالا می‌برند.",
              "nursing_considerations": "پایش سطح اوج و فرود و کراتینین."
            },
            {
              "drug_name": "ترانیل‌سیپرومین",
              "generic_name_en": "Tranylcyprominesulfate",
              "trade_names": "Parnate",
              "pharm_class": "مهارکننده مونوآمین اکسیداز",
              "therapeutic_class": "ضد افسردگی، مهارکننده MAO",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "قرص 10 mg",
              "indications": "درمان افسردگی شدید در بیماران بستری.",
              "adult_dose_display": "دوز منقسم خوراکی تا حداکثر روزانه. نیاز به تأیید پزشک.",
              "contraindications": "بیماری قلبی، هیپرتانسیون، مصرف تیرامین",
              "precautions": "بحران هیپرتانسیو",
              "side_effects": "بحران فشار خون با تیرامین، بی‌خوابی",
              "antidote": "فنتولامین در بحران فشار خون",
              "drug_interactions": "SSRI و مپریدین خطر کشنده دارند.",
              "nursing_considerations": "پرهیز اکید از مواد غذایی حاوی تیرامین."
            },
            {
              "drug_name": "اسید ترانکسامیک",
              "generic_name_en": "Acid Tranexamic",
              "trade_names": "Tronsamin / cyklokpron",
              "pharm_class": "ضد فیبرینولیز",
              "therapeutic_class": "ضد فیبرینولیز، بندآورنده خون",
              "pregnancy_category": "B",
              "is_high_risk": false,
              "available_forms": "کپسول 200 mg، قرص 500 mg، تزریقی 250 mg/5 mL و 100 mg/mL",
              "indications": "درمان کوتاه‌مدت خونریزی مرتبط با فیبرینولیز.",
              "adult_dose_display": "10-15 mg/kg خوراکی یا وریدی. نیاز به تأیید پزشک.",
              "contraindications": "ترومبوآمبولی فعال",
              "precautions": "اختلال کلیوی",
              "side_effects": "تهوع، سرگیجه، ترومبوز",
              "antidote": "ندارد",
              "drug_interactions": "کاهش اثر ضدانعقادها",
              "nursing_considerations": "تزریق بسیار آهسته وریدی."
            },
            {
              "drug_name": "تری‌متافان",
              "generic_name_en": "Trimethaphan Camsylate",
              "trade_names": "Arfonad",
              "pharm_class": "مسدودکننده گانگلیونی",
              "therapeutic_class": "وازودیلاتور غیرنیترانه، ضد هیپرتانسیون",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "محلول تزریقی 500 mg/10 mL",
              "indications": "ایجاد هیپوتانسیون کنترل‌شده در جراحی‌ها و بحران هیپرتانسیو.",
              "adult_dose_display": "انفوزیون وریدی پیوسته با پمپ. نیاز به تأیید پزشک.",
              "contraindications": "شوک، آنمی، هیپوولمی",
              "precautions": "بیماری قلبی و آترواسکلروز",
              "side_effects": "افت فشار خون شدید، ایست تنفسی",
              "antidote": "فنیل‌افرین در افت شدید فشار خون",
              "drug_interactions": "تشدید با بیهوش‌کننده‌ها",
              "nursing_considerations": "انفوزیون با پمپ و مانیتورینگ تهاجمی فشار خون."
            }
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(rawJson)
        assertEquals(5, parsed.size)

        val thyrotropin = parsed.first { it.drugName.contains("تیروتروپین") }
        assertEquals("Thyrotropin", thyrotropin.genericNameEn)
        assertEquals("C", thyrotropin.pregnancyCategory)
        assertEquals(10.0, thyrotropin.doseValue, 0.001)

        val tobramycin = parsed.first { it.drugName.contains("توبرامایسین") }
        assertEquals("Tobramycinsulfate", tobramycin.genericNameEn)
        assertEquals("D", tobramycin.pregnancyCategory)
        assertEquals("weight_mg_kg", tobramycin.calculationMethod)
        assertTrue(tobramycin.isHighRisk)

        val tranylcypromine = parsed.first { it.drugName.contains("ترانیل‌سیپرومین") }
        assertEquals("Tranylcyprominesulfate", tranylcypromine.genericNameEn)
        assertTrue(tranylcypromine.isHighRisk)

        val tranexamic = parsed.first { it.drugName.contains("ترانکسامیک") }
        assertEquals("B", tranexamic.pregnancyCategory)
        assertEquals("weight_mg_kg", tranexamic.calculationMethod)

        val trimethaphan = parsed.first { it.drugName.contains("تری‌متافان") }
        assertEquals("Trimethaphan Camsylate", trimethaphan.genericNameEn)
        assertTrue(trimethaphan.isHighRisk)
    }

    @Test
    fun testBatch7GenericDrugsParsing() {
        val rawJson = """
        {
          "file_last_updated": "2026-08-21",
          "source": "داروهای ژنریک.pdf",
          "drugs": [
            {
              "drug_name": "اوروکیناز",
              "generic_name_en": "Urokinase",
              "trade_names": "Opencath/Abbokinase",
              "pharm_class": "آنزیم ترومبولیتیک",
              "therapeutic_class": "آنزیم ترومبولیتیک",
              "pregnancy_category": "B",
              "is_high_risk": false,
              "available_forms": "ویال تزریقی 75,000 IU و 250,000 IU",
              "indications": "حل آمبولی حاد و بزرگ ریوی و محیطی، باز کردن کاتترهای وریدی مسدود.",
              "adult_dose_display": "رژیم‌های بولوس و انفوزیون بر اساس نوع کاربرد در کتاب ذکر شده است. نیاز به تأیید پزشک.",
              "contraindications": "حاملگی، شیردهی، کودکان",
              "precautions": "کتاب برای جزئیات بیشتر به استرپتوکیناز ارجاع داده است.",
              "side_effects": "تب، همی‌پلژی، تهوع، آریتمی، خونریزی",
              "antidote": "ندارد",
              "drug_interactions": "آمینوکاپروئیک اسید اثر دارو را مهار می‌کند.",
              "nursing_considerations": "دارو بلافاصله پیش از مصرف حل شود و از تکان‌دادن شدید اجتناب شود."
            },
            {
              "drug_name": "والپرات سدیم",
              "generic_name_en": "sodium Valproate",
              "trade_names": "Depacon",
              "pharm_class": "مشتق اسید کربوکسیلیک",
              "therapeutic_class": "ضدتشنج",
              "pregnancy_category": "D",
              "is_high_risk": false,
              "available_forms": "قرص 200 mg، قرص آهسته‌رهش 500 mg، شربت 40 mg",
              "indications": "پیشگیری از میگرن، درمان مانیا و درمان تشنج‌های مختلف.",
              "adult_dose_display": "برای میگرن و مانیا، دوزهای آغازین خوراکی در کتاب ذکر شده است. نیاز به تأیید پزشک.",
              "contraindications": "حساسیت مفرط، اختلالات چرخه اوره",
              "precautions": "سابقه اختلال کبدی",
              "side_effects": "فراموشی، ضعف، آتاکسی، دپرسیون، گیجی، سردرد",
              "antidote": "نالوکسان و ال-کارنیتین",
              "drug_interactions": "با کاربامازپین و کارباپنم‌ها تداخل دارد.",
              "nursing_considerations": "برای کاهش تحریک گوارشی با غذا مصرف شود."
            },
            {
              "drug_name": "وارفارین سدیم",
              "generic_name_en": "Sodium Warfarin",
              "trade_names": "coufarin/coumadin sodium",
              "pharm_class": "مشتق کومارین",
              "therapeutic_class": "ضدانعقاد خوراکی",
              "pregnancy_category": "D",
              "is_high_risk": true,
              "available_forms": "قرص 2.5 mg و 5 mg",
              "indications": "پروفیلاکسی و درمان ترومبوز ورید عمقی و آمبولی ریوی.",
              "adult_dose_display": "دوز نگهدارنده بر اساس PT و INR. نیاز به تأیید پزشک.",
              "contraindications": "تمایلات هموراژیک، کمبود ویتامین K، حاملگی",
              "precautions": "الکلیسم، سالمندان، بیماری‌های کبدی/کلیوی",
              "side_effects": "خونریزی عمده یا خفیف",
              "antidote": "ویتامین K (فیتونادیون)",
              "drug_interactions": "آمیودارون و آنتی‌بیوتیک‌ها INR را بالا می‌برند.",
              "nursing_considerations": "PT/INR قبل از شروع و دوره‌ای پایش شود."
            },
            {
              "drug_name": "زیدوودین",
              "generic_name_en": "Zidovudine (Azidothymidine, AZT)",
              "trade_names": "Retrovir",
              "pharm_class": "آنالوگ تیمیدین",
              "therapeutic_class": "ضد ویروس",
              "pregnancy_category": "C",
              "is_high_risk": false,
              "available_forms": "کپسول 100 و 250 mg",
              "indications": "درمان عفونت HIV.",
              "adult_dose_display": "رژیم‌های خوراکی چندنوبتی در کتاب ذکر شده است. نیاز به تأیید پزشک.",
              "contraindications": "واکنش آلرژیک تهدیدکننده زندگی",
              "precautions": "اختلال عملکرد کلیه و کبد",
              "side_effects": "بی‌خوابی، سردرد، سرکوب مغز استخوان",
              "antidote": "ندارد",
              "drug_interactions": "استامینوفن سرکوب مغز استخوان را افزایش می‌دهد.",
              "nursing_considerations": "CBC به‌صورت دوره‌ای پایش شود."
            },
            {
              "drug_name": "زینک سولفات",
              "generic_name_en": "Zinc salfate",
              "trade_names": "Orazinc",
              "pharm_class": "سولفات روی",
              "therapeutic_class": "مکمل غذایی، ضدعفونی‌کننده پوست",
              "pregnancy_category": "A",
              "is_high_risk": false,
              "available_forms": "کپسول/فرم خوراکی 220 mg",
              "indications": "پیشگیری و درمان کمبود روی، آرتریت روماتوئید، آکنه.",
              "adult_dose_display": "رژیم‌های خوراکی مختلف در کتاب ذکر شده است. نیاز به تأیید پزشک.",
              "contraindications": "منع مصرف شناخته‌شده‌ای ندارد.",
              "side_effects": "سردرد، درد شکمی، سوءهاضمه، تهوع",
              "antidote": "شیر یا کربنات‌های قلیایی و زغال فعال",
              "drug_interactions": "با آهن و تتراسایکلین‌ها تداخل جذب دارد.",
              "nursing_considerations": "همراه با غذا مصرف شود."
            }
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(rawJson)
        assertEquals(5, parsed.size)

        val urokinase = parsed.first { it.drugName.contains("اوروکیناز") }
        assertEquals("Urokinase", urokinase.genericNameEn)
        assertEquals("weight_mg_kg", urokinase.calculationMethod)
        assertEquals(4400.0, urokinase.doseValue, 0.001)

        val valproate = parsed.first { it.drugName.contains("والپرات") }
        assertEquals("sodium Valproate", valproate.genericNameEn)
        assertEquals("weight_mg_kg", valproate.calculationMethod)
        assertEquals("D", valproate.pregnancyCategory)

        val warfarin = parsed.first { it.drugName.contains("وارفارین") }
        assertEquals("Sodium Warfarin", warfarin.genericNameEn)
        assertTrue(warfarin.isHighRisk)
        assertEquals("ویتامین K (فیتونادیون)", warfarin.antidote)

        val azt = parsed.first { it.drugName.contains("زیدوودین") }
        assertEquals("Zidovudine (Azidothymidine, AZT)", azt.genericNameEn)
        assertEquals("C", azt.pregnancyCategory)

        val zinc = parsed.first { it.drugName.contains("زینک سولفات") }
        assertEquals("Zinc salfate", zinc.genericNameEn)
        assertEquals("A", zinc.pregnancyCategory)
        assertEquals(220.0, zinc.doseValue, 0.001)
    }

    @Test
    fun testBatch8GenericDrugsParsing() {
        val rawJson = """
        {
          "file_last_updated": "2026-08-22",
          "source": "داروهای ژنریک.pdf",
          "drugs": [
            {
              "drug_name": "آدالت کلد",
              "generic_name_en": "Adalt cold",
              "trade_names": "Corisan/Dristan",
              "pharm_class": "ترکیب استامینوفن، فنیل‌افرین و کلرفنیرامین",
              "therapeutic_class": "برطرف‌کننده علائم سرماخوردگی",
              "pregnancy_category": "C",
              "is_high_risk": false,
              "available_forms": "قرص حاوی Acetaminophen 325 mg + Phenylephrine HCl 5 mg + Chlorpheniramine maleate 2 mg",
              "indications": "درمان علامتی سرماخوردگی، سینوزیت، آنفلوآنزا و تب یونجه.",
              "adult_dose_display": "بزرگسالان و کودکان بالای 12 سال: حداکثر مقدار روزانه در کتاب ذکر شده است.",
              "antidote": "استیل‌سیستئین",
              "nursing_considerations": "در شیردهی مصرف نشود."
            },
            {
              "drug_name": "آلبومین انسانی",
              "generic_name_en": "Albumin (Human)",
              "trade_names": "Albital/Albasol/Albuman",
              "pharm_class": "مشتق خون",
              "therapeutic_class": "پروتئین پلاسما",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "محلول تزریقی 5% و 20%",
              "indications": "افزایش حجم پلاسما در شوک و سوختگی‌ها.",
              "adult_dose_display": "برای شوک و هیپوپروتئینمی رژیم‌های مختلف ذکر شده است.",
              "antidote": "ندارد"
            },
            {
              "drug_name": "آلفنتانیل",
              "generic_name_en": "Alfentanil Hydrochloride",
              "trade_names": "Alfenta",
              "pharm_class": "آگونیست مخدر",
              "therapeutic_class": "ضد درد مخدر، داروی کمکی بیهوشی",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "تزریقی 0.5 mg/mL",
              "indications": "داروی کمکی برای القای بیهوشی و نگهداری بیهوشی.",
              "adult_dose_display": "دوز بولوس و انفوزیون وریدی بر حسب عمل جراحی.",
              "antidote": "نالوکسان"
            },
            {
              "drug_name": "آسپاراژیناز",
              "generic_name_en": "Asparginase",
              "trade_names": "Kidrolase/Elspar",
              "pharm_class": "آنزیم اختصاصی فاز G1 چرخه سلولی",
              "therapeutic_class": "ضد نئوپلاسم",
              "pregnancy_category": "C",
              "is_high_risk": true,
              "available_forms": "ویال تزریقی 10000 IU",
              "indications": "درمان لوکمیای لنفوسیتیک حاد.",
              "adult_dose_display": "رژیم وریدی روزانه بر اساس وزن برای 28 روز.",
              "antidote": "ندارد"
            },
            {
              "drug_name": "آزاتیوپرین",
              "generic_name_en": "Azathioprine",
              "trade_names": "Imuran/Azasan",
              "pharm_class": "آنتاگونیست پورین",
              "therapeutic_class": "سرکوب‌کننده ایمنی",
              "pregnancy_category": "D",
              "is_high_risk": true,
              "available_forms": "ویال تزریقی 50 mg؛ قرص 50 mg",
              "indications": "آرتریت روماتوئید شدید و پیشگیری از رد پیوند کلیه.",
              "adult_dose_display": "دوزهای خوراکی یا وریدی بر اساس وزن.",
              "antidote": "ندارد"
            }
          ]
        }
        """.trimIndent()

        val parsed = DrugDataParser.parseJson(rawJson)
        assertEquals(5, parsed.size)

        val adultCold = parsed.first { it.drugName.contains("آدالت کلد") }
        assertEquals("Adalt cold", adultCold.genericNameEn)
        assertEquals("fixed", adultCold.calculationMethod)

        val albumin = parsed.first { it.drugName.contains("آلبومین") }
        assertEquals("Albumin (Human)", albumin.genericNameEn)
        assertTrue(albumin.isHighRisk)

        val alfentanil = parsed.first { it.drugName.contains("آلفنتانیل") }
        assertEquals("Alfentanil Hydrochloride", alfentanil.genericNameEn)
        assertTrue(alfentanil.isHighRisk)
        assertEquals("weight_mcg_kg", alfentanil.calculationMethod)

        val asparaginase = parsed.first { it.drugName.contains("آسپاراژیناز") }
        assertEquals("Asparginase", asparaginase.genericNameEn)
        assertEquals("bsa_mg_m2", asparaginase.calculationMethod)

        val azathioprine = parsed.first { it.drugName.contains("آزاتیوپرین") }
        assertEquals("Azathioprine", azathioprine.genericNameEn)
        assertEquals("D", azathioprine.pregnancyCategory)
        assertEquals("weight_mg_kg", azathioprine.calculationMethod)
    }

    @Test
    fun testReportWritingGuideJsonParsing() {
        val guideJson = ReportGuideParser.getDefaultSeedGuideJson()
        assertNotNull(guideJson)
        assertTrue(guideJson.isNotBlank())

        val parsedGuide = ReportGuideParser.parseGuideJson(guideJson)
        assertNotNull(parsedGuide)
        assertTrue(parsedGuide.templates.isNotEmpty())
        assertTrue(parsedGuide.terminologyCorrections.isNotEmpty())
        assertEquals("shift_report", parsedGuide.templates[0].templateId)
    }

    @Test
    fun testReportWritingGuideCustomJsonSampleParsing() {
        val customJsonSample = """
        {
          "templates": [
            {
              "template_id": "icu_hourly_report",
              "template_name": "گزارش ساعتی ICU",
              "required_elements": [
                {
                  "id": "hemodynamics",
                  "label": "همودینامیک و وضعیت قلبی-عروقی",
                  "keywords": ["CVP", "MAP", "فشار", "نبض", "آریتمی"]
                },
                {
                  "id": "infusions",
                  "label": "انفوزیون داروهای اینوتروپ و وازوپرسور",
                  "keywords": ["نوراپی‌نفرین", "دوپامین", "دوبوتامین", "سرعت"]
                }
              ]
            }
          ],
          "terminology_corrections": [
            { "wrong": "نوراپینفرین", "correct": "نوراپی‌نفرین" },
            { "wrong": "امپرازول", "correct": "امپرازول (IV)" }
          ]
        }
        """.trimIndent()

        val parsed = ReportGuideParser.parseGuideJson(customJsonSample)
        assertNotNull(parsed)
        assertEquals(1, parsed.templates.size)
        assertEquals("icu_hourly_report", parsed.templates[0].templateId)
        assertEquals("گزارش ساعتی ICU", parsed.templates[0].templateName)
        assertEquals(2, parsed.templates[0].requiredElements.size)
        assertEquals(2, parsed.terminologyCorrections.size)
        assertEquals("نوراپی‌نفرین", parsed.terminologyCorrections[0].correct)
    }

    @Test
    fun testReportWritingGuideArrayFormatAndSanitization() {
        val validSample = """
        {
          "templates": [
            {
              "template_id": "neuro",
              "template_name": "گزارش نورولوژی",
              "required_elements": [
                { "id": "gcs", "label": "سطح هوشیاری GCS", "keywords": ["GCS", "مردمک"] }
              ]
            }
          ]
        }
        """.trimIndent()

        val parsed = ReportGuideParser.parseGuideJson(validSample)
        assertEquals(1, parsed.templates.size)
        assertEquals("neuro", parsed.templates[0].templateId)
    }

    @Test
    fun testReportViewModelImportCustomGuideJsonFlow() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = ReportViewModel(app)

        val realJsonSample = """
        {
          "templates": [
            {
              "template_id": "cardiac_telemetry",
              "template_name": "گزارش تله‌متری قلبی",
              "required_elements": [
                {
                  "id": "rhythm",
                  "label": "ریتم و پایش",
                  "keywords": ["سینوسی", "اف‌بی", "PVC", "بلوک"]
                }
              ]
            }
          ],
          "terminology_corrections": [
            { "wrong": "اریتمی", "correct": "آریتمی" }
          ]
        }
        """.trimIndent()

        // Test invalid JSON string returns false
        val invalidResult = vm.importCustomGuideJson("invalid { non json } text")
        assertFalse(invalidResult)

        // Test valid real JSON sample returns true and updates state
        val success = vm.importCustomGuideJson(realJsonSample)
        assertTrue(success)
        assertEquals("cardiac_telemetry", vm.selectedTemplate.value?.templateId)
        assertEquals("گزارش تله‌متری قلبی", vm.selectedTemplate.value?.templateName)
        assertEquals(1, vm.guideConfig.value.templates.size)
        assertEquals(1, vm.guideConfig.value.terminologyCorrections.size)
        assertEquals("آریتمی", vm.guideConfig.value.terminologyCorrections[0].correct)

        // Reset to default
        vm.resetGuideToDefault()
        assertEquals(1, vm.guideConfig.value.templates.size)
        assertEquals("shift_report", vm.guideConfig.value.templates[0].templateId)
    }

    @Test
    fun testUnifiedShiftReportAssemblyWithNarrativeAndMedLabTable() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = ReportViewModel(app)

        // Set Shift & Demographics
        vm.selectShift("عصر")
        vm.updatePatientBedOrCode("تخت ۳ - کد P102")
        vm.updatePatientAge("۴۵")
        vm.updatePatientGender("مرد")
        vm.updatePatientAdmissionType("اورژانس")

        // Set Narrative
        vm.updateFreeText("بیمار هوشیار و باثبات است. علائم حیاتی BP: 120/80 و HR: 78 کنترل شد. دستورات پزشک اجرا گردید.")

        // Add 2 Med/Lab Rows
        val initialRowId = vm.medLabRows.value.first().id
        vm.updateMedLabRow(initialRowId, "لازیکس", "۲۰ میلی‌گرم IV", "۰۸:۰۰")

        vm.addMedLabRow()
        val secondRowId = vm.medLabRows.value.last().id
        vm.updateMedLabRow(secondRowId, "قند خون FBS", "۹۵ mg/dL", "۰۸:۳۰")

        vm.buildAndOpenPreview()

        val preview = vm.previewContent.value
        assertTrue(preview.contains("گزارش شیفت پرستاری"))
        assertTrue(preview.contains("شیفت: عصر"))
        assertTrue(preview.contains("تخت/کد: تخت ۳ - کد P102"))
        assertTrue(preview.contains("سن: ۴۵"))
        assertTrue(preview.contains("جنسیت: مرد"))
        assertTrue(preview.contains("پذیرش: اورژانس"))
        assertTrue(preview.contains("بیمار هوشیار و باثبات است"))
        assertTrue(preview.contains("داروها و آزمایشات:"))
        assertTrue(preview.contains("لازیکس — ۲۰ میلی‌گرم IV — ۰۸:۰۰"))
        assertTrue(preview.contains("قند خون FBS — ۹۵ mg/dL — ۰۸:۳۰"))
    }

    @Test
    fun testUpdatedUserGuideJsonParsingAndCorrections() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = ReportViewModel(app)

        val config = vm.guideConfig.value
        assertEquals(19, config.terminologyCorrections.size)
        assertEquals(1, config.templates.size)
        assertEquals(6, config.templates[0].requiredElements.size)
        assertEquals(4, config.clinicalNotes.size)

        // Test terminology scanner with words from user list
        val sampleText = "بیمار فشارخون و تبدار و بيهوش بود. سرم زدم و بیمار درد داشت ولی خوب بود و کنترل شد. دکتر خبر شد و تزریق کردم. بیمار میگفت بنظر میرسد و ظاهرا ممکن است سرم در جریان است و دیورز دارد و سلولیت دارد و لاین فیکس شد و دفع مدفوع دارد و اشتها خوب است."
        vm.updateFreeText(sampleText)
        vm.buildAndOpenPreview()

        val detected = vm.detectedTermCorrections.value
        // Should detect all the matching terms
        assertTrue(detected.any { it.wrong == "فشارخون" && it.correct == "فشار خون" })
        assertTrue(detected.any { it.wrong == "بیهوش" || it.wrong == "بيهوش" })
        assertTrue(detected.any { it.wrong == "سرم زدم" })
        assertTrue(detected.any { it.wrong == "درد داشت" })
        assertTrue(detected.any { it.wrong == "خوب بود" })
        assertTrue(detected.any { it.wrong == "کنترل شد" })
        assertTrue(detected.any { it.wrong == "دکتر خبر شد" })
        assertTrue(detected.any { it.wrong == "تزریق کردم" })
        assertTrue(detected.any { it.wrong == "بیمار میگفت" })
        assertTrue(detected.any { it.wrong == "بنظر میرسد" })
        assertTrue(detected.any { it.wrong == "ظاهرا" })
        assertTrue(detected.any { it.wrong == "ممکن است" })
        assertTrue(detected.any { it.wrong == "سرم در جریان است" })
        assertTrue(detected.any { it.wrong == "دیورز دارد" })
        assertTrue(detected.any { it.wrong == "سلولیت دارد" })
        assertTrue(detected.any { it.wrong == "فیکس شد" })
        assertTrue(detected.any { it.wrong == "دفع مدفوع دارد" })
        assertTrue(detected.any { it.wrong == "اشتها خوب است" })
    }

    @Test
    fun testNurseNameAndRoleValidationAndLocking() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = ReportViewModel(app)

        vm.updateNurseNameAndRole("پرستار مریم رضایی - مسئول شیفت")
        vm.updatePatientBedOrCode("تخت ۵")
        vm.updateFreeText("بیمار هوشیار و وضعیت علائم حیاتی پایدار است.")
        vm.buildAndOpenPreview()

        val preview = vm.previewContent.value
        assertTrue(preview.contains("پرستار مریم رضایی - مسئول شیفت"))

        val report = com.example.data.model.ClinicalReport(
            id = 1L,
            templateType = "shift_report",
            patientCode = "تخت ۵",
            nurseNameAndRole = "پرستار مریم رضایی - مسئول شیفت",
            formattedContent = preview,
            timestampMillis = System.currentTimeMillis()
        )

        assertFalse(report.isLocked())
        assertEquals("پرستار مریم رضایی - مسئول شیفت", report.nurseNameAndRole)

        // Older than 10 hours -> Locked
        val elevenHoursAgo = System.currentTimeMillis() - (11 * 60 * 60 * 1000L)
        val lockedReport = report.copy(timestampMillis = elevenHoursAgo)
        assertTrue(lockedReport.isLocked())

        // Backup and Restore preserves nurseNameAndRole
        val backupJson = BackupManager.generateBackupJson(emptyList(), listOf(report))
        val parsedBackup = BackupManager.parseBackupJson(backupJson)
        assertEquals(1, parsedBackup.reports.size)
        assertEquals("پرستار مریم رضایی - مسئول شیفت", parsedBackup.reports[0].nurseNameAndRole)
    }

    @Test
    fun testBackupRestoreJsonParsing() {
        val seedDrugs = DrugDataParser.getDefaultSeedDrugs()
        val backupJson = BackupManager.generateBackupJson(seedDrugs, emptyList())
        assertNotNull(backupJson)
        assertTrue(backupJson.isNotBlank())

        val parsedBackup = BackupManager.parseBackupJson(backupJson)
        assertNotNull(parsedBackup)
        assertEquals(seedDrugs.size, parsedBackup.drugs.size)
    }

    @Test
    fun testNormalizeForSearchAndMedicationMatching() {
        val normalize = com.example.ui.medications.MedicationsViewModel.Companion::normalizeForSearch

        // 1. ZWNJ removal (نیم‌فاصله)
        assertEquals("استامینوفن", normalize("استا‌مینوفن"))
        assertEquals("نوراپی‌نفرین".replace("\u200C", ""), normalize("نوراپی‌نفرین"))

        // 2. Arabic/Persian variants: ي -> ی, ك -> ک
        assertEquals("سفتریاکسون", normalize("سفترياكسون"))
        assertEquals("تایلنول", normalize("تايلنول"))

        // 3. Case insensitivity
        assertEquals("acetaminophen", normalize("Acetaminophen"))
        assertEquals("rocephin", normalize("ROCEPHIN"))

        // 4. Partial word and multi-token matching verification
        val seedDrugs = DrugDataParser.getDefaultSeedDrugs()
        val sampleDrug = seedDrugs.first { it.genericNameEn.contains("Acetaminophen", ignoreCase = true) }

        val pName = normalize(sampleDrug.drugName)
        val gName = normalize(sampleDrug.genericNameEn)
        val tName = normalize(sampleDrug.tradeNames)
        val fullCorpus = "$pName $gName $tName"

        // Partial Persian: "استا"
        assertTrue(fullCorpus.contains(normalize("استا")))
        // Partial English: "paracet"
        assertTrue(fullCorpus.contains(normalize("paracet")))
        // Trade name with Arabic letters: "تايلنول" -> matches "Tylenol" in translation or trade names
        assertTrue(fullCorpus.contains(normalize("tylen")))
    }
}
