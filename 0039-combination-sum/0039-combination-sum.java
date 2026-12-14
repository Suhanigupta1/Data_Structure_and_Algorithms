class Solution {
    public List<List<Integer>> ls;

    public List<List<Integer>> combinationSum(
            int[] candidates, int target) {

        ls = new ArrayList<>();
        int n = candidates.length;
        List<Integer> list = new ArrayList<>();

        backtrack(candidates, target, 0, list, n, 0);

        return ls;
    }

    public void backtrack(int[] candidates, int target,
                          int i, List<Integer> list,
                          int n, int sum) {

        // Valid combination
        if(sum == target){
            ls.add(new ArrayList<>(list));
            return;
        }

        // Invalid combination
        if(i == n || sum > target){
            return;
        }

        // Pick
        list.add(candidates[i]);

        backtrack(candidates, target, i, list, n,
                  sum + candidates[i]);

        // Undo the pick
        list.remove(list.size() - 1);

        // Not pick
        backtrack(candidates, target, i+1, list, n, sum);
    }
}



