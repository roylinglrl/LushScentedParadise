# 芬芳茶园 · 植物种子种植指南

> 本文整理「芬芳茶园」创造模式分类（`lushscentedparadise_nature`）里所有**可种植的植物种子/繁殖体**的种植方式，按**种植土壤**分组。物品 ID 用英文标注，方便对照代码与 JEI。

---

## 一、速查表

| 种子 / 繁殖体 | 中文 | 种植土壤 | 收获方式 |
|---|---|---|---|
| `green_tea_seeds` 等 6 种茶叶种子 | 绿茶/红茶/白茶/乌龙茶/普洱/薄荷 | **耕地** | 打碎 |
| `licorice_seeds` `astragalus_seeds` `verbena_seeds` | 甘草/黄芪/马鞭草 | **耕地** | 打碎 |
| `ginger` `burdock` `kudzu` `poria` `flax` | 姜/牛蒡/葛根/茯苓/亚麻 | **耕地** | 打碎 |
| `coffee_fruit` | 咖啡果 | **草方块 / 泥土 / 灰化土 / 砂土** | 右键采收 |
| `vanilla_seeds` | 香子兰种子 | **草方块 / 泥土 / 耕地** | 徒手右键（或打碎） |
| `star_silver_seed` | 星银花种子 | **耕地** | 长成星银花簇后剪收 |
| `abyss_silence_mushroom` | 深渊沉寂蘑菇 | **任意实心方块** | 骨粉催生成大蘑菇 |

---

## 二、需要耕地（Farmland）的作物

这些作物全部继承原版 `CropBlock`，**必须种在耕地上**（和原版小麦一致）。生长走原版随机刻逻辑：

- **光照 ≥ 9 才会生长**（低于 8 或见天空仅能存活、不长）。
- 耕地**湿润（4 格内有水）**时生长更快。

### 2.1 茶叶类（种子与叶子分离）

| 种子 | 成熟掉落 | 未成熟掉落 |
|---|---|---|
| `green_tea_seeds` 绿茶 | `green_tea_leave` + 种子 | 种子 |
| `black_tea_seeds` 红茶 | `black_tea_leave` + 种子 | 种子 |
| `white_tea_seeds` 白茶 | `white_tea_leave` + 种子 | 种子 |
| `oolong_tea_seeds` 乌龙茶 | `oolong_tea_leave` + 种子 | 种子 |
| `puer_tea_seeds` 普洱 | `puer_tea_leave` + 种子 | 种子 |
| `mint_seeds` 薄荷 | `mint_leave` + 种子 | 种子 |

### 2.2 草药类（种子与根茎分离）

| 种子 | 成熟掉落 | 未成熟掉落 |
|---|---|---|
| `licorice_seeds` 甘草 | `licorice_root` + 种子 | 种子 |
| `astragalus_seeds` 黄芪 | `astragalus_root` + 种子 | 种子 |
| `verbena_seeds` 马鞭草 | `verbena` + 种子 | 种子 |

### 2.3 根茎类（种子 = 收获物，同一个物品）

这几种的“种子”就是作物本身（`ItemNameBlockItem`），种下去、成熟后打碎掉回同名物品，可反复重种。其中姜/牛蒡/葛根/茯苓还可直接食用。

| 物品 | 中文 | 说明 |
|---|---|---|
| `ginger` | 姜 | 可食用，可种植 |
| `burdock` | 牛蒡 | 可食用，可种植 |
| `kudzu` | 葛根 | 可食用，可种植 |
| `poria` | 茯苓 | 可食用，可种植 |
| `flax` | 亚麻 | 可种植（不可食用） |

> 提示：姜/牛蒡/葛根/茯苓既**能种植**也**能吃**。右键耕地会种下，右键非耕地（空气/其他方块）则会**吃下去**——注意别把种子吃了。

---

## 三、种在草/泥土上的作物

这些作物重写了 `canSurvive`，不依赖耕地，直接种在草方块或泥土上。

### 3.1 咖啡 `coffee_fruit`

