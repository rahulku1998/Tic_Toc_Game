package org.example.lld_Tic_tac.GAME_design;

public class Board {
    private final char [][] board;

    public Board(){
        this.board=new char[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                board[i][j]='.';
            }
        }
    }
    public void applyMove(Move move,char symbol){
        this.board[move.getX()][move.getY()]=symbol;
    }
    public boolean isFull(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(this.board[i][j]=='.')
                 return false;
            }
        }
        return true;
    }
    public boolean hasWinningLine(char symbol){
       return hasHorizWinLine(symbol) || hasVerticalLine(symbol) || hasDiagonalLine(symbol);
    }

    private boolean hasHorizWinLine(char symbol){
        for(int i=0;i<3;i++){
            if((this.board[i][0]==symbol) && (this.board[i][1]==symbol) &&(this.board[i][2]==symbol)){
                return true;
            }
        }
        return false;
    }
    private boolean hasVerticalLine(char symbol){
        for(int i=0;i<3;i++){
            if((this.board[0][i]==symbol)&&(this.board[1][i]==symbol) &&(this.board[2][i]==symbol)){
                return true;
            }
        }
        return false;
    }
    private boolean hasDiagonalLine(char symbol){
        return ((this.board[0][0]==symbol && this.board[1][1]==symbol && this.board[2][2]==symbol) ||
                (this.board[2][0]==symbol && this.board[1][1]==symbol && this.board[0][2]==symbol));

    }

}
