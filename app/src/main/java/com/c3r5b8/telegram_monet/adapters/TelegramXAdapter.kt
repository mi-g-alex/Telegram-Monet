package com.c3r5b8.telegram_monet.adapters

import android.content.Context

fun changeTextTelegramX(
    file: String,
    applicationContext: Context,
    customColors: Map<String, Int> = emptyMap(),
): String {
    val palette = MonetColorEngine.buildContextPalette(applicationContext, customColors)
    return compileTelegramXTheme(file, palette)
}

fun compileTelegramXTheme(
    templateContent: String,
    palette: Map<String, Int>,
): String {
    val sb = StringBuilder(templateContent.length + 256)
    for (rawLine in templateContent.lineSequence()) {
        val trimmed = rawLine.trim()
        val colonIdx = rawLine.indexOf(':')
        if (
            colonIdx > 0 &&
            !trimmed.startsWith("<!--") &&
            !trimmed.startsWith("//") &&
            !trimmed.startsWith("name:") &&
            !trimmed.startsWith("author:")
        ) {
            val prefix = rawLine.substring(0, colonIdx + 1)
            val rawValue = rawLine.substring(colonIdx + 1).trim()
            if (MonetColorEngine.isDynamicExpression(rawValue, palette)) {
                val resolved = MonetColorEngine.resolveColorExpression(rawValue, palette)
                if (resolved != null) {
                    sb.append(prefix).append(' ').append(MonetColorEngine.formatTelegramXHex(resolved)).append('\n')
                    continue
                }
            }
        }
        sb.append(rawLine.trimEnd('\r')).append('\n')
    }
    return sb.toString()
}
