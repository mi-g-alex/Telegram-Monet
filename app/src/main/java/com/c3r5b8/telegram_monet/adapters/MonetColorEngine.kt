package com.c3r5b8.telegram_monet.adapters

import android.content.Context
import androidx.core.content.ContextCompat.getColor
import blend.Blend
import com.c3r5b8.telegram_monet.R
import java.util.regex.Pattern
import kotlin.math.roundToInt

object MonetColorEngine {

    private val EXPR_WITH_PARAMS_PATTERN: Pattern =
        Pattern.compile("^([^(]+?)\\s*\\(([^)]+)\\)\\s*(h?)$")

    private val MONET_TOKEN_REGEX = Regex("^(?:[an][123]_\\d+|monet[A-Za-z]+|m(?:Black|White|Red\\d+|Green\\d+))$")

    val STATIC_SEMANTIC_COLORS: Map<String, Int> = mapOf(
        "mBlack" to 0xFF000000.toInt(),
        "mWhite" to 0xFFFFFFFF.toInt(),
        "mRed200" to 0xFFEF9A9A.toInt(),
        "mRed500" to 0xFFF44336.toInt(),
        "mRed800" to 0xFFC62828.toInt(),
        "mGreen200" to 0xFFA5D6A7.toInt(),
        "mGreen500" to 0xFF4CAF50.toInt(),
        "mGreen800" to 0xFF2E7D32.toInt(),
        "monetRedLight" to 0xFFB3261E.toInt(),
        "monetRedDark" to 0xFFF2B8B5.toInt(),
        "monetRedCall" to 0xFFEF5350.toInt(),
        "monetGreenCall" to 0xFF4CAF50.toInt(),
    )

