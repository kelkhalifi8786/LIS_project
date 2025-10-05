 package project_LIS;
 public class LIS {

	    public static int longestIncreasingSubsequence(int[] t) {
	        int n = t.length;
	        int[] dp = new int[n];
	        int maxLen = 0;

	        for (int i = 0; i < n; i++) {
	            dp[i] = 1;
	            for (int j = 0; j < i; j++) {
	                if (t[i] > t[j]) {
	                    dp[i] = Math.max(dp[i], dp[j] + 1);
	                }
	            }
	            maxLen = Math.max(maxLen, dp[i]);
	        }
	        return maxLen;
	    }

	    public static void main(String[] args) {
	        int[] t = {2, 1, 4, 2, 3, 5, 1, 7};
	        System.out.println(longestIncreasingSubsequence(t)); 
	    }
	}