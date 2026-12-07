package com.c3r5b8.telegram_monet.adapters

import android.content.Context

fun changeTextTelegram(
    file: String,
    applicationContext: Context,
    customColors: Map<String, Int> = emptyMap(),
): String {
    val palette = MonetColorEngine.buildContextPalette(applicationContext, customColors)
    return compileTelegramTheme(file, palette)
}

fun compileTelegramTheme(
    templateContent: String,
    palette: Map<String, Int>,
): String {
    val entries = LinkedHashMap<String, Int>(900)
    for (rawLine in templateContent.lineSequence()) {
        val line = rawLine.trim()
        if (line.isEmpty() || line.startsWith("//") || line.startsWith("--") || line.startsWith("#")) {
            continue
        }
        if (line == "end" || line.startsWith("WPS")) {
            continue
        }
        val eqIdx = line.indexOf('=')
        if (eqIdx <= 0) continue

        val key = line.substring(0, eqIdx).trim()
        val rawValue = line.substring(eqIdx + 1).trim()
        var resolved = MonetColorEngine.resolveColorExpression(rawValue, palette) ?: continue

        if (key == "chat_selectedBackground" && !rawValue.contains("(") && (resolved ushr 24) == 0xFF) {
            resolved = MonetColorEngine.withAlphaByte(resolved, 0x80)
        }
        entries[key] = resolved
    }

    val sb = StringBuilder(entries.size * 36 + 8)
    for ((key, value) in entries) {
        sb.append(key).append('=').append(value).append('\n')
    }
    sb.append("end\n")
    return sb.toString()
}
