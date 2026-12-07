# 欢迎玩《我的城市：现代生活！》
[![Modrinth](https://img.shields.io/modrinth/dt/citymod?logo=modrinth&label=Modrinth&color=00af5c)](https://modrinth.com/mod/citymod)
[![CurseForge](https://img.shields.io/badge/CurseForge-Citymod-f16436?logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/citymod-traffic-and-life)
[![MC百科](https://img.shields.io/badge/MC百科-14045-blue)](https://www.mcmod.cn/class/14045.html)
[![哔哩哔哩宣传片](https://img.shields.io/badge/Bilibili-宣传片-ff69b4?logo=bilibili)](https://www.bilibili.com/video/BV1VnuH6rE3L/)
[![QQ群](https://img.shields.io/badge/QQ群-983351260-12b7f5?logo=tencentqq)](https://qm.qq.com/q/iFJPfK1VnO)<br>
CityMod 是一个基于 **Architectury** 的 Minecraft 现代装饰模组，风格以**中国城市**为主：路牌与路面标线、护栏与路灯、公交站台、窗与幕墙、家具、家电（可开关）、灯具、杆件与建筑材料等。<br>
2.4.5以上版本包含《中国式学校》的内容。目前仍在迁移中，尚未完整。
---

## 1. 模组信息

- 项目地址：<https://github.com/lyza-1031/citymod_reborn>
- 下载：[MCMod](https://www.mcmod.cn/class/14045.html)（国内） / [Modrinth](https://modrinth.com/mod/citymod)（全球）
- 另有 [CurseForge](https://www.curseforge.com/minecraft/mc-mods/citymod-traffic-and-life) 可下载，但更新可能不及时。
- 交流：QQ 群 983351260（[点击加入](https://qm.qq.com/q/iFJPfK1VnO)）
- 开发方向：受「豹猫指示牌」竞争影响，本模组已转向**现代高模内饰**，交通类内容更新大幅推迟
- 历史：`0.2.16.0` 之前由 MCreator 制作；`0.2.16` 之后因 MCreator 工作区/环境问题持续 BUILD FAILED 而改用 Architectury 重写
- 本仓库不提供Release
---

## 2. 版本列表

| 工作区目录            | 实际分支               | Minecraft | 加载器            | 当前 mod 版本   | 方块数 | 状态                                     |
|-----------------------|------------------------|---|-------------------|-----------------|--------|------------------------------------------|
| `citymod_reborn`      | `release`              | 1.20.1 | Forge + Fabric    | 2.4.9（开发版） | 553    | 基准线，学校套件迁移中                   |
| `citymod_1.21.1`      | `1.21.1`               | 1.21.1 | NeoForge + Fabric | 2.4.3           | 501    | 版本适配分支，等待同步                   |
| `citymod_26.1.2`      | `26.1.2`               | 26.1 – 26.2 | NeoForge + Fabric | 2.4.3           | 501    | 版本适配分支（一个 jar 覆盖两个小版本）  |
| `citymod_26.3`        | `26.3`                 | 26.3 | NeoForge + Fabric | 2.4.3           | 501    | 版本适配分支                             |
| `citymod_1.21.8+`     | `1.21.11`              | 1.21.11 | NeoForge + Fabric | 2.1.0           | 356    | 中继工程，已归档                         |

方块数含仅作占位/兼容用途的方块；不含未注册的模型与贴图资源。

---
## 3. 兼容性相关

1. **0.x → 2.x（升级）**：2.x 对模组结构做了重写，**理论上**兼容 0.x 存档，但存在小范围功能异常；迁移前请备份存档，并先在副本上试开。
2. **2.x → 0.x（降级）**：**绝对不行**！即使不使用新功能，注册结构已经发生了变化，降级可能会损坏存档！
3. **跨 Minecraft 版本（1.20.1 ↔ 1.21.x ↔ 26.x）**：向上迁移可行，**向下不可逆**，跨大版本前务必备份。
4. **跨版本升级时请确认目标模组版本大于等于原有版本，否则会导致数据丢失！**
5. 2.4.5版本及之后与中国式学校模组同时安装会导致游戏无法启动！禁止将测试版用于主力生产环境！它们可能包含错误。

### 已知的 0.x → 2.x 功能异常：开启状态的电器无法关闭

- 原因：0.x 的“开/关”是**两个独立方块 ID**（如 `old_monitor_off` / `old_monitor_on`），切换靠 procedure 替换方块；2.x 改为**单一方块 + `POWERED` 状态**。
- 表现：0.x 存档中处于开启状态的电器，升级后仍是旧的 `*_on` / `*_poweron` 方块（2.x 保留为静态的“已废弃”方块），右击无反应，无法关闭。
- 处理：**不做兼容类**（为这些历史方块单独建类并不划算）。使用者侧的处理方式是**拆除后重新放置**；新放置的方块走 2.x 的开关逻辑，功能正常。

---

## 4. 构建说明

各分支均为 Architectury 三模块结构：`common` / `fabric` / `forge`（或 `neoforge`）。<br>
非 1.20.1 分支只在 **1.20.1 发布正式版后**才同步并构建。

| 分支 | JDK | Gradle Wrapper |
|---|---|---|
| `citymod_reborn`（1.20.1） | 17 | 8.11.1 |
| `citymod_1.21.1` | 21 | 8.10 |
| `citymod_1.21.8+`（1.21.11） | 21 | 9.6.1 |
| `citymod_26.1.2` / `citymod_26.3` | 25 | 9.6.1 |

```bash
# 在对应分支工作区根目录
./gradlew build
# 产物位置
#   fabric/build/libs/
#   forge/build/libs/      （1.20.1）
#   neoforge/build/libs/   （1.21.1 / 1.21.x / 26.x）
```

`gradle.properties` 中的 `mod_version`、`minecraft_version`、各加载器版本为唯一版本来源；改版本请改这里，不要改 `build.gradle`。
26.x 分支的 Gradle 分发包使用镜像地址（阿里云），遇到错误需自行调整。

---

## 5. 已知限制

1. **1.21.11**自 2.1.0 后已停更，不再更新维护。
2. **`schoolnext` 命名空间**：1.20.1 已把中国式学校内容并入并声明冲突，**不能**与原 SchoolNext 模组共存；其他分支在同步后会继承这一行为。
3. **0.x 开启状态电器**：见第 3 节，不提供自动兼容，建议拆除重放。
4. **26.x 由于 NeoForge 始终为alpha/beta**，属尝鲜线，建议使用Fabric版本，正式整合包建议优先 1.20.1 / 1.21.1。
5. 模组不包含数据生成（datagen），方块状态、模型、语言文件均为手写资源；新增方块需同时补 `blockstates` / `models` / `textures` / `lang`。
6. 在部分环境下可能导致渲染异常，建议安装`Sodium`/`Embeddium`和`ModernUI`以优化此现象。
---

## 6. 许可证与整合包政策

- 代码：**LGPL v3**
- 资源与 jar：**CC-BY-NC 4.0**
- 0.x（MCreator 版本）为 **GPLv3**
- 在遵守上述协议（尤其**禁止商业化**）的前提下，可自由修改、分发、制作附属；把本模组加入整合包无需另行授权。
- 严禁在商业化整合包中直接包含模组本体！如有需求请联系作者授权！
- 使用本模组的存档不受商业化限制
- 因部分平台页面不支持CC-BY-NC 4.0而仅登记代码协议，资源仍适用 CC-BY-NC 4.0

---

## 7. 反馈

- Bug 反馈 / 功能请求：仓库 Issue 模板（`bug-report` / `feature-request`）
- 也欢迎加入QQ群进行反馈
- 反馈时请附带：游戏版本、加载器与版本、模组版本、日志（`latest.log` / `crash-report`）、复现步骤
- 如果你没有阅读 MCMOD 网站的 FAQ 部分或提出了 Issue 模板内明确列出的不受理部分，Issue 会在无回复的情况下被直接关闭！
