class Solution {
    public int search(int[] nums, int target) {
	
		int start = 0, end = nums.length-1;
	
	while(start<=end)
	{
		int mid = start+(end-start)/2;
		
		if (target == nums[mid])
		{
			return mid;
		}
		
		if (nums[start]<=nums[mid])
		{
			if (target<=nums[mid] && target>=nums[start])
            //if (target<=nums[mid] && nums[start] <= target)
			{
				end = mid-1;
			}
			else
			{
				start = mid + 1;
			}		
		}
		else if (nums[mid]<=nums[end])		
		{
			if (target<=nums[end] && target>=nums[mid])
			{
				start = mid+1;
			}
			else
			{
				end = mid - 1;
			}	
			
		}
	
	}
	
	return -1;
	
        
    }
}