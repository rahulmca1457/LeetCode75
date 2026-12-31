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
    public ListNode partition(ListNode head, int x) {
        if(head==null || head.next==null) return head;
        ListNode small = null;
        ListNode small2 = small;
        ListNode large = null;
        ListNode large2 = large;
        ListNode temp = head;
        while(temp!=null){
            if(temp.val<x){
                if(small==null){
                    small = new ListNode(temp.val);
                    small2 = small;
                }
                else{
                    small.next = new ListNode(temp.val);
                    small = small.next;
                }
            }
            else{
                if(large==null){
                    large = new ListNode(temp.val);
                    large2 = large;
                }
                else{
                    large.next = new ListNode(temp.val);
                    large = large.next;
                }
            }
            temp = temp.next;
        }
        if(small!=null){
            small.next=large2;
            return small2;
        }
        return head;
    }
}
