class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] ans = new int[n];
        for(int i=0; i<n; i++){
            ans[i] = 1;
        }

        for(int j=0; j<n; j++){
            if(j+1 < n && ratings[j+1] < ratings[j]){
                ans[j] = Math.max(ans[j+1] + 1, ans[j]);
            }
            if(j-1 >= 0 && ratings[j-1] < ratings[j]){
                ans[j] = Math.max(ans[j-1] + 1, ans[j]);
            }

        }

        for(int k=n-1; k>=0; k--){
            if(k+1 < n && ratings[k+1] < ratings[k]){
                ans[k] = Math.max(ans[k+1] + 1, ans[k]);
            }
            if(k-1 >= 0 && ratings[k-1] < ratings[k]){
                ans[k] = Math.max(ans[k-1] + 1, ans[k]);
            }
        }

        int finalAns = 0;
        for(int i=0; i<n; i++){
            finalAns+= ans[i];
        }
        return finalAns;
    }
}

// 5 ,4, 3, 2, 1
// 1, 1, 1, 1, 1

