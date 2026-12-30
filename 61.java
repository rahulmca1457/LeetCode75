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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null ) return head;
        int len = 0;
        ListNode temp3 = head;
        while(temp3!=null){
            len++;
            temp3 = temp3.next;
        }
        k = k%len;
        while(k>0 && head!=null){
            ListNode temp1 = head;
            while(head!=null &&  head.next!=null && head.next.next!=null){
                head = head.next;
            }
            ListNode temp2 = head.next;
            head.next.next = temp1;
            head.next = null;
            head = temp2;
            k--;
        }
        return head;
    }
}
