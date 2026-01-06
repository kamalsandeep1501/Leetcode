import java.util.*;
public class leetcode_36 {
    public static void main(String[] args) {
        
        // Valid Sudoku
        char board[][]={
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };

        boolean isValid=true;
        Set<String> seen=new HashSet<>();

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char number=board[i][j];
                if(number!='.'){
                    if(!seen.add(number + " in row " + i) ||
                       !seen.add(number + " in column " + j) ||
                       !seen.add(number + " in box " + i/3 + "-" + j/3)){
                        isValid=false;
                       }
                }
            }
        }
        for(String s : seen){
            System.out.println(s);
        }
        System.out.println("Is valid Sudoku: " + isValid);

    }
    
}
