class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        backtrack(nums,0,temp,result);
        return result;
    }
    public void backtrack(int[] nums,int start,List<Integer> temp,List<List<Integer>> result){
        result.add(new ArrayList<>(temp));
            
        for(int i=start;i<nums.length;i++){
            temp.add(nums[i]);
            backtrack(nums,i+1,temp,result);
            temp.remove(temp.size()-1);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna