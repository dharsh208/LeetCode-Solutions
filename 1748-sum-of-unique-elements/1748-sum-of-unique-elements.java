class Solution {
    public int sumOfUnique(int[] nums) {
        
         HashMap<Integer,Integer> map =new HashMap<>();
         for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
         }
         int sum=0;
         for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue()==1) {
                sum += entry.getKey();
            }
        }

         return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna