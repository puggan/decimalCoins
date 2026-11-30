# Changelog

## v1.4.0
* New setting split_recipes, for five more ways to split a coin: 10 into 10 one-coins, 20 into 20 one-coins, 20 into 4 five-coins, 100 into 20 five-coins and 100 into 10 ten-coins. They share their input with the normal splits: a mod that lets you choose between recipes, like Polymorph, lets you pick which one you get. NEVER, ALWAYS, or IF_POLYMORPH (the default: only when Polymorph is installed). In config/decimal_coins.json.
* Bigger crafting tables (Re:Avaritia, 5x5 and up) get four more ways to merge coins: 10 one-coins into a ten, 20 one-coins into a twenty, 20 five-coins into a hundred and 10 ten-coins into a hundred. They only load when that mod is installed.
* The coin_model setting (arabic, blank or roman coins) now works on Fabric/Quilt too, per world in serverconfig/decimal_coins.json. The server sends it to the players.
* Swedish: the coin names are now singular (Enkrona, Femkrona, Tiokrona, Tjugokrona, Hundrakrona)

## v1.3.2
* Quilt support: the required Fabric Loader version is lowered to 0.19.3, so it also loads on Quilt Loader
* Remove leftover Forge metadata (mods.toml) from the Fabric jar

## v1.3.0
* Lowering stack size from 100 to 50 (Issue #3)
* Add support for fabric MC 1.17

## v1.2.0
* Added russian translation, by kazmurenko
* Added config model_confg, to switch coin models between arabic, blank, and roman coins. (Forge only)

## v1.1.1
* Simplified the registration of the items

## v1.1.0
* New Textures, by TuffsRuffs

## v1.0.0
* First release
