class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length,l=0,r=0;
        int[] res = new int[n-k+1];
        Deque<Integer> q = new ArrayDeque<>();
        while(r<n){
          while(!q.isEmpty() && q.peekLast() < nums[r]){
            q.pollLast();
          }
          q.offer(nums[r]);
          if(r-l+1==k){
            res[l]=q.peekFirst();
            if(q.peekFirst()==nums[l]){
                q.pollFirst();
            }
            l++;
          } 
          r++; 
        }
        return res;
    }
}
