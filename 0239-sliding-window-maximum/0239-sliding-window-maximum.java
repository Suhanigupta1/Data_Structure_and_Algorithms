class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=0; i<k; i++){
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]){
                dq.pollLast();
            }
            dq.addLast(i);
        }
        int m=0;
        ans[m] = nums[dq.peekFirst()];
        m++;
        for(int j=0; j<n-k; j++){
            if(!dq.isEmpty() && dq.peekFirst() == j){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[j+k]){
                dq.pollLast();
            } 
            dq.addLast(j+k);
            ans[m] = nums[dq.peekFirst()];
            m++;
        }
        return ans;
    }
}

















