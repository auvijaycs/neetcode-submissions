class Solution {
    public int removeDuplicates(int[] A) {
    if (A.length==0) return 0;
	
	int slow = 0;
    int fast = 1;
    for(;fast<A.length;fast++) {
        if (A[slow]!=A[fast]) {
            A[++slow] = A[fast];
        }
    }
    return ++slow;
}
}