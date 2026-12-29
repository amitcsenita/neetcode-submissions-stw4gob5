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
    public Node cloneGraph(Node node) {
       if (node == null) return null;
       Map<Node, Node> cloneByOriginal = new HashMap<>();;       
       dfs(node, cloneByOriginal);
       return cloneByOriginal.get(node);
    }

    Node dfs(Node node, Map<Node, Node> cloneByOriginal) {
       if (cloneByOriginal.get(node) != null) {
          return cloneByOriginal.get(node);
       }
       Node cloneNode = new Node(node.val);
       cloneByOriginal.put(node, cloneNode);
       
       for (Node neighbor: node.neighbors) {
          Node neighborClone = dfs(neighbor, cloneByOriginal);
          cloneNode.neighbors.add(neighborClone);
       }
       return cloneNode;
    }
}