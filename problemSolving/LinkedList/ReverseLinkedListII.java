package LinkedList;

public class ReverseLinkedListII {

    class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void main(String[] args) {

    }

    public ListNode reverseBetween(ListNode head, int left, int right) {

        if (left == right) return head;

        ListNode replaceStart = null;
        ListNode replaceEnd = null;
        ListNode prevEnd = null;
        ListNode nextStart = null;
        int nodeProcessed = 0;
        ListNode previous = null;
        ListNode current = head;

        //get the nodes for reversing
        while (current != null) {
            nodeProcessed++;
            if (nodeProcessed == left) replaceStart = current;
            if (replaceStart == null) prevEnd = current;
            if (replaceEnd != null ) {
                nextStart = current;
                break;
            }
            if (nodeProcessed == right) replaceEnd = current;
            current = current.next;
        }

        /*
         reversedStart -
         next node . nextnode.next = reversedstart






         */

        ListNode reversed = replaceStart;
        ListNode temp = replaceStart;
        for(int i=0; i < right-left; i++) {
            if(temp == null || temp.next == null) {
                break;
            }
            temp = reversed.next;
            temp.next = reversed;

        }



        return head;

    }
}
