class Solution {
    public int characterReplacement(String s, int k) {
        int l=0;
        int length = s.length();
        int[] c = new int[27];
        int max = 0;
        int res = 0;
        for(int r=0;r<length;r++){
          c[s.charAt(r)-'A']++;
          max = Math.max(max,c[s.charAt(r)-'A']);
          if(r-l+1-max>k){
            c[s.charAt(l)-'A']--;
            l++;
          }
           res = Math.max(res,r-l+1);
        }
        return res;
        
    }
}
