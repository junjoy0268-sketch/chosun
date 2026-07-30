package com.example

import com.example.data.model.CuratedDatabase
import com.example.data.model.JoseonEra
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun testSearchVariousKeywords_ReturnsNonEmptyResults() {
    val testKeywords = listOf(
      "경국대전",
      "장영실",
      "대동여지도",
      "김정호",
      "훈민정음",
      "이순신",
      "탕평책",
      "신문고",
      "목민심서",
      "가뭄",
      "역병",
      "지진",
      "화성",
      "서원"
    )

    for (keyword in testKeywords) {
      val results = CuratedDatabase.search(keyword)
      assertTrue("Search for '$keyword' should return results", results.isNotEmpty())
    }
  }

  @Test
  fun testSearchWithKingFilter() {
    val results = CuratedDatabase.search("세종", king = "세종")
    assertTrue(results.isNotEmpty())
    assertTrue(results.all { it.king == "세종" })
  }

  @Test
  fun testSearchWithEraFilter() {
    val results = CuratedDatabase.search("조선", era = JoseonEra.EARLY)
    assertTrue(results.isNotEmpty())
    assertTrue(results.all { it.gregorianYear in 1392..1506 })
  }
}
