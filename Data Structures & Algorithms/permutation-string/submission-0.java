class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] hash = new int[28];
        int[] hash1 = new int[28];
        int k = s1.length();
        for(int i=0;i<k;i++){
            hash[s1.charAt(i)-'a']++;
        }
        int l=0,r=0;
        while(r<s2.length()){
            hash1[s2.charAt(r)-'a']++;
            if(r-l+1==k){
                if(Arrays.toString(hash).equals(Arrays.toString(hash1))){
                return true;
               }
                hash1[s2.charAt(l)-'a']--;
                l++;
            }
              r++;
        }
        return false;
    }
}
