# 2.0.0

Port to Minecraft 1.21.11 on NeoForge 21.11.

- Rebuilt on NeoForge's new transfer API: proxies now expose and traverse
  the `ResourceHandler`/`EnergyHandler` capabilities that replaced the old
  `IItemHandler`/`IFluidHandler`/`IEnergyStorage` trio in NeoForge 21.11.
- The `api` package changed accordingly: the item and fluid merger handlers
  are replaced by NeoForge's `CombinedResourceHandler`, the energy merger is
  now `MergerEnergyHandler`, and the two filter wrappers merged into a single
  generic `FilteredResourceHandlerWrapper`.
- Filter contents saved by the 1.21.1 version are not migrated; re-add the
  filter items after updating (filter settings themselves carry over).

# 1.0.1

- Fixed a crash when caused by accessing a junction on the null side.

# 1.0.0

Full port to Minecraft 1.21.1 on NeoForge.

- All 17 proxy blocks are back: regular, sided, nullsided, junction, and
  sided junction proxies for items and fluids, junction proxies for energy,
  plus the filtered and merger variants.
- Rebuilt on NeoForge's new capability system; proxies now also work with
  blocks that expose capabilities without a block entity (e.g. cauldrons
  and composters).
- Filter contents and settings are now ephemeral: breaking a filtered proxy
  drops a plain block (the 1.16 version kept them on the item).
- Config screen is built in (server config, editable in singleplayer or as
  operator); the server config file now lives in the instance `config`
  folder instead of `world/serverconfig`.
- Fixed from the 1.16 version: the fluid merger proxy creating the wrong
  block entity, the energy proxy missing its loot table, and the
  `sided_proxies` tag containing the wrong fluid proxy.
