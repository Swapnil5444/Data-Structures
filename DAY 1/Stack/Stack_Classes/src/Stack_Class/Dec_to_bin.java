package Stack_Class;

import java.util.Stack;
import java.util.Scanner;
public class Dec_to_bin {
	public static void main(String[] args) {
		 Stack<Integer> obj = new Stack<>();
	     Scanner in = new Scanner(System.in);
	     System.out.println("Enter number:");
	     int number = in.nextInt();
	     //till number is not zero %2-->push stack /2-->update number continues
	      while(number>0) 
	      {
	    	  int remainder=number%2;
	    	  obj.push(remainder);
	    	  number=number/2;
	      }
	     //till stack not empty pop and print
	      System.out.println("\nBinary is:");
	     while(!obj.empty())
	     {
	    	 System.out.println(obj.pop());

	     }

	}

}
