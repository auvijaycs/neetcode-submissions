public class Solution {
    public int largestRectangleArea(int[] height) {
        int len = height.length;
        Stack<Integer> stk = new Stack<Integer>();
        int maxArea = 0;
        int i=0;
         while(i < len ){
            
             if(stk.isEmpty() || height[i] >= height[stk.peek()]){
                stk.push(i++);
            }else{
                int tp = stk.pop();
                maxArea = Math.max(maxArea, height[tp] * (stk.isEmpty() ? i : i - 1 - stk.peek()));
                
            }
        }
		
		while(!stk.isEmpty())
		{
			int tp = stk.pop();
            maxArea = Math.max(maxArea, height[tp] * (stk.isEmpty() ? i : i - 1 - stk.peek()));
		
		}
		
        return maxArea;
    }
}