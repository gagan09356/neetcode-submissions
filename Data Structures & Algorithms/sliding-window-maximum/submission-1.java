class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((v1, v2) -> v2.val - v1.val);
        int i = 0, j = k - 1;
        int len = nums.length;
        int [] list = new int[(len - k) + 1];
        int x = 0;
        for(int z = i; z <= j ;z++){
            pq.add(new Pair(z,nums[z]));
        }

        list[0] = pq.peek().val;
        i++; j++; x++;
        while(j < len){
            pq.add(new Pair(j ,nums[j]));
            while(pq.peek().idx < i){
                pq.poll();
            }
            list[x] = pq.peek().val;
            i++; j++; x++;
        }
        return list;
    }
}
class Pair{
    int idx;
    int val;
    Pair(int idx, int val){
        this.idx = idx;
        this.val = val;
    }
}