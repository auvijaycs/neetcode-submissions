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
public class Codec {

  private static final String  splitter =",";
	 private static final String  NULLCONSTANT ="X";
	
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
		serializeUtil(root, sb);
		return sb.toString();
    }
    
	public void serializeUtil(TreeNode root, StringBuilder sb) {
        
		if (root == null)
		{
			sb.append(NULLCONSTANT).append(splitter);
			return;
		}
		sb.append(root.val).append(splitter);
		serializeUtil(root.left, sb);
		serializeUtil(root.right, sb);		
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> nodes = new LinkedList<>();
		nodes.addAll(Arrays.asList(data.split(splitter)));
		return deserializeUtil(nodes);
    }

    public TreeNode deserializeUtil(Queue<String> nodes) {
    String top = nodes.remove();
    
    if (top.equals(NULLCONSTANT))
    {
        return null;
    }
    
    TreeNode node = new TreeNode(Integer.valueOf(top));
    node.left = deserializeUtil(nodes);
    node.right = deserializeUtil(nodes);
    return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));
