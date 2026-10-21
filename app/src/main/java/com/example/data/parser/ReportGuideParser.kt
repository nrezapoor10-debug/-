package com.example.data.parser

import com.example.data.model.ReportTemplateConfig
import com.example.data.model.ReportWritingGuideConfig
import com.example.data.model.RequiredElement
import com.example.data.model.TerminologyCorrection
import org.json.JSONArray
import org.json.JSONObject

object ReportGuideParser {

    fun getDefaultSeedGuideJson(): String {
        return """
        {
          "file_last_updated": "2026-08-15",
          "terminology_corrections": [
            {"wrong": "فشارخون", "correct": "فشار خون"},
            {"wrong": "تبدار", "correct": "تبدار"},
            {"wrong": "بيهوش", "correct": "بیهوش"},
            {"wrong": "سرم زدم", "correct": "سرمدرمانی انجام شد"},
            {"wrong": "درد داشت", "correct": "شکایت از درد داشت"},
            {"wrong": "خوب بود", "correct": "وضعیت پایدار بود"},
            {"wrong": "کنترل شد", "correct": "تحت کنترل قرار گرفت"},
            {"wrong": "دکتر خبر شد", "correct": "پزشک مطلع شد"},
            {"wrong": "تزریق کردم", "correct": "تزریق انجام شد"},
            {"wrong": "بیمار میگفت", "correct": "بیمار اظهار داشت"},
            {"wrong": "بنظر میرسد", "correct": "[توصیف عینی و مشاهدهشده بنویسید، نه حدس]"},
            {"wrong": "ظاهرا", "correct": "[توصیف عینی و مشاهدهشده بنویسید، نه حدس]"},
            {"wrong": "ممکن است", "correct": "[توصیف عینی و مشاهدهشده بنویسید، نه حدس]"},
            {"wrong": "سرم در جریان است", "correct": "نوع سرم، حجم و سرعت تجویز را دقیق بنویسید"},
            {"wrong": "دیورز دارد", "correct": "میزان و کیفیت ادرار را دقیق بنویسید"},
            {"wrong": "سلولیت دارد", "correct": "[این تشخیص پزشکی است؛ علائم عینی مثل گرمی، قرمزی، ترشح، تب را بنویسید]"},
            {"wrong": "فیکس شد", "correct": "رنگ، محل، و وضعیت فلبیت/قرمزی را دقیق بنویسید"},
            {"wrong": "دفع مدفوع دارد", "correct": "کیفیت، دفعات و شکل مدفوع را دقیق بنویسید"},
            {"wrong": "اشتها خوب است", "correct": "میزان دقیق دریافت غذا را بنویسید (مثلاً یک پرس کامل)"}
          ],
          "required_elements": {
            "shift_report": [
              {"label": "سیستم عصبی (سطح هوشیاری)", "keyword_group": ["هوشیار", "GCS", "مردمک", "بیدار", "گیج", "اورینته"]},
              {"label": "سیستم تنفسی", "keyword_group": ["تنفس", "اکسیژن", "سرفه", "دیسپنه", "Saturation", "SPO2"]},
              {"label": "سیستم قلبی-عروقی", "keyword_group": ["نبض", "فشار خون", "ریتم قلب", "مانیتورینگ"]},
              {"label": "سیستم پوستی", "keyword_group": ["پوست", "زخم", "آنژیوکت", "Line", "پانسمان"]},
              {"label": "وضعیت دارویی و اقدامات", "keyword_group": ["دارو", "تجویز", "دوز"]},
              {"label": "تحویل شیفت بعدی", "keyword_group": ["تحویل", "شیفت بعد"]}
            ]
          },
          "notes_not_encoded_as_rules": [
            "علائم حیاتی حتماً باید در ۴ زمان مشخص در متن گزارش ذکر شود: تغییرات علائم، بدو پذیرش، هنگام انتقال، هنگام ترخیص — این یک قانون رویه‌ای است، نه قابل‌بررسی با جستجوی کلیدواژه.",
            "ترتیب نوشتن داروها در جدول: سرم‌ها، بعد آمپول، بعد قرص/کپسول، بعد شربت، بعد شیاف/پماد.",
            "داروی پرخطر و اولین دوز آنتی‌بیوتیک نیاز به مهر/امضای پرستار شاهد دارد (مهر دو نفره) — این نکته را جدا از نرم‌افزار، در فرآیند کاری خودتان رعایت کنید.",
            "قوانین کاغذی (بدون فضای خالی، خط‌خوردگی با ذکر Error، خودکار آبی/مشکی) برای گزارش دیجیتال کاربرد ندارد و پیاده‌سازی نمی‌شود."
          ]
        }
        """.trimIndent()
    }

