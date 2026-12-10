class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<Integer>();
        for(int i=0; i<num.length(); i++){
            int ch = num.charAt(i) - '0';
            while(!st.isEmpty() && k>0 && st.peek() > ch){   
                st.pop();
                k--;
            }
            st.add(ch);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.insert(0, st.pop());
        }
        while(sb.length()!=0 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        while(sb.length()!=0 && k>0){
            sb.deleteCharAt(sb.length() - 1);
            k--;
        }
        if(sb.length()==0){
            return "0";
        }
        return new String(sb);
    }
}




