package stack.program;

public class StackArray {

	int stack[]=new int[100];
	int n=10,top=-1;
	
	public StackArray() {
		
	}
	
	public static void main(String[] args) {
		StackArray sa=new StackArray();
		sa.push(10);
		sa.push(20);
		sa.push(30);
		sa.push(40);
		sa.push(50);
		sa.push(60);
		sa.peek();
		sa.pop();
		sa.display();
	}
	
	public boolean isEmpty() { 
        return top < 0; 
    } 
	
	int peek() {
		if(top < 0) {
			System.out.println("Stack is Empty.");
			return 0;
		}
		return stack[top];
	}
	
	void pop() {
		if (top==-1) {
			System.out.println("Under flow");
		} else {
			System.out.println("Element is deleted. "+stack[top]);
			top--;
		}
	}
	
	void push(int data) {
		if (top==n-1) {
			System.out.println("Overflow");
		} else {
			top++;
			stack[top]=data;
		}
	}
	
	void display() {
		if (top==-1) {
			System.out.println("Stack is empty");
		} else {
			System.out.println("Stack elements are:");
			for (int i = top; i >= 0; i--) {
				System.out.println(stack[i]);
			}
		}
	}
}









