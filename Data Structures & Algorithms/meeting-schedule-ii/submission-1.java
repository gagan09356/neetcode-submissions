/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals.size() == 0) return 0;
        if(intervals.size() == 1) return 1;
        Collections.sort(intervals, (v1, v2) -> v1.start - v2.start);
        PriorityQueue<Interval> pq = new PriorityQueue<>((v1, v2) -> v1.end - v2.end);
       // pq.add(intervals.get(0));
        int sz = 0;
        for(Interval curr : intervals){
            while(pq.size() > 0 && pq.peek().end <= curr.start){
                pq.poll();
            }
            pq.add(curr);
            sz = Math.max(sz, pq.size());
        }
        return sz;
    }
}
