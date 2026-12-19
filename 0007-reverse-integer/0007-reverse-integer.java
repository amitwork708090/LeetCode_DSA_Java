class Solution {
    public int reverse(int x) {
        int ans = 0;
        while(x != 0) {
            int temp = 0;
            temp = x % 10;
            x = x / 10;

            // Check for positive overflow before multiplying by 10
            if (ans > Integer.MAX_VALUE / 10 || (ans == Integer.MAX_VALUE / 10 && temp > 7)) {
                return 0;
            }
            // Check for negative overflow before multiplying by 10
            if (ans < Integer.MIN_VALUE / 10 || (ans == Integer.MIN_VALUE / 10 && temp < -8)) {
                return 0;
            }
            
            ans = (ans * 10) + temp;           
        }
        return ans;
    }
}