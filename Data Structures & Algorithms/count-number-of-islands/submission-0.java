class Pair{
    int first;
    int second;
    public Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    private void bfs(char[][] grid,int m, int n, int[][] vis){
      int r = grid.length;
      int c = grid[0].length; 
      int rdir[] = {-1,0,1,0};
      int cdir[] = {0,1,0,-1};
      Queue<Pair> q = new LinkedList<>();
      q.add(new Pair(m,n));
      vis[m][n]=1;
      while(!q.isEmpty()){
        int crow = q.peek().first;
        int ccol = q.peek().second;
        q.poll();
      for(int i=0;i<4;i++){
        int nrow = crow+rdir[i];
        int ncol = ccol+cdir[i];
        if(nrow<r && ncol<c && nrow>=0 && ncol>=0 && 
             grid[nrow][ncol] == '1' && vis[nrow][ncol]==0){
            vis[nrow][ncol] = 1;
            q.add(new Pair(nrow,ncol));
        }
      }
      }
    }
    
    public int numIslands(char[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int res = 0;
        int[][] vis = new int[r][c];
        for(int i=0;i<r;i++)
        for(int j=0;j<c;j++){
            if(grid[i][j]=='1' && vis[i][j]==0){
                bfs(grid,i,j,vis);
                res++;
            }
        }
        return res;
    }
}
