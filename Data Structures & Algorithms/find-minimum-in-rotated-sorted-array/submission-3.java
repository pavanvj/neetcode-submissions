class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int high = n-1;
        int low = 0;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[low]<=nums[high]){
                return nums[low];
            }
            if(mid-1>=0 && nums[mid]<nums[mid-1]){
                return nums[mid];
            }
            if(nums[mid]<nums[high]){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return nums[0];
    }
}
