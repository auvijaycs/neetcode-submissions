class Solution {
         
      public int lengthOfLongestSubstring(String s) {
        if (s.length()==0) return 0;
        
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        int max=0;
        for (int right=0, left=0; right<s.length(); ++right){
            if (map.containsKey(s.charAt(right))){
                left = Math.max(left, map.get(s.charAt(right))+1);
            }
            map.put(s.charAt(right),right);
            max = Math.max(max,right-left+1);
        }
        return max;
// https://www.youtube.com/shorts/VyUwgG40p-0
    }
}

      
	/*if (s == null ) return -1;
	if (s.length() == 1) return 1;
	
         int n = s.length();
        Set<Character> set = new HashSet<>();
        int ans = 0, i = 0, j = 0;
        while (i < n && j < n) {
            // try to extend the range [i, j]
            if (!set.contains(s.charAt(j))){
                set.add(s.charAt(j++));
                ans = Math.max(ans, j - i);
            }
            else {
                set.remove(s.charAt(i++));
            }
        }
        return ans;
        
	
        */