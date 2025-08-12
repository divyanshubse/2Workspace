package linked.list;

class Node{
	int data;
	Node next;
	
	Node(int data) {
		this.data=data;
	}
}
class SinglyLL{
	
	Node head;
	SinglyLL() {
		this.head=null;
	}
	public static void main(String[] args) {
		SinglyLL sl = new SinglyLL();
		sl.addFirst(10);
		sl.addFirst(20);
		sl.addMiddle(30, 20);
		sl.addMiddle(40, 30);
		sl.addLast(50);
		sl.print();
		//sl.deleteFirst();
		System.out.println("\n");
		//sl.deleteLast();
		sl.deletePos(40);
		sl.print();
	}
	
	void addFirst(int data) {
		Node node = new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		node.next=head;
		head=node;
	}
	
	void addMiddle(int data, int element) {
		Node p=head;
		while(p!=null) {
			if (p.data==element) {
				Node node = new Node(data);
				node.next=p.next;
				p.next=node;
				return;
			}
			p=p.next;
		}
		System.out.println("Element "+element+" is not available");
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
	
	void deleteFirst() {
		Node p=head;
		if (head == null) {
			System.out.println("List is empty.");
		}
		head=p.next;
		System.out.println();
	}
	
	void deletePos(int data) {
		Node p=head;
		Node prev=p.next;
		if(head == null) {
			System.out.println("List is empty");
			return;
		}
		while(p.next!=null) {
			prev.next=p.next;
			p=p.next;
		}
		System.out.println();
	}
	
	void deleteLast() {
		Node p=head;
		Node prev=null;
		while(p.next != null) {
			prev=p;
			p=p.next;
		}
		prev.next=null;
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