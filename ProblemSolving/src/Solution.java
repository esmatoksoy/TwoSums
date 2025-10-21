
public class Solution {

    public static class ListNode {
        int val;
        ListNode next;

        public ListNode() {}

        public ListNode(int val) {
            this.val = val;
        }
        public ListNode(int val, ListNode next) { this.val = val; this.next = next;
        }

        public static ListNode fromArray(int[] vals) {
            ListNode dummy = new ListNode(0);
            ListNode cur = dummy;
            for (int v : vals) {
                cur.next = new ListNode(v);
                cur = cur.next;
            }
            return dummy.next;
        }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(0);
        ListNode current = result;// pointer to build the new list
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
                        int first;
                        if (l1 != null) {
                            first = l1.val;
                        } else {
                            first = 0;
                        }
                        int second;
                        if (l2 != null) {
                            second = l2.val;
                        } else {
                            second = 0;
                        }

            int sum = first + second + carry;
            carry = sum / 10;
            int digit = sum % 10;

            current.next = new ListNode(digit);
            current = current.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return result.next;
    }

    private static void printList(ListNode node) {
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val);
            if (node.next != null) sb.append(" -> ");
            node = node.next;
        }
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        ListNode l1 = ListNode.fromArray(new int[]{2, 4, 3}); // represents 342
        ListNode l2 = ListNode.fromArray(new int[]{5, 6, 4}); // represents 465

        ListNode result = sol.addTwoNumbers(l1, l2); // should represent 807 -> [7,0,8]
        printList(result);
    }
}
