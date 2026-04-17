# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

这是一个用于测试 Android Deep Link 连续触发场景的开发调试工具。支持配置不同目标应用（reeleasy、palmbox 等），并可自定义触发次数和间隔，测试两种不同的 Intent 触发方式。

## 构建和运行命令

### 构建 Debug APK
```bash
./gradlew assembleDebug
```

### 安装到设备
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### 查看日志
```bash
# 应用内日志实时显示在界面底部
# Logcat 日志
adb logcat | grep "DeepLinkTest"
```

### 运行测试
```bash
./gradlew test                    # 本地单元测试
./gradlew connectedAndroidTest     # 设备上的 instrumentation 测试
```

## 项目架构

```
app/src/main/java/com.deeplinktest/
├── contract/
│   └── DeepLinkTrigger.kt       # Fragment 与 Activity 通信接口（log/clearLog）
├── model/
│   └── TargetConfig.kt          # 配置数据类（name/deepLink/targetPackage/targetActivity）
└── ui/
    ├── MainActivity.kt          # 主 Activity：管理 ViewPager2 和共享日志输出
    ├── adapter/
    │   └── TargetPagerAdapter.kt # ViewPager2 Adapter，管理 3 个 Fragment（reeleasy/palmbox/自定义）
    └── fragment/
        ├── PresetFragment.kt    # 预设配置 Fragment 基类：核心触发逻辑
        ├── ReeleasyFragment.kt  # 继承 PresetFragment，reeleasy 预设
        ├── PalmboxFragment.kt   # 继承 PresetFragment，palmbox 预设
        └── CustomFragment.kt    # 自定义配置 Fragment
```

### 核心设计模式

- **PresetFragment 基类**: 包含所有触发逻辑（方式1 和 方式2），使用 `lifecycleScope.launch` + `delay` 实现连续触发
- **DeepLinkTrigger 接口**: Fragment 通过此接口向 MainActivity 传递日志消息
- **两种触发方式**:
  - 方式1: `Intent.ACTION_VIEW` + `CATEGORY_BROWSABLE`（模拟浏览器行为）
  - 方式2: 直接 `setClassName()` + `FLAG_ACTIVITY_SINGLE_TOP`（直接指定目标 Activity）

## 技术栈

| 技术 | 版本/配置 |
|------|----------|
| Kotlin | 2.1.0 |
| minSdk | 24 (Android 7.0) |
| targetSdk | 35 (Android 15) |
| ViewBinding | 已启用 |
| ViewPager2 | 1.1.0 |
| Material Components | 1.12.0 |
| Coroutines | kotlinx-coroutines-android（用于延迟触发） |
| JVM Target | 17 |

## 开发注意事项

- UI 使用传统 XML 布局 + ViewBinding
- 日志始终通过 `DeepLinkTrigger.log()` 接口输出，不要直接操作 MainActivity 的 UI
- 添加新的预设目标时，继承 `PresetFragment` 并提供 `defaultConfig` 属性
- 使用 `lifecycleScope` 在 Fragment 中启动协程，避免内存泄漏