/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> clonedMap = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        if (clonedMap.containsKey(node)) {
            return clonedMap.get(node);
        }

        Node clonedNode = new Node(node.val);
        clonedMap.put(node, clonedNode);
        for (Node nei : node.neighbors) {
            clonedNode.neighbors.add(cloneGraph(nei));
        }
        return clonedNode;
    }
}