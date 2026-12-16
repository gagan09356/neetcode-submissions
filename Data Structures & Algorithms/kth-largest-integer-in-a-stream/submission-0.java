class KthLargest {
    PriorityQueue<Integer> pq = new PriorityQueue<>((v1, v2) -> v1 - v2);
    int size = 0;
    public KthLargest(int k, int[] nums) {
        size = k;
        for(int i = 0; i < nums.length; i++){
            pq.add(nums[i]);
            if(pq.size() > k){
                pq.remove();
            }
        }
    }
    
    public int add(int val) {

        pq.add(val);
        while(pq.size() > size){ pq.remove();}
        return pq.peek();
        
    }
}
