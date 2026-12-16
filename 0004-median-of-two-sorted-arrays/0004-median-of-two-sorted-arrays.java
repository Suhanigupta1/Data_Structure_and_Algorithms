class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int total = n+m;
        int k = (n + m + 1)/2;
        // if(n>m){
        //     return findMedianSortedArrays(nums2, nums1);
        // }

        int start = Math.max(-1, k-m-1);
        int end = Math.min(k-1, n-1);

        while(start<=end){
            int mid = start + (end-start)/2;
            int A = mid;
            int B = k-(mid+1) -1;
            int leftA = A >= 0 ? nums1[A] : Integer.MIN_VALUE  ; 
            int leftB = B >= 0 ? nums2[B] : Integer.MIN_VALUE  ; 
            int rightA = A+1 < n ? nums1[A+1] : Integer.MAX_VALUE ;
            int rightB = B+1 < m ? nums2[B+1] : Integer.MAX_VALUE ;

            if(leftA <= rightB && leftB <= rightA){
                if(total % 2 != 0){
                    return (double)Math.max(leftA, leftB)  ;
                }else{
                    return ((double) Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;     
                }
            }else if(leftA > rightB){
                end = mid-1; 
            }else{
                start = mid+1;
            }
        }
        return -1.0;
    }
}


