package com.example.petshelter.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainScreenUITest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
        composeTestRule.waitForIdle()
        Thread.sleep(1500)
    }

    @Test
    fun testMainScreenDisplaysTitle() {
        try {
            composeTestRule.waitForIdle()
            composeTestRule
                .onNodeWithText("🐾 Приют для животных", useUnmergedTree = true)
                .assertExists("Заголовок не найден")
                .assertIsDisplayed()
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_TITLE")
            throw e
        }
    }

    @Test
    fun testMainScreenDisplaysAvailablePetsSection() {
        try {
            composeTestRule.waitForIdle()
            composeTestRule
                .onNodeWithText("Доступные питомцы", useUnmergedTree = true)
                .assertExists("Подзаголовок не найден")
                .assertIsDisplayed()
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_SUBTITLE")
            throw e
        }
    }

    @Test
    fun testPetCardsAreDisplayed() {
        try {
            composeTestRule.waitUntil(timeoutMillis = 10000) {
                composeTestRule.onAllNodesWithText("Барсик", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule
                .onNodeWithText("Барсик", useUnmergedTree = true)
                .assertExists("Карточка 'Барсик' не найдена")
                .assertIsDisplayed()

            composeTestRule
                .onNodeWithText("Рекс", useUnmergedTree = true)
                .assertExists("Карточка 'Рекс' не найдена")
                .assertIsDisplayed()
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_CARDS")
            throw e
        }
    }

    @Test
    fun testPetCardClickNavigatesToDetail() {
        try {
            composeTestRule.waitUntil(timeoutMillis = 10000) {
                composeTestRule.onAllNodesWithText("Барсик", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule
                .onNodeWithText("Барсик", useUnmergedTree = true)
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("История", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule
                .onNodeWithText("История", useUnmergedTree = true)
                .assertExists("Детальный экран не открылся")
                .assertIsDisplayed()
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_DETAIL")
            throw e
        }
    }

    @Test
    fun testBackNavigationFromDetailScreen() {
        try {
            composeTestRule.waitUntil(timeoutMillis = 10000) {
                composeTestRule.onAllNodesWithText("Барсик", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("Барсик", useUnmergedTree = true)
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("←", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("←", useUnmergedTree = true)
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("🐾 Приют для животных", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("🐾 Приют для животных", useUnmergedTree = true)
                .assertExists("Не вернулись на главный экран")
                .assertIsDisplayed()
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_BACK")
            throw e
        }
    }

    @Test
    fun testAdoptionButtonAppearsOnDetailScreen() {
        try {
            composeTestRule.waitUntil(timeoutMillis = 10000) {
                composeTestRule.onAllNodesWithText("Барсик", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("Барсик", useUnmergedTree = true)
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("❤️ Забрать питомца", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("❤️ Забрать питомца", useUnmergedTree = true)
                .assertExists("Кнопка усыновления не найдена")
                .assertIsDisplayed()
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_ADOPTION")
            throw e
        }
    }

    @Test
    fun testNavigationBetweenTabs() {
        try {
            composeTestRule.waitForIdle()

            composeTestRule.onNodeWithText("О приюте")
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("🏠 О нашем приюте", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("Q&A")
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("❓ Частые вопросы", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }

            composeTestRule.onNodeWithText("Питомцы")
                .performClick()

            composeTestRule.waitUntil(timeoutMillis = 5000) {
                composeTestRule.onAllNodesWithText("🐾 Приют для животных", useUnmergedTree = true)
                    .fetchSemanticsNodes().isNotEmpty()
            }
        } catch (e: Exception) {
            composeTestRule.onRoot().printToLog("UI_TREE_TABS")
            throw e
        }
    }
}