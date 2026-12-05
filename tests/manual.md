# Приёмка в Minecraft (ещё не выполнена)
Для каждой версии: gradle clean build -Pmc=1.21.1 (или 1.21), затем gradle runClient с тем же параметром.
- Открыть одиночный мир, проверить Right Shift, Esc, повторное открытие, изменение GUI scale.
- По очереди включить все 14 модулей, проверить отображение, отключить и убедиться в восстановлении ванильного HUD.
- Проверить оба HEX цвета, RGB, прозрачность, масштаб, темы, редактор HUD и сохранение после перезапуска.
- Сохранить два профиля, переключать их, проверить повреждённый JSON и восстановление.
- Проверить переход между мирами, прыжки, смену перспективы, режим наблюдателя, F1, броню, хотбар, таблицу и уведомления.
- Сравнить FPS в одинаковой сцене с выключенными и включёнными эффектами.
- Проверить latest.log на ошибки Mixin и рендера. Не считать релиз готовым при ошибках.

## 0.5 Studio
- Open/close Right Shift; verify text stays sharp, UI theme changes, HEX input, scroll lists.
- HUD Editor: drag Logo and other panels, grid snap, wheel scale, reset, restart.
- Cosmetics: F5, each model, crouch, movement; no change in first person or other players.
- Hands: test both hands, items, maps, reset; no combat behavior change.
- Friends: add valid nick, reject invalid/duplicates, remove; target color only when looking at visible friend; restart.
- Boost: test all presets, verify vanilla settings, FPS measure in same scene (not claimed).
- Mods: list, open folder, import a trusted local compatible test JAR, duplicate prevention, restart.
- New HUD: health/food, coordinates, effects, cooldown, durability, logo, friends, performance.
- Check small GUI scale, singleplayer and approved server settings.