    fun buildContextPalette(
        applicationContext: Context,
        customColors: Map<String, Int> = emptyMap(),
    ): Map<String, Int> {
        val map = LinkedHashMap<String, Int>(96)
        map.putAll(STATIC_SEMANTIC_COLORS)

        map["a1_0"] = getColor(applicationContext, R.color.system_accent1_0)
        map["a1_10"] = getColor(applicationContext, R.color.system_accent1_10)
        map["a1_50"] = getColor(applicationContext, R.color.system_accent1_50)
        map["a1_100"] = getColor(applicationContext, R.color.system_accent1_100)
        map["a1_200"] = getColor(applicationContext, R.color.system_accent1_200)
        map["a1_300"] = getColor(applicationContext, R.color.system_accent1_300)
        map["a1_400"] = getColor(applicationContext, R.color.system_accent1_400)
        map["a1_500"] = getColor(applicationContext, R.color.system_accent1_500)
        map["a1_600"] = getColor(applicationContext, R.color.system_accent1_600)
        map["a1_700"] = getColor(applicationContext, R.color.system_accent1_700)
        map["a1_800"] = getColor(applicationContext, R.color.system_accent1_800)
        map["a1_900"] = getColor(applicationContext, R.color.system_accent1_900)
        map["a1_1000"] = getColor(applicationContext, R.color.system_accent1_1000)

        map["a2_0"] = getColor(applicationContext, R.color.system_accent2_0)
        map["a2_10"] = getColor(applicationContext, R.color.system_accent2_10)
        map["a2_50"] = getColor(applicationContext, R.color.system_accent2_50)
        map["a2_100"] = getColor(applicationContext, R.color.system_accent2_100)
        map["a2_200"] = getColor(applicationContext, R.color.system_accent2_200)
        map["a2_300"] = getColor(applicationContext, R.color.system_accent2_300)
        map["a2_400"] = getColor(applicationContext, R.color.system_accent2_400)
        map["a2_500"] = getColor(applicationContext, R.color.system_accent2_500)
        map["a2_600"] = getColor(applicationContext, R.color.system_accent2_600)
        map["a2_700"] = getColor(applicationContext, R.color.system_accent2_700)
        map["a2_800"] = getColor(applicationContext, R.color.system_accent2_800)
        map["a2_900"] = getColor(applicationContext, R.color.system_accent2_900)
        map["a2_1000"] = getColor(applicationContext, R.color.system_accent2_1000)

        map["a3_0"] = getColor(applicationContext, R.color.system_accent3_0)
        map["a3_10"] = getColor(applicationContext, R.color.system_accent3_10)
        map["a3_50"] = getColor(applicationContext, R.color.system_accent3_50)
        map["a3_100"] = getColor(applicationContext, R.color.system_accent3_100)
        map["a3_200"] = getColor(applicationContext, R.color.system_accent3_200)
        map["a3_300"] = getColor(applicationContext, R.color.system_accent3_300)
        map["a3_400"] = getColor(applicationContext, R.color.system_accent3_400)
        map["a3_500"] = getColor(applicationContext, R.color.system_accent3_500)
        map["a3_600"] = getColor(applicationContext, R.color.system_accent3_600)
        map["a3_700"] = getColor(applicationContext, R.color.system_accent3_700)
        map["a3_800"] = getColor(applicationContext, R.color.system_accent3_800)
        map["a3_900"] = getColor(applicationContext, R.color.system_accent3_900)
        map["a3_1000"] = getColor(applicationContext, R.color.system_accent3_1000)

        map["n1_0"] = getColor(applicationContext, R.color.system_neutral1_0)
        map["n1_10"] = getColor(applicationContext, R.color.system_neutral1_10)
        map["n1_50"] = getColor(applicationContext, R.color.system_neutral1_50)
        map["n1_100"] = getColor(applicationContext, R.color.system_neutral1_100)
        map["n1_200"] = getColor(applicationContext, R.color.system_neutral1_200)
        map["n1_300"] = getColor(applicationContext, R.color.system_neutral1_300)
        map["n1_400"] = getColor(applicationContext, R.color.system_neutral1_400)
        map["n1_500"] = getColor(applicationContext, R.color.system_neutral1_500)
        map["n1_600"] = getColor(applicationContext, R.color.system_neutral1_600)
        map["n1_700"] = getColor(applicationContext, R.color.system_neutral1_700)
        map["n1_800"] = getColor(applicationContext, R.color.system_neutral1_800)
        map["n1_900"] = getColor(applicationContext, R.color.system_neutral1_900)
        map["n1_1000"] = getColor(applicationContext, R.color.system_neutral1_1000)

        map["n2_0"] = getColor(applicationContext, R.color.system_neutral2_0)
        map["n2_10"] = getColor(applicationContext, R.color.system_neutral2_10)
        map["n2_50"] = getColor(applicationContext, R.color.system_neutral2_50)
        map["n2_100"] = getColor(applicationContext, R.color.system_neutral2_100)
        map["n2_200"] = getColor(applicationContext, R.color.system_neutral2_200)
        map["n2_300"] = getColor(applicationContext, R.color.system_neutral2_300)
        map["n2_400"] = getColor(applicationContext, R.color.system_neutral2_400)
        map["n2_500"] = getColor(applicationContext, R.color.system_neutral2_500)
        map["n2_600"] = getColor(applicationContext, R.color.system_neutral2_600)
        map["n2_700"] = getColor(applicationContext, R.color.system_neutral2_700)
        map["n2_800"] = getColor(applicationContext, R.color.system_neutral2_800)
        map["n2_900"] = getColor(applicationContext, R.color.system_neutral2_900)
        map["n2_1000"] = getColor(applicationContext, R.color.system_neutral2_1000)

        map["monetRedDark"] = getColor(applicationContext, R.color.monetRedDark)
        map["monetRedLight"] = getColor(applicationContext, R.color.monetRedLight)
        map["monetRedCall"] = getColor(applicationContext, R.color.colorCallRed)
        map["monetGreenCall"] = getColor(applicationContext, R.color.colorCallGreen)

        map.putAll(customColors)
        return map
    }

