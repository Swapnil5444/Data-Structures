package Stack_Class;

import java.util.Stack;
public class InfixToPostfix {

	 public static int precedence(char ch) {
	        switch (ch) {
	            case '+':
	            case '-':
	                return 1;

	            case '*':
	            case '/':
	                return 2;

	            case '^':
	                return 3;
	        }
	        return -1;
	    }

	    // Function to convert infix to postfix
	    public static String infixToPostfix(String exp) {

	        StringBuilder result = new StringBuilder();
	        Stack<Character> stack = new Stack<>();

	        for (int i = 0; i < exp.length(); i++) {
	            char c = exp.charAt(i);

	            // If operand, add to output
	            if (Character.isLetterOrDigit(c)) {
	                result.append(c);
	            }

	            // If '(', push to stack
	            else if (c == '(') {
	                stack.push(c);
	            }

	            // If ')', pop until '('
	            else if (c == ')') {
	                while (!stack.isEmpty() && stack.peek() != '(') {
	                    result.append(stack.pop());
	                }
	                stack.pop(); // Remove '('
	            }

	            // If operator
	            else {
	                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek())) {
	                    result.append(stack.pop());
	                }
	                stack.push(c);
	            }
	        }

	        // Pop all remaining operators
	        while (!stack.isEmpty()) {
	            result.append(stack.pop());
	        }

	        return result.toString();
	    }

	    // Main method
	    public static void main(String[] args) {
	        String infix = "(A+B)*(C-D)";
	        System.out.println("Infix Expression: " + infix);
	        System.out.println("Postfix Expression: " + infixToPostfix(infix));
	    }
}
