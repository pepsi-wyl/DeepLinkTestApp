# DeepLink Test App

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com)
[![MinSDK](https://img.shields.io/badge/minSDK-24-orange.svg)](https://developer.android.com/about/versions/android-7.0)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.0-blue.svg)](https://kotlinlang.org)

一个用于测试 Android Deep Link 连续触发场景的开发调试工具。

## 背景

在实际开发中，有时需要测试同一 Deep Link 在短时间内多次触发的情况，例如：
- 验证应用的防重复处理逻辑
- 测试 Activity 的启动模式行为
- 模拟用户快速点击场景

本工具提供了便捷的界面来配置和触发 Deep Link，支持自定义次数和间隔。

## 功能特性

| 特性 | 说明 |
|------|------|
| 多目标配置 | 支持 reeleasy、palmbox 预设，以及完全自定义 |
| 可编辑配置 | Deep Link、包名、Activity 均可实时编辑 |
| 自定义触发 | 可设置触发次数（默认 2）和间隔（默认 300ms） |
| 双触发方式 | Intent.ACTION_VIEW（浏览器行为）和直接 Intent |
| 实时日志 | 所有触发结果实时显示在界面底部 |

## 界面预览

```
┌─────────────────────────────────────────────────────┐
│        Deep Link 测试工具（标题居中）                │
├─────────────────────────────────────────────────────┤
│  [reeleasy]  │  [palmbox]  │  [自定义]    ← Tab    │
├─────────────────────────────────────────────────────┤
│  目标包名:    [可编辑输入框]                        │
│  Deep Link:   [可编辑输入框]                        │
│  Activity:    [可编辑输入框]                        │
│  触发次数:    [2]                                   │
│  触发间隔:    [300] ms                              │
│                                                     │
│  [方式1: Intent.ACTION_VIEW]   ← 绿色按钮          │
│  [方式2: 直接 Intent]           ← 蓝色按钮          │
├─────────────────────────────────────────────────────┤
│  日志输出                        [清空]             │
│  ─────────────────────────────                      │
│  [时间戳] App 已启动                                │
│  [时间戳] 次数: 2, 间隔: 300 ms                     │
│  [时间戳] 方式1 第1次触发成功                       │
│  ...                                                │
└─────────────────────────────────────────────────────┘
```

## 快速开始

### 构建

```bash
git clone https://github.com/pepsi-wyl/DeepLinkTestApp.git
cd DeepLinkTestApp
./gradlew assembleDebug
```

### 安装

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### 使用步骤

1. 安装本应用到测试设备
2. 安装目标应用（如 reeleasy、palmbox）
3. 选择对应 Tab 或使用自定义配置
4. 编辑配置参数（可选）
5. 设置触发次数和间隔
6. 点击触发按钮
7. 观察日志输出和目标应用行为

## 预设配置

| Tab | Package | Deep Link |
|-----|---------|-----------|
| reeleasy | `com.worklife.reeleasy` | `reeleasy://reeleasy?page=ShortPlay&playId=1001082...` |
| palmbox | `com.yunpoly.palmbox` | `palmbox://palmbox?page=ShortPlay&playId=1001082...` |

预设配置均可编辑，方便临时修改测试。

## 触发方式说明

### 方式1: Intent.ACTION_VIEW

模拟浏览器或外部应用打开链接的行为：
```kotlin
Intent(Intent.ACTION_VIEW, Uri.parse(deepLink))
    .addCategory(Intent.CATEGORY_BROWSABLE)
```

### 方式2: 直接 Intent

直接指定目标 Activity，绕过系统解析：
```kotlin
Intent().apply {
    data = Uri.parse(deepLink)
    setClassName(packageName, activityName)
}
```

## 项目结构

```
app/src/main/java/com.deeplinktest/
├── contract/
│   └── DeepLinkTrigger.kt       # 通信接口
├── model/
│   └── TargetConfig.kt          # 数据模型
└── ui/
    ├── MainActivity.kt          # 主界面
    ├── adapter/
    │   └── TargetPagerAdapter.kt
    └── fragment/
        ├── PresetFragment.kt    # 预设基类
        ├── ReeleasyFragment.kt
        ├── PalmboxFragment.kt
        └── CustomFragment.kt    # 自定义配置
```

## 技术栈

| 技术 | 版本 |
|------|------|
| Kotlin | 2.1.0 |
| minSdk | 24 (Android 7.0) |
| targetSdk | 35 (Android 15) |
| ViewBinding | ✓ |
| ViewPager2 | 1.1.0 |
| Material Components | 1.12.0 |
| Coroutines | ✓ |

## 日志查看

```bash
# 界面日志（应用内实时显示）
# Logcat 日志
adb logcat | grep "DeepLinkTest"
```

## License

MIT License - 自由使用和修改

## Author

[@pepsi-wyl](https://github.com/pepsi-wyl)