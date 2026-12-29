class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int ans = 0;

        while(i < j) {
            if(height[i] < height[j]) {
                ans = Math.max(ans, calArea(i, j, height));
                i++;
            }
            else {
                ans = ans = Math.max(ans, calArea(i, j, height));
                j--;
            }
        }
        return ans;
    }

    public int calArea(int i, int j, int[] height) {
        int length = Math.min(height[i], height[j]);
        int width = j - i;

        return length * width;
    }
}