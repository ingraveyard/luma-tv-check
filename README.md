# NOX TV Check 1.2.0

> **Обновление бренда:** NOX TV Check — новое название в каталоге NOX Vector. Текущие загружаемые сборки могут сохранять прежнее имя и имена файлов; инструкции ниже относятся к опубликованному выпуску.

**Диагностика экрана и стереозвука Android TV · Android TV 8+ · Бесплатно · Без рекламы**

[Скачать подписанный APK](https://github.com/ingraveyard/luma-tv-check/releases/download/v1.2.0/Luma-TV-Check-1.2.0.apk) · [SHA-256](SHA256SUMS) · [Релизы](https://github.com/ingraveyard/luma-tv-check/releases)

![Главное меню / Home](screenshots/home.png)

| Поддержка HDR / HDR support | Движение / Motion | Ссылки / Links |
| --- | --- | --- |
| ![HDR](screenshots/hdr.png) | ![Motion](screenshots/motion2.png) | ![Links](screenshots/links.png) |

## RU · Возможности

- **Заливки**: 9 полноэкранных цветов и оттенков для визуальной проверки пикселей.
- **Шаблоны**: горизонтальный и вертикальный градиент серого, цветной градиент, детализация тёмных и светлых оттенков, цветные полосы и шахматка.
- **Подсветка**: 9 полноэкранных уровней серого от 0 до 255 без надписей; проверка пятен, полос, засветов и равномерности. Оценивайте в привычном режиме изображения.
- **HDR / SDR**: форматы HDR, которые сообщает Android, и две визуальные шкалы деталей в тенях и светах (SDR, значения 0–255). Это не настоящий HDR-сигнал, не измерение яркости или цветового охвата и не подтверждение исправности HDR.
- **Движение**: движущийся контрастный объект с тремя скоростями, визуальная оценка рывков, смазывания и шлейфов. Не измеряет частоту кадров, герцы или задержку.
- **Стерео**: тихий сигнал 440 Гц длительностью 0,5 с отдельно в левый и правый каналы. Сначала уменьшите громкость.
- **Система**: модель, Android, CPU ABI, режим дисплея, область приложения, доступная и общая память/хранилище.
- **Ссылки Luma**: [GitHub](https://github.com/ingraveyard), [Boosty](https://boosty.to/ingraveyard), QR-код [TikTok](https://www.tiktok.com/@luma.by.ingraveyard). QR уменьшен с сохранением целочисленного размера модулей. Для ссылок нужен внешний браузер.

Офлайн-приложение без рекламы, аккаунтов и сетевых разрешений. Это визуальные проверки, а не автоматическое обнаружение дефектов или калибровка. Android может масштабировать область приложения; нативные 4K, конкретная частота кадров и HDR-вывод не гарантируются.

### Установка и управление

1. Сверьте SHA-256 APK с файлом SHA256SUMS.
2. Установите APK через USB/файловый менеджер или atvTools/ADB. Если разрешение установки из неизвестного источника понадобилось, после установки отключите его.
3. Откройте Luma TV Check из меню приложений. Приложение не заменяет HOME. Android TV 8.0+ (API 26). Системы VIDAA и Tizen не поддерживаются.
4. Стрелки выбирают пункт меню, OK открывает. В тестах стрелки/OK меняют шаблон, скорость или уровень; Назад возвращает в меню. В стерео стрелки выбирают канал, OK запускает/останавливает сигнал. Назад из меню завершает приложение.

Версия 1.2.0 использует существующую подпись и рассчитана на обновление 1.1.1 без удаления. По сообщению владельца текущие сборки 1.1.1 проверены на реальном телевизоре и работают. Новые проверки версии 1.2.0 требуют отдельной проверки на физическом ТВ. В Android 17 API 37 эмуляторе (область приложения 1280 × 720) проверены установка 1.1.1 и обновление до 1.2.0, навигация, выбранные поля равномерности и градиенты, шкалы SDR, перемещение тестового объекта и первый переключатель скорости, открытие экрана стерео и системной информации, декодирование QR TikTok с фактического скриншота.

## EN · Features

**Offline Android TV display and stereo diagnostics.** Nine full-screen colors, horizontal/vertical grayscale and color gradients, shadow/highlight gradients, color bars and checkerboard; nine backlight uniformity fields (0–255); Android-reported HDR formats plus SDR shadow/highlight steps; three-speed moving contrast target; left/right 440 Hz stereo tone; device and display information.

The HDR section does **not** produce or verify an HDR signal, measure luminance or color gamut. The motion test is visual, not a refresh-rate, FPS or input-lag measurement. Android may scale the app surface; native 4K and refresh rates are not guaranteed. No ads, accounts or network permissions.

Install the signed APK via USB/file manager or atvTools/ADB; compare its SHA-256 with SHA256SUMS. Android TV 8.0+ (API 26); no VIDAA/Tizen support. Navigate with the TV remote: arrows and OK, Back returns to the menu, Back from home exits. Reduce volume before the stereo tone. On the Links tile use GitHub/Boosty or scan TikTok QR; an external browser is needed for web links. The owner confirmed 1.1.1 worked on a physical TV; newly added 1.2.0 tests still require physical TV validation. Android 17 API 37 emulator QA (1280 × 720 app surface) verified upgrade from 1.1.1, navigation, selected uniform fields and gradients, SDR steps, changing target position and speed selection, stereo/system pages, and TikTok QR decoding from an actual screenshot.

## Build / Сборка

Windows PowerShell, JDK (JAVA_HOME or Android Studio JBR), Android SDK platform android-37.0 and Build Tools 36.0.0 (ANDROID_HOME or default SDK directory). Run ./build.ps1. The build reuses the established signing key stored outside the project in %USERPROFILE%/AppData/Local/LumaTVCheckSigning. Password protection uses Windows DPAPI for the current user. Keep a secure backup of the signing key; releases signed with a different certificate cannot update the official installation.