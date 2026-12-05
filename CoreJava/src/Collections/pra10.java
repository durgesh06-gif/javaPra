package Collections;

import java.util.Stack;

public class pra10 {

	public static <E> void main(String[] args) {
		// TODO Auto-generated method stub

		Stack<Integer> stack = new Stack<Integer>();
		stack.push(12);
		stack.push(15);
		stack.push(18);
		
		System.out.println(stack.search(18));
		System.out.println(stack.empty());
		
		System.out.println(stack.pop());
		System.out.println(stack);
		
		System.out.println(stack.peek());
		System.out.println(stack);
		
		
	}

}
