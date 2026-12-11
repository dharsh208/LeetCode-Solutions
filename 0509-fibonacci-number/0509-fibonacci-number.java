class Solution {
    public int fib(int n) {
        if(n<2){
            return n;
        }
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return fibo(n,dp);
    }
    public int fibo(int n, int[] dp){
        if(n<2){
            return n;
            
        }
        if(dp[n]!= -1){
            return dp[n];
        }
        dp[n]= fibo(n-1,dp)+fibo(n-2,dp);
        return dp[n];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna