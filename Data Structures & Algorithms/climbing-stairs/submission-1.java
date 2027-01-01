class Solution {
    public int climbStairs(int n) {
      int[] cache = new int[n+1];
      return countWays(n, cache);  
    }

    int countWays (int n, int[] cache) {
        if (n <= 1) return 1;
        if (cache[n] != 0) return cache[n];
        cache[n] = countWays(n-1, cache) + countWays(n-2, cache);
        return cache[n];
    }
}
