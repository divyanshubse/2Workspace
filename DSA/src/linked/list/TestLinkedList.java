package linked.list;

class Node{
	int data;
	Node next;
	
	Node(int data) {
		this.data=data;
	}
	
}
class TestLinkedList {

	Node head;

	TestLinkedList() {
		this.head = null;
	}
	
	public static void main(String[] args) {
		TestLinkedList t = new TestLinkedList();
		t.addFirst(10);
		t.addFirst(5);
		t.addFirst(40);
		t.addMiddle(34, 5);
		t.print();
	}
	
	void addFirst(int data) {
		Node n = new Node(data);
		if (head==null) {
			head=n;
			return;
		}
		n.next=head;
		head=n;
		
	}
	
	void addMiddle(int data, int element) {
		Node p=head;
		while(p!=null) {
			if (p.data==element) {
				Node n = new Node(data);
				n.next=p.next;
				p.next=n;
				return;
			}
			p=p.next;
		}
		
	}
	void addLast(int data) {
		
	}
	void print() {
		Node p=head;
		while(p!=null) {
			System.out.print("["+p.data+"]"+"-->");
			p=p.next;
		}
	}
}
