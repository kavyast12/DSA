class Solution {
    public boolean exist(char[][] board, String word) {
                for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(dsf(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
    public static  boolean dsf(char[][] board,String word,int i,int j,int index){
        if(index==word.length()){
            return true;
        }
        if(i<0||j<0||i>=board.length||j>=board[0].length||board[i][j]!=word.charAt(index)){
            return false;
        }
        char ch=board[i][j];
        board[i][j]='#';
        boolean found=dsf(board, word, i+1, j, index+1)||dsf(board, word, i-1, j, index+1)||
        dsf(board, word, i, j+1, index+1)||dsf(board, word, i, j-1, index+1);
        board[i][j]=ch;
        return found;
    }
}