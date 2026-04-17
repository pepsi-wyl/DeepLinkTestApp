package com.deeplinktest.ui.fragment

import com.deeplinktest.model.TargetConfig

/**
 * Reeleasy 预设配置 Fragment
 */
class ReeleasyFragment : PresetFragment() {

    override val defaultConfig = TargetConfig(
        name = "reeleasy",
        deepLink = "reeleasy://reeleasy?page=ShortPlay&playId=1001082&referrer=utm_source%3Dtiktok",
        targetPackage = "com.worklife.reeleasy",
        targetActivity = "com.worklife.reeleasy.MainActivity"
    )
}