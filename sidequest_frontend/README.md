# 顺手 SideQuest — Android 前端起步框架

这是第一阶段使用的 Jetpack Compose 前端原型，重点是先完成四个页面的视觉框架、导航和基础交互。当前使用内置模拟数据，不包含真实短信/通知读取、AI 识别、地图导航或数据库持久化。

更多团队分工与项目说明见仓库文档：

- [`../docs/开发任务划分.md`](../docs/开发任务划分.md)
- [`../docs/前端框架说明.md`](../docs/前端框架说明.md)

## 技术栈

- Kotlin 2.3.21
- Android Gradle Plugin 8.13.2
- Gradle 8.13
- Jetpack Compose + Material 3
- Compose BOM 2026.09.00
- minSdk 26 / compileSdk 36 / Java 17

## 页面

1. **发现**：发现卡片、加入/忽略事项、粘贴文本并生成待确认事项。
2. **清单**：事项分类展示、状态筛选、新增、编辑、完成/撤销、删除。
3. **路线**：路线示意图、地点列表、上移/下移调整顺序、占位耗时展示。
4. **自证**：原始来源文本展示、待办状态和简单复盘统计。

## 运行方式

1. 确保已安装 JDK 17、Android SDK Platform 36，并建议使用最新版 Android Studio。
2. 仓库已补全 Gradle Wrapper（`gradlew`、`gradlew.bat`、`gradle/wrapper/gradle-wrapper.jar`），无需再手动执行 `gradle wrapper`。在项目根目录执行：

   ```powershell
   .\gradlew.bat assembleDebug
   ```

   macOS / Linux：

   ```bash
   ./gradlew assembleDebug
   ```

   首次执行会下载 Gradle 8.13；`gradle-wrapper.properties` 已配置发行包 SHA-256 校验。
3. 使用 Android Studio 打开 `sidequest_frontend` 项目根目录，等待 Gradle Sync 完成，再连接设备或启动模拟器运行。

> 构建验证说明：本次内容整理环境没有安装 JDK 与 Android SDK，因此未执行实际编译。首次在开发机 / Android Studio 中同步时，请确认版本与依赖可正常下载；若遇到构建问题，优先检查 Gradle Sync 输出。

## 当前代码结构

```text
app/src/main/java/com/sidequest/app/
├── MainActivity.kt
├── data/
│   └── SampleData.kt
├── model/
│   └── SideQuestModels.kt
└── ui/
    ├── SideQuestApp.kt
    ├── components/
    │   ├── CommonComponents.kt
    │   └── ImportTextDialog.kt
    ├── screens/
    │   ├── DiscoverScreen.kt
    │   ├── TasksScreen.kt
    │   ├── RouteScreen.kt
    │   └── ProofScreen.kt
    └── theme/
        ├── Color.kt
        └── Theme.kt
```

## 本次相对 ChatGPT 原始 ZIP 的完善

- 补齐 Gradle Wrapper 启动脚本和 wrapper JAR，并加入 Gradle 8.13 发行包 SHA-256 校验。
- 待办清单增加“编辑”能力：可修改事项名称、分类、地点、时间，导入生成的“待确认事项”也能通过编辑确认；修改结果会同步到首页计数、路线与自证页面。
- 发现页顶部星期文案由写死的 `SUNDAY` 改为按当前日期动态显示。
- 路线页耗时占位根据路线站点数量动态变化，不再固定显示 35 分钟。
- README 与任务分工文档整理为可直接在仓库中查阅的项目文档。

## 后续接入真实功能的位置

- **A（框架与首页）**：维护 `SideQuestApp.kt`、`DiscoverScreen.kt`、`CommonComponents.kt` 和主题；后续将发现卡接到业务层。
- **B（清单与数据）**：把 `TasksScreen.kt` 的内存状态操作替换成 ViewModel + Room Repository；当前已支持新增、编辑、删除、完成/撤销和状态筛选。
- **C（路线）**：把 `RouteScreen.kt` 的示意地图和手动排序替换为实际地点、距离与路线算法结果。
- **D（导入与自证）**：维护 `ImportTextDialog.kt`、`ProofScreen.kt`；后续把导入文本接入识别模块，并展示真实原文关联。

## 重要说明

- 当前新增、勾选、编辑、删除、导入、加入和忽略操作仅在 App 当前运行期间有效，重启后恢复示例数据。
- 路线图为示意绘制，不是真实地图；耗时仍是基于站点数量的演示占位。
- 识别原文是内置演示文本或用户手动输入，不代表已接入短信或通知权限。
- 这是团队第一阶段的前端起点，不是完整产品版本。