    /**
     * Resolves a Monet / exteraGram color expression into a signed 32-bit ARGB integer.
     *
     * Supported forms:
     * - Tonal & semantic tokens: `n1_900`, `a1_200`, `mBlack`, `mWhite`, `mRed500`, `monetRedDark`, ...
     * - Modifiers (exteraGram syntax): `n1_900(a=64)`, `a1_300 (a=70)`, `n1_900(l=80, s=90)`
     * - Harmonized tokens/literals (`...h` suffix): `-2075818h`, `2147483647h`, `mRed500h`, `mGreen500h`
     * - Raw integer or `#AARRGGBB` / `#RRGGBB` hex literals: `0`, `-14643754`, `#80FFFFFF`
     */
    fun resolveColorExpression(
        rawExpression: String,
        palette: Map<String, Int>,
    ): Int? {
        val cleaned = rawExpression.replace("$", "").trim()
        if (cleaned.isEmpty()) return null

        var tokenPart = cleaned
        var alphaPercent: Int? = null
        var saturationPercent: Int? = null
        var lightnessPercent: Int? = null
        var shouldHarmonize = false

        val matcher = EXPR_WITH_PARAMS_PATTERN.matcher(cleaned)
        if (matcher.matches()) {
            tokenPart = matcher.group(1)?.trim().orEmpty()
            val paramsStr = matcher.group(2).orEmpty()
            if (matcher.group(3) == "h") {
                shouldHarmonize = true
            }
            for (pair in paramsStr.split(",")) {
                val kv = pair.split("=")
                if (kv.size == 2) {
                    val paramKey = kv[0].trim()
                    val paramVal = kv[1].trim().toIntOrNull() ?: continue
                    when (paramKey) {
                        "a" -> alphaPercent = paramVal.coerceIn(0, 100)
                        "s" -> saturationPercent = paramVal.coerceIn(0, 100)
                        "l" -> lightnessPercent = paramVal.coerceIn(0, 100)
                    }
                }
            }
        }

        if (!tokenPart.startsWith("#") && tokenPart.endsWith("h") && !palette.containsKey(tokenPart)) {
            val candidate = tokenPart.dropLast(1).trim()
            if (palette.containsKey(candidate) || candidate.toLongOrNull() != null) {
                tokenPart = candidate
                shouldHarmonize = true
            }
        }

        val fullPalette = if (palette.containsKey("mBlack")) palette else (STATIC_SEMANTIC_COLORS + palette)
        var hexAlphaOverride: Int? = null
        var colorValue: Int = when {
            fullPalette.containsKey(tokenPart) -> fullPalette.getValue(tokenPart)
            tokenPart.length > 2 && fullPalette.containsKey(tokenPart.dropLast(2)) && tokenPart.takeLast(2).toIntOrNull(16) != null -> {
                hexAlphaOverride = tokenPart.takeLast(2).toInt(16)
                tokenPart = tokenPart.dropLast(2)
                fullPalette.getValue(tokenPart)
            }
            tokenPart.startsWith("#") -> parseArgbHex(tokenPart) ?: return null
            else -> tokenPart.toLongOrNull()?.toInt() ?: return null
        }

        if (hexAlphaOverride != null) {
            colorValue = withAlphaByte(colorValue, hexAlphaOverride!!)
        }

        if (tokenPart.startsWith("mRed") || tokenPart.startsWith("mGreen")) {
            shouldHarmonize = true
        }

        if (saturationPercent != null && saturationPercent != 100) {
            colorValue = blendArgb(0xFFFFFFFF.toInt(), colorValue, saturationPercent / 100f)
        }
        if (lightnessPercent != null && lightnessPercent != 100) {
            colorValue = blendArgb(0xFF000000.toInt(), colorValue, lightnessPercent / 100f)
        }
        if (alphaPercent != null && alphaPercent != 100) {
            val newAlpha = (alphaPercent * 255f / 100f).roundToInt().coerceIn(0, 255)
            colorValue = (colorValue and 0x00FFFFFF) or (newAlpha shl 24)
        }

        if (shouldHarmonize && colorValue != 0) {
            val harmonizeSource = fullPalette["a1_600"] ?: 0
            if (harmonizeSource != 0) {
                val preservedAlpha = colorValue ushr 24
                val harmonizedRgb = Blend.harmonize(colorValue, harmonizeSource) and 0x00FFFFFF
                colorValue = harmonizedRgb or (preservedAlpha shl 24)
            }
        }

        return colorValue
    }

