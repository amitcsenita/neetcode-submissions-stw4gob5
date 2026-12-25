class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone: stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {
            int firstStone = maxHeap.poll();
            int secondStone = maxHeap.poll();

            if (firstStone > secondStone) {
                maxHeap.offer(firstStone - secondStone);
            }
        }

        return maxHeap.size() == 1 ? maxHeap.peek() : 0;
        
    }
}
