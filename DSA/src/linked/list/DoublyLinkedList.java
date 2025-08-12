package linked.list;

class Node{
	int data;
	Node prev;
	Node next;
	Node(int data) {
		this.data=data;
	}
}

public class DoublyLinkedList {

	Node head;
	public DoublyLinkedList() {
		this.head=null;
	}
	public static void main(String[] args) {
		DoublyLinkedList d = new DoublyLinkedList();
		d.addFirst(10);
		d.addFirst(20);
		d.addFirst(8);
		d.addFirst(7);
		d.addPos(30, 10);
		d.addLast(5);
		d.addLast(75);
		d.display();
		d.deletePos(75);
		d.display();
	}
	
	void deletePos(int data) {
		Node p=head;
		if(head == null) {
			System.out.println("List is empty");
			return;
		}
		if(p.data==data) {
			head=p.next;
			if(head != null) {
				head.prev=null;
			}
			System.out.println(data+" is deleted from list");
			return;
		}
		while (p != null) {
	        if (p.data == data) {
	            if (p.prev != null) {
	                p.prev.next = p.next;
	            }
	            if (p.next != null) {
	                p.next.prev = p.prev;
	            }
	            System.out.println(data + " is deleted from the list.");
	            return;
	        }
	        p = p.next;
	    }
	    System.out.println(data + " not found in the list.");
	}
	
	void addFirst(int data) {
		Node node = new Node(data);
		node.prev=null;
		if(head != null) {
			head.prev=node;
		}
		node.next=head;
		head=node;
	}
	
	void addPos(int data, int element) {
		Node p=head;
		while(p!=null) {
			if(p.data==element) {
				Node node=new Node(data);
				node.next=p;
				node.prev=p.prev;
				if(p.prev != null) {
					p.prev.next=node;
				}else {
					head=node;
				}
				p.prev=node;
				return;
			}
			p=p.next;
		}
	}
	
	void addLast(int data) {
		Node node=new Node(data);
		Node p=head;
		while(p.next!=null) {
			p=p.next;
		}
		p.next=node;
		node.prev=p;
	}
	
	void display() {
		Node p=head;
		while(p!=null) {
			System.out.print("["+p.data+"]"+"-->");
			p=p.next;
		}
	}
}
