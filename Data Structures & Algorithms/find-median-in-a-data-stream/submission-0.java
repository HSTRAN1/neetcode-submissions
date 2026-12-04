class MedianFinder {

    private PriorityQueue<Integer> lower;
    private PriorityQueue<Integer> upper;
    public MedianFinder() {
        lower = new PriorityQueue<>(Collections.reverseOrder());
        upper = new PriorityQueue<>();
    }
    
   public void addNum(int num) {
        if (lower.isEmpty())
            lower.offer(num);
        else if (num > lower.peek())
            upper.offer(num);
        else
            lower.offer(num);
        
        balanceHeap();
    }
    
    public double findMedian() {
        if (lower.size() != upper.size())
            return lower.peek();
        else
            return (double) (upper.peek() + lower.peek())/2;           
    }

    private void balanceHeap() {
        if (upper.size() == lower.size())
            return;
        if (lower.size() - upper.size() > 1)
            upper.offer(lower.poll());
        else if (upper.size() > lower.size())
            lower.offer(upper.poll());
    }
}
