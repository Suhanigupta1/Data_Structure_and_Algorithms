class Solution {
    List<List<String>> ls;
    public List<List<String>> partition(String s) {
        ls = new ArrayList<>();
        int n = s.length();
        List<String> list = new ArrayList<>();
        backtrack(s, 0, list, n);
        return ls;
    }
    public void backtrack(String s, int start, List<String> list, int n){
        if( start == n){
            ls.add(new ArrayList<>(list));    
            return;
        }
        for(int i = start; i < s.length(); i++) {
            if (isPalindrome(s, start , i)){
                list.add(s.substring(start, i+1));
                backtrack(s, i+1, list, n );
                list.remove(list.size()-1);
            }
            
        }
    }
    public boolean isPalindrome(String s, int left, int right){
        int n = s.length();
        boolean isAPalindrome = true;
        while(left <= right){
            if(s.charAt(left)!= s.charAt(right)){
                isAPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        return isAPalindrome;
    }
}