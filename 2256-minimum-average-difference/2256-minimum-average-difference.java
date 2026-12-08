class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum=0;
        for(int num:nums){
            sum+=num;
        }
        long leftSum=0;
        long minDiff=Integer.MAX_VALUE;
        int result=0;
        for(int i=0;i<n;i++){
            leftSum+=nums[i];
            long la = leftSum/(i+1);
            long rs = sum-leftSum;
            long ra=0;
            if(i!=n-1){
                ra=rs/(n-i-1);
            }
            long diff= Math.abs(la-ra);
            if(diff<minDiff){
                minDiff=diff;
                result=i;
            }
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna