class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
     //First find row in which target is present using binary search
     //Then find target in that row using binary search
     int top = 0, bot = matrix.length-1;
     int col = matrix[0].length;
     while(top<=bot){
        int midr = (top+bot)/2;
        if(target > matrix[midr][col-1])
          top = midr + 1;
        else if(target < matrix[midr][0])
          bot = midr - 1;
        else
          break;  
     }
     if (!(top <= bot)) {
            return false;
        }

     int row = (top+bot)/2;
     int l = 0, h=col-1;
     while(l<=h){
        int mid = (l+h)/2;
        if(target > matrix[row][mid])
         l=mid+1;
        else if(target < matrix[row][mid]) 
         h=mid-1;
        else
         return true; 
     }
     return false;
    }
}
