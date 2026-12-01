package com.txttitle.sakuku

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.txttitle.sakuku.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val splashHandler = Handler(Looper.getMainLooper())
    private val navigateRunnable = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Delay 0.65 detik lalu pindah ke MainActivity
        splashHandler.postDelayed(navigateRunnable, 650)
    }

    override fun onDestroy() {
        // Batalkan navigasi tertunda bila user menekan Back atau Activity dihancurkan sebelum 0.65 detik
        splashHandler.removeCallbacks(navigateRunnable)
        super.onDestroy()
    }
}
