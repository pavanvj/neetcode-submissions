class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int j=numbers.length-1, i=0;
        int[] res = new int[2];
        while(i<j){
            int sum = numbers[i]+numbers[j];
            if(sum ==target){
              res[0]=i+1;
              res[1]=j+1;
              break;
            }else if(sum<target){
              i++;
            }else{
                j--;
            }
        }
        return res;
    }
}
