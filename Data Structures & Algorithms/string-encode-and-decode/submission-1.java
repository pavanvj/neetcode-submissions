class Solution {

    public String encode(List<String> strs) {
        StringBuilder s = new StringBuilder();
       for(String st: strs){
         s.append(st.length()).append('#').append(st);
       }
       return s.toString();
    }

    public List<String> decode(String str) {
       List<String> res = new ArrayList<>(); 
      for(int i=0;i<str.length();i++){
        StringBuilder s = new StringBuilder();
        while(str.charAt(i)!='#'){
          s.append(str.charAt(i++));
        }
        Integer count = Integer.parseInt(s.toString());
        int j=0;
        StringBuilder r = new StringBuilder();
        while(j<count){
            i++;
          r.append(str.charAt(i));
          j++;
        }
        res.add(r.toString());
      }
      return res;
}
}
