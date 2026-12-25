class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int num1 = nums[0];
        int num2 = nums[0];
        int count1 = 0;
        int count2 = 0;

        for(int num : nums){
            if(num == num1) count1++;
            else if(num == num2) count2++;
            else if(count1 == 0){
                num1 = num;
                count1 = 1;
            }else if(count2 == 0){
                num2 = num;
                count2 = 1;
            }else{
                count1--;
                count2--;
            }
        }

        int verified1 = 0;
        int verified2 =0;
        for(int num : nums){
            if(num1 == num) verified1++;
            else if(num2 == num) verified2++;
        }

        List<Integer> ans = new ArrayList<>();
        int threshold = nums.length/3;

        if(verified1 > threshold) ans.add(num1);
        if(num1 != num2 && verified2 > threshold) ans.add(num2);

        return ans;
    }
}