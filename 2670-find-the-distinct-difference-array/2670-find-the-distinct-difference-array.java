class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            HashSet<Integer> prefix = new HashSet<>();
            HashSet<Integer> suffix = new HashSet<>();
            for(int j=0;j<=i;j++){
                prefix.add(nums[j]);
            }
            for(int j=i+1;j<n;j++){
                suffix.add(nums[j]);
            }
            ans[i]=prefix.size()-suffix.size();
        }
        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna