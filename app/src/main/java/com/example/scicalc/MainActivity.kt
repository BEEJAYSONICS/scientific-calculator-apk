package com.example.scicalc

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

/**
 * MainActivity hosts the four calculator modules (Basic, Scientific, Matrix,
 * Statistics) inside a TabLayout + ViewPager2.
 *
 * Every Android Activity lifecycle method is implemented and logged here so
 * the lifecycle can be observed in Logcat (filter by tag "LifecycleDemo")
 * while rotating the screen, pressing Home, switching apps, or closing the app.
 */
class MainActivity : AppCompatActivity() {

    private val TAG = "LifecycleDemo"
    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout

    private val tabTitles = listOf("Basic", "Scientific", "Matrix", "Statistics")

    // -----------------------------------------------------------------
    // 1. onCreate() — called once when the Activity is first created.
    //    Used here to inflate the layout and wire up the ViewPager/Tabs.
    // -----------------------------------------------------------------
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate() called")

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        viewPager = findViewById(R.id.viewPager)
        tabLayout = findViewById(R.id.tabLayout)

        viewPager.adapter = CalculatorPagerAdapter(this)

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()

        Toast.makeText(this, "onCreate: App initialised", Toast.LENGTH_SHORT).show()
    }

    // -----------------------------------------------------------------
    // 2. onStart() — Activity is becoming visible to the user.
    // -----------------------------------------------------------------
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() called - Activity is becoming visible")
    }

    // -----------------------------------------------------------------
    // 3. onResume() — Activity is now in the foreground and interactive.
    // -----------------------------------------------------------------
    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() called - Activity is now interactive")
    }

    // -----------------------------------------------------------------
    // 4. onPause() — another Activity is taking focus (e.g. dialog, new screen).
    //    This is the ideal place to save lightweight UI state / pause animations.
    // -----------------------------------------------------------------
    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() called - Activity losing foreground focus")
    }

    // -----------------------------------------------------------------
    // 5. onStop() — Activity is no longer visible (e.g. user pressed Home).
    // -----------------------------------------------------------------
    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() called - Activity no longer visible")
    }

    // -----------------------------------------------------------------
    // 6. onRestart() — called when a stopped Activity is about to be
    //    started again (user navigates back to it).
    // -----------------------------------------------------------------
    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart() called - Activity restarting after being stopped")
    }

    // -----------------------------------------------------------------
    // 7. onDestroy() — final cleanup before the Activity is destroyed.
    // -----------------------------------------------------------------
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() called - Activity being destroyed")
    }
}
