package LinkedList;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println("=== Part 1: Using custom ListNode and Solution ===");

        // Example 1: list1 = [1,2,4], list2 = [1,3,4] -> [1,1,2,3,4,4]
        ListNode ex1List1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode ex1List2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode ex1Result = solution.mergeTwoLists(ex1List1, ex1List2);
        System.out.println("Example 1: " + listNodeToString(ex1Result));

        // Example 2: list1 = [], list2 = [] -> []
        ListNode ex2List1 = null;
        ListNode ex2List2 = null;
        ListNode ex2Result = solution.mergeTwoLists(ex2List1, ex2List2);
        System.out.println("Example 2: " + listNodeToString(ex2Result));

        // Example 3: list1 = [], list2 = [0] -> [0]
        ListNode ex3List1 = null;
        ListNode ex3List2 = new ListNode(0);
        ListNode ex3Result = solution.mergeTwoLists(ex3List1, ex3List2);
        System.out.println("Example 3: " + listNodeToString(ex3Result));

        System.out.println("\n=== Part 2: Using java.util.LinkedList and Collections ===");

        // Example 1
        LinkedList<Integer> utilEx1List1 = new LinkedList<>(Arrays.asList(1, 2, 4));
        LinkedList<Integer> utilEx1List2 = new LinkedList<>(Arrays.asList(1, 3, 4));
        System.out.println("Example 1: " + mergeWithCollections(utilEx1List1, utilEx1List2));

        // Example 2
        LinkedList<Integer> utilEx2List1 = new LinkedList<>();
        LinkedList<Integer> utilEx2List2 = new LinkedList<>();
        System.out.println("Example 2: " + mergeWithCollections(utilEx2List1, utilEx2List2));

        // Example 3
        LinkedList<Integer> utilEx3List1 = new LinkedList<>();
        LinkedList<Integer> utilEx3List2 = new LinkedList<>(Collections.singletonList(0));
        System.out.println("Example 3: " + mergeWithCollections(utilEx3List1, utilEx3List2));
    }

    private static LinkedList<Integer> mergeWithCollections(LinkedList<Integer> list1, LinkedList<Integer> list2) {
        LinkedList<Integer> merged = new LinkedList<>(list1);
        merged.addAll(list2);
        Collections.sort(merged);
        return merged;
    }

    private static String listNodeToString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        ListNode current = head;
        while (current != null) {
            sb.append(current.val);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
