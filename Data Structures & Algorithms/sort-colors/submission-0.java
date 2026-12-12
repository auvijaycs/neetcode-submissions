class Solution {
    public void sortColors(int[] arr) {
        int zero =0;
		int second = arr.length-1;
		
		for(int i=0;i<=second;i++)
		{
			while(arr[i]==2 && i<second)
			{
				swap(arr, i, second);
				--second;
			}
			
			while(arr[i]==0 && i>zero)
			{
				swap(arr, i , zero);
				++zero;				
			}			
		}    
    }
	public void swap(int[] arr, int i ,int j)
	{
		int temp= arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}
	
}