/**
 * Definition for undirected graph.
 * class Node {
 *     int val;
 *     List<Node> neighbors;
 *     Node(int x) { val = x; neighbors = new ArrayList<Node>(); }
 * };
 */
public class Solution {
    
     private HashMap<Integer, Node> map = new HashMap<>();
    /*public Node cloneGraph(Node node) {
        return clone(node);
    }

	 private Node clone(Node node) {
	 
		if (node == null ) return null;
		
		if (map.containsKey(node.val))
		{
			return map.get(node.val);
		}
	 
		Node clone = new Node(node.val);
		map.put(node.val, clone);
		
		for(Node neighbor : node.neighbors)
		{
				clone.neighbors.add(clone(neighbor));			
		}
	 
		return clone;
	 }
    
    */
    public Node cloneGraph(Node node) {
	
		if (node == null) return node;
		
		HashMap<Integer, Node> map = new HashMap<>();
		Queue<Node> q = new LinkedList<Node>();
		
		Node clone = new Node(node.val);
		
		q.offer(node);
		map.put(node.val, clone);
		
		while(!q.isEmpty())
		{
			Node qTop = q.poll();
			
			for(Node neig : qTop.neighbors)
			{
				if(!map.containsKey(neig.val))
				{
					Node cloneNeig = new Node(neig.val);
					map.put(neig.val, cloneNeig);
					q.offer(neig);
				}
                
				map.get(qTop.val).neighbors.add(map.get(neig.val));               
			}		
		}
		
		return clone;
    }

}