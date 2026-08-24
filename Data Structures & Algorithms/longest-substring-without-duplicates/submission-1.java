class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,result=0;
        Set<Character> set = new HashSet<>();
        for(int r=0;r<s.length();r++){
          if(!set.contains(s.charAt(r))){
             set.add(s.charAt(r));
             result=Math.max(result,r-l+1);
             System.out.println(result);
          }else{
             while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
             set.add(s.charAt(r));
          } 
        }
        return result;
    }
    }

