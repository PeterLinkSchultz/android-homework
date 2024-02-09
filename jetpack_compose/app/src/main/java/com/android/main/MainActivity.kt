package com.android.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.android.main.data.dto.CharacterDto
import com.android.main.databinding.MainActivityBinding
import com.android.main.presentation.MainActivityViewModel
import com.android.main.presentation.SelectedCharacterState

class MainActivity : AppCompatActivity(), SelectedCharacterState {

    private lateinit var binding: MainActivityBinding

    private val activityViewModel: MainActivityViewModel by viewModels {
        object: ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MainActivityViewModel() as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = MainActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navView = binding.navView
        val navController = (supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment).findNavController()

        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.charactersFragment, R.id.locationsFragment
            )
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        supportActionBar!!.hide()
    }

    override fun setCharacter(characterDto: CharacterDto) {
        activityViewModel.setCharacter(characterDto)
    }

    override fun getCharacter(): CharacterDto {
        return activityViewModel.getCharacter()
    }
}