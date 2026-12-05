# Lynui Client 0.6.5 — Minecraft Java 1.21.1 Fabric

Реализация обновлённого интерфейса по макету Lynui (графитовые панели, светло-фиолетовый акцент, звезда, боковое меню, карточки с описаниями, правая панель настроек, быстрые переходы).

## Сборка
Java 21, Gradle 8.8, Fabric Loom 1.7.4. Для GitHub Actions используется `.github/workflows/build.yml`. Сборка: `gradle build -Pmc=1.21.1 --no-daemon`. Артефакт: `lynui-1.21.1-0.6.5.jar`.

Лучше создать чистый репозиторий, чтобы файлы от версии 26.2 или старые workflows не смешались с этими. Загрузить содержимое архива, включая скрытую папку `.github`. Установить Fabric API 1.21.1, затем только один JAR Lynui в mods. Right Shift — меню, настройки — языки и клавиша открытия. T — чат, перетаскивание включённых виджетов. Настройки: RU / UK / EN.

## Шрифты
SmoothFont создаёт сглаженные текстуры из системного SansSerif во время работы игры, в тройном разрешении. Шрифтовые файлы в архив не включены. В случае ошибки рендер возвращается к Minecraft. Поля ввода и некоторые ванильные подписи всё ещё используют Minecraft TextRenderer. Кеш текстур ограничен 384 записями. Первый запуск новой версии обновляет цвета меню; старые бинды, язык и позиции HUD остаются.

## Шейдеры
Поддержка опционального Iris (не встроенный движок): вкладка Shaders показывает статус и открывает меню Iris через публичный API, если он доступен; иначе предложено открыть стандартные настройки графики. Есть кнопка папки shaderpacks. Для освещения как в референсе нужны совместимые версии Iris и Sodium, а также внешний шейдерпак. Например, Complementary Reimagined. Ничего не скачивается автоматически. При отсутствии Iris остальные функции Lynui доступны.

- https://modrinth.com/mod/iris/versions?g=1.21.1
- https://modrinth.com/mod/sodium/versions?g=1.21.1
- https://modrinth.com/shader/complementary-reimagined

## Проверки и ограничения
`bash tests/check.sh`: тесты настроек, локализации, миграции, синтаксис Java и JSON. Это НЕ проверка компиляции Fabric или запуска игры. В среде подготовки нет Gradle и доступа к Maven/Gradle серверам. Точное совпадение с изображением, реальная отрисовка, совместимость Iris и стабильность всех старых модулей пока не подтверждены. Мод содержит локальные визуальные эффекты, HUD и ручные переключения хотбара. Не содержит встроенного шейдерпака, инжектора или автоматизации боя. Правила сервера проверяются отдельно.


## Проверка содержимого JAR
Сборка в GitHub Actions отклоняется, если версия внутри JAR неверная или отсутствуют новые классы SmoothFont и ShaderBridge. Используйте новый чистый репозиторий и workflow Build Lynui 0.6.5 (checked). Проверка содержимого не заменяет тестирование в игре.

## Интерфейс MONO (унаследован от 0.6.4)
- Render and HUD categories use `MonoLayout`: two independent scrolling columns, inline expanded settings, monochrome palette, compact top navigation and search. Clicking the card toggles the module; the gear expands settings; Advanced reveals the remaining controls. The other tabs retain their previous structure with a neutral default theme.
- `MonoShape` supersamples rounded shapes; `SmoothFont` renders text from the installed Java logical sans-serif font, including Cyrillic. No external font binaries are included. A visible diagnostic appears if the font backend fails.
- Migrates existing configs to the monochrome default once (HUD colors and decorative glow are reset, positions, bindings and language are retained). Existing profiles also migrate when loaded.
- HUD watermark, keybinds and effect timers use compact monochrome formatting. Other HUD elements retain their existing layouts.
- Iris remains optional. Install compatible Iris/Sodium and a shader pack separately; shaders are not bundled. The menu is not a shader pack.
- `tests/MonoPreview.java` uses the actual shared layout with a desktop painter and illustrative module states. It is not a screenshot of Minecraft; GPU rendering, font availability, and shader behavior require game testing.
- `bash tests/check.sh` checks settings, layout geometry/hit targets and syntax. GitHub Actions performs the full build and rejects JARs missing the new classes, metadata or layout reference. Full Fabric compilation and Minecraft launch have not been performed in this environment.

## 0.6.5 — Functional Fix
- Руки: отдельные настройки физических левой/правой рук, миграция старых значений, автоключ Viewmodel при изменении ползунка, сброс каждой руки отдельно. Схематический 2D-предпросмотр показывает реальные иконки удерживаемых предметов, а кнопка «Проверить в игре» закрывает меню. Это не точная копия first-person рендера.
- Аксессуары: предпросмотр текущего персонажа использует InventoryScreen.drawEntity и существующий feature renderer. Высота в меню теперь растёт вверх. В игре аксессуар виден локально при F5.
- CPS: события GLFW PRESS вместо опроса на 20 TPS. Счётчик очищается вне игрового управления.
- KeyStrokes: реальные назначенные клавиши Minecraft. Item Helper: еда, стрелы, фейерверки, пустые слоты, прежние счётчики. Только отображение, без автоматического использования предметов.
- TargetHUD: сглаживание полоски HP, короткое удержание последней видимой цели. HUD Studio: по умолчанию только включённые элементы; кнопка показа всех. Общая формула перетаскивания и ограничений для студии и чата.
- Binds: ручное включение работает и при режиме Hold, удержание даёт временное включение; уведомления при смене состояния.
- ModuleOptions фильтрует нерелевантные регуляторы: плотность, масштаб, скорость, цвет, параметры панелей. Плотность частиц ограничена бюджетом производительности; прозрачность панелей не меняет прозрачность текста; Soft edge — декоративный край, не GPU blur.
- Settings → Diagnostics: записанные исключения отдельных HUD-модулей и подсистем. Подробности в latest.log. Не ловит все ошибки Minecraft/Mixin.
- ConfigStore: фактическая запись/чтение JSON вынесена в отдельный класс; атомарная замена сохранена.

### Статус проверки
Локально выполнены tests/check.sh: SettingsSmoke, FunctionalSmoke, MonoLayoutSmoke, разбор Java и JSON. Полная компиляция Fabric и ConfigRoundTrip не выполнены локально: нет Gradle и доступа к Maven. GitHub Actions запускает их до публикации JAR; проверка требует новых классов и ссылок, а также внутренней версии 0.6.5. В игре следует выполнить tests/manual.md. Готовый JAR в архиве отсутствует.
