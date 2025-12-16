package Stack_Class;

import java.util.Stack;

public class StackMethod {

	public static void main(String[] args) {
		 // 1. Create a new Stack of Integers

        Stack<Integer> numberStack = new Stack<>();

        // 2. Push elements onto the stack

        numberStack.push(10);

        numberStack.push(20);

        numberStack.push(30);

        // 3. Peek at the top element (30)

        System.out.println("Top element is: " + numberStack.peek());

        // 4. Pop the top element (30)

        System.out.println("Popped element: " + numberStack.pop());

        // 5. Check if the stack is empty (false)

        System.out.println("Is stack empty? " + numberStack.empty());

        

        // 6. Search for an element (10 is at position 2, as 20 is at position 1)

        System.out.println("Position of 10: " + numberStack.search(10));



	}

}
