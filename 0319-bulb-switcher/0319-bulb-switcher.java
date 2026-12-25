class Solution {
    public int bulbSwitch(int n) {
        long low = 0, high = n;
        while (low <= high) {
            long mid = (low + high) / 2;
            if (mid * mid <= n){
                 low = mid + 1;
            }
            else {
                high = mid - 1;
        }
    }
        return (int) high;
}
}