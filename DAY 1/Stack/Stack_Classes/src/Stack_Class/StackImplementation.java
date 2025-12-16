package Stack_Class;

import java.util.Stack;
import java.util.Scanner;

import java.util.EmptyStackException;

public class StackImplementation {

	public static void main(String[] args) {
		// Create a new Stack to store Strings

        Stack<String> stack = new Stack<>();

        Scanner scanner = new Scanner(System.in);

        int choice = -1;

        System.out.println("--- Java Stack Implementation Menu ---");

        do {

            System.out.println("\nSelect an operation:");

            System.out.println("1. Push (Add Element)");

            System.out.println("2. Pop (Remove Top Element)");

            System.out.println("3. Peek (View Top Element)");

            System.out.println("4. Check if Empty");

            System.out.println("5. Print Stack");

            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            // Read the user's choice

            if (scanner.hasNextInt()) {

                choice = scanner.nextInt();

                scanner.nextLine(); // Consume newline

            } else {

                System.out.println("Invalid input. Please enter a number.");

                scanner.nextLine(); // Clear the bad input

                continue;

            }

            switch (choice) {

                case 1:

                    System.out.print("Enter string to push: ");

                    String data = scanner.nextLine();

                    stack.push(data);

                    System.out.println("'" + data + "' pushed to stack.");

                    break;

                case 2:

                    try {

                        String poppedItem = stack.pop();

                        System.out.println("Popped element: " + poppedItem);

                    } catch (EmptyStackException e) {

                        System.out.println("Error: Stack is empty. Cannot pop.");

                    }

                    break;

                case 3:

                    try {

                        String topItem = stack.peek();

                        System.out.println("Top element (peek): " + topItem);

                    } catch (EmptyStackException e) {

                        System.out.println("Error: Stack is empty. Nothing to peek.");

                    }

                    break;

                case 4:

                    if (stack.empty()) {

                        System.out.println("The stack is currently empty.");

                    } else {

                        System.out.println("The stack is NOT empty.");

                    }

                    break;

                    

                case 5:

                    if (stack.empty()) {

                         System.out.println("The stack is empty.");

                    } else {

                        System.out.println("Stack Contents (Top to Bottom):");

                        // Iterating over a Stack to print its contents (does not change LIFO order)

                        for (int i = stack.size() - 1; i >= 0; i--) {

                            System.out.println(stack.get(i));

                        }

                    }

                    break;

                case 0:

                    System.out.println("Exiting program. Goodbye!");

                    break;

                default:

                    System.out.println("Invalid choice. Please enter a number between 0 and 5.");

            }

        } while (choice != 0);

        scanner.close();

    }


}


