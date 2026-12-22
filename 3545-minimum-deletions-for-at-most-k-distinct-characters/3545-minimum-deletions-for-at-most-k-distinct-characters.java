class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        char[] ch = s.toCharArray();
        for(char c : ch){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        int remove = map.size()-k;
        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            list.add(entry.getValue());
        }
        Collections.sort(list);
        int ans=0;
        for(int i=0;i<remove;i++){
            ans+=list.get(i);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna