class Solution {
    public int[][] dp;
    public boolean checkValidString(String s) {
        int n = s.length();
        dp = new int[n][n];
        for(int i=0; i< n; i++){
            Arrays.fill(dp[i] , -1);
        }
        return checkValidString(s, 0, 0);
    }
    public boolean checkValidString(String s, int ind, int openingBrackets){
        if(ind == s.length()){
            return openingBrackets==0;
        }
        if(dp[ind][openingBrackets] != -1){
            return dp[ind][openingBrackets]==1;
        }
        boolean ans = false  ;
        if(s.charAt(ind)=='*'){
            ans |= checkValidString( s, ind+1, openingBrackets+1);
            ans |= checkValidString( s, ind+1, openingBrackets);
            if(openingBrackets>=1){
                ans|= checkValidString( s, ind+1, openingBrackets-1);
            }
        }else{
            if(s.charAt(ind)=='('){
                ans |= checkValidString(s, ind+1, openingBrackets+1);
            }else{
                if(openingBrackets>=1){
                   ans |= checkValidString(s, ind+1, openingBrackets-1);
                }
            }
        }
        dp[ind][openingBrackets] = ans ? 1: 0 ;
        return ans;
    }
}