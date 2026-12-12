import java.util.*;

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        int[][] ans = new int[n][m];
        Queue<int[]> q = new ArrayDeque<>();

        // Add all zeros to the queue
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(mat[i][j] == 0){
                    q.offer(new int[]{i, j});
                    ans[i][j] = 0;
                }else{
                    ans[i][j] = -1;
                }
            }
        }

        // Four possible directions
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Multi-source BFS
        while(!q.isEmpty()){
            int[] cell = q.poll();

            int i = cell[0];
            int j = cell[1];

            for(int[] dir : directions){
                int x = i + dir[0];
                int y = j + dir[1];

                if(x >= 0 && x < n &&
                   y >= 0 && y < m &&
                   ans[x][y] == -1){

                    ans[x][y] = ans[i][j] + 1;

                    q.offer(new int[]{x, y});
                }
            }
        }

        return ans;
    }
}






