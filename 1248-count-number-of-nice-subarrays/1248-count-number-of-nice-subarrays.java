class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n];
        for(int i=0; i<n; i++){
            if(nums[i]%2==0){
                nums[i] = 0;
            }else{
                nums[i] = 1; 
            }
        }
        prefix[0] = nums[0];
        for(int j=0; j<n; j++){
            prefix[j] = nums[j];
            if(j>0){
                prefix[j] += prefix[j-1] ;
            }
        }

        HashMap<Integer,Integer > hm = new HashMap<>();
        hm.put(0, 1);
        int count = 0;
        for(int m=0; m<n; m++){
            int val = prefix[m] - k;
            if(hm.containsKey(val)){
                count += hm.get(val);
            }
            hm.put(prefix[m] , hm.getOrDefault(prefix[m], 0) + 1);
        }
        return count;
        
    }
}





 
