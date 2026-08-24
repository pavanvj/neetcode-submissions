class Solution {
    public boolean isPalindrome(String s) {
        int l=0, r=s.length()-1;
        int a = 'a'; int b = 'A';
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<28;i++){
            // System.out.println('A'+i);
            set.add('a'+i);
            set.add('A'+i);
        }
            for(int i=0;i<9;i++){
            // System.out.println('A'+i);
            set.add('0'+i);
        }
        while(l<r){
          if(!set.contains(s.charAt(l)+0)){
             System.out.println(s.charAt(l)+0);
               System.out.println("2");
             l++;
             continue;
          } 
          if(!set.contains(s.charAt(r)+0)){
             r--;
              System.out.println("3");
             continue;
          } 
          System.out.println(s.charAt(l));
          System.out.println(s.charAt(r));
          if(Character.toUpperCase(s.charAt(l))!=Character.toUpperCase(s.charAt(r)))
          return false;
           
          l++;
          r--;
        }
        return true;
    }
}
