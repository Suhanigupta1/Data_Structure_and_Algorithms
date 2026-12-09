class Solution {
    public String minWindow(String s, String t) {
        int n =  s.length(); 
        int m =  t.length();
        int count = m;
        int[] map = new int[128];
        
        int j=0;
        int k=0;
        for(int i=0; i<m; i++){
            char ch = t.charAt(i);
            map[ch]++;
        }
        int minlen  = Integer.MAX_VALUE;
        int start = 0; 
        while(k < n){
            char ch1 = s.charAt(k);  
            
            if (map[ch1]>0){
                count--;
            }
            map[ch1]--;
            
            while(count==0){
                int length  =  k - j + 1 ;
                if (length < minlen) {
                    minlen = length;
                    start = j;
                }
                char ch2 = s.charAt(j);
                map[ch2]++;

                if(map[ch2]>0){
                    count++; 
                }
                j++;
            }
            k++;
        }

        return minlen == Integer.MAX_VALUE ? new String() : s.substring(start, start + minlen); 
    }
}