class Solution {
    List<String> ls;
    public List<String> letterCombinations(String digits) {
        ls = new ArrayList<>();
        HashMap<Integer, List<Character>> hm = new HashMap<>();
        int n = digits.length();
        hm.put(2, Arrays.asList('a', 'b', 'c'));
        hm.put(3, Arrays.asList('d', 'e', 'f'));
        hm.put(4, Arrays.asList('g', 'h', 'i'));
        hm.put(5, Arrays.asList('j', 'k', 'l'));
        hm.put(6, Arrays.asList('m', 'n', 'o'));
        hm.put(7, Arrays.asList('p', 'q', 'r', 's'));
        hm.put(8, Arrays.asList('t', 'u', 'v'));
        hm.put(9, Arrays.asList('w', 'x', 'y', 'z'));
        StringBuilder sb  = new StringBuilder();
        backtrack(digits, n, 0, sb, hm);
        return ls;
    }

    public void backtrack(String digits,int n, int i, StringBuilder sb, HashMap<Integer, List<Character>> hm ){
        if(i >= n){
            ls.add(sb.toString());
        }

        if(i < n ){
            int ch = digits.charAt(i) - '0';
            List<Character> arr = hm.get(ch); 
            for(int k=0; k<arr.size(); k++){
                sb.append(arr.get(k));
                backtrack(digits, n, i+1,  sb , hm);
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }
}


