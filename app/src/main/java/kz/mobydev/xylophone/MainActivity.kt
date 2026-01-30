package kz.mobydev.xylophone

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kz.mobydev.xylophone.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    var theWeeknd :MediaPlayer? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.doButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.dododo)
            player.start()
        }
        binding.reButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.re)
            player.start()
        }
        binding.miButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.mi)
            player.start()
        }
        binding.faButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.fa)
            player.start()
        }
        binding.solButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.sol)
            player.start()
        }
        binding.lyaButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.lya)
            player.start()
        }
        binding.siButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.si)
            player.start()
        }
        binding.doSecondButton.setOnClickListener {
            val player = MediaPlayer.create(this, R.raw.dodo)
            player.start()
        }
        binding.weekndButton.setOnClickListener {
            if (theWeeknd == null) {
                theWeeknd = MediaPlayer.create(this, R.raw.weeknd)
                theWeeknd?.start()
            } else {
                theWeeknd?.stop()
                theWeeknd?.release()
                theWeeknd = null
            }
        }

    }
}