class Solution {
    public int subarraySum(int[] nums, int k) {
        // Prefix sum + hashmap approach: count subarrays with sum = k
        Map<Integer,Integer> prefix = new HashMap<>();  // Map: prefix_sum -> frequency
        prefix.put(0,1);                                // Initialize with sum 0
        int sum = 0, count = 0;                         // Running sum and valid subarray count
        
        for(int num : nums){
            sum += num;                                 // Update running sum
            
            // Check if there's a prefix sum that makes current subarray sum = k
            // If sum - k exists, then subarray from that point to current has sum k
            count += prefix.getOrDefault(sum - k, 0);
            
            // Record current prefix sum in our frequency map
            prefix.put(sum, prefix.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}
class Solution1 {
    public int subarraySum(int[] nums, int k) {
        int count = 0, sum =0;
		HashMap<Integer,Integer> map = new HashMap<>();
		map.put(0,1);
		
		for(int n: nums)
		{
			sum+=n;
		
			if (map.containsKey(sum-k))
			{
				count+=map.get(sum-k);
			}
		
			map.put(sum, map.getOrDefault(sum, 0)+1);
		}
		
		return count;
        
    }
}