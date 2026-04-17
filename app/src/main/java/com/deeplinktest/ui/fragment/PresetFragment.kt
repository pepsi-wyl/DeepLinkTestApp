package com.deeplinktest.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.deeplinktest.R
import com.deeplinktest.contract.DeepLinkTrigger
import com.deeplinktest.model.TargetConfig
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * 预设配置 Fragment 基类
 */
abstract class PresetFragment : Fragment() {

    protected abstract val defaultConfig: TargetConfig

    private lateinit var etPackage: EditText
    private lateinit var etDeepLink: EditText
    private lateinit var etActivity: EditText
    private lateinit var etCount: EditText
    private lateinit var etDelay: EditText
    private lateinit var btnMethod1: Button
    private lateinit var btnMethod2: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_preset, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etPackage = view.findViewById(R.id.etPackage)
        etDeepLink = view.findViewById(R.id.etDeepLink)
        etActivity = view.findViewById(R.id.etActivity)
        etCount = view.findViewById(R.id.etCount)
        etDelay = view.findViewById(R.id.etDelay)
        btnMethod1 = view.findViewById(R.id.btnMethod1)
        btnMethod2 = view.findViewById(R.id.btnMethod2)

        // 填充默认配置
        etPackage.setText(defaultConfig.targetPackage)
        etDeepLink.setText(defaultConfig.deepLink)
        etActivity.setText(defaultConfig.targetActivity)

        btnMethod1.setOnClickListener { triggerMethod1() }
        btnMethod2.setOnClickListener { triggerMethod2() }
    }

    private fun getConfig(): TargetConfig? {
        val deepLink = etDeepLink.text.toString().trim()
        val targetPackage = etPackage.text.toString().trim()
        val targetActivity = etActivity.text.toString().trim()

        if (deepLink.isEmpty() || targetPackage.isEmpty() || targetActivity.isEmpty()) {
            (activity as? DeepLinkTrigger)?.log("请填写完整的配置信息")
            return null
        }

        return TargetConfig(
            name = defaultConfig.name,
            deepLink = deepLink,
            targetPackage = targetPackage,
            targetActivity = targetActivity
        )
    }

    private fun getCount(): Int {
        val countText = etCount.text.toString().trim()
        return if (countText.isEmpty()) 2 else countText.toIntOrNull() ?: 2
    }

    private fun getDelay(): Long {
        val delayText = etDelay.text.toString().trim()
        return if (delayText.isEmpty()) 300L else delayText.toIntOrNull()?.toLong() ?: 300L
    }

    private fun triggerMethod1() {
        val config = getConfig()
        if (config == null) return

        val count = getCount()
        val delayMs = getDelay()

        (activity as? DeepLinkTrigger)?.log("========== ${config.name} - 方式1: Intent.ACTION_VIEW ==========")
        (activity as? DeepLinkTrigger)?.log("次数: $count, 间隔: $delayMs ms")

        lifecycleScope.launch {
            repeat(count) { index ->
                if (index > 0) delay(delayMs)
                triggerDeepLinkMethod1(config, index + 1)
            }
            (activity as? DeepLinkTrigger)?.log("${config.name} 方式1 完成")
        }
    }

    private fun triggerDeepLinkMethod1(config: TargetConfig, count: Int) {
        try {
            val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(config.deepLink)).apply {
                addCategory(android.content.Intent.CATEGORY_BROWSABLE)
            }
            startActivity(intent)
            (activity as? DeepLinkTrigger)?.log("${config.name} 方式1 第${count}次触发成功")
        } catch (e: Exception) {
            (activity as? DeepLinkTrigger)?.log("${config.name} 方式1 第${count}次触发失败: ${e.message}")
        }
    }

    private fun triggerMethod2() {
        val config = getConfig()
        if (config == null) return

        val count = getCount()
        val delayMs = getDelay()

        (activity as? DeepLinkTrigger)?.log("========== ${config.name} - 方式2: 直接 Intent ==========")
        (activity as? DeepLinkTrigger)?.log("次数: $count, 间隔: $delayMs ms")

        lifecycleScope.launch {
            repeat(count) { index ->
                if (index > 0) delay(delayMs)
                triggerDeepLinkMethod2(config, index + 1)
            }
            (activity as? DeepLinkTrigger)?.log("${config.name} 方式2 完成")
        }
    }

    private fun triggerDeepLinkMethod2(config: TargetConfig, count: Int) {
        try {
            val intent = android.content.Intent().apply {
                data = android.net.Uri.parse(config.deepLink)
                setClassName(config.targetPackage, config.targetActivity)
                addFlags(android.content.Intent.FLAG_ACTIVITY_SINGLE_TOP)
            }
            startActivity(intent)
            (activity as? DeepLinkTrigger)?.log("${config.name} 方式2 第${count}次触发成功")
        } catch (e: Exception) {
            (activity as? DeepLinkTrigger)?.log("${config.name} 方式2 第${count}次触发失败: ${e.message}")
        }
    }
}