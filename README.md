# 🩸 SanguinareFix (Fabric 1.21.1)

![Minecraft](https://shields.io)
![Loader](https://shields.io)
![Author](https://shields.io)

A lightweight compatibility and crash-fix mod for the unofficial **Fabricism (Vampirism Fabric Port 1.21.1)** (`vampirism-fabric-1.10.11`).

---

## 🛠️ What It Fixes / Что исправляет

### 🇬🇧 English
- **Fluid Interaction Crash (`FluidUtil`):** Fixes `NullPointerException: Player item handler is null` and `MixinExtras ClassCastException` when filling the **Altar of Inspiration**, **Blood Containers**, or other fluid tanks with blood bottles (`@Inject` + `@Coerce` override providing a proper `PlayerInvWrapper`).
- **Entity & World Save Crash (`NBT Serialization`):** Fixes `IllegalStateException: Unregistered holder` caused by custom Vampirism `DeferredHolder` mob effects (`vampirism:sanguinare`, `vampirism:sunscreen`, etc.) during world autosaves or pressing `Esc`.
- **Altar Blood Visuals (Sodium / Iris / Shaders):** Renders visible blood surface particles inside the **Altar of Inspiration** scaled to the current fluid level, bypassing broken NeoForge `IDynamicBakedModel` rendering on Sodium/Iris.

### 🇷🇺 Русский
- **Вылет при заливке крови (`FluidUtil`):** Исправляет краши `Player item handler is null` и `MixinExtras ClassCastException` при наполнении **Алтаря вдохновения**, **Бочек с кровью** и других ёмкостей бутылками с кровью.
- **Вылет при автосейве и нажатии `Esc`:** Исправляет краш `IllegalStateException: Unregistered holder` от незарегистрированных эффектов Vampirism (`sanguinare`, `sunscreen` и др.) при сохранении сущностей и мира.
- **Отображение крови в алтаре (Sodium / Iris / Шейдеры):** Добавляет визуальный уровень крови внутри **Алтаря вдохновения** через кровавые партиклы, работающие поверх Sodium и шейдеров.

---

## 📥 Installation / Установка

1. Install **Fabric Loader** and **Fabric API** for **Minecraft 1.21.1**.
2. Download the latest `sanguinarefix-1.0.0.jar` from the **[Releases](https://github.com)** tab.
3. Drop it into your `.minecraft/mods` folder alongside `vampirism-fabric-1.10.11.jar`.
4. *(Tip)* Right-click the **Altar of Inspiration** **without Shift** while holding a Blood Bottle to fill it, and right-click with an **empty hand** to start the ritual.
