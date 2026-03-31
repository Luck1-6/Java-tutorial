// Node class
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class LinkedListProblems {
    public static void main(String[] args) {
        // Create a linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.println("Original list:");
        printList(head);

        // Reverse Linked List
        System.out.println("\n=== Reverse Linked List ===");
        ListNode reversed = reverseList(head);
        printList(reversed);

        // Find Middle Node
        System.out.println("\n=== Find Middle Node ===");
        ListNode middle = findMiddle(reversed);
        System.out.println("Middle node value: " + middle.val);

        // Detect Cycle (create a cycle first)
        System.out.println("\n=== Detect Cycle ===");
        ListNode cycleHead = new ListNode(1);
        cycleHead.next = new ListNode(2);
        cycleHead.next.next = new ListNode(3);
        cycleHead.next.next.next = cycleHead.next; // Create cycle

        System.out.println("Has cycle: " + hasCycle(cycleHead));

        // Remove Nth Node from End
        System.out.println("\n=== Remove Nth Node from End ===");
        ListNode list = new ListNode(1);
        list.next = new ListNode(2);
        list.next.next = new ListNode(3);
        list.next.next.next = new ListNode(4);
        list.next.next.next.next = new ListNode(5);

        System.out.println("Original list:");
        printList(list);

        ListNode result = removeNthFromEnd(list, 2);
        System.out.println("After removing 2nd node from end:");
        printList(result);
    }

    // Print linked list
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Reverse Linked List
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode nextTemp = current.next;
            current.next = prev;
            prev = current;
            current = nextTemp;
        }

        return prev;
    }

    // Find Middle Node (using slow and fast pointers)
    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Detect Cycle (using slow and fast pointers)
    public static boolean hasCycle(ListNode head) {
        if (head == null) return false;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    // Remove Nth Node from End
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode first = dummy;
        ListNode second = dummy;

        // Move first pointer n+1 steps ahead
        for (int i = 0; i <= n; i++) {
            first = first.next;
        }

        // Move both pointers until first reaches end
        while (first != null) {
            first = first.next;
            second = second.next;
        }

        // Remove the nth node
        second.next = second.next.next;

        return dummy.next;
    }
}