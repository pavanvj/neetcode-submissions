class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        Map<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Map.Entry<Integer,Integer>> p = 
            new PriorityQueue<>((a,b)->a.getValue()-b.getValue());

            for(Map.Entry<Integer,Integer> entry: m.entrySet()){
                p.offer(entry);
                if(p.size()>k){
                    p.poll();
                }
            }

            for(int i=0;i<k;i++){
                res[i] = p.poll().getKey();
            }
            return res;

    }
}
