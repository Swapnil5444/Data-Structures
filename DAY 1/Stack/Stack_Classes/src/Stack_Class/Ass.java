package Stack_Class;

import java.util.Stack;
public class Ass {

	public static int precendence(char ch) {
		switch(ch) {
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
	
	public static String Ass1(String ex) {
		
		StringBuilder result = new StringBuilder();
		Stack<Character> obj = new Stack<>();
		
		for(int i =0;i<ex.length();i++) {
			char c = ex.charAt(i);
			
			if(Character.isLetterOrDigit(c)) {
				result.append(c);
			}
			
			else if (c == '(') {
				obj.push(c);
			}
			
			else if (c==')') {
				while(!obj.isEmpty() && obj.peek()!='(') {
					result.append(obj.pop());
				}
				
				obj.pop();
				
			}
		
		else {
			while (!obj.isEmpty() && precendence(c) <= precendence(obj.peek())) {
                result.append(obj.pop());
            }
            obj.push(c);
        }
	}

    
    while (!obj.isEmpty()) {
        result.append(obj.pop());
    }

    return result.toString();
   }
    

	static void main(String[] args) {
		String infix = "(A+B)*(C-D)";
		System.out.println("Infix Expression:"+infix);
		System.out.println("Postfix Expression:" + Ass1(infix));
		System.out.println("Infix Run successfully!!");
	}
}
