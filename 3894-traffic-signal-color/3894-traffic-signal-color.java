class Solution {
    public String trafficSignal(int timer) {
        String ans = "";
        if(timer==0){
            ans = "Green";
        }
        else if(timer==30){
            ans = "Orange";
        }
        else if(timer>30 && timer<=90){
            ans = "Red";
        }
        else{
            ans = "Invalid";
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna