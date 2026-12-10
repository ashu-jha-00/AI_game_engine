import api.AIEngine;
import api.GameEngine;
import api.RuleEngine;
import game.Board;
import game.Cell;
import game.Move;
import game.Player;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class GamePlayTest {

    GameEngine gameEngine;
    RuleEngine ruleEngine;
    AIEngine aiEngine ;

    @Before
    public void setup(){
        gameEngine = new GameEngine();
        ruleEngine = new RuleEngine();
        aiEngine   = new AIEngine();
    }

    private void playGame(Board board ,int[][] firstPlayerMoves , int [][] secondPlayerMoves){

        int next = 0;

        while(!(ruleEngine.getState(board)).isOver()){
            Player first = new Player("X");
            Player second = new Player("0");

            int row = firstPlayerMoves[next][0];
            int col = firstPlayerMoves[next][1];



            Move firstPlayerMove = new Move(Cell.getCell(row,col),first);
            gameEngine.move(board,firstPlayerMove);

            if(!ruleEngine.getState(board).isOver()){
                int srow = firstPlayerMoves[next][0];
                int scol = firstPlayerMoves[next][1];

                Move secondPlayerMove = new Move(Cell.getCell(row,col),second);
                gameEngine.move(board,secondPlayerMove);
            }
            next++;
        }
    }

    @Test
    public void checkForRowWin(){

        Board board = gameEngine.start("TicTacToe");

        int [][] firstPlayermoves = new int[][]{{1,0},{1,1},{1,2}};
        int[][] secondPlayerMoves = new int[][]{{0, 0}, {0, 1}, {0, 2}};

        playGame(board,firstPlayermoves,secondPlayerMoves);

        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"X");
    }

    @Test
    public void checkForColWin(){

        Board board = gameEngine.start("TicTacToe");

        int [][] firstPlayermoves = new int[][]{{0,0},{1,0},{2,0}};
        int[][] secondPlayerMoves = new int[][]{{0, 1}, {2, 1}, {0, 2}};

        playGame(board,firstPlayermoves,secondPlayerMoves);

        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"X");
    }
    @Test
    public void checkForDiagWin() {
        Board board = gameEngine.start("TicTacToe");
        //make moves in a loop
        int[][] moves = new int[][]{{0, 0}, {1, 1}, {2, 2}};
        int[][] secondPlayerMoves = new int[][]{{0, 1}, {0, 2}, {1, 0}};
        playGame(board, moves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForRevDiagWin() {
        Board board = gameEngine.start("TicTacToe");
        //make moves in a loop
        int[][] moves = new int[][]{{0, 2}, {1, 1}, {2, 0}};
        int[][] secondPlayerMoves = new int[][]{{0, 0}, {0, 1}, {1, 0}};
        playGame(board, moves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForSecondPlayerWin() {
        Board board = gameEngine.start("TicTacToe");
        //make moves in a loop
        int[][] moves = new int[][]{{1, 0}, {1, 1}, {2, 0}};
        int[][] secondPlayerMoves = new int[][]{{0, 0}, {0, 1}, {0, 2}};
        playGame(board, moves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "O");
    }


}