    fun isDynamicExpression(rawExpression: String, palette: Map<String, Int>): Boolean {
        val cleaned = rawExpression.replace("$", "").trim()
        if (cleaned.isEmpty() || cleaned.startsWith("#")) return false
        if (EXPR_WITH_PARAMS_PATTERN.matcher(cleaned).matches()) return true
        if (cleaned.endsWith("h") && cleaned.dropLast(1).toLongOrNull() != null) return true
        val stripped = if (cleaned.endsWith("h")) cleaned.dropLast(1) else cleaned
        if (
            palette.containsKey(stripped) ||
            STATIC_SEMANTIC_COLORS.containsKey(stripped) ||
            MONET_TOKEN_REGEX.matches(stripped)
        ) {
            return true
        }
        if (stripped.length > 2 && stripped.takeLast(2).toIntOrNull(16) != null) {
            val base = stripped.dropLast(2)
            return palette.containsKey(base) || STATIC_SEMANTIC_COLORS.containsKey(base)
        }
        return false
    }

    fun withAlphaByte(color: Int, alphaByte: Int): Int {
        return (color and 0x00FFFFFF) or ((alphaByte and 0xFF) shl 24)
    }

    fun formatTelegramXHex(argb: Int): String {
        val a = (argb ushr 24) and 0xFF
        val r = (argb ushr 16) and 0xFF
        val g = (argb ushr 8) and 0xFF
        val b = argb and 0xFF
        return if (a == 0xFF) {
            String.format("#%02X%02X%02X", r, g, b)
        } else {
            String.format("#%02X%02X%02X%02X", r, g, b, a)
        }
    }

    private fun parseArgbHex(hex: String): Int? {
        val digits = hex.removePrefix("#")
        return try {
            when (digits.length) {
                6 -> (0xFF000000L or digits.toLong(16)).toInt()
                8 -> digits.toLong(16).toInt()
                3 -> {
                    val r = digits[0].digitToInt(16) * 17
                    val g = digits[1].digitToInt(16) * 17
                    val b = digits[2].digitToInt(16) * 17
                    (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                }
                4 -> {
                    val a = digits[0].digitToInt(16) * 17
                    val r = digits[1].digitToInt(16) * 17
                    val g = digits[2].digitToInt(16) * 17
                    val b = digits[3].digitToInt(16) * 17
                    (a shl 24) or (r shl 16) or (g shl 8) or b
                }
                else -> null
            }
        } catch (_: IllegalArgumentException) {
            null
        }
    }

    private fun blendArgb(color1: Int, color2: Int, ratio: Float): Int {
        val clamped = ratio.coerceIn(0f, 1f)
        val inverse = 1f - clamped
        val a = ((color1 ushr 24 and 0xFF) * inverse + (color2 ushr 24 and 0xFF) * clamped).roundToInt().coerceIn(0, 255)
        val r = ((color1 ushr 16 and 0xFF) * inverse + (color2 ushr 16 and 0xFF) * clamped).roundToInt().coerceIn(0, 255)
        val g = ((color1 ushr 8 and 0xFF) * inverse + (color2 ushr 8 and 0xFF) * clamped).roundToInt().coerceIn(0, 255)
        val b = ((color1 and 0xFF) * inverse + (color2 and 0xFF) * clamped).roundToInt().coerceIn(0, 255)
        return (a shl 24) or (r shl 16) or (g shl 8) or b
    }
}
