public class Main {

    public Board start(){

        return null;
    }

    public void move(Board board ,Player player , Move move){

    }


    public GameResult isComplete(Board board){
        if(board instanceof TicTacToeBoard){
            TicTacToeBoard board1 = (TicTacToeBoard) board;

            boolean rowComplete = true;

            String firstCharacter;

            for(int i = 0 ; i < 3 ; i++){
                rowComplete = true;
                firstCharacter = board1.cells[i][0];
                for(int j =0 ; j < 3  ; j++){
                    if(!board1.cells[i][j].equals(firstCharacter)){
                        rowComplete = false;
                        break;
                    }
                }
                if(!rowComplete) break;
            }
            boolean colComplete = true ;


            for(int i = 0 ; i < 3 ; i++){
                colComplete = true;
                firstCharacter = board1.cells[0][i];
                for(int j =0 ; j < 3  ; j++){
                    if(!board1.cells[j][i].equals(firstCharacter)){
                        colComplete = false;
                        break;
                    }
                }
                if(colComplete) break;
            }

            boolean diagComplete = true ;

            for(int i = 0 ; i < 3 ; i++){
                diagComplete = false;
                firstCharacter = board1.cells[0][0];
                if(!board1.cells[i][i].equals(firstCharacter)){
                    diagComplete = false;
                    break;
                }
            }

            boolean revdiagComplete = true;

            for(int i = 0 ; i < 3 ; i++){
                revdiagComplete = true;
                firstCharacter = board1.cells[0][0];
                if(!board1.cells[i][2-i].equals(firstCharacter)){
                    revdiagComplete = false;
                    break;
                }
            }

            if( revdiagComplete || diagComplete || rowComplete || colComplete){
                return new GameResult(false,"-");
            }

            int countOfFilledCells = 0;

            for(int i = 0 ; i < 3 ; i++){
                colComplete = true;
                firstCharacter = board1.cells[0][i];
                for(int j =0 ; j < 3  ; j++){
                    if(board1.cells[j][i] != null){
                        countOfFilledCells++;
                    }
                }
            }

            if(countOfFilledCells == 9){
                return new GameResult(true , "-");
            } else {
                return new GameResult(false,"-")
            }

        }
        else {
            return new GameResult(false,"-");
        }
    }

}


class Board{

}

class TicTacToeBoard extends Board{
    String[][] cells = new String[3][3];

}

class Player{}

class Move{}

class GameResult{
    String isOver;
    String winner;

    public GameResult(boolean isOver, String winner) {

    }
}