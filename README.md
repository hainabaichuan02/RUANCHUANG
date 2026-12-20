# RUANCHUANG — 顺手 SideQuest

> 软创项目：把零碎提醒、消息和待办，顺手变成清晰的小行动。

本仓库基于 ChatGPT 对话《开发任务划分》整理与完善。对话内容包括两部分：

1. 四个成员 A/B/C/D 在五个开发阶段中的具体分工、验收标准与开发管理建议。
2. “顺手 SideQuest”第一阶段 Android（Kotlin + Jetpack Compose）前端框架源码，以及 `README.md` 开发说明。

整理后，本仓库同时保存了完整的开发任务文档、前端框架说明和可直接用 Android Studio 打开的 `sidequest_frontend` 工程。

## 仓库结构

```text
RUANCHUANG/
├── README.md                     # 本文件：项目索引与结果概览
├── docs/
│   ├── 开发任务划分.md            # 五阶段 × A/B/C/D 的完整任务与验收
│   └── 前端框架说明.md            # 页面、结构、成员分工、边界与完善记录
└── sidequest_frontend/           # Android 前端起步工程
    ├── gradlew / gradlew.bat
    ├── gradle/wrapper/           # 已补全 Gradle Wrapper 及校验和
    ├── app/src/main/...          # Kotlin + Jetpack Compose 源码
    └── README.md                 # 工程内运行与开发说明
```

## 文档入口

- [开发任务划分](docs/开发任务划分.md)
- [前端框架说明](docs/前端框架说明.md)
- [Android 工程 README](sidequest_frontend/README.md)

## 当前结果概览

### 1. 开发任务划分

已完整整理 ChatGPT 给出的五阶段任务安排：

| 阶段 | 目标 | 当前状态 |
| --- | --- | --- |
| 第一阶段 | 项目搭建与基础框架 | 基本完成（前端起步工程已提供） |
| 第二阶段 | 前端页面与交互完善 | 部分完成（基础交互已实现，详情/分组/真实路线信息待补） |
| 第三阶段 | 基础后端与业务逻辑开发 | 未开始（仍为内存模拟数据） |
| 第四阶段 | 模块整合与完整流程开发 | 未开始 |
| 第五阶段 | 视觉优化、功能测试与初期交付 | 未开始 |

每个阶段中 A、B、C、D 的具体任务、验收标准、阶段投入比例和开发管理建议见 [`docs/开发任务划分.md`](docs/开发任务划分.md)。

### 2. 前端框架

`sidequest_frontend` 已包含四个页面：

- **发现**：发现卡片展示、加入/忽略、粘贴消息/手动导入、生成待确认事项。
- **清单**：状态筛选、新增、编辑、删除、完成/撤销、分类/地点/时间展示。
- **路线**：示意地图、地点与路线卡片、顺序调整、占位耗时展示。
- **自证**：原始来源文本、事项状态、复盘统计。

当前数据仅保存在运行期间的内存中；数据库、AI/规则识别、真实地图与导航尚未接入。详见 [`docs/前端框架说明.md`](docs/前端框架说明.md)。

## 相对 ChatGPT 原始输出补充完善的内容

- 补齐 Gradle Wrapper（`gradlew`、`gradlew.bat`、`gradle-wrapper.jar`）并加入 Gradle 8.13 发行包 SHA-256 校验，解决原始压缩包不能直接执行 `./gradlew` 的问题。
- 待办清单增加编辑功能，可修改事项名称、分类、地点、时间，导入生成的“待确认事项”也可直接编辑确认。
- 发现页星期文案改为按当前日期动态生成。
- 路线页耗时占位改为随站点数量变化，不再固定显示 35 分钟。
- 将对话中的任务分工、前端框架结构、成员代码归属、功能边界与后续计划整理成仓库文档。

## 快速开始

环境要求：JDK 17、Android SDK Platform 36、Android Studio（建议最新版）。

```powershell
cd sidequest_frontend
.\gradlew.bat assembleDebug
```

macOS / Linux：

```bash
cd sidequest_frontend
./gradlew assembleDebug
```

也可以直接使用 Android Studio 打开 `sidequest_frontend` 目录，等待 Gradle Sync 后运行。

> 构建验证说明：本次内容整理环境没有安装 JDK、Android SDK 和 Gradle，因此未执行真实编译。首次同步时请以 Android Studio / Gradle 输出为准。

## 说明

- 本仓库是从 ChatGPT 对话和其生成的 `SideQuest_Android_Frontend_Starter.zip` 整理的团队起步版本，不是完整产品。
- 所有 A/B/C/D 分工均保留对话原意；“完善”主要集中在前端框架工程补全、少量交互完善和文档整理，没有虚构未完成的数据库、识别或地图能力。
- 团队成员增减或阶段调整时，建议同步更新 `docs/开发任务划分.md`，避免任务与代码状态不一致。
