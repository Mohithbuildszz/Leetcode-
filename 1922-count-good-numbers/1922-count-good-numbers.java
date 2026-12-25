class Solution {
    static long mod = 1000000007;
    public int countGoodNumbers(long n) {
        long even = (n + 1) / 2;
        long odd = n / 2;
        long a = recursion(5, even);
        long b = recursion(4, odd);
        return (int) ((a * b) % mod);
    }
    static long recursion(long nums, long n) {
        if (n == 0) {
            return 1;
        }
        long half = recursion(nums, n / 2);
        long result = (half * half) % mod;
        if (n % 2 == 1) {
            result = (result * nums) % mod;
        }
        return result;
    }
}