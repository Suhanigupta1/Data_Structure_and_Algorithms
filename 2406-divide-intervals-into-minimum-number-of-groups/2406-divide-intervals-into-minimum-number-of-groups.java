import java.util.*;
class Solution {
    class Pair implements Comparable<Pair>{
        int start;
        int end;
        Pair(int start, int end){
            this.start = start;
            this.end = end;
        }
        @Override
        public int compareTo(Pair p2){ 
            int start = p2.start;
            int end = p2.end;
            if(p2.start == this.start ){
                return this.end - p2.end ;
            }else{
                return this.start - p2.start; 
            }
        }
    }
    public int minGroups(int[][] intervals) {
        int n = intervals.length;
        List<List<Pair>> list = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Pair[] p = new Pair[n];
        for(int i = 0; i < n; i++){
            p[i] = new Pair(intervals[i][0], intervals[i][1]);
        }
        Arrays.sort(p);
        int ans = 1;
        pq.add(p[0].end);
        for(int j=1; j<n; j++){
            if(p[j].start <= pq.peek()){
                ans+=1;
            }else{
                pq.poll();
                
            }
            pq.add(p[j].end);
        }
        return ans;

    }
}







