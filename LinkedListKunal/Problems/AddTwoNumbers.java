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
class addTwoNumbers {
    public ListNode addTwoNumber(ListNode l1, ListNode l2) {
        ListNode dummy=new ListNode(-1);
       ListNode temp1=l1;
       ListNode temp2=l2;
       ListNode temp=dummy;
       int carry=0;
       while(temp1!=null && temp2!=null){
        int value=carry+temp1.val+temp2.val;
        carry=value/10;
        ListNode newNode=new ListNode(value%10);
        temp.next=newNode;
        temp=newNode;
        temp1=temp1.next;
        temp2=temp2.next;
       }
       while(temp1!=null){
         int value=carry+temp1.val;
         carry=value/10;
         ListNode newNode=new ListNode(value%10);
        temp.next=newNode;
        temp=newNode;
         temp1=temp1.next;
       }
        while(temp2!=null){
         int value=carry+temp2.val;
         carry=value/10;
         ListNode newNode=new ListNode(value%10);
        temp.next=newNode;
        temp=newNode;
         temp2=temp2.next;
       }
       if(carry!=0){
        ListNode newNode=new ListNode(carry);
        temp.next=newNode;
       }
       return dummy.next;
    }
   
}