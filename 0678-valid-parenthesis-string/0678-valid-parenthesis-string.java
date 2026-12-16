class Solution {
    public boolean checkValidString(String s) {
        int size = s.length();
        int[][] dp = new int[size+1][size+1];
        dp[size][0] = 1;    
        for(int ind=size-1; ind>=0; ind--){
            for(int openingBrackets=0; openingBrackets<=size-1; openingBrackets++){
                int ans = 0  ;
                if(s.charAt(ind)=='*'){
                    ans |= dp[ind+1][openingBrackets+1];
                    ans |= dp[ind+1][openingBrackets];
                    if(openingBrackets>=1){
                        ans|= dp[ind+1][openingBrackets-1];
                    }
                }else{
                    if(s.charAt(ind)=='('){
                        ans |= dp[ind+1][openingBrackets+1];
                    }else{
                        if(openingBrackets>=1){
                        ans |= dp[ind+1][openingBrackets-1];
                        }
                    }
                }
                dp[ind][openingBrackets] = ans ;
            }
        }
        return dp[0][0] == 1 ? true : false;
    }
}
   