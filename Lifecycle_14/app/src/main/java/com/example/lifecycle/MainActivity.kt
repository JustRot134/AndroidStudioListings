package com.example.lifecycle

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lifecycle.databinding.ActivityMainBinding

private const val TAG = "Lifecycle"

private const val KEY_COUNT = "count"

class MainActivity : AppCompatActivity() {

    private var time: Long = 0
    private var timeWhileStopped: Long = 0

    private lateinit var binding: ActivityMainBinding

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left, systemBars.top, systemBars.right,
                systemBars.bottom
            )
            insets
        }

        binding.tvEvents.text = savedInstanceState?.getString("events") ?: ""

        count = savedInstanceState?.getInt(KEY_COUNT) ?: 0

        binding.tvCount.text = count.toString()

        binding.btnClick.setOnClickListener {
            count++
            binding.tvCount.text = count.toString()
        }
        logEvent("onCreate")
    }

    override fun onStart() {
        super.onStart()
        if (time.toInt() != 0) {
            timeWhileStopped = System.currentTimeMillis() - time
            Toast.makeText(
                this,
                "Прошло " + timeWhileStopped.toString().dropLast(2) + " сек.",
                Toast.LENGTH_SHORT
            ).show()
        }
        logEvent("onStart")
    }

    override fun onResume() {
        super.onResume()
        logEvent("onResume")
    }

    override fun onPause() {
        super.onPause()
        logEvent("onPause")
    }

    override fun onStop() {
        super.onStop()
        time = System.currentTimeMillis()
        logEvent("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        logEvent("onDestroy")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_COUNT, count)
        outState.putString("events", binding.tvEvents.text.toString())
        logEvent("onSaveInstanceState: count = $count")
    }

    private fun logEvent(event: String) {
        Log.d(TAG, event)
        binding.tvEvents.append("$event\n")
    }
}