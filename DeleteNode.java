public class DeleteNode {
    public static void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }

    public static void main(String[] args) {
        // Assume linked list: 4 -> 5 -> 1 -> 9
        ListNode head = new ListNode(4);
        ListNode nodeToDelete = new ListNode(5);
        head.next = nodeToDelete;
        nodeToDelete.next = new ListNode(1);
        nodeToDelete.next.next = new ListNode(9);

        deleteNode(nodeToDelete); // Deletes node with value 5

        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " "); // Output: 4 1 9
            current = current.next;
        }
        System.out.println();
    }
}