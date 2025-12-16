package Stack_Class;

import java.util.Stack;
import java.util.Scanner;
public class String_Reverse {

	public static void main(String[] args) {
		Stack<Character> obj = new Stack<>();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter word:");
        String word = in.next();
        String rword = "";
        //use loop to at one character at a time in stack
        for(char c :word.toCharArray()) {
        	obj.push(c);
        }

        //till stack not empty pop and copy poped to rword  '+'
        while(!obj.empty())
        {
            rword=rword+obj.pop();
        }
        System.out.print("\nReverse String is:"+rword);



	}

}
