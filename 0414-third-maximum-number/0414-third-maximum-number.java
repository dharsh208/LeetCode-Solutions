class Solution {
    public int thirdMax(int[] nums) {
        Integer m1 = null;
        Integer m2 = null;
        Integer m3 = null;
        for(Integer n:nums){
            if(n.equals(m1) || n.equals(m2) || n.equals(m3)) continue;
            if(m1 ==null || n>m1){
                m3=m2;
                m2=m1;
                m1=n;
            }
            else if(m2== null || n>m2){
                m3=m2;
                m2=n;
            }
            else if(m3==null||n>m3){
                m3=n;
            }
        }
        return m3==null?m1:m3;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna