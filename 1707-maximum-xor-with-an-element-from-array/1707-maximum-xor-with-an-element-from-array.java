class Solution {
    class Trie{
        Node root;
        class Node{
            Node[] children = new Node[2];
            boolean isEnd = false;
        }
        Trie(){
            root = new Node();
        }
        public void insert(int num){
            Node curr = root;
            for(int i=31; i>=0; i--){
                int bit = (num >> i) & 1;
                if(curr.children[bit]==null){
                    curr.children[bit] = new Node();
                }
                curr = curr.children[bit];
            }
        }
        public int getMaxXor(int num){
            Node curr = root;
            int MaxXor = 0;
            for(int i=31; i>=0; i--){
                int b = (num >> i) & 1;
                int oppositebit = 1-b;
                if(curr.children[oppositebit]!=null){
                    MaxXor |= (1 << i);
                    curr = curr.children[oppositebit];
                }else{
                    curr = curr.children[b];
                }
            }
            return MaxXor;
        }
    }
    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        int n = nums.length;
        int m =  queries.length;
        int[][] temp = new int[m][3];
        for(int i=0; i<queries.length; i++){
            temp[i][0] = queries[i][0];
            temp[i][1] = queries[i][1];
            temp[i][2] = i;
        } 
        Arrays.sort(temp, (a, b) -> Integer.compare(a[1], b[1]));
        Trie t = new Trie();
        int ans[] = new int[m];
        int k = 0;
        for(int j=0; j<m; j++){
            int max = temp[j][1];
            while(k<n && nums[k] <= max){
                t.insert(nums[k]);
                k++;
            }
            int index = temp[j][2];
            if(k>0){
                ans[index] = t.getMaxXor(temp[j][0]);
            }else{
                ans[index] = -1;
            }
        }
        return ans;
        
    }
}