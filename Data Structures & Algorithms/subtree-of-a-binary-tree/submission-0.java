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
/*
public class Solution {
 public boolean isSubtree(TreeNode s, TreeNode t) {
        String spreorder = generatepreorderString(s); 
        String tpreorder = generatepreorderString(t);
        
        return spreorder.contains(tpreorder) ;
    }
    public String generatepreorderString(TreeNode s){
        StringBuilder sb = new StringBuilder();
        Stack<TreeNode> stacktree = new Stack();
        stacktree.push(s);
        while(!stacktree.isEmpty()){
           TreeNode popelem = stacktree.pop();
           if(popelem==null)
              sb.append(",#"); // Appending # inorder to handle same values but not subtree cases
           else      
              sb.append(","+popelem.val);
           if(popelem!=null){
                stacktree.push(popelem.right);    
                stacktree.push(popelem.left);  
           }
        }
        return sb.toString();
    }
}
*/
public class Solution {
    public boolean isSubtree(TreeNode s, TreeNode t) {
        if (s == null) return false;
        if ((s.val == t.val) && isSame(s, t)) return true;
        return isSubtree(s.left, t) || isSubtree(s.right, t);
    }
    
    private boolean isSame(TreeNode s, TreeNode t) {
        if (s == null && t == null) return true;
        if (s == null || t == null) return false;
        
        //if (s.val != t.val) return false;
        
        return (s.val == t.val) && isSame(s.left, t.left) && isSame(s.right, t.right);
    }
}
/*

class Solution {
    public boolean isSubtree(TreeNode s, TreeNode t) {
        if (t==null) return true;
		if (s==null) return false;
		
		return isSubtreeUtil(s, t);
		
    }
	public boolean isSubtreeUtil(TreeNode s, TreeNode t) {
		
		
		if (s==null && t==null) return true;
		if (s==null || t==null) return false;
        
		if (s.val == t.val && isSametree (s, t))
		{
			return true;
		}
		
		return isSubtreeUtil(s.left, t) || isSubtreeUtil(s.right, t);
	}
	
	public boolean isSametree(TreeNode s, TreeNode t) {
        if (s==null && t==null) return true;
		if (s==null || t==null) return false;
		
		
		return s.val == t.val && isSametree(s.left, t.left) && isSametree(s.right, t.right);	
	}
}*/
