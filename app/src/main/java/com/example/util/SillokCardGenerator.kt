package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.net.Uri
import androidx.core.content.FileProvider
import com.example.data.model.SillokArticle
import java.io.File
import java.io.FileOutputStream

object SillokCardGenerator {

    fun generateQuoteCard(context: Context, article: SillokArticle): Uri? {
        val width = 1080
        val height = 1350 // 4:5 Instagram Story / Post Ratio
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // 1. Hanji Parchment Background
        canvas.drawColor(Color.parseColor("#FAF6EE"))

        // Border Frame
        val borderPaint = Paint().apply {
            color = Color.parseColor("#D9C3A3")
            style = Paint.Style.STROKE
            strokeWidth = 12f
            isAntiAlias = true
        }
        val innerBorderPaint = Paint().apply {
            color = Color.parseColor("#8B1E17")
            style = Paint.Style.STROKE
            strokeWidth = 4f
            isAntiAlias = true
        }

        canvas.drawRect(RectF(40f, 40f, width - 40f, height - 40f), borderPaint)
        canvas.drawRect(RectF(56f, 56f, width - 56f, height - 56f), innerBorderPaint)

        // 2. Royal Banner Top Header
        val headerBgPaint = Paint().apply {
            color = Color.parseColor("#8B1E17")
            style = Paint.Style.FILL
            isAntiAlias = true
        }
        canvas.drawRoundRect(RectF(100f, 100f, width - 100f, 220f), 24f, 24f, headerBgPaint)

        val headerTextPaint = Paint().apply {
            color = Color.parseColor("#FFFFFF")
            textSize = 48f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        canvas.drawText("📜 조선왕조실록 (朝鮮王朝實錄)", width / 2f, 175f, headerTextPaint)

        // 3. Article Title & King Date Metadata
        val kingTitlePaint = Paint().apply {
            color = Color.parseColor("#C68B13")
            textSize = 42f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        canvas.drawText("【 ${article.king}실록 · ${article.gregorianYear}년 】", width / 2f, 300f, kingTitlePaint)

        val subTitlePaint = Paint().apply {
            color = Color.parseColor("#261B18")
            textSize = 34f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }

        // Draw article title wrapped
        val titleText = article.title
        val titleLines = wrapText(titleText, subTitlePaint, width - 200)
        var currentY = 370f
        for (line in titleLines.take(2)) {
            canvas.drawText(line, width / 2f, currentY, subTitlePaint)
            currentY += 48f
        }

        // 4. Quote Box Content
        val quoteBgPaint = Paint().apply {
            color = Color.parseColor("#FFFDF9")
            style = Paint.Style.FILL
            isAntiAlias = true
        }
        val quoteBox = RectF(90f, currentY + 30f, width - 90f, height - 250f)
        canvas.drawRoundRect(quoteBox, 20f, 20f, quoteBgPaint)

        // Decorative Quote Marks
        val quoteMarkPaint = Paint().apply {
            color = Color.parseColor("#8B1E17")
            textSize = 100f
            typeface = Typeface.DEFAULT_BOLD
            isAntiAlias = true
        }
        canvas.drawText("“", 120f, currentY + 110f, quoteMarkPaint)

        val bodyTextPaint = Paint().apply {
            color = Color.parseColor("#261B18")
            textSize = 38f
            typeface = Typeface.SERIF
            isAntiAlias = true
        }

        val content = if (article.koreanContent.isNotBlank()) article.koreanContent else article.excerpt
        val contentLines = wrapText(content, bodyTextPaint, width - 280)

        var bodyY = currentY + 140f
        for (line in contentLines.take(12)) {
            canvas.drawText(line, 140f, bodyY, bodyTextPaint)
            bodyY += 56f
        }

        canvas.drawText("”", width - 180f, bodyY + 20f, quoteMarkPaint)

        // 5. Royal Red Seal / Stamp (낙관) Bottom Right
        val sealPaint = Paint().apply {
            color = Color.parseColor("#8B1E17")
            style = Paint.Style.STROKE
            strokeWidth = 6f
            isAntiAlias = true
        }
        val sealBox = RectF(width - 240f, height - 200f, width - 110f, height - 90f)
        canvas.drawRect(sealBox, sealPaint)

        val sealTextPaint = Paint().apply {
            color = Color.parseColor("#8B1E17")
            textSize = 32f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        canvas.drawText("朝鮮", width - 175f, height - 150f, sealTextPaint)
        canvas.drawText("實錄", width - 175f, height - 110f, sealTextPaint)

        // 6. App Brand Tagline Bottom Left
        val appTaglinePaint = Paint().apply {
            color = Color.parseColor("#53433E")
            textSize = 30f
            typeface = Typeface.DEFAULT_BOLD
            isAntiAlias = true
        }
        canvas.drawText("조선왕조실록 검색 앱에서 발췌", 110f, height - 120f, appTaglinePaint)

        // Save Bitmap to Cache Directory
        return try {
            val cachePath = File(context.cacheDir, "shared_images")
            cachePath.mkdirs()
            val file = File(cachePath, "sillok_quote_${article.articleId}.jpg")
            val stream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, stream)
            stream.flush()
            stream.close()

            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun wrapText(text: String, paint: Paint, maxWidth: Int): List<String> {
        val lines = mutableListOf<String>()
        val paragraphs = text.split("\n")

        for (paragraph in paragraphs) {
            val words = paragraph.split(" ")
            var currentLine = ""

            for (word in words) {
                val testLine = if (currentLine.isEmpty()) word else "$currentLine $word"
                if (paint.measureText(testLine) <= maxWidth) {
                    currentLine = testLine
                } else {
                    if (currentLine.isNotEmpty()) {
                        lines.add(currentLine)
                    }
                    currentLine = word
                }
            }
            if (currentLine.isNotEmpty()) {
                lines.add(currentLine)
            }
        }
        return lines
    }
}
