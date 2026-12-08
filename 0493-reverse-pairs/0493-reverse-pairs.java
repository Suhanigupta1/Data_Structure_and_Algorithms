class Solution {
    public int reversePairs(int[] nums) {
        int n = nums.length;
        int ans = mergeSort(nums, 0, n-1);
        return ans;
    }

    public int countPairs(int[] nums, int start, int mid, int end){
        int count = 0;
        int temp = mid + 1 ;
        for(int i=start; i<=mid; i++){
            while(temp <= end && (long)nums[i] > (long)2 * nums[temp]){
                temp++;
            }
            count += (temp - (mid + 1));
        }
        return count;
    }

    public int mergeSort(int[] nums, int start, int end){
        if(start >= end){
            return 0;
        }
        int counPairs = 0;
        int mid = start + (end - start) / 2  ; 
        counPairs += mergeSort(nums, start, mid);
        counPairs += mergeSort(nums, mid + 1, end);
        counPairs += countPairs(nums, start, mid, end);
        merge(nums, start, mid, end) ;
        return counPairs;
    }

    public void merge(int[] nums, int left , int mid, int right){
        int i = left;
        int j = mid + 1;
        int k =  0;
        int[] arr = new int[right-left+1];

        while(i<=mid && j<=right){
            if(nums[i]<=nums[j]){
                arr[k] = nums[i];
                i++;
            }else{
                arr[k] = nums[j];
                j++;
            }
            k++;
        }
        while(i<=mid ){
            arr[k] = nums[i];
            i++;
            k++;
        }

        while(j<=right){
            arr[k] = nums[j];
            j++;
            k++;
        } 

        for(int m=0; m <arr.length ; m++){
            nums[left + m] = arr[m];
        }
    }
}






