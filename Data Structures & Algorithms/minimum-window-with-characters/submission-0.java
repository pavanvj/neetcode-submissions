class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> countT = new HashMap<>();
        Map<Character,Integer> win = new HashMap<>();
        for(int i=0;i<t.length();i++){
          countT.put(t.charAt(i),countT.getOrDefault(t.charAt(i),0)+1);
        }

        int l=0, r=0, currCount = 0, need = countT.size(), have = 0;
        int resLen = Integer.MAX_VALUE;
        int[] resIn = new int[]{-1,-1};
        for(r=0;r<s.length();r++){
          win.put(s.charAt(r),win.getOrDefault(s.charAt(r),0)+1);
          if(countT.containsKey(s.charAt(r))&&
               countT.get(s.charAt(r)).equals(win.get(s.charAt(r)))){
                 have++;
               }
            while(have==need){
                if(r-l+1<resLen){
                    resIn[0] = l;
                    resIn[1] = r;
                    resLen = r-l+1;
                }
                win.put(s.charAt(l),win.get(s.charAt(l))-1);
                if(countT.containsKey(s.charAt(l))&&
               countT.get(s.charAt(l)) > win.get(s.charAt(l))){
                have--;
               }
               l++;
            }   
        }
 
       return resLen == Integer.MAX_VALUE ? "" : s.substring(resIn[0], resIn[1] + 1);
    }
}
