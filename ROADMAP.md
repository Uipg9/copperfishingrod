# Roadmap

## Done (verified by `.\scripts\verify.ps1`, 2026-11-25)
- 1.0.1: recipe unlock advancement so the recipe shows in the recipe book (unit test guards every recipe).
- `copperfishingrod:copper_fishing_rod`: subclass of `FishingRodItem`, 64 durability, enchantable, repairable with copper.
- Built-in Lure I (`LureBonus`, unit-tested): +5 s on top of real Lure, capped at Lure III (15 s).
  Gametest confirms an unenchanted cast has `lureSpeed == 100` ticks.
- Hook stays out: mixin on `FishingHook.shouldStopFishing` (vanilla checks `Items.FISHING_ROD` by identity).
  Gametest: real right-click cast into water, hook alive after 60 ticks and in water on some tick within the
  next 40 (a bobbing hook leaves the water on some ticks, so a single-tick check was flaky), reel-in removes it.
  Added 2026-11-30, gametest not run yet: offhand copper rod cast stays out.
- Added 2026-11-30, gametest not run yet: lure checks: unenchanted vanilla rod lureSpeed 0 (mixin does not leak), copper + Lure II = 300,
  copper + Lure III = 300 (cap). Unit test: both enchantable tag JSONs list the rod.
- Cast model via `minecraft:fishing_rod/cast` condition; screenshot `0000_cast.png` shows the cast texture.
- Recipe (3 copper ingots diagonal + 2 string), Tools & Utilities tab after the fishing rod, lang.
- Tags: `#minecraft:enchantable/fishing` (Lure, Luck of the Sea) and `#minecraft:enchantable/durability`
  (Unbreaking, Mending; Curse of Vanishing via `enchantable/vanishing`).

## Untested in game
- Actually catching a fish / loot, hooking and pulling a mob, enchanting-table offers, anvil repair,
  creative tab position.

## Not done
- Allow the copper rod in the carrot on a stick / warped fungus on a stick recipes (parked; those recipes
  currently need `minecraft:fishing_rod`).
- Published on GitHub (github.com/Uipg9/copperfishingrod). Dispensers and other mods that check `Items.FISHING_ROD` by identity
  (e.g. some vanilla advancement/loot predicates) are not audited.
