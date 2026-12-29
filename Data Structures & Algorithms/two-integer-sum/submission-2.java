class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> s = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            Integer a = target-nums[i];
            Integer b = s.get(a);
            if(b!=null)
            return new int[]{b,i};
            else s.put(nums[i],i);
        }
        return new int[]{};
    }
}
