package stack.program;

public class StackProblem1 {

	int stack[]=new int[100];
	int top=-1;
	int n=10;
	int min=Integer.MAX_VALUE;

	public static void main(String[] args) {
		StackProblem1 sp = new StackProblem1();
		sp.push(6);
		sp.push(12);
		sp.push(7);
		sp.push(5);
		sp.push(13);
		sp.push(4);
		sp.display();
		System.out.println("Minimum element "+sp.getMinimum());
	}
	
	int getMinimum() {
		if(top == -1) {
			System.out.println("Stack is empty.");
			return -1;
		}
		return min;
	}
	
	void push(int data) {
		if (top==n-1) {
			System.out.println("Stack is overflow");
			return;
		} 
		
		if (top == -1) {
			min = data;
			stack[++top]=data;
		} else if(data < min){
			stack[++top]=2*data-min;
			min=data;
		} else {
			stack[++top]=data;
		}
	}
	
	void pop() {
        if (top == -1) {
            System.out.println("Stack is underflow");
            return;
        }
        int popped = stack[top--];
        if (popped < min) {
            min = 2 * min - popped;
        }
    }
	
	void display() {
		for (int i = top; i >= 0; i--) {
			System.out.println(stack[i]);
		}
	}
}
