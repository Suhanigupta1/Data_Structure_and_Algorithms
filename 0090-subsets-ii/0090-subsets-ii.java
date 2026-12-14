import java.util.*;
class Solution {
    public HashSet<List<Integer>> ls;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        ls = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        backtrack(nums, n, 0, list);
        for(List<Integer> val : ls){
            ans.add(val);
        }

        return ans;
    }
    public void backtrack(int[] nums, int n, int i, List<Integer> list){
        if(i==n){
            ls.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[i]);
        backtrack(nums, n, i+1, list);
        list.remove(list.size()-1);
        backtrack(nums, n, i+1, list);

    }
}
