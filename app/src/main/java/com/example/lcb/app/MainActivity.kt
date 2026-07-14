package com.example.lcb.app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import com.example.lcb.app.databinding.ActivityMainHomeBinding
import com.example.lcb.app.remote.ui.applySystemBarInsets

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainHomeBinding
    private var selectedTabId: Int = R.id.remote_nav_tv

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemBarInsets(binding.main, binding.bottomNavigation)

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.remote_nav_tv -> {
                    showTab(R.id.remote_nav_tv)
                    true
                }
                R.id.remote_nav_settings -> {
                    showTab(R.id.remote_nav_settings)
                    true
                }
                else -> false
            }
        }

        selectedTabId = savedInstanceState?.getInt(STATE_SELECTED_TAB, R.id.remote_nav_tv)
            ?: R.id.remote_nav_tv
        showTab(selectedTabId)
        binding.bottomNavigation.selectedItemId = selectedTabId
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(STATE_SELECTED_TAB, selectedTabId)
        super.onSaveInstanceState(outState)
    }

    /** Keeps each tab Fragment and its loaded native ad alive while switching tabs. */
    private fun showTab(tabId: Int) {
        if (supportFragmentManager.isStateSaved) return

        val tag = when (tabId) {
            R.id.remote_nav_settings -> TAG_SETTINGS
            else -> TAG_HOME
        }
        val target = supportFragmentManager.findFragmentByTag(tag) ?: createTabFragment(tabId)
        val transaction = supportFragmentManager.beginTransaction().setReorderingAllowed(true)

        supportFragmentManager.fragments
            .filter { it.isAdded && it.id == binding.navHostContainer.id }
            .forEach { fragment ->
                if (fragment === target) {
                    transaction.show(fragment)
                    transaction.setMaxLifecycle(fragment, Lifecycle.State.RESUMED)
                } else {
                    transaction.hide(fragment)
                    transaction.setMaxLifecycle(fragment, Lifecycle.State.STARTED)
                }
            }

        if (!target.isAdded) {
            transaction.add(binding.navHostContainer.id, target, tag)
            transaction.setMaxLifecycle(target, Lifecycle.State.RESUMED)
        }
        transaction.commitNow()
        selectedTabId = tabId
    }

    private fun createTabFragment(tabId: Int): Fragment {
        return when (tabId) {
            R.id.remote_nav_settings -> SettingsFragment()
            else -> HomeFragment()
        }
    }

    override fun onBackPressed() {
        LcbApp.backLaunchActivity()
    }

    companion object {
        private const val STATE_SELECTED_TAB = "selected_tab"
        private const val TAG_HOME = "home"
        private const val TAG_SETTINGS = "settings"
    }
}
