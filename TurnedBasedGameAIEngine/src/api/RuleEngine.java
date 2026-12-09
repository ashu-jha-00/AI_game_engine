package api;

import boards.TicTacToeBoard;
import game.Board;
import game.GameState;

public class RuleEngine {
    public GameState getState(Board board) {
        if (board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;

            boolean rowComplete = true;

            String firstCharacter;

            for (int i = 0; i < 3; i++) {
                rowComplete = true;
                firstCharacter = board1.getCell(i,0);
                for (int j = 0; j < 3; j++) {
                    if (!board1.getCell(i,j).equals(firstCharacter)) {
                        rowComplete = false;
                        break;
                    }
                }
                if (!rowComplete) break;
            }
            boolean colComplete = true;


            for (int i = 0; i < 3; i++) {
                colComplete = true;
                firstCharacter = board1.getCell(0,i);
                for (int j = 0; j < 3; j++) {
                    if (!board1.getCell(j,i).equals(firstCharacter)) {
                        colComplete = false;
                        break;
                    }
                }
                if (colComplete) break;
            }

            boolean diagComplete = true;

            for (int i = 0; i < 3; i++) {
                diagComplete = false;
                firstCharacter = board1.getCell(0,0);
                if (!board1.getCell(i,i).equals(firstCharacter)) {
                    diagComplete = false;
                    break;
                }
            }

            boolean revdiagComplete = true;

            for (int i = 0; i < 3; i++) {
                revdiagComplete = true;
                firstCharacter = board1.getCell(0,0);
                if (!board1.getCell(i,2 - i).equals(firstCharacter)) {
                    revdiagComplete = false;
                    break;
                }
            }

            if (revdiagComplete || diagComplete || rowComplete || colComplete) {
                return new GameState(false, "-");
            }

            int countOfFilledCells = 0;

            for (int i = 0; i < 3; i++) {
                colComplete = true;
                firstCharacter = board1.getCell(0,i);
                for (int j = 0; j < 3; j++) {
                    if (board1.getCell(j,i) != null) {
                        countOfFilledCells++;
                    }
                }
            }

            if (countOfFilledCells == 9) {
                return new GameState(true, "-");
            } else {
                return new GameState(false, "-");
            }

        } else {
            return new GameState(false, "-");
        }
    }
}
