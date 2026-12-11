class Solution {
    public int splitArray(int[] nums, int k) {
        int start = 0;
        int end = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            start = Math.max(start, nums[i]);
            end += nums[i];
        }
        int ans = Integer.MAX_VALUE;
        while(start<=end){
            int mid = start + (end-start) / 2 ;
            if(isPossible(nums, mid, k)){
                ans = Math.min(ans,mid);
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return ans;
    }

    public boolean isPossible(int[] nums, int mid, int k){
        int val = 1;
        int sum = 0;
        for(int i=0; i < nums.length; i++){
            if(sum + nums[i] <=mid){
                sum+= nums[i];
            }else{
                val++;
                sum=nums[i];
            }
        } 
        if(val<=k){
            return true;
        }
        return false;

    }
}







