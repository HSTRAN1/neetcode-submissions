class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        int time = 0;

        for (char task : tasks) {
            int index = task - 'A';
            counts[index]++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        Queue<int[]> cooldown = new ArrayDeque<>();

        for (int count : counts)
        {   
            if (count > 0)
                maxHeap.offer(count);
        }

        while (!maxHeap.isEmpty() || !cooldown.isEmpty())
        {
            time++;

            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                int[] entry = cooldown.poll();
                maxHeap.offer(entry[0]);
            }

            if (!maxHeap.isEmpty()) {
                int remaining = maxHeap.poll() - 1;

                if (remaining > 0) {
                    int readyAt = time + n + 1;
                    cooldown.offer(new int[] {remaining, readyAt});
                }
            }
        }
        
        return time;
    }
}
