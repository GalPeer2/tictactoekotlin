package com.example.tictactoe

data class GameState(
    val board: Array<String> = Array(9) { "" },
    val isXTurn: Boolean = true,
    val winner: String? = null,
    val isDraw: Boolean = false
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as GameState

        if (!board.contentEquals(other.board)) return false
        if (isXTurn != other.isXTurn) return false
        if (winner != other.winner) return false
        if (isDraw != other.isDraw) return false

        return true
    }

    override fun hashCode(): Int {
        var result = board.contentHashCode()
        result = 31 * result + isXTurn.hashCode()
        result = 31 * result + (winner?.hashCode() ?: 0)
        result = 31 * result + isDraw.hashCode()
        return result
    }
}

class TicTacToeGame {
    fun play(state: GameState, index: Int): GameState {
        if (state.board[index] != "" || state.winner != null || state.isDraw) {
            return state
        }

        val newBoard = state.board.copyOf()
        newBoard[index] = if (state.isXTurn) "X" else "O"
        
        val winner = checkWinner(newBoard)
        val isDraw = winner == null && newBoard.all { it != "" }
        
        return state.copy(
            board = newBoard,
            isXTurn = !state.isXTurn,
            winner = winner,
            isDraw = isDraw
        )
    }

    private fun checkWinner(board: Array<String>): String? {
        val winPatterns = arrayOf(
            intArrayOf(0, 1, 2), intArrayOf(3, 4, 5), intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6), intArrayOf(1, 4, 7), intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8), intArrayOf(2, 4, 6)
        )
        for (pattern in winPatterns) {
            if (board[pattern[0]] != "" &&
                board[pattern[0]] == board[pattern[1]] &&
                board[pattern[0]] == board[pattern[2]]
            ) {
                return board[pattern[0]]
            }
        }
        return null
    }
}
