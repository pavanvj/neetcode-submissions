class Solution {

    public String encode(List<String> strs) {
        String del = "#";
        String res = new String();
      for(String str: strs){
         res = res.concat(Integer.toString(str.length()).concat("#").concat(str));
      }
      return res;
    }

    public List<String> decode(String str) {
      List<String> res = new ArrayList<>();
      for(int i=0;i<str.length();i++){
        String num = new String();
        while(str.charAt(i)!='#'){
            num+=str.charAt(i++);
        }
        Integer count = Integer.parseInt(num);
        String strToAdd = new String();
        for(int j=0;j<count;j++){
          i++;
          strToAdd+=str.charAt(i);
        }
         res.add(strToAdd); 
      }
      return res;
    }
}
