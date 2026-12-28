class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int elem = nums[0];
        for(int num : nums){
            if(elem == num) count++;
            else if(count == 0) elem = num;
            else count--;
        }
        return elem;
    }
}