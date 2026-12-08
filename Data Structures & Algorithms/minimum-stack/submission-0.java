	class MinStack {
	    // Each entry stores [value, currentMinimum]
	    Stack<int[]> stack;
	
	    public MinStack() {
	        stack = new Stack<>();
	    }
	
	    public void push(int val) {
	        // Compute the minimum at this level
	        int currentMin = stack.isEmpty() ? val : Math.min(val, stack.peek()[1]);
	        stack.push(new int[]{val, currentMin});
	    }
	
	    public void pop() {
	        stack.pop();
	    }
	
	    public int top() {
	        return stack.peek()[0];
	    }
	
	    public int getMin() {
	        return stack.peek()[1];
	    }
}

class MinStack2 {
    private Node head;
	
	public void push(int x)
	{
		if (head==null)
		{
			head = new Node(x, x, null);
		}
		else 
		{
			head = new Node(x, Math.min(x, head.min), head);
		}	
	}   
   
    public void pop() {
		head = head.next;
    }

    public int top() {
	
        return head.val;
    }

    public int getMin() {
        return head.min;
    }
    
	private class Node {
		int val;
		int min;
		Node next;
		
		private Node(int val, int min, Node next)
		{
			this.val = val;
			this.min = min;
			this.next = next;
		}	
	}   
}