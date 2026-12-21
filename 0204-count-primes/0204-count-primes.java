class Solution {
    public int countPrimes(int n) {
        boolean[] arr = new boolean[n];
        Arrays.fill(arr, true);

        if(n <= 2) {
            return 0;
        }

        arr[0] = false;
        arr[1] = false;

        for(int i=2; i*i<n; i++) {
            
            if(arr[i]) {
                for(int j=i*i; j<n; j=j+i) {
                    arr[j] = false;
                }
            }
        }

        int count = 0;
        for(int i=0; i<arr.length; i++) {
            if(arr[i]) {
                count++;
            }
        }

        return count;
    }
}