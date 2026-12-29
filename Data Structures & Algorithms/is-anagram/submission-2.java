class Solution {
    public boolean isAnagram(String s, String t) {
      int[] h1 = new int[26];
      int[] h2 = new int[26];
      for(int i=0;i<s.length();i++)
      h1[s.charAt(i)-'a']++;
      for(int i=0;i<t.length();i++)
      h2[t.charAt(i)-'a']++;

      for(int i=0;i<h1.length;i++){
        if(h1[i]!=h2[i])
        return false;
      }
      return true;
    }
}
