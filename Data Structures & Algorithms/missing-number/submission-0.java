class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
         long expected = (long) n * (n + 1) / 2;

        for (int num : nums) {
            expected -= num;
        }

        return (int) expected;
    }
}
