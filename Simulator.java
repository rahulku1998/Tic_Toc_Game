package org.example.lld_Tic_tac.GAME_design;

public class Simulator {
    public static void main(String[] args){
        TicTacToe ticTacToe=new TicTacToe(new Player('x'),new Player('y'),
                new Board());
        Result result=ticTacToe.start();
        if(result.isDraw()){
            System.out.println("Draw ho chuka h match ");
        }
        else{
            System.out.println("winner is " + result.getWinner().getSymbol());
        }
    }
}
