


class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        // Sort by ending time
        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        int remove = 0;
        int prevEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            // Overlapping interval
            if (intervals[i][0] < prevEnd) {
                remove++;
            } else {
                // Non-overlapping: keep it
                prevEnd = intervals[i][1];
            }
        }

        return remove;
    }
}
