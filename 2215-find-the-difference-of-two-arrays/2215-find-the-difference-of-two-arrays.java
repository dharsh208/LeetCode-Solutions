class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for(int s1:nums1){
            set1.add(s1);
        }
        for(int s2:nums2){
            set2.add(s2);
        }

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        for(int l:set1){
            if(!set2.contains(l)){
                list1.add(l);
            }
        }
        
        for(int l:set2){
            if(!set1.contains(l)){
                list2.add(l);
            }
        }

        result.add(list1);
        result.add(list2);
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna