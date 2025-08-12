package stack.program;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
	}
}
public class StackLinkedList {

	Node top;
	
	public StackLinkedList() {
		this.top=null;
	}
	
	public static void main(String[] args) {
		StackLinkedList sl = new StackLinkedList();
//		sl.push(10);
//		sl.push(20);
//		sl.push(30);
//		sl.push(40);
//		sl.push(50);
		sl.pop();
		sl.display();
	}
	
	void pop() {
		if(top==null) {
			System.out.println("Stack is empty");
			return;
		}
		else {
			int value=top.data;
			top=top.next;
			System.out.println("Popped "+value);
		}
	}
	
	void push(int data) {
		Node node = new Node(data);
		if(node == null) {
			System.out.println("Overflow");
			return;
		}
		else {
			node.next=top;
			top=node;
		}
	}
	
	void display() {
		if (top==null) {
			System.out.println("Stack is empty");
		} else {
			for (Node current=top;current!=null;current=current.next) {
				System.out.println(current.data);
			}
		}
	}
}
