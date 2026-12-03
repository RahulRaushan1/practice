package Linkedlist;

public class A13_PrintLinkedListInReverseOrder {
	public static void main(String[] args) {
		Node head = LinkedList.createLinkedList();
		LinkedList.printLinkedList(head);
		System.out.println();
		
		printReverseLinkedList(head);
	}
	private static void printReverseLinkedList(Node head) {
		if(head==null) return;
		printReverseLinkedList(head.next);
		System.out.print(head.value+" ");
	}
	
}
