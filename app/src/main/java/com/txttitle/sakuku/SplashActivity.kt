package com.txttitle.sakuku

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.txttitle.sakuku.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        // Pindah ke MainActivity saat Splash tampil di layar depan
        handler.removeCallbacksAndMessages(null)
        handler.postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }, 650)
    }

    override fun onPause() {
        super.onPause()
        // Hentikan timer saat user menekan Back atau berpindah layar
        handler.removeCallbacksAndMessages(null)
    }
}
