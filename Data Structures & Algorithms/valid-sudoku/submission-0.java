
class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> set1 = new HashSet<>();
        HashSet<Character> set2 = new HashSet<>();
        HashSet<Character> set3 = new HashSet<>();
        for(int i =0; i<9;i++){
            for(int j=0;j<9;j++){
                if(set1.contains(board[i][j])){
                    return false;
                }
                else{
                    if(board[i][j]!='.'){
                    set1.add(board[i][j]);
                    }
                }

            }
            set1.clear();
        }
        for(int i =0; i<9;i++){
            for(int j=0;j<9;j++){    
                if(set2.contains(board[j][i]))
                    return false;
                else{
                    if(board[j][i]!='.'){
                    set2.add(board[j][i]);
                    }
                }
            }
            set2.clear();
        }
        for(int i =0; i<9;i++){
            
                int box_start_row = (i/3)*3;
                int box_end_row = (i/3)*3+3;
                int box_start_col= (i%3)*3;
                int box_end_col = box_start_col+3;
                for(int r = box_start_row; r<box_end_row;r++){
                    for(int c = box_start_col; c<box_end_col;c++){
                        if(set3.contains(board[r][c]))
                            return false;
                        else{
                            if(board[r][c]!='.'){
                                set3.add(board[r][c]);
                            }
                        }
                    }
                }
                set3.clear();
            
        }
        return true;

    
    }
}