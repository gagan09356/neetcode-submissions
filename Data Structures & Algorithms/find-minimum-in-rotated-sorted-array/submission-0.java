class Solution {
    public int findMin(int[] nums) {
        int len = nums.length;
        int low = 0, high = len - 1;
        int min = Integer.MAX_VALUE;
        while(low <= high){
            int mid = (low + high)/2;
            //min = Math.min
            if(nums[low] <= nums[mid]){
                min = Math.min(nums[low], min);
                low = mid + 1;
            }else{
                if(nums[mid] <= nums[high] && nums[mid] <= min){
                    min = Math.min(min, nums[mid]);
                    high = mid - 1;
                }else{
                    low = mid + 1;
                }
            }
        }
        return min;
    }
}
