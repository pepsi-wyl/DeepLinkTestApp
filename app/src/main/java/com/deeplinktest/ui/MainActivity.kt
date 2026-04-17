package com.deeplinktest.ui

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.deeplinktest.contract.DeepLinkTrigger
import com.deeplinktest.databinding.ActivityMainBinding
import com.deeplinktest.ui.adapter.TargetPagerAdapter
import com.google.android.material.tabs.TabLayoutMediator
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity(), DeepLinkTrigger {

    private lateinit var binding: ActivityMainBinding
    private val dateFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupInsets()
        setupViewPager()
        binding.btnClearLog.setOnClickListener { clearLog() }

        log("App 已启动")
        log("使用 Tab 切换不同的目标配置")
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // 标题栏延伸到状态栏，只添加 paddingTop 避开状态栏
            binding.titleBar.setPadding(
                systemBars.left + 16,
                systemBars.top + 16,
                systemBars.right + 16,
                16
            )

            // 日志区域 ScrollView 底部避开导航栏
            binding.scrollViewLog.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    private fun setupViewPager() {
        val adapter = TargetPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = adapter.getTabTitle(position)
        }.attach()
    }

    override fun log(message: String) {
        val timestamp = dateFormat.format(Date())
        val logMessage = "[$timestamp] $message"

        runOnUiThread {
            binding.tvLog.append("$logMessage\n")
            binding.scrollViewLog.post {
                binding.scrollViewLog.fullScroll(View.FOCUS_DOWN)
            }
        }
        Log.d("DeepLinkTest", logMessage)
    }

    override fun clearLog() {
        runOnUiThread { binding.tvLog.text = "" }
        log("--- 日志已清空 ---")
        Log.d("DeepLinkTest", "--- 日志已清空 ---")
    }
}