class Solution {
    public int distinctAverages(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        HashSet<Double> set = new HashSet<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        while(map.size()!=0){
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            max=Math.max(max,entry.getKey());
            min = Math.min(min,entry.getKey());
        }
        double avg = (max+min)/2.0;
        map.put(max,map.get(max)-1);
        map.put(min,map.get(min)-1);
        set.add(avg);
        if(map.get(max)==0){
            map.remove(max);
        }
        if(map.containsKey(min)&& map.get(min)==0){
            map.remove(min);
        }
        }
        return set.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna