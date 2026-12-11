class MedianFinder {
	
	PriorityQueue<Integer> min = new PriorityQueue();
    PriorityQueue<Integer> max = new PriorityQueue(1000, Collections.reverseOrder());

    /** initialize your data structure here. */
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
	
		max.add(num);
		min.add(max.poll());
		
		if (min.size() > max.size())
		{	
			max.add(min.poll());
		}
	}
    
    public double findMedian() {
        
		if (min.size()==max.size()) return (double) (min.peek()+max.peek())/2;
		else
		{
			return (double) max.peek();
		}
    }
}
/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */