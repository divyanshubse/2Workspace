package linked.list;

class Node{
	int data;
	Node next;
	public Node(int data) {
		this.data=data;
	}
}
public class CircularLinkedList {

	Node head;
	public CircularLinkedList() {
		this.head=null;
	}
	
	public static void main(String[] args) {
		CircularLinkedList cl = new CircularLinkedList();
		cl.addFirst(10);
		cl.addFirst(20);
		cl.addFirst(30);
		cl.addFirst(40);
		cl.print();
		System.out.println();
		Node cycleNode=cl.detectCycle();
		if(cycleNode!= null) {
			System.out.println(cycleNode.data);
			
		}
	}
	
	void addFirst(int data) {
		Node node = new Node(data);
		if(head == null) {
			node.next=node;
			head=node;
		}
		else {
			Node p=head;
			while(p.next!=head) {
				p=p.next;
			}
				node.next=head;
				p.next=node;
			head=node;
		}
	}
	
	Node detectCycle() {
		Node slow=head;
		Node fast=head;
		boolean isCycle=false;
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
			if(slow==fast) {
				isCycle=true;
				break;
			}
		}
		if(!isCycle) {
			return null;
		}
		slow=head;
		if(slow == fast) {
			slow=slow.next;
			fast=fast.next;
		}
		return slow;
	}
	
	void print() {
		Node p=head;
		do {
			System.out.print(p.data+"-->");
			p=p.next;
		} while (p!=head);
	}
}
