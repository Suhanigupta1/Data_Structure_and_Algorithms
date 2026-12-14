import java.util.*;
class Solution {
    public HashSet<List<Integer>> ls;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ls = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        int n = candidates.length;
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, n, list, 0);
        System.out.print(ls);
        List<List<Integer>> ans = new ArrayList<>();
        for(List<Integer> val : ls){
            ans.add(val);
        }
        return ans;
    }

    public void backtrack(int[] candidates, int target , int i, int n,  List<Integer> list, int sum){
        if(sum==target){
            ls.add(new ArrayList<>(list));
            return;
        }
        
        if(i==n || sum > target){
            return;
        }
        list.add(candidates[i]);
        backtrack(candidates, target, i+1, n, list, sum + candidates[i]);
        list.remove(list.size()-1);
        while (i + 1 < n &&
            candidates[i] == candidates[i + 1]) {
            i++;
        }
        backtrack(candidates, target, i+1, n, list, sum);
   
    }
}