- **土壤**：草方块 `grass_block` / 泥土 `dirt` / 灰化土 `podzol` / 砂土 `coarse_dirt`。
- **生长**：7 个阶段（age 0~6），每随机刻 1/5 概率成长，**不要求光照**（暗处也能长）。
- **收获**：成熟（age 6）后**右键**，掉落 `coffee_fruit` 3~5 个，植株重置回 age 4，可反复采收。
- 咖啡果烘烤/加工后得到咖啡豆、咖啡粉，用于制作咖啡饮品。

### 3.2 香子兰 `vanilla_seeds`

- **土壤**：草方块 / 泥土 / 耕地。
- **生长**：8 个阶段（age 0~7），每随机刻 1/5 概率成长（**光照 ≥ 9**）。
- **收获**：成熟（age 7）后**徒手右键**，掉落 `vanilla_pod` 1~3 个，植株重置回 age 3，可反复采收（甜浆果式灌木，无需剪刀）。
- 直接**打碎**也会掉 `vanilla_pod`（成熟时）；未成熟打碎掉回 `vanilla_seeds`。
- 香草荚晾晒后得到干香草荚，是香草糖浆、香草甜点的原料。

---

## 四、星银花 `star_silver_seed`

- **土壤**：耕地（继承 `CropBlock`）。
- **生长**：4 个阶段（age 0~3），每随机刻**必定 +1 阶段**（不受光照、土壤速度影响，长得很快）。
- **结果**：长到 age 3 后，会在**正上方一格**长出「星银花簇」（`star_silver_cluster`）。
- **收获**：花簇继续成长（age 0~3，每随机刻 30% 概率 +1），到 age 3 后用**星银剪**（`star_silver_shears`）右键剪下，掉落 `star_silver_flower_crop`，花簇重置回 age 0，可反复剪。
- 花簇必须长在星银花植株正上方，下方植株被破坏时花簇也会消失。

---

## 五、深渊沉寂蘑菇 `abyss_silence_mushroom`

- **土壤**：**任意实心方块**（`isSolid` 即可，如石头、泥土、木板等）。
- **生长**：本身不随机生长。
- **收获**：手持**骨粉右键**，25% 概率催生成「深渊沉寂大蘑菇」（5~6 格高，菌盖 + 菌柄）。

---

## 六、野生植物（世界生成，不可种植）

以下「野生」变体由**世界生成**，玩家**不能手动种植**，破坏后掉落对应种子：

| 野生植物 | 掉落 |
|---|---|
| `wild_tea` 野茶 | 按权重掉各种茶叶种子：绿茶 30 / 红茶 25 / 白茶 20 / 普洱 10 / 乌龙茶 8 |
| `wild_mint` 野薄荷 | `mint_seeds` |
| `wild_licorice` 野甘草 | `licorice_seeds` |
| `wild_astragalus` 野黄芪 | `astragalus_seeds` |
| `wild_verbena` 野马鞭草 | `verbena_seeds` |
| `wild_ginger` 野姜 | `ginger` |
| `wild_burdock` 野牛蒡 | `burdock` |
| `wild_kudzu` 野葛根 | `kudzu` |
| `wild_poria` 野茯苓 | `poria` |
| `wild_flax` 野亚麻 | `flax` |
| `wild_coffee` 野咖啡 | `coffee_fruit` |
| `wild_vanilla` 野香子兰 | `vanilla_seeds` |

星银花的野生形态 `star_silver_flower`（`STAR_SILVER_FLOWER_ITEM`）则**附着在星银矿石**上生成，破坏掉落 `star_silver_seed`。

---

## 七、基础花卉（装饰 / 制茶原料）

以下花卉是普通 `FlowerBlock`，像原版花一样种在草方块/泥土上，主要用于装饰、酿茶（配合茶壶）：

`violet` 紫罗兰、`hibiscus` 木槿、`herbaceous_peony` 牡丹、`jasmine` 茉莉、`lavender` 薰衣草、`lily` 百合、`safflower` 红花、`snow_lotus` 雪莲、`marigold` 金盏花、`oenothera_lindheimeri` 山桃草、`perilla` 紫苏、`honeysuckle` 忍冬。

---

## 附：种子获取途径总结

1. **野外采集**：破坏对应「野生」植物（见第六节）。
2. **创造模式**：直接取用「芬芳茶园」分类（`lushscentedparadise_nature`）里的种子。
3. **循环种植**：耕地作物成熟打碎后必掉回种子，可无限续种。