    fun parseGuideJson(jsonString: String): ReportWritingGuideConfig {
        val templatesList = mutableListOf<ReportTemplateConfig>()
        val correctionsList = mutableListOf<TerminologyCorrection>()
        val clinicalNotesList = mutableListOf<String>()
        var fileLastUpdated = ""

        // Clean invisible BOM and zero-width spaces and normalize rich quotes
        val cleanedJson = jsonString
            .replace("\uFEFF", "") // Byte Order Mark
            .replace("\u200B", "") // Zero Width Space
            .replace("“", "\"")
            .replace("”", "\"")
            .replace("«", "\"")
            .replace("»", "\"")
            .trim()

        try {
            if (cleanedJson.startsWith("[")) {
                // If the user pasted an array of templates directly
                val array = JSONArray(cleanedJson)
                for (i in 0 until array.length()) {
                    val tObj = array.getJSONObject(i)
                    parseSingleTemplate(tObj, i)?.let { templatesList.add(it) }
                }
            } else {
                val rootObj = JSONObject(cleanedJson)
                fileLastUpdated = rootObj.optString("file_last_updated", "")

                // 1. Check if templates array is provided explicitly
                val templatesArray = rootObj.optJSONArray("templates")
                if (templatesArray != null) {
                    for (i in 0 until templatesArray.length()) {
                        val tObj = templatesArray.getJSONObject(i)
                        parseSingleTemplate(tObj, i)?.let { templatesList.add(it) }
                    }
                } else if (rootObj.has("template_id") || rootObj.has("template_name")) {
                    // Single template object provided directly
                    parseSingleTemplate(rootObj, 0)?.let { templatesList.add(it) }
                }

                // 2. Check if required_elements is a JSONObject mapping template_id -> list of elements
                val reqElementsObj = rootObj.optJSONObject("required_elements")
                if (reqElementsObj != null) {
                    val keys = reqElementsObj.keys()
                    while (keys.hasNext()) {
                        val templateKey = keys.next()
                        val array = reqElementsObj.optJSONArray(templateKey) ?: JSONArray()
                        val reqList = parseRequiredElementsArray(array)
                        
                        // Check if we already have this template in templatesList
                        val existingIndex = templatesList.indexOfFirst { it.templateId == templateKey }
                        val templateTitle = when (templateKey) {
                            "shift_report" -> "گزارش شیفت پرستاری"
                            else -> templateKey
                        }
                        if (existingIndex >= 0) {
                            templatesList[existingIndex] = templatesList[existingIndex].copy(
                                requiredElements = reqList
                            )
                        } else {
                            templatesList.add(
                                ReportTemplateConfig(
                                    templateId = templateKey,
                                    templateName = templateTitle,
                                    requiredElements = reqList
                                )
                            )
                        }
                    }
                }

                // If no template was generated yet, provide default shift_report template
                if (templatesList.isEmpty()) {
                    templatesList.add(
                        ReportTemplateConfig(
                            templateId = "shift_report",
                            templateName = "گزارش شیفت پرستاری",
                            requiredElements = emptyList()
                        )
                    )
                }

                // 3. Parse terminology_corrections
                val correctionsArray = rootObj.optJSONArray("terminology_corrections") ?: JSONArray()
                for (i in 0 until correctionsArray.length()) {
                    val cObj = correctionsArray.getJSONObject(i)
                    val wrong = cObj.optString("wrong", "")
                    val correct = cObj.optString("correct", "")
                    if (wrong.isNotBlank() && correct.isNotBlank()) {
                        correctionsList.add(TerminologyCorrection(wrong = wrong, correct = correct))
                    }
                }

                // 4. Parse notes_not_encoded_as_rules / clinical_notes
                val notesArray = rootObj.optJSONArray("notes_not_encoded_as_rules") 
                    ?: rootObj.optJSONArray("clinical_notes") 
                    ?: JSONArray()
                for (i in 0 until notesArray.length()) {
                    val note = notesArray.optString(i, "")
                    if (note.isNotBlank()) {
                        clinicalNotesList.add(note)
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return ReportWritingGuideConfig(
            fileLastUpdated = fileLastUpdated,
            templates = templatesList,
            terminologyCorrections = correctionsList,
            clinicalNotes = clinicalNotesList
        )
    }

    private fun parseRequiredElementsArray(reqElementsArray: JSONArray): List<RequiredElement> {
        val reqElementsList = mutableListOf<RequiredElement>()
        for (j in 0 until reqElementsArray.length()) {
            val rObj = reqElementsArray.getJSONObject(j)
            val id = rObj.optString("id", "req_$j")
            val label = rObj.optString("label", "بخش $j")

            val keywordsList = mutableListOf<String>()
            val keywordsArray = rObj.optJSONArray("keywords") ?: rObj.optJSONArray("keyword_group") ?: JSONArray()
            for (k in 0 until keywordsArray.length()) {
                keywordsList.add(keywordsArray.getString(k))
            }

            reqElementsList.add(
                RequiredElement(
                    id = id,
                    label = label,
                    keywords = keywordsList
                )
            )
        }
        return reqElementsList
    }

    private fun parseSingleTemplate(tObj: JSONObject, index: Int): ReportTemplateConfig? {
        val templateId = tObj.optString("template_id", "template_$index")
        val templateName = tObj.optString("template_name", "قالب $index")

        val reqElementsArray = tObj.optJSONArray("required_elements") ?: JSONArray()
        val reqElementsList = parseRequiredElementsArray(reqElementsArray)

        return ReportTemplateConfig(
            templateId = templateId,
            templateName = templateName,
            requiredElements = reqElementsList
        )
    }
}
