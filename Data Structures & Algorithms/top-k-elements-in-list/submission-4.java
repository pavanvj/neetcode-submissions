class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        List<List<Integer>> li = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
        }

        for(int i=0;i<=nums.length;i++){
             li.add(new ArrayList<>());
        }

        for(Map.Entry<Integer,Integer> entry: m.entrySet()){
            li.get(entry.getValue()).add(entry.getKey());
        }
        int[] res = new int[k];
        int in = 0;
        for(int i=nums.length;i>0&&in<k;i--){
            for(int j=0;j<li.get(i).size();j++){
                res[in++] = li.get(i).get(j);
                if(in==k){
                    return res;
                }
            }
        }
        return res;

    }
}
