package com.c3r5b8.telegram_monet.adapters

import android.content.Context
import com.c3r5b8.telegram_monet.common.ColorScheme
import com.c3r5b8.telegram_monet.common.Constants
import java.io.File

private val NICKNAME_KEYS = listOf(
    "avatar_nameInMessageBlue",
    "avatar_nameInMessageCyan",
    "avatar_nameInMessageGreen",
    "avatar_nameInMessageOrange",
    "avatar_nameInMessagePink",
    "avatar_nameInMessageRed",
    "avatar_nameInMessageViolet",
)

private val AVATAR_TOP_KEYS = listOf(
    "avatar_backgroundBlue" to "-14643754h",
    "avatar_backgroundCyan" to "-13655095h",
    "avatar_backgroundGreen" to "-10369198h",
    "avatar_backgroundOrange" to "-881607h",
    "avatar_backgroundPink" to "-2987883h",
    "avatar_backgroundRed" to "-2075818h",
    "avatar_backgroundViolet" to "-8360497h",
)

private val AVATAR_BOTTOM_KEYS = listOf(
    "avatar_background2Blue" to "-14643754h",
    "avatar_background2Cyan" to "-13655095h",
    "avatar_background2Green" to "-10369198h",
    "avatar_background2Orange" to "-881607h",
    "avatar_background2Pink" to "-2987883h",
    "avatar_background2Red" to "-2075818h",
    "avatar_background2Violet" to "-8360497h",
)

fun createTheme(
    context: Context,
    isTelegram: Boolean,
    isAmoled: Boolean,
    isGradient: Boolean,
    isAvatarGradient: Boolean,
    isNicknameColorful: Boolean,
    isAlterOutColor: Boolean,
    isUseDivider: Boolean,
    inputFileName: String,
    outputFileName: String,
    customSeedColor: Int = 0,
    customScheme: ColorScheme = ColorScheme.TONAL_SPOT,
    isColorfulAvatars: Boolean = false,
) {
    val generatedTheme = buildThemeContent(
        context = context,
        isTelegram = isTelegram,
        isAmoled = isAmoled,
        isGradient = isGradient,
        isAvatarGradient = isAvatarGradient,
        isNicknameColorful = isNicknameColorful,
        isAlterOutColor = isAlterOutColor,
        isUseDivider = isUseDivider,
        inputFileName = inputFileName,
        customSeedColor = customSeedColor,
        customScheme = customScheme,
        isColorfulAvatars = isColorfulAvatars,
    )

    File(context.filesDir, outputFileName).writeText(text = generatedTheme)

    shareTheme(context, outputFileName)
}

fun buildThemeContent(
    context: Context,
    isTelegram: Boolean,
    isAmoled: Boolean,
    isGradient: Boolean,
    isAvatarGradient: Boolean,
    isNicknameColorful: Boolean,
    isAlterOutColor: Boolean,
    isUseDivider: Boolean,
    inputFileName: String,
    customSeedColor: Int = 0,
    customScheme: ColorScheme = ColorScheme.TONAL_SPOT,
    isColorfulAvatars: Boolean = false,
): String {
    val isLight = inputFileName == Constants.INPUT_FILE_TELEGRAM_LIGHT ||
        inputFileName == Constants.INPUT_FILE_TELEGRAM_X_LIGHT

    val mainTemplate = context.assets.open(inputFileName).bufferedReader().use { it.readText() }
    val secondTemplate: String? = if (isAlterOutColor) {
        val secondFileName = when (inputFileName) {
            Constants.INPUT_FILE_TELEGRAM_LIGHT -> Constants.INPUT_FILE_TELEGRAM_DARK
            Constants.INPUT_FILE_TELEGRAM_DARK -> Constants.INPUT_FILE_TELEGRAM_LIGHT
            Constants.INPUT_FILE_TELEGRAM_X_LIGHT -> Constants.INPUT_FILE_TELEGRAM_X_DARK
            else -> Constants.INPUT_FILE_TELEGRAM_X_LIGHT
        }
        context.assets.open(secondFileName).bufferedReader().use { it.readText() }
    } else {
        null
    }

    val customColors = if (customSeedColor != 0) {
        generateMonetColors(customSeedColor, customScheme)
    } else {
        emptyMap()
    }
    val palette = MonetColorEngine.buildContextPalette(context, customColors)

    return buildThemeContentFromTemplates(
        mainTemplate = mainTemplate,
        secondTemplate = secondTemplate,
        palette = palette,
        isTelegram = isTelegram,
        isLight = isLight,
        isAmoled = isAmoled,
        isGradient = isGradient,
        isAvatarGradient = isAvatarGradient,
        isNicknameColorful = isNicknameColorful,
        isAlterOutColor = isAlterOutColor,
        isUseDivider = isUseDivider,
        isColorfulAvatars = isColorfulAvatars,
    )
}

