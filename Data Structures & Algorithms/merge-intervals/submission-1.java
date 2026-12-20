class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int[]> ret = new ArrayList<>();
        Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));

        ret.add(new int[]{intervals[0][0], intervals[0][1]});
        for(int i = 1; i < intervals.length; i++){
            int a = intervals[i][0];
            int b = intervals[i][1];
            if(ret.get(ret.size() - 1)[1] >= a){
                ret.get(ret.size() - 1)[0] = Math.min(ret.get(ret.size() - 1)[0], a);
                ret.get(ret.size() - 1)[1] = Math.max(ret.get(ret.size() - 1)[1], b);
            }else{
                ret.add(new int[]{intervals[i][0], intervals[i][1]});
            }
        }
        return ret.toArray(new int[0][]);
    }
}
