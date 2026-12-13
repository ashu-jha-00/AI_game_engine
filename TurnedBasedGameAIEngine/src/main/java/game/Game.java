package game;

public class Game {
    private GameConfig gameConfig;
    private Board board;

    Player winner;

    private int lastTimeUsedInMillis;
    private int maxTimePerPlayer;

    public void move(Move move , int timeStampInMillis){
        int timeTakenSinceLastMove = timeStampInMillis - lastTimeUsedInMillis;
        move.getPlayer().setTimeTaken(timeTakenSinceLastMove);
        if(gameConfig.timed){
            if(gameConfig.timePerMove != null){
                if(moveMadeInTime(timeTakenSinceLastMove)){
                    board.move(move);
                }
                else{
                    winner = move.getPlayer().flip();
                }
            }else{
                if(moveMadeInTime(move.getPlayer())){
                    board.move(move);
                }
                else{
                    winner = move.getPlayer().flip();
                }
            }
        }else{
            board.move(move);
        }
    }

    private boolean moveMadeInTime(int timeTakenSinceLastMove) {
        return timeTakenSinceLastMove < maxTimePerPlayer;
    }

    private boolean moveMadeInTime(Player player) {
        return player.getTimeUsedinMillis() < maxTimePerPlayer;
    }


}
