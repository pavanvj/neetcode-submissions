class Pair{
    int row;
    int col;
    public Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int count=0;
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++){
            if(grid[i][j]==2){
                q.add(new Pair(i,j));
            }
            if(grid[i][j]==1){
              count++;
            }
        }
         System.out.println(count);
        int tm=0;
        int countRotten = 0;
        int rdir[] = {-1,0,1,0};
        int cdir[] = {0,1,0,-1};
        while(countRotten<count && !q.isEmpty()){
          int size = q.size();
          for(int i=0;i<size;i++){
            Pair p = q.poll();
            for(int j=0;j<4;j++){
                int nrow = p.row+rdir[j];
                int ncol = p.col+cdir[j];
                if(nrow<r && ncol<c && nrow>=0 
                      && ncol >=0 && grid[nrow][ncol]==1){
                        grid[nrow][ncol] = 2;
                        q.add(new Pair(nrow,ncol));
                        countRotten++;
                      }
            }
          }
          tm++;
        }
        System.out.println(countRotten);
        if(countRotten!=count){
            return -1;
        }
        return tm;
    }
}
