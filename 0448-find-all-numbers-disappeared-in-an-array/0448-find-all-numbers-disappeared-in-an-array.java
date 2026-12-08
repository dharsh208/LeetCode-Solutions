class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> res = new ArrayList<>();
        Arrays.sort(nums);
        int j=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==j){
                j++;
            }
            else if(nums[i]>j){
                res.add(j);
                j++;
                i--;
            }
        }
        while(j<=nums.length){
                res.add(j);
                j++;
            }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna