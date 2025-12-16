package com.example.hw_3

class GameManager {

    companion object {
        const val ROWS = 6
        const val COLS = 3
        const val CAR_ROW = ROWS - 1

    }

    private val board: Array<IntArray> = Array(ROWS) { IntArray(COLS) }
    private var lives = 3
    private var carCol = 1

    fun getCell(row: Int, col: Int): Int = board[row][col]
    fun getLives(): Int = lives
    fun getCarCol(): Int = carCol

    fun moveCarRight() {
        if (carCol < COLS - 1) carCol++
    }

    fun moveCarLeft() {
        if (carCol > 0) carCol--
    }

    fun setStone(row: Int, col: Int) {
        board[row][col] = 1
    }

    fun clearStone(row: Int, col: Int) {
        board[row][col] = 0
    }

    fun clearRow(row: Int) {
        for (c in 0 until COLS) {
            clearStone(row, c)
        }
    }

    fun clearBoard() {
        for (r in 0 until ROWS) {
            clearRow(r)
        }
    }

    fun moveStonesDown() {
        for (r in ROWS - 1 downTo 1) {
            for (c in 0 until COLS) {
                board[r][c] = board[r - 1][c]
            }
        }
        clearRow(0)
    }

    // מגריל שורה עליונה עם 0–2 אבנים (לא 3)
    fun randomizeTopRow() {
        clearRow(0)

        // כמה אבנים: 0,1,2 (לא 3)
        val stonesCount = (0..2).random()

        // בוחרים עמודות בלי כפילות
        val cols = (0 until COLS).shuffled().take(stonesCount)
        for (c in cols) {
            setStone(0, c)
        }
    }


    fun checkCollisionAndHandle(): Boolean {
        val lastRow = CAR_ROW
        val col = carCol

        return if (board[lastRow][col] == 1) {
            board[lastRow][col] = 0
            if (lives > 0) lives--
            true
        } else {
            false
        }
    }

    fun isGameOver(): Boolean = lives <= 0
}
