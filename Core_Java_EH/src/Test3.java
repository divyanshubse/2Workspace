interface A {
	void show(int i);
}

interface B {
	int show();
}

class Test4 implements A,B{

	@Override
	public void show() {
		System.out.println("A-B-methods");
	}
}

public class Test3 {

	public static void main(String[] args) {
		Test4 t = new Test4();
		t.show();
	}
}

