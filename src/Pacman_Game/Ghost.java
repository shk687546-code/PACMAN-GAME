package Pacman_Game;

import java.util.Random;

public class Ghost {

    int x;
    int y;


    Random rand = new Random();

    String name;

    public Ghost(int x, int y) {
        this.x = x;
        this.y = y;
        this.name = "Ghost";
    }

    public Ghost(int x, int y, String name) {
        this.x = x;
        this.y = y;
        this.name = name;
    }

    public void move(GameBoard board) {

        int direction = rand.nextInt(4);

        int newX = x;
        int newY = y;

        switch (direction) {
            case 0: newX--; break; // up
            case 1: newX++; break; // down
            case 2: newY--; break; // left
            case 3: newY++; break; // right
        }

        if (board.isValidMove(newX, newY)) {
            x = newX;
            y = newY;
        }
    }

    public void chasePacman(Pacman pacman, GameBoard board) {

        int newX = x;
        int newY = y;

        if (pacman.x < x) newX--;      // move up
        else if (pacman.x > x) newX++; // move down

        if (pacman.y < y) newY--;      // move left
        else if (pacman.y > y) newY++; // move right

        if (board.isValidMove(newX, newY)) {
            x = newX;
            y = newY;
        }
    }

    public boolean isColliding(Pacman pacman) {
        return this.x == pacman.x && this.y == pacman.y;
    }

    public void resetPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
public String toString() {
        return name + " at (" + x + ", " + y + ")";
    }
}