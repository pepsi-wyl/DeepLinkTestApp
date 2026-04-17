package com.deeplinktest.ui.fragment

import com.deeplinktest.model.TargetConfig

/**
 * Palmbox 预设配置 Fragment
 */
class PalmboxFragment : PresetFragment() {

    override val defaultConfig = TargetConfig(
        name = "palmbox",
        deepLink = "palmbox://palmbox?page=ShortPlay&playId=1001082&referrer=utm_source%3Dtiktok",
        targetPackage = "com.yunpoly.palmbox",
        targetActivity = "com.yunpoly.palmbox.MainActivity"
    )
}