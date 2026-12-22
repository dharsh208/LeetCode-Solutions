/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int getDecimalValue(ListNode head) {
        ListNode curr = head;
        StringBuilder sb = new StringBuilder();
        while(curr!=null){
            sb.append(curr.val);
            curr = curr.next;
        }
        String s = sb.toString();
        int decimal = 0;
        for(int i=0;i<s.length();i++){
            decimal = decimal*2 + (s.charAt(i)-'0');
        }
        return decimal;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna