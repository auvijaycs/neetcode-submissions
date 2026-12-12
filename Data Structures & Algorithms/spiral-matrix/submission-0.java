class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
	
		List<Integer> result = new ArrayList<Integer>();
		if(matrix.length==0) return result;
	 
		int rowLength = matrix.length;
		int colLength = matrix[0].length;
		int row = 0, col = -1;
        int i,j;
		
		while(true)
		{			
            for(i=0; i<colLength; i++) {
		        result.add(matrix[row][++col]);
		    }
			
            if (--rowLength == 0) break;

		    for(i=0; i<rowLength; i++) {
		        result.add(matrix[++row][col]);
		    }
            
            if (--colLength == 0) break;

		    for( i=0; i<colLength; i++) {
		        result.add(matrix[row][--col]);
		    }
            
            if (--rowLength == 0) break;
            
		    for(i=0; i<rowLength; i++) {
		        result.add(matrix[--row][col]);
		    }
		    if (--colLength == 0) break;
            
		}
	 
		return result;
	 
        
    }
}