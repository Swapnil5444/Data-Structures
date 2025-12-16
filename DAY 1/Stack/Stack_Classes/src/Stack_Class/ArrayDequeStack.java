package Stack_Class;

import java.util.Deque;
import java.util.ArrayDeque;
public class ArrayDequeStack {

	public static void main(String[] args) {
	
		// Use Deque as the interface type and ArrayDeque as the implementation

        Deque<String> stack = new ArrayDeque<>();

        // Push elements onto the stack (using push or addFirst)

        stack.push("First Item");

        stack.addFirst("Second Item"); // Equivalent to push

        stack.push("Third Item (Top)");

        System.out.println("Current Stack: " + stack); // [Third Item (Top), Second Item, First Item]

        // Peek at the top element (using peek or peekFirst)

        String topElement = stack.peek();

        System.out.println("Peek: " + topElement); // Third Item (Top)

        System.out.println("Stack after peek: " + stack);

        // Pop elements off the stack (using pop or removeFirst)

        String poppedItem = stack.pop();

        System.out.println("Popped: " + poppedItem); // Third Item (Top)

        poppedItem = stack.removeFirst(); // Equivalent to pop

        System.out.println("Popped: " + poppedItem); // Second Item

        System.out.println("Final Stack: " + stack); // [First Item]

    }


}


