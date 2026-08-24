class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String,List<String>> m = new HashMap<>();
        for(String str : strs){
            int[] hash = new int[26];
            for(int i=0;i<str.length();i++){
              hash[str.charAt(i)-'a']++;
            }
            String sh = Arrays.toString(hash);
            m.putIfAbsent(sh,new ArrayList<>());
            m.get(sh).add(str);

        }
        for(Map.Entry<String,List<String>> e: m.entrySet()){
            res.add(e.getValue());
        }
        return res;
    }
}
