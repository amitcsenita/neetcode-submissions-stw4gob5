class KthLargest {
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    int maxHeapSize;

    public KthLargest(int k, int[] nums) {
        maxHeapSize = k;
        for (int num: nums) {
            add(num);
        };
        
    }
    
    public int add(int val) {

        minHeap.offer(val);

        if (minHeap.size() > maxHeapSize) {
            minHeap.poll();
        }

        return minHeap.peek();
    }
}
