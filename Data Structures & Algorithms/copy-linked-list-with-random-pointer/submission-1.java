class Solution {
    public Node copyRandomList(Node head) {
    if(head==null){
    return null;
    }     
    HashMap<Node,Node> hm=new HashMap<>();
    Node temp=head;
    while(temp!=null){
    Node dummy=new Node(temp.val);
    hm.put(temp, dummy);
    temp=temp.next;
    }
    temp=head;
    while(temp!=null){
    Node copy=hm.get(temp);
     copy.next=hm.get(temp.next);
     copy.random=hm.get(temp.random);
    temp=temp.next;
    }
    return  hm.get(head);
    }
}
