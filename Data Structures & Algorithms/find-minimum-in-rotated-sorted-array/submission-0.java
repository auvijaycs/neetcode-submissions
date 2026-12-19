
class Solution {
    public int findMin(int[] nums) {
    int left = 0;
    int right = nums.length - 1;

    while (left < right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] > nums[right]) {
            left = mid + 1;
        } else {
            right = mid;
        }
    }

    return nums[left];
    }
    
    public int findMin2(int[] num) {
            if (num == null || num.length == 0) {
            return 0;
        }
        if (num.length == 1) {
            return num[0];
        }
        int start = 0, end = num.length - 1;
		
		while (start<=end)
		{
			int mid= start+(end-start)/2;
			
			if(mid>0 && num[mid] <num[mid-1])
			{
				return num[mid];
			}
		
			if(num[start]<=num[mid] && num[mid]> num[end]) // or if(num[start]<=num[mid] && num[end] <num[mid])
			{
				start = mid+1;
			}
			else
			{
				end = mid-1;
			}
			
		}
		
		return num[start];
    }
}