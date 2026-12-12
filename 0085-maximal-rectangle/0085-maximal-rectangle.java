class Solution {
    public int maximalRectangle(char[][] matrix) {  
        int n = matrix.length; 
        int m = matrix[0].length;
        int[][] prefix = new int[n][m];  

        for(int i=0; i<n ; i++){
            for(int j=0; j<m; j++){
                prefix[i][j] = matrix[i][j]- '0'  ;
                if(i>0 && matrix[i][j]!='0'){
                    prefix[i][j] += prefix[i-1][j];
                }
            }
        }
 
        int max = 0;
        for(int k=0; k<n; k++){
            max = Math.max(max, largestRectangleArea(prefix[k]));
        }
        return max;
           
    }

    public int largestRectangleArea(int[] heights) {
    int n = heights.length;
    int[] nums = heights;
    Stack<Integer> st = new Stack<>();
    int[] Leftsmallest = new int[n];
    int[] rightsmallest  =  new int[n];
    for(int i=0; i<n; i++){
        // Leftsmallest = -1, -1, 1, 2, 1, 4  
        // Rightsmallest = 1, 6, 4, 4, 6, 6 
        //                 2, 6, 10, 6, 8, 3
        while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
            st.pop();
        }
        if (st.isEmpty()){
            Leftsmallest[i] = -1;
        }else{
            Leftsmallest[i] = st.peek();
        }
        st.push(i);
    }    

    st.clear();
    for (int i=n-1; i>=0; i--){
        while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
            st.pop();
        }
        if (st.isEmpty()){
            rightsmallest[i] = n;
        }else{
            rightsmallest[i] = st.peek();
        }
        st.push(i);
    }   
    int ans = 0;
    for(int k=0; k<n; k++){
        int area = nums[k] * (rightsmallest[k] - Leftsmallest[k] - 1);
        ans = Math.max(ans, area); 
    }
        return ans;
    }
}






