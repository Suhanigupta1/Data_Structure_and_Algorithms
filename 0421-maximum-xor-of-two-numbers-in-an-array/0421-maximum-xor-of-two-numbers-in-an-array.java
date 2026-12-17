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
            for(int i = 31; i >= 0; i--){
                int bit = (num >> i) & 1;
                if(curr.children[bit]==null){
                    curr.children[bit] = new Node();
                }
                curr = curr.children[bit];
            }
        }
        public int getMaxXoR(int num){
            Node curr = root;
            int maxXOR = 0;
            for(int i = 31; i >= 0; i--){
                int bit = (num >> i) & 1;
                int oppositebit = 1 - bit ;
                if(curr.children[oppositebit] != null){
                    maxXOR |= (1 << i) ;
                    curr =  curr.children[oppositebit];
                }else{
                    curr = curr.children[bit];
                }
            }
            return maxXOR;
        }

    }
    public int findMaximumXOR(int[] nums) {
        Trie t = new Trie();
        int n = nums.length;
        for(int i=0; i < n; i++){
            t.insert(nums[i]);
        }
        int ans = 0;
        for(int j=0; j<n; j++){
            ans = Math.max(ans,t.getMaxXoR(nums[j]));
        }
        return ans;
    }
}