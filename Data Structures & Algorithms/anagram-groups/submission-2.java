class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> m = new HashMap<>();
        List<List<String>> res = new ArrayList<>();
        for(int i=0;i<strs.length;i++){
            int[] h = new int[26];
            for(int j=0;j<strs[i].length();j++){
                h[strs[i].charAt(j)-'a']++;
            }
            if(m.get(Arrays.toString(h))==null)
            m.put(Arrays.toString(h),new ArrayList<>());
            m.get(Arrays.toString(h)).add(strs[i]);
        }
        for(Map.Entry<String,List<String>> m1: m.entrySet()){
           res.add(m1.getValue());
        }
        return res;
    }
}
