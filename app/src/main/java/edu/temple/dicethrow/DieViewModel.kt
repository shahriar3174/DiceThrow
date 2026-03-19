package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel() {


    private val _currentRoll = MutableLiveData<Int>().apply{
        value = 1
    }


    val currentRoll: LiveData<Int> get() = _currentRoll


    fun rollDie(sides: Int) {
        _currentRoll.value = Random.nextInt(1, sides + 1)
    }
}