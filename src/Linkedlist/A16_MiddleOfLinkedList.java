package Linkedlist;

public class A16_MiddleOfLinkedList {
	public static void main(String[] args) {
		Node head = LinkedList.createLinkedList();
		LinkedList.printLinkedList(head);
		System.out.println();
		int middle = middleOfLinkedList(head);
		System.out.println("Middle OF LinkedList is : "+ middle);;
	}

	private static int middleOfLinkedList(Node head) {
		Node fast = head;
		Node slow = head;
		
		while(fast!=null && fast.next!=null) {
			fast = fast.next.next;
			slow = slow.next;
		}
		
		return slow.value;
	}
}
