class Solution {
    public List<List<String>> solveNQueens(int n) {

        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];

        helper(allBoards, board, 0);

        return allBoards;
        
    }


    private void helper(List<List<String>> allBoards, char[][] board, int c){

        if(c == board.length){
            formBoards(allBoards, board);
            return;
        }


        for(int row =0; row<board.length; row++){
           if(isSafe(row, c, board)){
            board[row][c] = 'Q';
            helper(allBoards, board, c+1);
            board[row][c] = '.';

           }
        }

    }


    private void formBoards(List<List<String>> allBoards, char[][] board){


        String row = "";
        List<String> newBoard = new ArrayList<>();

        for(int i =0; i<board.length; i++){
            row="";
            for(int j = 0; j<board.length; j++){
                if(board[i][j] == 'Q'){
                    row+='Q';
                }else{
                    row+='.';
                }
            }

            newBoard.add(row);
        }


       allBoards.add(newBoard);
    }



    private boolean isSafe(int row, int col, char[][] board){


        //horizontal
        for(int i = 0; i<board.length; i++){
            if(board[i][col] == 'Q')
            return false;

        }


        //vertical
        for(int i = 0; i<board.length; i++){
            if(board[row][i] == 'Q')
            return false;

        }


        //top right
        for(int i = row, j=col; i<board.length && j<board.length; i++, j++){
            if(board[i][j] == 'Q')
            return false;

        }

        //top left
        for(int i = row, j=col; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q')
            return false;

        }


        //bottom right
        for(int i = row, j=col; i<board.length && j<board.length; i++, j++){
            if(board[i][j] == 'Q')
            return false;

        }

        //bottom left
        for(int i = row, j=col; i<board.length && j>=0; i++, j--){
            if(board[i][j] == 'Q')
            return false;

        }

        return true;

    }
}
