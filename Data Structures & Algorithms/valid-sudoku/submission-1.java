class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> row = new HashMap<>();
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<String, Set<Character>> square = new HashMap<>();
        
        for(int i=0;i<9;i++)
        for(int j=0;j<9;j++){
          if(board[i][j] == '.')
          continue;
          
          row.putIfAbsent(i,new HashSet<>());
          if(row.get(i).contains(board[i][j])){
            return false;
          }else{
            row.get(i).add(board[i][j]);
          }

           if(col.computeIfAbsent(j,k->new HashSet<>()).contains(board[i][j])){
            return false;
          }else{
            col.get(j).add(board[i][j]);
          }

          String sqKey = String.valueOf(i/3) + '.' + String.valueOf(j/3);

           if(square.computeIfAbsent(sqKey,k->new HashSet<>()).contains(board[i][j])){
            return false;
          }else{
            square.get(sqKey).add(board[i][j]);
          }
        }
        return true;
    }
}
