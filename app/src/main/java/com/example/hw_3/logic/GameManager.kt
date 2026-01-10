package com.example.hw_3.logic

class GameManager {

    companion object {
        const val ROWS = 6
        const val COLS = 5
        const val PLAYER_ROW = ROWS - 1

    }

    private val board: Array<IntArray> = Array(ROWS) { IntArray(COLS) }
    private var lives = 3
    private var playerCol = 2

    fun getCell(row: Int, col: Int): Int = board[row][col]
    fun getLives(): Int = lives
    fun getPlayerCol(): Int = playerCol

    fun movePlayerRight() {
        if (playerCol < COLS - 1) playerCol++
    }

    fun movePlayerLeft() {
        if (playerCol > 0) playerCol--
    }

    fun resetLives() {
        this.lives = 3
    }
    fun clearObstacle(row: Int, col: Int) {
        board[row][col] = 0
    }
    fun setPlayerCol(col: Int) {
        if (col in 0 until COLS) {
            playerCol = col
        }
    }
    fun clearRow(row: Int) {
        for (c in 0 until COLS) {
            clearObstacle(row, c)
        }
    }
    fun clearBoard() {
        for (r in 0 until ROWS) {
            clearRow(r)
        }
    }
    fun moveObstaclesDown() {
        for (r in ROWS - 1 downTo 1) {
            for (c in 0 until COLS) {
                board[r][c] = board[r - 1][c]
            }
        }
        clearRow(0)
    }
    fun randomizeTopRow() {
        clearRow(0)
        val numberOfObstacles = (0..3).random()
        val numberOfBalls = if ((1..10).random() > 7) 1 else 0
        val availableColumns = (0 until COLS).toMutableList()
        availableColumns.shuffle()

        var currentIdx = 0

        for (i in 0 until numberOfObstacles) {
            val column = availableColumns[currentIdx++]
            board[0][column] = 1
        }
        if (numberOfBalls == 1) {
            val column = availableColumns[currentIdx]
            board[0][column] = 2
        }
    }
    fun checkCollisionAndHandle():  Int {
        val type = board[PLAYER_ROW][playerCol]

        if (type != 0) {
            board[PLAYER_ROW][playerCol] = 0
            if (type == 1) {
                if (lives > 0) lives--
            }
            return type
        }
        return 0
    }
    fun isGameOver(): Boolean = lives <= 0
}