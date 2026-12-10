class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        back(nums, 0, list, ans);
        return ans;
    }

    void back(int[] nums, int i, List<Integer> list, List<List<Integer>> ans)
    {
        if(i == nums.length)
        {
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        back(nums, i+1, list, ans);
        list.removeLast();
        back(nums, i+1, list, ans);
    }
}

