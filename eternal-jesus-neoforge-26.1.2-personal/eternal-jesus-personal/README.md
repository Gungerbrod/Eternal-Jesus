# Eternal Jesus — NeoForge 26.1.2

Клиентский мод: когда здоровье падает до 1.5 сердец и ниже, на весь экран на полсекунды вспыхивает
случайная картинка (из 5) и звонит колокол. Пока здоровье низкое, повторяется раз в секунду.
Не срабатывает в творческом режиме и режиме наблюдателя.

## Сборка jar без установки чего-либо
Залей проект в репозиторий на GitHub — во вкладке Actions запустится `build-jar`,
готовый .jar скачивается из Artifacts.

## Сборка локально
Нужны JDK 25 и Gradle 9.1+. Gradle wrapper не включён: скопируй `gradlew`, `gradlew.bat` и папку `gradle/`
из шаблона MDK-26.1.2-ModDevGradle (github.com/NeoForgeMDKs) либо импортируй проект в IntelliJ IDEA.
`gradle build` -> jar в `build/libs/`; `gradle runClient` — тестовый запуск.

## Ассеты
Картинки `jesus0.png`–`jesus4.png` и звук `jesus_bell.ogg` взяты из оригинального мода
(eternal-jesus-1_1_0_mc1_21_11.jar, автор eternity, лицензия All Rights Reserved).
Эта версия проекта — ТОЛЬКО для личного использования. Не публиковать и не раздавать.

## Настройки (JesusOverlay.java)
`HEALTH_THRESHOLD`, `FLASH_DURATION_MS`, `COOLDOWN_MS`.
