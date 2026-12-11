class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();
        boolean add = true;
        for(int i = n-1; i>=0; i--){
            add = true;
            while( !st.isEmpty() && st.peek() < 0 && asteroids[i] > 0){
                if(Math.abs(st.peek()) <  asteroids[i]){
                    st.pop();
                }else if(Math.abs(st.peek()) == asteroids[i]){
                    st.pop();
                    add = false;
                    break;
                }else if( Math.abs(st.peek()) > asteroids[i] ){
                    add = false;
                    break;
                }   
            }
            if(add==true){
              st.push(asteroids[i]);
            }
        }

        int[] ans = new int[st.size()];
        int k=0;
        while(!st.isEmpty()){
            ans[k] = st.pop();
            k++;
        }
        return ans;
    }
}

// [3,5,-6,2,-1,4]




