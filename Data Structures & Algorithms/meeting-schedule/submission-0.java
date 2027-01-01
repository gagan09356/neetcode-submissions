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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals.size() <= 1) return true;
        Collections.sort(intervals, (v1, v2) -> v1.start - v2.start);
        for(int i = 1; i < intervals.size(); i++){
            Interval curr = intervals.get(i);
            Interval last = intervals.get(i-1);
            if(curr.start < last.end) return false;
        }
        return true;
    }
}
