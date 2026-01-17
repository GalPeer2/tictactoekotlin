package com.example.tictactoe

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TicTacToeViewModel : ViewModel() {
    private val game = TicTacToeGame()
    
    var state by mutableStateOf(GameState())
        private set

    fun onCellClick(index: Int) {
        state = game.play(state, index)
    }

    fun resetGame() {
        state = GameState()
    }
}
