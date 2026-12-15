class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = intervals.length;

        int startInterval = newInterval[0];
        int endInterval = newInterval[1];

        boolean inserted = false;

        // Step 1: Insert in sorted order
        for (int i = 0; i < n; i++) {

            if (!inserted && startInterval <= intervals[i][0]) {
                List<Integer> arr = new ArrayList<>();
                arr.add(startInterval);
                arr.add(endInterval);
                ans.add(arr);

                inserted = true;
            }

            List<Integer> arr1 = new ArrayList<>();
            arr1.add(intervals[i][0]);
            arr1.add(intervals[i][1]);
            ans.add(arr1);
        }

        if (!inserted) {
            ans.add(new ArrayList<>(
                Arrays.asList(startInterval, endInterval)
            ));
        }

        // Step 2: Merge overlapping intervals
        int i = 1;

        while (i < ans.size()) {

            if (ans.get(i).get(0) <= ans.get(i - 1).get(1)) {

                int start = Math.min(ans.get(i).get(0),
                                     ans.get(i - 1).get(0));

                int end = Math.max(ans.get(i).get(1),
                                   ans.get(i - 1).get(1));

                List<Integer> arr2 = new ArrayList<>();
                arr2.add(start);
                arr2.add(end);

                ans.set(i - 1, arr2);
                ans.remove(i);

            } else {
                i++;
            }
        }

        // Step 3: Convert to int[][]
        int[][] result = new int[ans.size()][2];

        for (int j = 0; j < ans.size(); j++) {
            result[j][0] = ans.get(j).get(0);
            result[j][1] = ans.get(j).get(1);
        }

        return result;
    }
}