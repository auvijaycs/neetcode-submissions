class Solution {
      private static final Map<Character,Character> map = new HashMap<Character,Character>()
    {{
       put('(',')');
       put('{','}');
       put('[',']');
    }};
    
    public boolean isValid(String s) {

 if(s.length() % 2 == 1)
        return false;

        Stack<Character> stack = new Stack<Character>();
		
	for(char c : s.toCharArray())
	{
		if (map.containsKey(c))
		{
			stack.push(map.get(c));
		}
		else if (stack.isEmpty()|| stack.pop()!=c)
		{
			return false;
		}			
	}
	
	return stack.isEmpty();
		

    }
}
