class Solution {
    public int leastInterval(char[] tasks, int n) {
        // frequency of tasks
        // eligibility to get picked

        // frequency can be tracked in maxHeap
        // eligibility can be question

        int[] taskFrequency = new int[26];

        for (char task: tasks) {
            taskFrequency[task-'A']++;
        } 


        PriorityQueue<Integer>availableTasks = new PriorityQueue<>(Comparator.reverseOrder());
        

        for (int i = 0; i < 26; i++) {
            if (taskFrequency[i] > 0) {
                availableTasks.offer(taskFrequency[i]);
            }
        }

        Queue<int[]>waitingTasks = new ArrayDeque<>();

        int currentCycle = 1;

        while (!availableTasks.isEmpty() || !waitingTasks.isEmpty()) {
            while (!waitingTasks.isEmpty() && waitingTasks.peek()[1] == currentCycle) {
                int readyTaskCount = waitingTasks.poll()[0];
                availableTasks.offer(readyTaskCount);
            }

            if (!availableTasks.isEmpty()) {
                int remainingCount = availableTasks.poll() - 1;
                if (remainingCount > 0) {
                   waitingTasks.offer(new int[]{remainingCount, currentCycle + n + 1});
                }
            }
            currentCycle++;
        }
        return currentCycle - 1; // to offset one extra increase in cycle when no task left
        
    }
}
