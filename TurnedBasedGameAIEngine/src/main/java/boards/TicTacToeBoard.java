package boards;

import api.RuleSet;
import api.Rule;
import game.*;

import java.util.function.BiFunction;
import java.util.function.Function;

public class TicTacToeBoard implements Board {
    String[][] cells = new String[3][3];

    public static RuleSet<TicTacToeBoard> getRules() {
        RuleSet<TicTacToeBoard> ruleMap = new RuleSet<>();

        ruleMap.add(new Rule<TicTacToeBoard>(board -> outerTraversal((i, j) -> board.getSymbol(i,j))));
        ruleMap.add(new Rule<TicTacToeBoard>(board -> traverse(i -> board.getSymbol(i,i))));
        ruleMap.add(new Rule<TicTacToeBoard>(board -> outerTraversal((i, j) -> board.getSymbol(j,i))));
        ruleMap.add(new Rule<TicTacToeBoard>(board -> traverse(i -> board.getSymbol(i,2-i))));
        ruleMap.add(new Rule<TicTacToeBoard>(board ->{
            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board.getSymbol(j,i) != null) {
                        countOfFilledCells++;
                    }
                }
            }
            if (countOfFilledCells == 9) {
                return new GameState(true, "-");
            } else {
                return new GameState(false, "-");
            }
        }));
        return ruleMap;
    }

    private static GameState traverse(Function<Integer,String> traversal){
        GameState result = new GameState(false,"-");
        boolean possibleStreak = true;
        for (int i = 0; i < 3; i++) {
            if (traversal.apply(i) == null || !traversal.apply(0).equals(traversal.apply(i))) {
                possibleStreak = false;
                break;
            }
        }
        if(possibleStreak){
            result = new GameState(true,traversal.apply(0));
        }
        return result;
    }

    private static GameState outerTraversal(BiFunction<Integer, Integer, String> next){
        GameState result = new GameState(false,"-");
        for (int i = 0; i < 3; i++) {
            final int ii = i;
            GameState traversal = traverse(j -> next.apply(ii,j));
            if(traversal.isOver()){
                result = traversal;
                break;
            }
        }
        return result;
    }

    public String getSymbol(int i, int j) {
        return cells[i][j];
    }

    public void setCell(Cell cell ,String symbol) {
        if(cells[cell.getRow()][cell.getCol()] != null){
            cells[cell.getRow()][cell.getCol()] = symbol;
        }else{
            throw new IllegalArgumentException();
        }
    }

    @Override
    public String toString(){
        StringBuilder result = new StringBuilder();
        for(int i = 0 ; i < 3;i++){
            for(int j = 0; j < 3 ;j++){
                result.append(cells[i][j] == null ? "-" : cells[i][j]);
            }
            result.append("\n");
        }
        return result.toString();
    }

    @Override
    public void move(Move move) {
        setCell(move.getCell() , move.getPlayer().symbol());
    }

    @Override
    public TicTacToeBoard copy() {
        TicTacToeBoard ticTacToeBoard = new TicTacToeBoard();
        for(int i = 0 ; i < 3;i++){
            for (int j = 0; j < 3 ;j++){
                ticTacToeBoard.cells[i][j] = cells[i][j] ;
            }
        }
        return ticTacToeBoard;
    }
}
