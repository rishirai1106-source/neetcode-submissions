
class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) return null;

        HashMap<Node, Node> map = new HashMap<>();

        Node temp = head;

        // Pass 1: Create copies
        while (temp != null) {
            Node dummy = new Node(temp.val);
            map.put(temp, dummy);
            temp = temp.next;
        }

        // Pass 2: Connect pointers
        temp = head;

        while (temp != null) {
            Node copy = map.get(temp);

            copy.next = map.get(temp.next);
            copy.random = map.get(temp.random);

            temp = temp.next;
        }

        return map.get(head);
    }
}
