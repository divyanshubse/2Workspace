package linked.list;

class Node {
	
	int data;
	Node next;
	
	Node(int data) {
		this.data = data;
	}
	
}

public class FindKthNodeFromLast {
	
	Node head;
	FindKthNodeFromLast() {
		this.head=null;
	}
	public static void main(String[] args) {
		FindKthNodeFromLast fn = new FindKthNodeFromLast();
		fn.addNode(5);
		fn.addNode(8);
		fn.addNode(4);
		fn.addNode(2);
		fn.addNode(9);
		fn.addNode(7);
		fn.findKthNode();
		fn.printList();
	}
	void findKthNode() {
		int n=0;
		int k=8;
		Node p=head;
		while(p!=null) {
			n++;
			p=p.next;
		}
		System.out.println(n);
		int k1=n-k+1;
		if(k1 >= 1) {
			p=head;
			for (int i = 1; i <= k1-1; i++) {
				p=p.next;
			}
			System.out.println("Kth Node data"+p.data);
		}
		else {
			System.out.println(k+" Node is not present");
		}
	}
	void addElement(int data) {
		Node node = new Node(data);
		if (head==null) {
			head=node;
			return;
		}
		node.next=head;
		head=node;
	}
	
	void addNode(int data) {
		Node node = new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		Node p=head;
		//System.out.println(p);
		while(p.next!=null) {
			p=p.next;
		}
		p.next=node;
		//System.out.println(p.next);
	}
	
	void printList() {
		Node p=head;
		while(p!=null) {
			System.out.print("["+p.data+"]"+"-->");
			p=p.next;
		}
		
	}
}
