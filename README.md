# Telegram Monet — Updated for Telegram 13.4.4+ (Android 8.0+)

<p>
    <a href="https://github.com/vslvrsh/Telegram-Monet/releases"><img src="https://img.shields.io/github/v/release/vslvrsh/Telegram-Monet?colorA=1e1e28&colorB=c9cbff&style=for-the-badge" alt="Release"></a>
    <a href="https://github.com/vslvrsh/Telegram-Monet/stargazers"><img src="https://img.shields.io/github/stars/vslvrsh/Telegram-Monet?colorA=1e1e28&colorB=b1e1a6&style=for-the-badge" alt="Stars"></a>
    <a href="https://github.com/vslvrsh/Telegram-Monet/issues"><img src="https://img.shields.io/github/issues/vslvrsh/Telegram-Monet?colorA=1e1e28&colorB=f7be95&style=for-the-badge" alt="Issues"></a>
</p>

Dynamic Material You (Monet) theme generator (`.attheme` & `.tgx-theme`) for **Telegram 13.4.4+** and **Telegram X**, updated with complete coverage of new Telegram Android UI keys and an upgraded color expression engine inspired by **exteraGram**.

Генератор динамических тем Material You (Monet) для **актуальных версий Telegram (13.4.4+)** и **Telegram X** — из системных цветов Android 12+ или собственной палитры по изображению/цвету.

---

### What's New in This Fork / Что нового в этом форке

- **100% Telegram 13.4.4 Key Coverage (864/864 themeable `ThemeColors.java` keys)**:
  - **Liquid Glass** bottom navigation & top panels (`glass_*`).
  - **Compact Mode** — all 43 `chat_compact_*` keys including voice transcription and compact glass outlines.
  - **Code Blocks & Syntax Highlighting** (`chat_inCodeBackground`, `chat_outCodeBackground`, `code_*`).
  - Quotes, replies, voice dictation highlight (`chat_outSpokenWord`), location placeholders, share sheet, live stories, and bot keyboard buttons.
- **Upgraded Color Expression Engine (`MonetColorEngine`)**:
  - Supports **exteraGram**-compatible modifiers for alpha, saturation, and lightness (`n1_900(a=64)`, `n1_900(l=80)`).
  - Supports Material Color Utilities HCT hue harmonization (`...h` suffix and `mRed*` / `mGreen*` tokens) while preserving alpha channels.
  - Line-by-line AST compiler for `.attheme` and `.tgx-theme` (eliminating substring replacement collisions and premature `end` truncation).
- **Bug Fixes & Quality Improvements**:
  - Fixed alternative outgoing message style (`isAlterOutColor`) key lookup and combined gradient + alternative bubble behavior.
  - Fixed voice note recording button icon contrast across all 9 Material 3 schemes (including Fidelity & Vibrant).
  - Fixed dark-mode cold launch splash screen flash (`values-night/themes.xml`).
  - Prevented AMOLED toggle from darkening Light theme generation.
  - Added optional **Colorful Harmonized Avatars** toggle.
  - Added [`scripts/check_telegram_keys.ps1`](scripts/check_telegram_keys.ps1) to diff templates against official `DrKLO/Telegram` `ThemeColors.java` for future Telegram updates.

---

### Credits & Upstream Projects

- Original **Telegram Monet** by [c3r5b8](https://github.com/c3r5b8/Telegram-Monet), [8055](https://t.me/the8055u), [TIDI](https://t.me/TIDI286), [R4IN80W](https://t.me/TierOhneNation), [DPROSAN](https://t.me/dprosan), and [G_Alex (`mi-g-alex`)](https://github.com/mi-g-alex/Telegram-Monet).
- Official Telegram for Android theme system reference: [DrKLO/Telegram](https://github.com/DrKLO/Telegram).
- Monet color modifier & Compact Mode mapping inspiration: [exteraSquad/exteraGram](https://github.com/exteraSquad/exteraGram).
