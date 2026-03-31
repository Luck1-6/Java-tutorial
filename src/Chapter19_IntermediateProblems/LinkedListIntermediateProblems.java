// ListNode class
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class LinkedListIntermediateProblems {
    public static void main(String[] args) {
        // Create sample linked lists
        ListNode head1 = createList(new int[]{1, 2, 3, 4, 5});
        ListNode head2 = createList(new int[]{1, 3, 4});
        ListNode head3 = createList(new int[]{2, 6});

        // Merge Two Sorted Lists
        System.out.println("=== Merge Two Sorted Lists ===");
        System.out.print("List 1: ");
        printList(head2);
        System.out.print("List 2: ");
        printList(head3);
        ListNode merged = mergeTwoLists(head2, head3);
        System.out.print("Merged: ");
        printList(merged);

        // Add Two Numbers
        System.out.println("\n=== Add Two Numbers ===");
        ListNode num1 = createList(new int[]{2, 4, 3}); // 342
        ListNode num2 = createList(new int[]{5, 6, 4}); // 465
        System.out.print("Number 1: ");
        printList(num1);
        System.out.print("Number 2: ");
        printList(num2);
        ListNode sum = addTwoNumbers(num1, num2);
        System.out.print("Sum: ");
        printList(sum);

        // Remove Nth Node From End of List
        System.out.println("\n=== Remove Nth Node From End ===");
        ListNode list = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("Original: ");
        printList(list);
        ListNode result = removeNthFromEnd(list, 2);
        System.out.print("After removing 2nd from end: ");
        printList(result);

        // Intersection of Two Linked Lists
        System.out.println("\n=== Intersection of Two Linked Lists ===");
        ListNode intersectList = createList(new int[]{1, 2, 3, 4, 5});
        ListNode listA = createList(new int[]{1, 9, 1});
        ListNode listB = createList(new int[]{3});

        // Create intersection
        listA.next.next.next = intersectList.next.next; // 9 -> 1 -> 3 -> 4 -> 5
        listB.next = intersectList.next.next; // 3 -> 3 -> 4 -> 5

        System.out.print("List A: ");
        printList(listA);
        System.out.print("List B: ");
        printList(listB);
        ListNode intersection = getIntersectionNode(listA, listB);
        System.out.println("Intersection at node with value: " +
                          (intersection != null ? intersection.val : "null"));

        // Reorder List
        System.out.println("\n=== Reorder List ===");
        ListNode reorderList = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("Original: ");
        printList(reorderList);
        reorderList(reorderList);
        System.out.print("Reordered: ");
        printList(reorderList);
    }

    // Helper method to create linked list from array
    public static ListNode createList(int[] arr) {
        if (arr.length == 0) return null;

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }

        return head;
    }

    // Helper method to print linked list
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Merge Two Sorted Lists
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;
    }

    // Add Two Numbers
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return dummy.next;
    }

    // Remove Nth Node From End of List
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

    // Intersection of Two Linked Lists
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode a = headA;
        ListNode b = headB;

        // Traverse both lists
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }

        return a;
    }

    // Reorder List (L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...)
    public static void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        // Find the middle of the list
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse the second half
        ListNode second = slow.next;
        slow.next = null;
        second = reverseList(second);

        // Merge the two halves
        ListNode first = head;
        while (second != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }
    }

    // Helper method to reverse a linked list
    private static ListNode reverseList(ListNode head) {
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
}