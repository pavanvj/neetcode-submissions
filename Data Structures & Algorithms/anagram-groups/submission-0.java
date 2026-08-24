class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();
        for(String str: strs){
            int[] hash = new int[28];
          for(char c: str.toCharArray()){
            hash[c-'a']++;
          }
          String h = Arrays.toString(hash);
          if(map.get(h)==null){
            map.put(h,new ArrayList<>());
          }
          map.get(h).add(str);
        }
        
        // for(int i=0;i<map.size();i++){
        //     res.addAll(map.
        // }
        for(Map.Entry<String,List<String>> m: map.entrySet()){
           res.add(m.getValue());
        }
        return res;
    }
}
