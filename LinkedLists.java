/** Linked list problems. */
public class LinkedLists {
    public static class Node {
        public int val; public Node next;
        public Node(int val) { this.val = val; }
    }

    // 1. Reverse a linked list — O(n)
    public static Node reverseList(Node head) {
        Node prev = null, cur = head;
        while (cur != null) { Node next = cur.next; cur.next = prev; prev = cur; cur = next; }
        return prev;
    }

    // 2. Detect cycle (Floyd) — O(n), O(1) space
    public static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // 3. Merge two sorted linked lists — O(n+m)
    public static Node mergeTwoLists(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }
        tail.next = a != null ? a : b;
        return dummy.next;
    }

    // 4. Remove Nth node from end — O(n)
    public static Node removeNthFromEnd(Node head, int n) {
        Node dummy = new Node(0); dummy.next = head;
        Node fast = dummy, slow = dummy;
        for (int i = 0; i < n; i++) fast = fast.next;
        while (fast.next != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
