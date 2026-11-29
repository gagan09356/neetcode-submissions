class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            set.add(nums[i]);
        }
        int maxLen = 0, len = 0;
        for(int i = 0; i < n; i++){
            if(!set.contains(nums[i] - 1)){
            int sec = nums[i] + 1;
            while(set.contains(sec)){
                len++;
                sec = sec + 1;
            }
            maxLen = Math.max(len + 1, maxLen);
            len = 0;
            }
        }
        return maxLen;
    }
}
