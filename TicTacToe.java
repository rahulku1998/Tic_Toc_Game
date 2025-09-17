package org.example.lld_Tic_tac.GAME_design;

public class TicTacToe {
    private final Player player1,player2;
    private final Board board;

    public TicTacToe(Player player1,Player player2,Board board){
        this.player1=player1;
        this.player2=player2;
        this.board=board;
    }

    Result  start(){
        Player currentplayer=this.player1;
        while(!this.board.isFull()){
            Move currmove=currentplayer.play();
            this.board.applyMove(currmove, currentplayer.getSymbol());
            if(this.board.hasWinningLine(currentplayer.getSymbol())){
                System.out.println("the game is up");
                return new Result( false,currentplayer);
            }
            if(currentplayer==this.player1){
                currentplayer=this.player2;
            }
            else{
                currentplayer=this.player1;
            }

        }
        return new Result(true,null);

    }


}
