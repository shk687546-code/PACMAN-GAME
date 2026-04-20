package Pacman_Game;
public class Pacman {

    int x;
    int y;

    int score;

    public Pacman(int x, int y) {
        this.x = x;
        this.y = y;
        this.score = 0;
    }

    public void move(char direction, GameBoard board) {

        int newX = x;
        int newY = y;

        switch (direction) {
            case '^':
                newX--;
                break;

            case 'v':
                newX++;
                break;

            case '<':
                newY--;
                break;

            case '>':
                newY++;
                break;
        }

        if (board.isValidMove(newX, newY)) {
            x = newX;
            y = newY;

            eatFood(board);
        }
    }

    public void eatFood(GameBoard board) {

        if (board.board[x][y] == '.') {
            board.board[x][y] = ' ';
            score += 10;
        }
    }

    public boolean isColliding(Ghost ghost) {
        return this.x == ghost.x && this.y == ghost.y;
    }

    public void reset(int x, int y) {
        this.x = x;
        this.y = y;
        this.score = 0;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getScore() {
        return score;
    }

    public String toString() {
        return "Pacman at (" + x + ", " + y + ") Score: " + score;
    }
}