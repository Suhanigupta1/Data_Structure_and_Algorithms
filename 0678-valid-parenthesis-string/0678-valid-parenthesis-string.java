class Solution {
    public boolean checkValidString(String s) {
        int n = s.length();
        Stack<Integer> leftStack = new Stack<>();
        Stack<Integer> StarStack = new Stack<>();
        for(int i=0; i<n; i++){
            if(s.charAt(i)=='*'){
                StarStack.push(i);
            }else if(s.charAt(i)=='('){
                leftStack.push(i);
            }else{
                if(leftStack.isEmpty() && StarStack.isEmpty() )   {
                    return false;
                }else if(!leftStack.isEmpty()){
                    leftStack.pop();
                }else{
                    StarStack.pop();
                }
            }
        }
        while(!leftStack.isEmpty() && !StarStack.isEmpty()){
            if(leftStack.pop() > StarStack.pop()){
                return false;
            }
        }   
        return leftStack.size()==0;
    }
}
   

