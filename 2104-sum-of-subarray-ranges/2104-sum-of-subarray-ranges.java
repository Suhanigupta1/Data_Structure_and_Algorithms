class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums) - sumSubarrayMins(nums);
    }
    public long sumSubarrayMins(int[] arr) {
        Stack<int[]> st1 = new Stack<>();
        int n = arr.length ;
        long ans = 0 ;
        long count = 0 ;
        for (int j = n - 1; j >= 0; j--) {
            int val = 1;
            while (!st1.isEmpty() && st1.peek()[0] >= arr[j]) {
                int[] popped = st1.pop();
                int value = popped[0];
                int freq = popped[1];
                count -= (long) value * freq;
                val += freq;
            }
            count += (long) arr[j] * val;
            st1.push(new int[]{arr[j], val});
            ans = ans + count;
        }
        return ans;
    }
    public long sumSubarrayMax(int[] arr) {
        Stack<int[]> st1 = new Stack<>();
        int n = arr.length ;
        long ans = 0 ;
        long count = 0 ;
        for (int j = n - 1; j >= 0; j--) {
            int val = 1;
            while (!st1.isEmpty() && st1.peek()[0] <= arr[j]) {
                int[] popped = st1.pop();
                int value = popped[0];
                int freq = popped[1];
                count -= (long) value * freq;
                val += freq;
            }
            count += (long) arr[j] * val;
            st1.push(new int[]{arr[j], val});
            ans = ans + count;
        }
        return ans;
    }
}









