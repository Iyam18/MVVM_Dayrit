package com.example.dayrit_mvvm.viewmodel

import androidx.lifecycle.ViewModel
import com.example.dayrit_mvvm.R
import com.example.dayrit_mvvm.model.Character

class CharacterViewModel : ViewModel() {
    private val _characters = listOf(
        Character("Omniscient Reader", R.drawable.orv),
        Character("Lookism", R.drawable.lookism),
        Character("The Greatest Estate Developer", R.drawable.od1krzvnppfb1)
    )

    val characters: List<Character>
        get() = _characters
}
