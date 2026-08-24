class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            Set<Integer> set = new HashSet<>();
            for(int j=i+1;j<nums.length;j++){
                int sum = nums[i]+nums[j];
               if(set.contains(-1*sum)){
                  List<Integer> li = Arrays.asList(nums[i],nums[j],-1*sum);
                  System.out.println(li);
                  Collections.sort(li);
                  res.add(li);
               }else{
                set.add(nums[j]);
               }
            }
        }
        List<List<Integer>> result = new ArrayList<>();
        for(List<Integer> li:res){
           result.add(li); 
        }
        return result;
    }
}
