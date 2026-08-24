class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
        }
        List<Map.Entry<Integer,Integer>> li = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:m.entrySet()){
            li.add(entry);
        }
        Collections.sort(li, 
          new Comparator<Map.Entry<Integer,Integer>>(){
            public int compare(Map.Entry<Integer,Integer> a, Map.Entry<Integer,Integer> b){
                return a.getValue().equals(b.getValue())?b.getKey()-a.getKey():b.getValue()-a.getValue();
            }
          });

        int[] res = new int[k];   
        for(int i=0;i<k;i++){
            res[i] = li.get(i).getKey();
        } 
        return res;
    }
      
}
