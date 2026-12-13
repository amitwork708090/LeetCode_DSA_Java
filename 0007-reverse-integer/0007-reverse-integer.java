class Solution {
    public int reverse(int x) {
        int reverseX = 0;

        while (x != 0) {
            int temp = x % 10;
            x = x / 10;

            // Check overflow before multiplication
            if (reverseX > Integer.MAX_VALUE / 10 ||
                (reverseX == Integer.MAX_VALUE / 10 && temp > 7)) {
                return 0;
            }

            if (reverseX < Integer.MIN_VALUE / 10 ||
                (reverseX == Integer.MIN_VALUE / 10 && temp < -8)) {
                return 0;
            }

            reverseX = (reverseX * 10) + temp;
        }

        return reverseX;
    }
}