package com.deeplinktest.model

/**
 * 配置数据类
 */
data class TargetConfig(
    val name: String,
    val deepLink: String,
    val targetPackage: String,
    val targetActivity: String
)