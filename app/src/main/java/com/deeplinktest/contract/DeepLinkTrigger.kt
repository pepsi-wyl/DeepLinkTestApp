package com.deeplinktest.contract

/**
 * Fragment 与 Activity 通信接口
 */
interface DeepLinkTrigger {
    fun log(message: String)
    fun clearLog()
}