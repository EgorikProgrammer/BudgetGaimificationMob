 package ru.eopotapov.maketapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import ru.eopotapov.maketapp.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private var _binding: ActivityMainBinding? = null
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding must not be null")
    private var activeMenuNum = 0;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnBudget.setOnClickListener {
            activeMenuNum = 0
            setMenuOnScreen()
        }
        binding.btnGoals.setOnClickListener {
            activeMenuNum = 1
            setMenuOnScreen()
        }
        binding.btnGames.setOnClickListener {
            activeMenuNum = 2
            setMenuOnScreen()
        }
        binding.btnTournaments.setOnClickListener {
            activeMenuNum = 3
            setMenuOnScreen()
        }
        binding.btnChat.setOnClickListener {
            activeMenuNum = 4
            setMenuOnScreen()
        }
    }

    private fun setMenuOnScreen() {
        if (activeMenuNum == 0) {
            binding.llBudget.isVisible=true
            binding.llGoals.isVisible=false
            binding.llGames.isVisible=false
            binding.llTournaments.isVisible=false
            binding.llChat.isVisible=false

        } else if (activeMenuNum == 1) {
            binding.llBudget.isVisible=false
            binding.llGoals.isVisible=true
            binding.llGames.isVisible=false
            binding.llTournaments.isVisible=false
            binding.llChat.isVisible=false
        } else if (activeMenuNum == 2) {
            binding.llBudget.isVisible=false
            binding.llGoals.isVisible=false
            binding.llGames.isVisible=true
            binding.llTournaments.isVisible=false
            binding.llChat.isVisible=false
        } else if (activeMenuNum == 3) {
            binding.llBudget.isVisible=false
            binding.llGoals.isVisible=false
            binding.llGames.isVisible=false
            binding.llTournaments.isVisible=true
            binding.llChat.isVisible=false
        } else if (activeMenuNum == 4) {
            binding.llBudget.isVisible=false
            binding.llGoals.isVisible=false
            binding.llGames.isVisible=false
            binding.llTournaments.isVisible=false
            binding.llChat.isVisible=true
        }
    }
}