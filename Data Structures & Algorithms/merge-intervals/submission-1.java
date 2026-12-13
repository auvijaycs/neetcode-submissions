class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        LinkedList<int[]> merged = new LinkedList<>();
        for (int[] interval : intervals) {
            // if the list of merged intervals is empty or if the current
            // interval does not overlap with the previous, simply append it.
            if (merged.isEmpty() || merged.getLast()[1] < interval[0]) {
                merged.add(interval);
            }
            // otherwise, there is overlap, so we merge the current and previous
            // intervals.
            else {
                merged.getLast()[1] = Math.max(
                    merged.getLast()[1],
                    interval[1]
                );
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}

class Solution3 {
    public int[][] merge(int[][] intervals) {
        // Sort by start time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {
            int[] last = result.get(result.size() - 1);

            if (intervals[i][0] <= last[1]) {
                // Overlapping: extend the end of the last merged interval
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                // No overlap: start a new interval
                result.add(intervals[i]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
/*
class Solution {
    
    public int[][] merge(int[][] intervals) {

        if (intervals.length <= 1)
			return intervals;

		// Sort by ascending starting point
		Arrays.sort(intervals, (i1, i2) -> Integer.compare(i1[0], i2[0]));

		List<int[]> result = new ArrayList<>();
		int[] newInterval = intervals[0];
		result.add(newInterval);
		for (int[] interval : intervals) {
			if (interval[0] <= newInterval[1]) // Overlapping intervals, move the end if needed
				newInterval[1] = Math.max(newInterval[1], interval[1]);
			else {                             // Disjoint intervals, add the new interval to the list
				newInterval = interval;
				result.add(newInterval);
			}
		}

		return result.toArray(new int[result.size()][]);
        
	if (intervals == null || intervals.size()<=1)
		{
			return intervals;
		}
		
		 // Sort by ascending starting point using an anonymous Comparator
		intervals.sort((i1, i2) -> Integer.compare(i1.start, i2.start));
		
		List<Interval> result = new LinkedList<Interval>();
		
		int start = intervals.get(0).start;
		int end = intervals.get(0).end;
		
		for(Interval curr : intervals)
		{
			if( curr.start<=end)
			{
				end = Math.max(end, curr.end);
			}
			else
			{
				result.add(new Interval(start,end));
				start = curr.start;
				end = curr.end;
			}
		}
		
		result.add(new Interval(start, end));
		return result;
 
    }
}
*/