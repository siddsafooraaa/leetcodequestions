class Solution {
    static final long MOD = 1000000007;
    public int countValidStrings(int n, int k) {
        long a = power(26, k);
        long b = power(25, n-k);
        return (int)((a * b) % MOD);
    }
    public long power(long x, int n) {
        long ans = 1;
        while(n > 0) {
            if(n % 2 == 1) {
                ans = (ans * x) % MOD;
            }
            x = (x * x) % MOD;
            n = n / 2;
        }
        return ans;
    }
}