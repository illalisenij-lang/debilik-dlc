# Debilik DLC

Лёгкий клиентский визуальный мод для Minecraft 1.21.11 (Fabric).

## Функции
- **AutoSprint** — автоспринт при зажатом W
- **Fullbright** — полная яркость (локальный night vision, без мигания)
- **HUD** — Watermark с градиентом, ArrayList с анимацией выезда, FPS и координаты, Keystrokes (WASD)
- **ClickGUI** — открывается на **Right Shift**, клик по модулю включает/выключает
- **Блюр** — ванильный, минимальный; сила настраивается в
  Настройки → Спец. возможности → Размытие меню

## Сборка
Нужна Java 21.

    gradle wrapper        # один раз (или открой проект в IntelliJ IDEA)
    ./gradlew build       # Windows: gradlew.bat build

Готовый мод: `build/libs/debilik-dlc-1.0.0.jar` (не бери `-sources.jar`).
Положи в `.minecraft/mods` вместе с **Fabric API** и Fabric Loader.

## Если не собирается
Версии в `gradle.properties` проверь на https://fabricmc.net/develop (выбери 1.21.11).
В 1.21.9+ у Minecraft менялись сигнатуры ввода (`MouseButtonEvent`) и HUD-API —
если компилятор ругается, пришли ошибку, поправим.
