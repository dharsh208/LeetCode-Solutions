class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int m : arr){
           map.put(m,map.getOrDefault(m,0)+1);
        }

        HashSet<Integer> set = new HashSet<>();
        for(int count : map.values()){
            if(set.contains(count)){
                return false;
            }
            set.add(count);
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna