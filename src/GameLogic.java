import  java.util.ArrayList;
enum Side {
    NORTH, SOUTH, EAST, WEST
}
public class GameLogic {
    public static int moveTileUpAsFarAsPossible(int[][] board, int r, int c, int minR) {
        // TODO: fill this in in tasks2,3,4
        int new_r=r;
        int val=board[r][c];
        int pos=0;
        boolean merge=false;
        while ( new_r>0 && (board[new_r-1][c]==0 || board[new_r-1][c]==val) &&r>minR && new_r-1>=minR){
            new_r--;
            if(board[new_r][c]==val  ){
                merge=true;
                break;
            }
        }
        if(merge){
            board[new_r][c] = val*2;
            board[r][c]=0;
            return new_r+1;

        }else{
            if(new_r<r){
                board[new_r][c]=val;
                board[r][c]=0;
            }
            return 0;
        }

    }

    public static void tiltColumn(int[][] board, int c) {
        // TODO: fill this in in task 5


        int minR=0;

        for (int r=0; r<board.length;r++) {
            if (board[r][c] !=0) {
                int result=moveTileUpAsFarAsPossible(board,r,c,minR);

                if (result !=0) {
                    minR=result;
                }
            }
        }
        }



    public static void tiltUp(int[][] board) {
        // TODO: fill this in in task 6
        for(int i=0;i<board[0].length;i++){
            tiltColumn( board, i);
        }
        return;
    }
    public static void rotate_right(int [][] board){
        int [][]newboard=new int [board.length][board[0].length];
        int i=0;
        int col=board.length-1;
        int row=0;
        while(i< board.length){
            int row_new=0;
            for(int r=0;r< board.length;r++){
                int c=r;
                newboard[row_new][col]=board[row][c];
                row_new++;
            }
            i++;
            col--;
            row++;
        }

       for(int j=0;j<newboard.length;j++){
           for(int k=0;k<newboard[0].length;k++){
               board[j][k]=newboard[j][k];
           }
       }


    }
    public static void rotateRight(int [][]board){
        rotate_right(board);
        rotate_right(board);
        rotate_right(board);
        tiltUp( board);
        rotate_right(board);

    }
    public static void rotateDown(int [][]board){
        rotate_right(board);
        rotate_right(board);
        tiltUp(board);
        rotate_right(board);
        rotate_right(board);
    }
    public static void rotateLft(int [][]board){
     rotate_right(board);
     tiltUp(board);
     rotate_right(board);
     rotate_right(board);
     rotate_right(board);
    }

    public static void tilt(int[][] board, Side side) {
        // TODO: fill this in in task 7
        if (side==Side.NORTH) {
            // side =="NORTH" this wrong java
            tiltUp(board);

        } else if(side==Side.EAST){

            rotateRight(board);

        }else if(side==Side.SOUTH){

           rotateDown(board);

        }else{
            //WEST ------  LEFT
           rotateLft(board);
        }
    }
}
