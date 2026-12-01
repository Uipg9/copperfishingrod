<p align="center"><img src="src/main/resources/assets/copperfishingrod/icon.png" width="128" alt="icon"></p>

# Copper Fishing Rod

A fishing rod made of copper. It fishes like the vanilla rod (casting, catching, hooking mobs,
Lure / Luck of the Sea / Unbreaking / Mending, 64 durability), but has **built-in Lure I**: fish bite
about 5 seconds sooner. It stacks with real Lure, up to vanilla's max effect (Lure III).

It is not a drop-in replacement in crafting: the carrot on a stick and warped fungus on a stick recipes
still need a vanilla fishing rod.

Fabric mod for Minecraft 26.3 (Java 25, Mojang names). Requires Fabric API only. Singleplayer and server.

## Recipe

The vanilla fishing rod recipe with copper ingots instead of sticks (3 copper ingots on the diagonal,
2 string). Found in the Tools & Utilities tab next to the fishing rod. Repair with copper ingots.

## Shopkeeper

If Shopkeeper is installed, the Copper Fishing Rod (30) appears in the Underground tier. Turn off with `config/copperfishingrod.json` -> `"addToShop": false`.

## Development

Build and test: `.\gradlew.bat build`. Full check (build, unit tests, in-game client gametest):
`.\scripts\verify.ps1`. The lure math lives in `LureBonus` (pure Java, unit-tested).

License: CC0-1.0.
