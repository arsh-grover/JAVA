class Solution {
    static boolean findEmptyCell(char[][]board,int[]emptyCell){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    // store empty cell ke row and col for future use
                    emptyCell[0]=i;
                    emptyCell[1]=j;
                    return true;
                }
            }
        }
        return false;
    }
    static boolean isSafe(char[][]board,char charValue,int rowIndex,int colIndex){
        // horizontal checking
        for(int i=0;i<9;i++){
            if(board[rowIndex][i]==charValue) return false;
        }
        // vertical checking
        for(int i=0;i<9;i++){
            if(board[i][colIndex]==charValue) return false;
        }

        // for 3x3 matrix ya chote box ke liye 
        int startRow=rowIndex-(rowIndex%3);
        int startCol=colIndex-(colIndex%3);
        // travel over that 3x3
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                int actualRow=startRow+i;
                int actualCol=startCol+j;
                if(board[actualRow][actualCol]==charValue) return false;
            }
        }
        return true;

    }
    static boolean solveSudokuHelper(char[][]board){
        //base case
        // mai tab manunga ki puzzle solve hogya hai jab mere saare empty space fill hogye honge
        int[]emptyCell=new int[2];
        if(!findEmptyCell(board,emptyCell)) return true;

        // lets say we found an empty cell
        int rowIndex=emptyCell[0];
        int colIndex=emptyCell[1];
        // we will fill the empty cell with valid value
        for(int value=1;value<=9;value++){
            char charValue=(char)(value+'0');
            if(isSafe(board,charValue,rowIndex,colIndex)){
                board[rowIndex][colIndex]=charValue;
                // baki recursion sambhalega
                if(solveSudokuHelper(board)) return true;
            }
                board[rowIndex][colIndex]='.';
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        solveSudokuHelper(board);
    }
}