fun buildThemeContentFromTemplates(
    mainTemplate: String,
    secondTemplate: String?,
    palette: Map<String, Int>,
    isTelegram: Boolean,
    isLight: Boolean,
    isAmoled: Boolean,
    isGradient: Boolean,
    isAvatarGradient: Boolean,
    isNicknameColorful: Boolean,
    isAlterOutColor: Boolean,
    isUseDivider: Boolean,
    isColorfulAvatars: Boolean = false,
): String {
    return if (isTelegram) {
        val transformed = transformTelegramTemplate(
            mainTemplate = mainTemplate,
            secondTemplate = secondTemplate,
            isLight = isLight,
            isAmoled = isAmoled,
            isGradient = isGradient,
            isAvatarGradient = isAvatarGradient,
            isNicknameColorful = isNicknameColorful,
            isAlterOutColor = isAlterOutColor,
            isUseDivider = isUseDivider,
            isColorfulAvatars = isColorfulAvatars,
        )
        compileTelegramTheme(transformed, palette)
    } else {
        val transformed = transformTelegramXTemplate(
            mainTemplate = mainTemplate,
            secondTemplate = secondTemplate,
            isLight = isLight,
            isAmoled = isAmoled,
            isAlterOutColor = isAlterOutColor,
            isUseDivider = isUseDivider,
        )
        compileTelegramXTheme(transformed, palette)
    }
}

private fun parseTelegramKeyValueMap(content: String, expandGradient: Boolean): LinkedHashMap<String, String> {
    val map = LinkedHashMap<String, String>(900)
    for (rawLine in content.lineSequence()) {
        val line = rawLine.trim()
        if (line.isEmpty() || line.startsWith("//") || line.startsWith("--") || line.startsWith("#")) continue
        if (line == "end" || line.startsWith("WPS")) continue
        val eqIdx = line.indexOf('=')
        if (eqIdx <= 0) continue
        var key = line.substring(0, eqIdx).trim()
        val value = line.substring(eqIdx + 1).trim()
        if (expandGradient && key.startsWith("noGradient")) {
            key = key.replaceFirst("noGradient", "chat_outBubbleGradient")
        }
        map[key] = value
    }
    return map
}

private fun transformTelegramTemplate(
    mainTemplate: String,
    secondTemplate: String?,
    isLight: Boolean,
    isAmoled: Boolean,
    isGradient: Boolean,
    isAvatarGradient: Boolean,
    isNicknameColorful: Boolean,
    isAlterOutColor: Boolean,
    isUseDivider: Boolean,
    isColorfulAvatars: Boolean,
): String {
    val mainMap = parseTelegramKeyValueMap(mainTemplate, expandGradient = isGradient)

    if (isAlterOutColor && secondTemplate != null) {
        val secondMap = parseTelegramKeyValueMap(secondTemplate, expandGradient = isGradient)
        for (key in ListToReplaceNewThemeTelegram) {
            val replacement = secondMap[key]
            if (replacement != null) {
                mainMap[key] = replacement
            }
        }
    }

    if (isUseDivider) {
        mainMap["divider"] = if (isLight) "n1_200" else "n1_700"
    }

    if (isNicknameColorful) {
        val monetNickTone = if (isLight) "a1_600" else "a1_300"
        for (nickKey in NICKNAME_KEYS) {
            mainMap[nickKey] = monetNickTone
        }
    }

    if (isColorfulAvatars) {
        for ((key, colorExpr) in AVATAR_TOP_KEYS) {
            mainMap[key] = colorExpr
        }
        for ((key, colorExpr) in AVATAR_BOTTOM_KEYS) {
            mainMap[key] = if (isAvatarGradient) "$colorExpr(l=80)" else colorExpr
        }
        mainMap["avatar_text"] = "mWhite"
    } else if (isAvatarGradient) {
        val topTone = if (isLight) "a1_500" else "n2_700"
        for ((key, _) in AVATAR_TOP_KEYS) {
            mainMap[key] = topTone
        }
        mainMap["avatar_backgroundSaved"] = topTone
    }

    val sb = StringBuilder(mainMap.size * 40)
    for ((key, value) in mainMap) {
        val finalValue = if (isAmoled && !isLight) {
            value
                .replace("n1_900(l=80)", "n1_1000")
                .replace("n1_900", "n1_1000")
        } else {
            value
        }
        sb.append(key).append('=').append(finalValue).append('\n')
    }
    return sb.toString()
}

private fun transformTelegramXTemplate(
    mainTemplate: String,
    secondTemplate: String?,
    isLight: Boolean,
    isAmoled: Boolean,
    isAlterOutColor: Boolean,
    isUseDivider: Boolean,
): String {
    val lines = mainTemplate.lines().toMutableList()

    if (isAlterOutColor && secondTemplate != null) {
        val secondLookup = HashMap<String, String>()
        for (line in secondTemplate.lineSequence()) {
            val colonIdx = line.indexOf(':')
            if (colonIdx > 0) {
                val key = line.substring(0, colonIdx).trim()
                secondLookup[key] = line.trimEnd('\r')
            }
        }
        for (targetKey in ListToReplaceNewThemeTelegramX) {
            val mainIdx = lines.indexOfFirst { it.trimStart().startsWith("$targetKey:") }
            val replacementLine = secondLookup[targetKey]
            if (mainIdx >= 0 && replacementLine != null) {
                lines[mainIdx] = replacementLine
            }
        }
    }

    var text = lines.joinToString("\n")
    if (isUseDivider) {
        text = text
            .replace("separator: #0000", if (isLight) "separator: n1_200" else "separator: n1_700")
            .replace("divider=n1_50", "divider=n1_200")
            .replace("divider=n1_900", "divider=n1_700")
    }
    if (isAmoled && !isLight) {
        text = text.replace("n1_900", "n1_1000")
    }
    return text
}
