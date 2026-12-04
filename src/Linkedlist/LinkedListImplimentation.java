package Linkedlist;

public class LinkedListImplimentation {
	public static void main(String[] args) {
		Node head = new Node(10);
		Node sec = new Node(20);
		Node third = new Node(30);
		Node fourth = new Node(40);
		
		head.next=sec;
		sec.next=third;
		third.next=fourth;
		
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.value+" ");
			temp = temp.next;
		}
	}

}
