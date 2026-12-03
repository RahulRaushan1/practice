package Linkedlist;

// Sort LinkedList Having 0 and 1 element
//  1->1->0->1->0->1 =>  0->0->1->1->1->1
public class A15_SortLinkedList {
	public static void main(String[] args) {
		Node head = new Node(1);
		Node temp = head;
		for (int i = 1; i <= 5; i++) {
			Node newNode = new Node(i % 2);
			temp.next = newNode;
			temp = temp.next;
		}

		LinkedList.printLinkedList(head);
		System.out.println();
		Node sort = sort(head);
		LinkedList.printLinkedList(sort);

	}

	private static Node sort(Node head) {
		int count = 0;
		Node temp = head;
		while (temp != null) {
			if (temp.value == 0) {
				count++;
				temp = temp.next;
			}

			temp = temp.next;
		}
		System.out.println(" count :" + count);

		temp = head;
		while ( temp != null) {
			if(count > 0) {
				temp.value = 0;
				count--;
			} else {
				temp.value = 1;
			}
			temp = temp.next;
		}
		return head;
	}

}
