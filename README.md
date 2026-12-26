# Автотесты Wikipedia: Selenium и Appium

Учебный проект на Java 11+ и Maven. Веб-тесты используют Selenium WebDriver и TestNG. Android-тесты используют Appium Java Client и TestNG.

## Сценарии Web (5)

1. Главная страница и поле поиска отображаются.
2. Поиск открывает статью Selenium (software).
3. Поиск открывает статью Web browser и проверяет заголовок.
4. Логотип возвращает на главную страницу.
5. Оглавление переводит к разделу History.

## Сценарии Android (3)

1. Отображается главный экран Wikipedia.
2. Поиск Selenium открывает статью с ожидаемым заголовком.
3. Статью можно прокрутить.

## Требования

- JDK 11+ и Maven 3.8+.
- Web: Google Chrome. Selenium Manager автоматически подбирает драйвер.
- Android: Android SDK Platform Tools, запущенный эмулятор или USB-debugging устройство, Node.js, Appium Server и драйвер UiAutomator2. APK Wikipedia лежит в корне проекта; Appium установит его при запуске теста.

## Структура и настройки

- `ru.project.pages.web` и `ru.project.pages.mobile` содержат Page Object классы с локаторами и действиями.
- `ru.project.tests.web` и `ru.project.tests.mobile` содержат TestNG-тесты.
- `src/test/resources/config.properties` хранит адрес Wikipedia, URL Appium, имя устройства и путь к APK. Значения можно переопределить параметрами JVM `-D...`.
- В веб-проверке поиска используется TestNG `@DataProvider` для двух статей. Для динамических элементов страницы применяется `WebDriverWait`.

## Web запуск

В корне проекта выполните `mvn -Pweb test`. Профиль web используется по умолчанию, поэтому подходит и `mvn test`. В IntelliJ IDEA откройте `pom.xml` как Maven-проект.

## Android запуск

1. Установите Android Studio, Android SDK Platform Tools и Android Emulator. Создайте и запустите виртуальное устройство в Device Manager. Для физического устройства включите USB-отладку. Убедитесь, что `adb devices` показывает устройство со статусом `device`.
2. Установите Appium и драйвер: `npm install -g appium`, затем `appium driver install uiautomator2`.
3. В одном терминале запустите сервер командой `appium` и оставьте его работающим.
4. В другом терминале из корня проекта выполните `mvn -Pmobile test`. Путь к APK по умолчанию задан в `config.properties`, Appium установит его на устройство.

При необходимости переопределите путь к APK параметром `-Dappium.app=полный_путь_к_apk`, а URL сервера — `-Dappium.url=http://127.0.0.1:4723`. При изменении UI приложения обновите resource-id в `WikipediaMobilePage`. Отчёты TestNG находятся в `target/surefire-reports`. Мобильные тесты в этой среде ещё не запускались: нет настроенного Android SDK и эмулятора.
