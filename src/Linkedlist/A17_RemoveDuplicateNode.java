package Linkedlist;

//  10->20->20->30->40->40->40  ------> 10->20->30->40
public class A17_RemoveDuplicateNode {
	public static void main(String[] args) {
		int [] arr = {10,20,20,30,40,40,40};
		Node head = new Node(10);
		Node temp = head;
		for(int i =0;i<arr.length;i++) {
			Node newNode = new Node(arr[i]);
			temp.next= newNode;
			temp = temp.next;
		}
		System.out.println("Before Removing duplicates");
		LinkedList.printLinkedList(head);
		System.out.println();
		System.out.println("After Removing duplicates");
		head =removeDuplicate(head);
		LinkedList.printLinkedList(head);
		
	}
	public static Node removeDuplicate(Node head) {
		Node temp = head ;
		while(temp!=null && temp.next!=null) {
			if(temp.value== temp.next.value) {
				temp.next=temp.next.next;
			}
			else {
				temp = temp.next;
			}
		}
		return head;
	}
}
