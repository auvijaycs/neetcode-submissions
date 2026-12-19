/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        
        if(root == null) {
            return result;
        }
        
        queue.add(root);
        
        while(!queue.isEmpty()) {
            int nodes = queue.size();
            List<Integer> levelNodes = new ArrayList<>();
            
            for(int i = 0; i < nodes; i++) {
                TreeNode current = queue.poll();

                if(result.size() % 2 == 0) {
                    levelNodes.add(current.val);   
                }
                else {
                    levelNodes.add(0, current.val);
                }
                                
                if(current.left != null) {
                    queue.add(current.left);
                }

                if(current.right != null) {
                    queue.add(current.right);
                }
            }
            result.add(levelNodes);
        }
        return result;
     }
}
/*
class Solution {
      public List<List<Integer>> zigzagLevelOrder(TreeNode root) 
    {
        List<List<Integer>> sol = new ArrayList<>();
        travel(root, sol, 0);
        return sol;
    }
    
	 private void travel(TreeNode curr, List<List<Integer>> sol, int level)
    {
        if(curr == null) return;
		
			if(level == sol.size())
			{
				sol.add(new LinkedList<Integer>());
			}
			
			if(level%2==0)
			{
					sol.get(level).add(curr.val);
			}
			else
			{
					sol.get(level).add(0, curr.val);
			}
			
			travel(curr.left, sol, level+1);
			travel(curr.right, sol, level+1);
			
	}
} */
