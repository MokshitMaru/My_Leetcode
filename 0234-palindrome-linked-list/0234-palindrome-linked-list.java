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
    public boolean isPalindrome(ListNode head) {

        ListNode temp1=head;
        String s1="";

        while(temp1!=null){
            s1=s1+String.valueOf(temp1.val);
            temp1=temp1.next;
        }

        StringBuilder rev=new StringBuilder(s1);
        rev.reverse();
        String s2=rev.toString();

        if(s1.equals(s2)){
            return true;
        }
        else{
            return false;
        }

        
    }
}