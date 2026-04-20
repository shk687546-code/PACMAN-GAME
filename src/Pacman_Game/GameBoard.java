package Pacman_Game;
public class GameBoard {

    char[][] board;
    int rows;
    int cols;

    public GameBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        board = new char[rows][cols];
    }

    public void initializeBoard() {

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    board[i][j] = '#';
                }
                else {
                    board[i][j] = '.';
                }
            }
        }
    }

    public void displayBoard(Pacman pacman, Ghost ghost) {

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (i == pacman.x && j == pacman.y) {
                    System.out.print("P ");
                }

                else if (i == ghost.x && j == ghost.y) {
                    System.out.print("G ");
                }

                else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }

        System.out.println("Score: " + pacman.getScore());
    }

    public boolean isValidMove(int x, int y) {

        if (x < 0 || x >= rows || y < 0 || y >= cols) {
            return false;
        }

        if (board[x][y] == '#') {
            return false;
        }

        return true;
    }

    public void removeFood(int x, int y) {
        if (board[x][y] == '.') {
            board[x][y] = ' ';
        }
    }

    public boolean hasFood(int x, int y) {
        return board[x][y] == '.';
    }

    public boolean isWin() {

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (board[i][j] == '.') {
                    return false;
                }
            }
        }

        return true;
    }

    public void resetBoard() {
        initializeBoard();
    }

    // Debug print (without entities)
    public void printRawBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}