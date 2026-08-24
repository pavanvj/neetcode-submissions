class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> numCountMap = new HashMap<>();
        int length = nums.length;
        List<List<Integer>> li = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
           numCountMap.put(nums[i],numCountMap.getOrDefault(nums[i],0)+1);
        }
        for(int i=0;i<=length;i++){
            li.add(new ArrayList<>());
        }
        for(Map.Entry<Integer,Integer> map: numCountMap.entrySet()){
           li.get(map.getValue()).add(map.getKey()); 
        }
        
        int[] res = new int[k];
       
        int currSize = 0;

        for(int i=length;i>0 && currSize<k;i--){
           for(int j=0;j<li.get(i).size();j++){
            res[currSize++] = li.get(i).get(j);
            if(currSize==k){
                return res;
            }
           }
        }
        return res;
    }
}
