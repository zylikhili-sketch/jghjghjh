# Приёмка в Minecraft (ещё не выполнена)
Для каждой версии: gradle clean build -Pmc=1.21.1 (или 1.21), затем gradle runClient с тем же параметром.
- Открыть одиночный мир, проверить Right Shift, Esc, повторное открытие, изменение GUI scale.
- По очереди включить все 30 модулей, проверить отображение, отключить и убедиться в восстановлении ванильного HUD.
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

## 0.6 additions (not run in this environment)
- Open/close with Right Shift; assign another menu key, reopen. Set slot 1 to G, test only in singleplayer. Verify no item moves or uses automatically. Reassign same key to another module; previous assignment clears. Hold on a disabled module, verify release disables it and doesn't persist it. Test side mouse buttons. Verify typing in chat doesn't activate binds.
- Enable Item Helper, Inventory HUD, Keybinds, CPS and drag enabled elements in chat. Check text input and links still work outside HUD bounds. Close chat while dragging; reopen and verify persistence. Test compact GUI scales.
- Cycle all four TargetHUD styles on a visible entity; preview in HUD editor. Test cosmetics scale/color/height and hands rotations in first person. Preview is schematic. Verify no render glitches.
- Save a named profile, load it, change a setting, delete only after confirmation; test folder open. Verify migrated 0.5 configuration and new unbound keys.
- Enable Sprint Particles/Landing Circles; change particle budget; verify FPS visually. Do not interpret as benchmark.

## 0.6.5 functional acceptance (not executed)
- Open Hands; change only left hand X, then right hand rotation. Editing auto-enables Viewmodel. Check actual items in first person, left-handed player option, empty offhand, map, reset, and restart. Turning Viewmodel off must disable transformations.
- Open Cosmetics; choose each model and compare live player preview with F5. Adjust scale, height and tint. Test with armor and crouching.
- Check CPS rapid manual clicks in one tick, both buttons independently, expiry after one second, no clicks from menus/chat.
- Rebind movement and attack/use keys in vanilla options; KeyStrokes must match.
- Item Helper: move food/arrows/rockets/potions between inventory and offhand; compare counts; inspect free main inventory slots.
- Test TargetHUD while looking at a visible entity, health changes, aim away, world changes. No persistent tracking.
- Test each exposed module control, enable/disable, HUD editor enabled/all mode, snap, edges, resize, release while HUD disappears, T chat drag and persistence.
- Verify Hold temporary activation, manual toggle, release notifications, profile switch and chat input.
- Run verifyConfigRoundTrip and check Diagnostics/latest.log; then restart game and inspect both saved hand settings, all HUD coordinates and profiles.
