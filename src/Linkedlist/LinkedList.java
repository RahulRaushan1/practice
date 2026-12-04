package Linkedlist;

public class LinkedList {
	public static Node createLinkedList() {
		Node head = new Node(1);
		Node temp = head;
		for (int i = 2; i <= 7; i += 1) {
			Node newNode = new Node(i);
			temp.next = newNode;
			temp = temp.next;
		}

		return head;
	}

	public static void printLinkedList(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.value + " ");
			temp = temp.next;
		}
	}
}
