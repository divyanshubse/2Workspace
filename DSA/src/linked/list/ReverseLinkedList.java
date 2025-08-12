package linked.list;

class Node{
	int data;
	Node next;
	
	Node(int data) {
		this.data=data;
	}
}

public class ReverseLinkedList {

	Node head;
	public ReverseLinkedList() {
		this.head=null;
	}
	public static void main(String[] args) {
		ReverseLinkedList r = new ReverseLinkedList();
		r.addLast(10);
		r.addLast(20);
		r.addLast(30);
		r.addLast(40);
		r.addLast(50);
		r.print();
		r.reverseList();
		System.out.println();
		r.print();
	}
	
	Node reverseList() {
		Node prev=null;
		Node curr=head;
		Node next=null;
		while(curr != null) {
			next=curr.next;
			curr.next=prev;
			prev=curr;
			curr=next;
		}
		head=prev;
		return prev;
	}
	
	void addLast(int data) {
		Node node = new Node(data);
		if (head==null) {
			head=node;
			return;
		}
		Node p=head;
		while(p.next!=null) {
			p=p.next;
		}
		p.next=node;
	}
	
	void print() {
		Node p=head;
		while(p != null) {
			System.out.print("["+p.data+"]");
			if(p.next!=null)
			{
				System.out.print("-->");
			}
			p=p.next;
		}
	}
}
