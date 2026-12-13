class Solution {
    public int numberOfSubstrings(String s) {
        int[] alpha = new int[3]; 
        int n = s.length();
        int count = 0;
        for(int l = 0, r = 0; r < s.length(); r++){
            if(s.charAt(r) == 'a'){
                alpha[0]++;
            }else if(s.charAt(r)=='b'){
                alpha[1]++;
            }else if(s.charAt(r)=='c'){
                alpha[2]++;
            }

            while(alpha[0]>=1 && alpha[1]>=1 && alpha[2]>=1){
                count += (n-r);
                int ch = s.charAt(l)-'a';
                alpha[ch]--;
                l++;
            }
        };
        return count;
    }
}

