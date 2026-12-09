class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int odd = expandAroundCenter(s, i, i);
            int even = expandAroundCenter(s, i, i + 1);
            int max_len = Math.max(odd, even);

            if (max_len > end - start) {
                start = i - (max_len - 1) / 2;
                end = i + max_len / 2;
            }
        }

        return s.substring(start, end + 1);        
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }    
}
class Solution2 {
	private int low,maxLen;
    public String longestPalindrome(String s) {
        
		if (s==null) return s;
		int len = s.length();
        
        if (len<2)
        {
            return s;
        }
		
		for (int i=0;i<len-1;i++)
		{
				extendPalindrome(s,i,i);
				extendPalindrome(s,i,i+1);		
		}
		
		return s.substring(low, low+maxLen);
    }
	private void extendPalindrome(String s, int j, int k) {

	  while(j>=0 && k<s.length() && s.charAt(j)==s.charAt(k))
	  {
		--j;
		++k;
	  }
	  
	  if( maxLen < k-j-1)
	  {
		low = j+1;
		maxLen = k-j-1;
	  }
	
	}
}