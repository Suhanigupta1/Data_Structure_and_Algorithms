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
            if(p2.end == this.end ){
                return this.start - p2.start ;
            }else{
                return this.end - p2.end; 
            }
        }
    }
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        int m = intervals[0].length;
        Pair[] p = new Pair[n];
        for(int i=0; i<n; i++){
            p[i] = new Pair(intervals[i][0], intervals[i][1]); 
        }
        Arrays.sort(p);
        int ans = 0;
        int lastend = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            if(p[i].start < lastend){
                ans+=1;
            }else{
                lastend = p[i].end;
                System.out.println( p[i].start);
                System.out.println( p[i].end);
            }
        }
        return ans ;  
    }
}


// [[-52,31],[-73,-26],[82,97],[-65,-11],[95,99],[58,95],[-31,49],[66,98],[-63,2],[30,47],[-40,-26]]

// (-62,-49),(-40,-26)
