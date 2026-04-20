package Pacman_Game;

import java.util.Scanner;

public class PacmanGame {

    public static void main(String[] args) {

        GameBoard gameBoard = new GameBoard(10, 10);
        Pacman pacman = new Pacman(1, 1);
        Ghost ghost = new Ghost(8, 8);

        Scanner sc = new Scanner(System.in);

        gameBoard.initializeBoard();

        while (true) {

            gameBoard.displayBoard(pacman, ghost);

            if (pacman.isColliding(ghost)) {
                System.out.println("Game Over! Ghost caught Pacman.");
                System.out.println("Final Score: " + pacman.getScore());
                break;
            }

            if (gameBoard.isWin()) {
                System.out.println("You Win! All food collected.");
                System.out.println("Final Score: " + pacman.getScore());
                break;
            }

            System.out.print("Move (^/v/</>): ");
            char input = sc.next().charAt(0);

            pacman.move(input, gameBoard);
            ghost.move(gameBoard);
        }

        sc.close();
    }
}