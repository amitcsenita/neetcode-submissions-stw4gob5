class Solution {
    class Node {
        int distance;
        int[] point;

        Node(int distance, int[] point) {
            this.distance = distance;
            this.point = point;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Node>maxHeap = new PriorityQueue<>(
            (a, b) ->Integer.compare(b.distance, a.distance)
        );

        for (int[] point: points) {
            int distanceWithOrigin= point[0]* point[0] + point[1] * point[1];
            Node newNode = new Node(distanceWithOrigin, point);
            maxHeap.offer(newNode);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] ans = new int[k][2];
        int index = 0;

        for (Node node: maxHeap) {
            ans[index++] = node.point;
        }
        return ans;
    }
}
