class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums); // Don't forgot to sort

        List<List<Integer>> res = new ArrayList<>();
        // Just i < nums.length also works by removing nums[i] <= 0
        for (int i = 0; i < nums.length && nums[i] <= 0; ++i)
            if (i == 0 || nums[i - 1] != nums[i]) {
                twoSumII(nums, i, res);
            }
        return res;
    }
    
// 167. https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/description/

    void twoSumII(int[] nums, int i, List<List<Integer>> res) {
        int lo = i + 1, hi = nums.length - 1;
        while (lo < hi) {
            int sum = nums[i] + nums[lo] + nums[hi];
            if (sum < 0) {
                ++lo;
            } else if (sum > 0) {
                --hi;
            } else {
                res.add(Arrays.asList(nums[i], nums[lo++], nums[hi--]));
                while (lo < hi && nums[lo] == nums[lo - 1])
                    ++lo;
            }
        }
    }
}
/*class Solution {
    public List<List<Integer>> threeSum(int[] num) {
        Arrays.sort(num);
	List<List<Integer>> res = new LinkedList<>();
	
	for(int i=0;i<num.length-2;i++)
	{
		if (i==0||(i>0&&num[i]!=num[i-1]))
		{
		
			int lo = i+1, hi = num.length-1;
			while(lo<hi)
			{
				if (num[lo]+num[hi]+num[i]==0)
				{
					res.add(Arrays.asList(num[i], num[lo], num[hi]));
					while(lo<hi && num[lo]==num[lo+1]) lo++;
					while(lo<hi && num[hi]==num[hi-1]) hi--;
					
					lo++;
					hi--;
				}
				else if(num[lo]+num[hi]+num[i]<0) lo++;
				else hi--;			
			}
		}	
	}
	return res;
        
    }
}*/