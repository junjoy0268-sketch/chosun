package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.model.SillokArticle

object SnsShareUtil {

    fun shareToInstagram(context: Context, article: SillokArticle) {
        val imageUri = SillokCardGenerator.generateQuoteCard(context, article)
        val shareText = "📜 [조선왕조실록] ${article.title}\n\n${article.excerpt}\n\n출처: ${article.url}"

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = if (imageUri != null) "image/*" else "text/plain"
            setPackage("com.instagram.android")
            if (imageUri != null) {
                putExtra(Intent.EXTRA_STREAM, imageUri)
                putExtra(Intent.EXTRA_TEXT, shareText)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } else {
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
        }

        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            // Instagram not installed or package mismatch, fallback to system chooser
            shareGeneral(context, article, imageUri)
            Toast.makeText(context, "인스타그램 앱으로 바로 연결하거나 시스템 공유를 실행합니다.", Toast.LENGTH_SHORT).show()
        }
    }

    fun shareToFacebook(context: Context, article: SillokArticle) {
        val imageUri = SillokCardGenerator.generateQuoteCard(context, article)
        val shareText = "📜 [조선왕조실록] ${article.title}\n\n${article.excerpt}\n\n출처: ${article.url}"

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = if (imageUri != null) "image/*" else "text/plain"
            setPackage("com.facebook.katana")
            if (imageUri != null) {
                putExtra(Intent.EXTRA_STREAM, imageUri)
                putExtra(Intent.EXTRA_TEXT, shareText)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } else {
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
        }

        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            // Facebook not installed, fallback to general share
            shareGeneral(context, article, imageUri)
            Toast.makeText(context, "페이스북 앱으로 바로 연결하거나 시스템 공유를 실행합니다.", Toast.LENGTH_SHORT).show()
        }
    }

    fun shareGeneral(context: Context, article: SillokArticle, customImageUri: Uri? = null) {
        val imageUri = customImageUri ?: SillokCardGenerator.generateQuoteCard(context, article)
        val shareText = "📜 [조선왕조실록] ${article.title}\n\n\"${article.excerpt}\"\n\n출처: ${article.url}"

        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            type = if (imageUri != null) "image/*" else "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "조선왕조실록 기사 공유: ${article.title}")
            putExtra(Intent.EXTRA_TEXT, shareText)
            if (imageUri != null) {
                putExtra(Intent.EXTRA_STREAM, imageUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
        }

        val chooser = Intent.createChooser(sendIntent, "조선왕조실록 SNS 공유하기")
        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(chooser)
    }
}
