import api.GameEngine;
import game.Board;
import game.Cell;
import game.Move;
import game.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameEngine gameEngine = new GameEngine();
        Board board = gameEngine.start("TicTacToe");

        int row,col;
        Scanner scanner = new Scanner(System.in);
        while(!(gameEngine.isComplete(board)).isOver()){
            Player opponent = new Player("O");
            Player computer = new Player("X");

            System.out.println("Make your move");

            row = scanner.nextInt();
            col = scanner.nextInt();
            Move oppMove = new Move(new Cell(row,col));

            gameEngine.move(board,opponent,oppMove);
            if(!gameEngine.isComplete(board).isOver()){
                Move computerMove = gameEngine.suggestMove(computer,board);
                gameEngine.move(board,computer , computerMove);
            }
        }

        System.out.println("GameResult: " + gameEngine.isComplete(board));


    }
}
