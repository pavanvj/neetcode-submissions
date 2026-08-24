class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Map.Entry<Integer,Integer>> pq 
        = new PriorityQueue<>((a,b)->a.getValue().equals(b.getValue())?
                                  b.getKey()-a.getKey():b.getValue()-a.getValue());
        for(Map.Entry<Integer,Integer> entry: m.entrySet()){
            pq.offer(entry);
        }                   
        int[] res = new int[k];
        for(int i=0;i<k;i++){
          res[i] = pq.poll().getKey();
        }       
        return res;
    }
      
}
