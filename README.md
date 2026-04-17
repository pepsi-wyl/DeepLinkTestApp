# DeepLink Test App

一个 Android 测试应用，用于测试 Deep Link 连续触发场景。

## 功能

- **Tab 切换界面** - ViewPager2 + TabLayout，支持多个目标配置
- **预设配置** - reeleasy、palmbox 两个预设 Tab
- **自定义输入** - 支持手动输入 Deep Link、包名、Activity
- **可配置触发** - 自定义触发次数和间隔时间
- **两种触发方式**：
  - 方式1: Intent.ACTION_VIEW - 模拟浏览器行为
  - 方式2: 直接 Intent - 直接指定目标 Activity 和包名
- **实时日志** - 界面显示触发日志，所有 Tab 共用

## 界面结构

```
┌─────────────────────────────────────────────────────┐
│  [reeleasy]  │  [palmbox]  │  [自定义]     ← Tab    │
├─────────────────────────────────────────────────────┤
│              配置信息 / 输入框                       │
│              触发次数 / 触发间隔                      │
│              方式1 / 方式2 按钮                      │
├─────────────────────────────────────────────────────┤
│              日志区域（共用）                        │
└─────────────────────────────────────────────────────┘
```

## 构建

```bash
./gradlew assembleDebug
```

## 安装

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 使用方法

1. 安装此测试应用到测试设备
2. 安装目标应用（reeleasy 或 palmbox）
3. 打开 DeepLink Test App
4. 选择 Tab（reeleasy / palmbox / 自定义）
5. 设置触发次数和间隔（默认 2 次，300ms）
6. 点击"方式1"或"方式2"按钮进行测试
7. 观察界面日志和目标应用行为

## 预设 Deep Link

| 目标 | Deep Link |
|------|-----------|
| reeleasy | `reeleasy://reeleasy?page=ShortPlay&playId=1001082&referrer=utm_source%3Dtiktok` |
| palmbox | `palmbox://palmbox?page=ShortPlay&playId=1001082&referrer=utm_source%3Dtiktok` |

## 查看日志

```bash
adb logcat | grep -E "DeepLinkTest"
```

## 项目结构

```
com.deeplinktest/
├── contract/
│   └── DeepLinkTrigger.kt      # Fragment 与 Activity 通信接口
├── model/
│   └── TargetConfig.kt         # 配置数据模型
├── ui/
│   ├── MainActivity.kt         # 主 Activity
│   ├── adapter/
│   │   └── TargetPagerAdapter.kt  # ViewPager Adapter
│   └── fragment/
│       ├── PresetFragment.kt   # 预设配置基类
│       ├── ReeleasyFragment.kt # reeleasy Tab
│       ├── PalmboxFragment.kt  # palmbox Tab
│       └── CustomFragment.kt   # 自定义 Tab
```

## 技术栈

- minSdk: 24
- targetSdk: 35
- Kotlin: 2.1.0
- ViewBinding
- ViewPager2 + TabLayout
- Coroutines