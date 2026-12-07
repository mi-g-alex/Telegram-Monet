package com.c3r5b8.telegram_monet

import com.c3r5b8.telegram_monet.adapters.MonetColorEngine
import com.c3r5b8.telegram_monet.adapters.buildThemeContentFromTemplates
import com.c3r5b8.telegram_monet.adapters.generateMonetColors
import com.c3r5b8.telegram_monet.common.ColorScheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ThemeGenerationTest {

    private fun loadAssetFile(name: String): String {
        val candidates = listOf(
            File("src/main/assets/$name"),
            File("app/src/main/assets/$name"),
        )
        val found = candidates.firstOrNull { it.exists() }
            ?: error("Asset $name not found from working dir ${File(".").absolutePath}")
        return found.readText(Charsets.UTF_8)
    }

    private fun parseOutputMap(atthemeContent: String): Map<String, Int> {
        assertFalse("Generated .attheme must not contain CR characters", atthemeContent.contains('\r'))
        assertTrue("Generated .attheme must end with end\\n", atthemeContent.endsWith("\nend\n"))
        val result = LinkedHashMap<String, Int>()
        for (line in atthemeContent.lineSequence()) {
            if (line.isEmpty() || line == "end") continue
            val idx = line.indexOf('=')
            assertTrue("Malformed line in .attheme: $line", idx > 0)
            val key = line.substring(0, idx)
            val valueStr = line.substring(idx + 1)
            val parsed = valueStr.toIntOrNull()
            assertNotNull("Non-integer value for key '$key': '$valueStr'", parsed)
            result[key] = parsed!!
        }
        return result
    }

    @Test
    fun `dark and light templates compile cleanly across all M3 schemes with 100 percent valid integers`() {
        val darkTemplate = loadAssetFile("monet_dark.attheme")
        val lightTemplate = loadAssetFile("monet_light.attheme")
        val seedColor = 0xFF4285F4.toInt()

        for (scheme in ColorScheme.entries) {
            val palette = MonetColorEngine.STATIC_SEMANTIC_COLORS + generateMonetColors(seedColor, scheme)

            val darkOut = buildThemeContentFromTemplates(
                mainTemplate = darkTemplate,
                secondTemplate = lightTemplate,
                palette = palette,
                isTelegram = true,
                isLight = false,
                isAmoled = false,
                isGradient = true,
                isAvatarGradient = true,
                isNicknameColorful = false,
                isAlterOutColor = false,
                isUseDivider = true,
                isColorfulAvatars = true,
            )
            val darkMap = parseOutputMap(darkOut)
            assertTrue("Expected >= 870 keys in dark theme, got ${darkMap.size}", darkMap.size >= 870)

            // Check critical Telegram 13.4.4 key groups
            assertTrue(darkMap.containsKey("glass_targetMainTabs"))
            assertTrue(darkMap.containsKey("glass_targetMainTopPanel"))
            assertTrue(darkMap.containsKey("glass_tabSelected"))
            assertTrue(darkMap.containsKey("chat_compact_background"))
            assertTrue(darkMap.containsKey("chat_compact_outTranscribeButton"))
            assertTrue(darkMap.containsKey("chat_compact_spokenWord"))
            assertTrue(darkMap.containsKey("chat_inCodeBackground"))
            assertTrue(darkMap.containsKey("code_keyword"))
            assertTrue(darkMap.containsKey("wallet_comment"))
            assertTrue(darkMap.containsKey("chat_msgIvButtonPrimaryOut"))
            assertTrue(darkMap.containsKey("chat_outBubbleGradient"))
            assertTrue(darkMap.containsKey("chat_outBubbleGradient2"))
            assertTrue(darkMap.containsKey("chat_outBubbleGradient3"))

            val lightOut = buildThemeContentFromTemplates(
                mainTemplate = lightTemplate,
                secondTemplate = darkTemplate,
                palette = palette,
                isTelegram = true,
                isLight = true,
                isAmoled = true, // Even if AMOLED toggle is on, Light theme must stay light!
                isGradient = true,
                isAvatarGradient = false,
                isNicknameColorful = true,
                isAlterOutColor = true,
                isUseDivider = false,
                isColorfulAvatars = false,
            )
            val lightMap = parseOutputMap(lightOut)
            assertTrue("Expected >= 870 keys in light theme, got ${lightMap.size}", lightMap.size >= 870)
            assertNotEquals("Light theme windowBackgroundWhite must not turn AMOLED black", 0xFF000000.toInt(), lightMap["windowBackgroundWhite"])
            // Verify alterOutColor + gradient swapped outgoing gradient from dark template
            assertEquals(palette["a1_100"], lightMap["chat_outBubbleGradient"])
        }
    }

    @Test
    fun `amoled mode turns dark surfaces pure black and modifiers preserve alpha`() {
        val darkTemplate = loadAssetFile("monet_dark.attheme")
        val palette = MonetColorEngine.STATIC_SEMANTIC_COLORS + generateMonetColors(0xFF6750A4.toInt(), ColorScheme.TONAL_SPOT)

        val amoledOut = buildThemeContentFromTemplates(
            mainTemplate = darkTemplate,
            secondTemplate = null,
            palette = palette,
            isTelegram = true,
            isLight = false,
            isAmoled = true,
            isGradient = false,
            isAvatarGradient = false,
            isNicknameColorful = false,
            isAlterOutColor = false,
            isUseDivider = false,
        )
        val amoledMap = parseOutputMap(amoledOut)
        assertEquals(0xFF000000.toInt(), amoledMap["windowBackgroundWhite"])
        assertEquals(0xFF000000.toInt(), amoledMap["chat_wallpaper"])
        assertEquals(0xFF000000.toInt(), amoledMap["glass_targetMainTabs"])

        // Verify exteraGram alpha & harmonize expressions
        val translucentComment = amoledMap.getValue("code_comment")
        assertEquals("2147483647h must preserve 0x7F alpha", 0x7F, (translucentComment ushr 24) and 0xFF)

        val compactFadeMiddle = amoledMap.getValue("chat_compact_fadeMiddle")
        assertEquals("n1_1000(a=64) must have ~64% alpha (163)", 163, (compactFadeMiddle ushr 24) and 0xFF)
    }

    @Test
    fun `telegram x dark and light templates compile with zero leftover monet tokens`() {
        val tgxDark = loadAssetFile("monet_x_dark.tgx-theme")
        val tgxLight = loadAssetFile("monet_x_light.tgx-theme")
        val palette = MonetColorEngine.STATIC_SEMANTIC_COLORS + generateMonetColors(0xFF0088CC.toInt(), ColorScheme.VIBRANT)

        val compiledDark = buildThemeContentFromTemplates(
            mainTemplate = tgxDark,
            secondTemplate = tgxLight,
            palette = palette,
            isTelegram = false,
            isLight = false,
            isAmoled = false,
            isGradient = false,
            isAvatarGradient = false,
            isNicknameColorful = false,
            isAlterOutColor = true,
            isUseDivider = true,
        )
        val leftoverTokenRegex = Regex(":\\s*(?:[an][123]_\\d+|monet[A-Za-z]+)\\b")
        assertFalse("Leftover token in tgx dark", leftoverTokenRegex.containsMatchIn(compiledDark))

        val compiledLight = buildThemeContentFromTemplates(
            mainTemplate = tgxLight,
            secondTemplate = tgxDark,
            palette = palette,
            isTelegram = false,
            isLight = true,
            isAmoled = false,
            isGradient = false,
            isAvatarGradient = false,
            isNicknameColorful = false,
            isAlterOutColor = false,
            isUseDivider = false,
        )
        assertFalse("Leftover token in tgx light", leftoverTokenRegex.containsMatchIn(compiledLight))
    }
}
