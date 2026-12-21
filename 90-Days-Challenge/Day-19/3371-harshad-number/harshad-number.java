class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int ans = 0;
        int num = x;

        while(num > 0){
            ans += num%10;
            num /= 10;
        }
        
        return x%ans == 0 ? ans : -1;
    }
}