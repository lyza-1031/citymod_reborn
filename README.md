# 欢迎玩《我的城市：现代生活！》
[![Modrinth](https://img.shields.io/modrinth/dt/citymod?logo=modrinth&label=Modrinth&color=00af5c)](https://modrinth.com/mod/citymod)
[![CurseForge](https://img.shields.io/badge/CurseForge-Citymod-f16436?logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/citymod-traffic-and-life)
[![MC百科](https://img.shields.io/badge/MC百科-14045-blue)](https://www.mcmod.cn/class/14045.html)
[![哔哩哔哩宣传片](https://img.shields.io/badge/Bilibili-宣传片-ff69b4?logo=bilibili)](https://www.bilibili.com/video/BV1VnuH6rE3L/)
[![QQ群](https://img.shields.io/badge/QQ群-983351260-12b7f5?logo=tencentqq)](https://qm.qq.com/q/iFJPfK1VnO)
[![代码许可证](https://img.shields.io/badge/LICENSE(CODE)-GPL_v3-blue)](https://github.com/lyza-1031/citymod_reborn/blob/release/LICENSE.txt)
[![资源许可证](https://img.shields.io/badge/LICENSE(ASSETS/JARS)-CC_BY_NC_SA_4.0-red)](https://github.com/lyza-1031/citymod_reborn/blob/release/LICENSE.txt)<br>


CityMod 是一个基于 **Architectury** 的 Minecraft 现代装饰模组，风格以**中国城市**为主：路牌与路面标线、护栏与路灯、公交站台、窗与幕墙、家具、家电（可开关）、灯具、杆件与建筑材料等。<br>
《中国式学校》的内容自 1.20.1 的 `2.4.5` 起并入本模组，目前仍在迁移中，尚未完整。

**当前版本：** 1.20.1 主线为 `2.5.6`；其余分支为 `2.5.0`（等 1.20.1 下一次正式发布后同步）。

---

## 1. 模组信息

| 项目 | 内容 |
|---|---|
| 支持版本 | 1.20.1、1.21.1、26.1 – 26.2、26.3、26.4（1.21.11 已停更） |
| 加载器 | Forge / Fabric（1.20.1）；NeoForge / Fabric（1.21.1 及 26.x） |
| 依赖 | Architectury API（必需）；Sodium / Embeddium、ModernUI（可选，见 §6） |
| 许可证 | 代码 **GPLv3**；资源与 jar **CC BY-NC-SA 4.0**（适用于全部版本，详见 §7） |
| 项目地址 | <https://github.com/lyza-1031/citymod_reborn> |
| 下载 | [MCMod](https://www.mcmod.cn/class/14045.html)（国内） / [Modrinth](https://modrinth.com/mod/citymod)（全球） |
| 备用下载 | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/citymod-traffic-and-life)，更新可能不及时 |
| 交流 | QQ 群 983351260（[点击加入](https://qm.qq.com/q/iFJPfK1VnO)） |

- 开发方向：受「豹猫指示牌」竞争影响，本模组已转向**现代高模内饰**，交通类内容更新大幅推迟。
- 历史：`0.2.16.0` 之前由 MCreator 制作；`0.2.16` 之后因 MCreator 工作区/环境问题持续 BUILD FAILED，改用 Architectury 重写。
- 本仓库不提供 Release，发布版请从上方下载链接获取。

---

## 2. 版本列表

| 工作区目录        | 实际分支   | Minecraft     | 加载器            | 当前 mod 版本 | 方块数 | 状态                                   |
|-------------------|------------|---------------|-------------------|---------------|--------|----------------------------------------|
| `citymod_reborn`  | `release`  | 1.20.1        | Forge + Fabric    | 2.5.6         | 684    | **主线**，学校套件同步目标             |
| `citymod_1.21.1`  | `1.21.1`   | 1.21.1        | NeoForge + Fabric | 2.5.0         | 651    | 版本适配分支，待同步 2.5.6             |
| `citymod_26.1.2`  | `26.1.2`   | 26.1 – 26.2   | NeoForge + Fabric | 2.5.0         | 651    | 版本适配分支（一个 jar 覆盖两个小版本） |
| `citymod_26.3`    | `26.3`     | 26.3          | NeoForge + Fabric | 2.5.0         | 651    | 版本适配分支，待同步 2.5.6             |
| `citymod_26.4`    | `26.4`     | 26.4          | NeoForge + Fabric | 2.5.0         | 651    | 版本适配分支，待同步 2.5.6             |
| `citymod_1.21.8+` | `1.21.11`  | 1.21.11       | NeoForge + Fabric | 2.1.0         | 356    | 中继工程，已归档停更                   |
| `citymod_legacy`  | 无 Git     | 1.20.1        | Forge             | 0.2.16        | —      | MCreator 旧版，仅作存档迁移参考        |

- 方块数为注册数（`BlockRegistry` + `SchoolnextRegistry`），含仅作占位/兼容用途的方块；不含未注册的模型与贴图资源。
- **选哪个版本**：内容最全、最稳的是 1.20.1；1.21.1 次之；26.x 属尝鲜线（NeoForge 仍为 beta）。
- `0.x` 指表中的 MCreator 旧版（`citymod_legacy`，无 Git 历史），与 2.x 注册结构已不兼容，仅用于理解存档迁移问题，不再更新。
- `citymod_1.21.8+` 起于 1.21.8，是通往 26.x 的**中继工程**：build 跑通后原地升级到 1.21.11，26.x 出正式版后其生命周期即结束，因此停在 `2.1.0`。

---

## 3. 兼容性相关

1. **0.x → 2.x（升级）**：2.x 对模组结构做了重写，**理论上**兼容 0.x 存档，但仍有小范围功能异常（见下）。迁移前请备份存档，并先在副本上试开。
2. **2.x → 0.x（降级）**：**绝对不行**。即使不使用新功能，注册结构已经变化，降级可能导致数据丢失。
3. **跨 Minecraft 版本（1.20.1 ↔ 1.21.x ↔ 26.x）**：向上迁移可行，**向下不可逆**，跨大版本前务必备份。
4. **跨版本升级时，请确认目标模组版本 ≥ 原有版本**，否则会导致数据丢失。
5. **不能与原「中国式学校」（SchoolNext）模组共存**：1.20.1 的 `2.4.5` 及之后版本已并入其内容并声明冲突。Forge 端检测到 `schoolnext` 会直接抛异常并给出中文提示（Forge 1.20.1 的依赖错误处理会直接结束游戏进程，故改用运行时拦截）；Fabric 端通过 `breaks` 声明阻止加载。其他分支同步后继承同一行为。
6. 测试版（未进入正式版阶段的构建）请勿用于主力生产环境，它们可能包含错误。

### 0.x → 2.x 已知功能异常：开启状态的电器无法关闭

- 原因：0.x 的“开/关”是**两个独立方块 ID**（如 `old_monitor_off` / `old_monitor_on`），切换靠 procedure 替换方块；2.x 改为**单一方块 + `POWERED` 状态**。
- 表现：0.x 存档中处于开启状态的电器，升级后仍是旧的 `*_on` / `*_poweron` 方块（2.x 保留为静态的“已废弃”方块），右击无反应，无法关闭。
- 处理：**不做兼容类**（为这些历史方块单独建类并不划算）。使用者侧的处理方式是**拆除后重新放置**，新放置的方块走 2.x 的开关逻辑，功能正常。
- 遗留在存档里的旧门类方块（`schoolnext:classroom_door`）是例外：它被有意保留为可开关的门，避免升级后玩家被堵在房间门口。
- 服务器可在全局关闭开关功能（见 §5 的 `allowpower`），避免玩家反复误触旧方块。

---

## 4. 构建说明

各分支均为 Architectury 三模块结构：`common` / `fabric` / `forge`（或 `neoforge`）。<br>
**同步规则**：非 1.20.1 分支只在 1.20.1 发布正式版后才同步并构建；其后的补丁版本不一定立即下发，以各分支实际版本为准（见 §2）。

| 分支 | JDK | Gradle Wrapper | 分发地址 |
|---|---|---|---|
| `citymod_reborn`（1.20.1） | 17 | 8.11.1 | 官方 |
| `citymod_1.21.1` | 21 | 8.10 | 官方 |
| `citymod_1.21.8+`（1.21.11） | 21 | 9.6.1 | 阿里云镜像 |
| `citymod_26.1.2` / `26.3` / `26.4` | 25 | 9.6.1 | 阿里云镜像 |

```bash
# 在对应分支工作区根目录
./gradlew build
# 产物位置
#   fabric/build/libs/
#   forge/build/libs/      （1.20.1）
#   neoforge/build/libs/   （1.21.1 / 1.21.11 / 26.x）
```

- `gradle.properties` 中的 `mod_version`、`minecraft_version`、各加载器版本为唯一版本来源；改版本请改这里，不要改 `build.gradle`。
- 26.x 分支使用阿里云镜像分发 Gradle，镜像不可用时需自行替换 `gradle-wrapper.properties` 中的 `distributionUrl`。
- 26.x 需要 **Java 25** 运行游戏（原版强制要求），编译同样是 `release = 25`。

---

## 5. 服务端与管理员命令

1.20.1 的 `2.5.3` 起提供 `/citymod` 命令，需要**权限等级 2**（OP）。开关状态按世界保存在 `citymod_settings` 中，重启后保留。

| 命令 | 作用 |
|---|---|
| `/citymod` | 查看两个开关的当前状态 |
| `/citymod killitemkey <true\|false>` | 是否允许用快捷键清理掉落物，默认 `true` |
| `/citymod allowpower <true\|false>` | 是否允许开关电器（`POWERED` 方块），默认 `true` |

- 清理掉落物由客户端快捷键触发、服务端校验权限与开关后执行；关闭 `killitemkey` 后普通玩家无法再用该快捷键。
- `allowpower false` 仅拦截**玩家手动开关**，不会改变方块已有的开关状态，适合旧存档里有大量“关不掉的电器”的服务器临时止损。

---

## 6. 已知限制

1. **`1.21.11`** 自 `2.1.0` 后已停更，不再维护。
2. **`schoolnext` 命名空间**：1.20.1 已把中国式学校内容并入并声明冲突，**不能**与原 SchoolNext 模组共存；其他分支同步后继承这一行为（详见 §3.5）。
3. **0.x 开启状态电器**：见 §3，不提供自动兼容，建议拆除重放。
4. **26.x 的 NeoForge 仍处于 beta**，属尝鲜线；整合包建议优先 1.20.1 / 1.21.1，26.x 优先选 Fabric 版本。
5. 模组**不包含数据生成（datagen）**，方块状态、模型、语言文件均为手写资源；新增方块需同时补 `blockstates` / `models` / `textures` / `lang`。
6. 模组**不提供合成配方**，定位是装饰与建造，方块主要在创造模式中获取。
7. 模组**移除了全部战利品表**：所有方块破坏后都不会掉落自身物品，旧存档里已经放置好的方块拆除后同样不返还。这是刻意的取舍——避免每新增或改动一个方块都要同步维护一整套战利品表，长期成本不划算。请据此规划建造，不要指望拆掉建筑回收方块。
8. 部分环境下可能出现渲染异常，建议安装 `Sodium`（Fabric）/ `Embeddium`（Forge、NeoForge）与 `ModernUI` 缓解。
9. 内置高清资源包（`resourcepacks/hd_resources`）目前仅覆盖部分屏幕类贴图，其余仍为原版分辨率。

---

## 7. 许可证与整合包政策

- 代码：**GPLv3**
- 资源与 jar：**CC BY-NC-SA 4.0**（适用于所有版本，含历史版本与全部分支）
- `0.x`（MCreator 版本）：**GPLv3**（与 2.x 代码协议一致）
- `LICENSE.txt` 为准绳。**上述协议适用于本模组的所有版本**——0.x、各 2.x 发布版、以及今后版本一律按此执行。早期页面或 jar 元数据里出现过的 `CC BY-NC 4.0` / `LGPL v3` 字样均按笔误处理，以本协议为准。
- **为什么改**：把资源改为「相同方式共享」（SA），并把代码协议与 `LICENSE.txt` 统一为 GPLv3。前者是因为未经授权**倒卖本模组资源与 jar** 的情况比较猖獗——直接拿资源改个名打包出售；SA 要求修改后的资源必须以同一协议继续开放，这类二次闭源倒卖就不再允许。
- 在遵守上述协议（尤其**禁止商业化**、**衍生资源保持同一协议**）的前提下，可自由修改、分发、制作附属；把本模组加入整合包无需另行授权。
- 严禁在商业化整合包中直接包含模组本体！如有需求请联系作者授权！
- 使用本模组的存档不受商业化限制。
- 因部分平台页面不支持 CC BY-NC-SA 4.0，仅登记了代码协议，**资源仍适用 CC BY-NC-SA 4.0**。

---

## 8. 反馈

- Bug 反馈 / 功能请求：仓库 Issue 模板（`bug-report` / `feature-request`）。
- 也欢迎加入 QQ 群反馈。
- 反馈时请附带：游戏版本、加载器与版本、模组版本、日志（`latest.log` / `crash-report`）、复现步骤。
- 若未阅读 MCMOD 网站的 FAQ，或提出的是 Issue 模板内明确列出的不受理内容，Issue 会在无回复的情况下被直接关闭。
