class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        int r = n;
        for(int i = 0; i < n; i++){
            r ^= nums[i];
            r ^= i;
        }
        return r;
    }
}