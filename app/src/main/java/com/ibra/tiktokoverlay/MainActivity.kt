package com.ibra.tiktokoverlay

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Bikin Tampilan Layar Utama
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 60, 60, 60)
        }
        
        val title = TextView(this).apply {
            text = "TikTok Live Overlay\nMasukkan Username di bawah:"
            textSize = 18f
            setPadding(0, 0, 0, 30)
        }
        
        val etUsername = EditText(this).apply {
            hint = "Contoh: ibra_eastjava"
            setPadding(0, 0, 0, 40)
        }
        
        val btnStart = Button(this).apply {
            text = "Tampilkan Overlay"
            setOnClickListener {
                val username = etUsername.text.toString().trim().replace("@", "")
                
                if (username.isNotEmpty()) {
                    // Cek apakah user sudah ngasih izin overlay
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this@MainActivity)) {
                        Toast.makeText(this@MainActivity, "Izinkan aplikasi ini tampil di atas aplikasi lain!", Toast.LENGTH_LONG).show()
                        val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))
                        startActivity(intent)
                    } else {
                        // Jalanin service overlay & kirim username
                        val serviceIntent = Intent(this@MainActivity, OverlayService::class.java).apply {
                            putExtra("TIKTOK_USER", username)
                        }
                        startService(serviceIntent)
                        Toast.makeText(this@MainActivity, "Overlay berjalan untuk: $username", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Username tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                }
            }
        }
        
        layout.addView(title)
        layout.addView(etUsername)
        layout.addView(btnStart)
        setContentView(layout)
    }
}
