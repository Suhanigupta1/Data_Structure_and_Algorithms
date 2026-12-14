class Solution {
    public List<String> ls;
    public List<String> generateParenthesis(int n) {
      int open = n-1;
      int close = n-1;
      ls = new ArrayList<>();
      StringBuilder sb = new StringBuilder();
      backtrack(n, 0, 0, sb);
      return ls;
    }


    public void backtrack(int n, int open, int close, StringBuilder sb){
        if( open==n && close==n ){
            ls.add(sb.toString());
            return;
        }

        if(open < n){
            sb.append("(");
            backtrack(n, open+1, close, sb);
            sb.deleteCharAt(sb.length() - 1);
        } 
        if(close < open){
            sb.append(")");
            backtrack(n, open, close+1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}


