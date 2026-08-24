class Solution {
    public boolean isAnagram(String s, String t) {
      int[] hash1 = new int[28];
      int[] hash2 = new int[28];
      for(int i=0;i<s.length();i++){
        hash1[s.charAt(i)-'a']++;
      }
      for(int i=0;i<t.length();i++){
        hash2[t.charAt(i)-'a']++;
      }
      return Arrays.toString(hash1).equals(Arrays.toString(hash2));
    }
}
