package org.example.lld_Tic_tac.GAME_design;

public class Result {
    private final boolean draw;
    private final Player winner;
    public Result(boolean draw,Player winner){
        this.draw=draw;
        this.winner=winner;
    }
    public boolean isDraw() {
        return draw;
    }

    public Player getWinner() {
        return winner;
    }
}
