class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length, max=0;
        int[] lis = new int[n];
        for(int i=n-1;i>=0;i--){
        for(int j=i+1;j<n;j++){
          if(nums[i]<nums[j])
            lis[i] = Math.max(lis[i],1+lis[j]);
        }
        max = Math.max(max,lis[i]);
        }
        return max+1;


    }
}
