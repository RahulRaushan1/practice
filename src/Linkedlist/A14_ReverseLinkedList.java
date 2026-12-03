package Linkedlist;


// 1->2->3->4->5->6->7  => 7->6->5->4->3->2->1
public class A14_ReverseLinkedList {
	public static void main(String[] args) {
		Node head = LinkedList.createLinkedList();
		LinkedList.printLinkedList(head);
		Node reverse = reverseLinkedList(head);
		System.out.println();
		LinkedList.printLinkedList(reverse);

	}

	public static Node reverseLinkedList(Node head) {
      Node curr = head;
      Node pre = null;
      
      while(curr!=null) {
    	  Node next = curr.next;
    	  curr.next=pre;
    	  pre =curr;
    	  curr = next;
      }
      return pre;
	
    }
}