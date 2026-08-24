class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        int pr=1; 
        boolean t=false;
        int tr=0, zeroCount = 0;
        for(int i=0;i<nums.length;i++){
          if(nums[i]!=0){  
          pr*=nums[i];
          }else{
            t = true;
            zeroCount++;
            tr=i;
          }
        }
        if(zeroCount>1){
            return res;
        }else if(t){
          res[tr]=pr;
        }else{
           for(int i=0;i<nums.length;i++)
            nums[i]=pr/nums[i];

            return nums;
        }
       return res;
    }
}  
