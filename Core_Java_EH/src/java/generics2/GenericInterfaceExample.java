package java.generics2;

//Generic Interface
interface DataProcessor<T> {
 void process(T data);
}

//String implementation
class StringProcessor implements DataProcessor<String> {
 public void process(String data) {
     System.out.println("Processing String: " + data.toUpperCase());
 }
}

//Integer implementation
class IntegerProcessor implements DataProcessor<Integer> {
 public void process(Integer data) {
     System.out.println("Processing Integer: " + (data * 10));
 }
}

//Main class
public class GenericInterfaceExample {
 public static void main(String[] args) {
     
     // Using StringProcessor
     DataProcessor<String> stringProcessor = new StringProcessor();
     stringProcessor.process("divyanshu");

     // Using IntegerProcessor
     DataProcessor<Integer> intProcessor = new IntegerProcessor();
     intProcessor.process(5);
 }
}

