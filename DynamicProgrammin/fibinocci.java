/*
package DP;

import java.util.Arrays;

public class fibinocciRecrusion {
	public static int fibDp(int n , int[] dp) {
		if(n<=1) {
			return n;
		}
		if(dp[n] != -1) {
			return dp[n];
		}
		dp[n] = fibDp(n-1,dp)+fibDp(n-2,dp);
		return dp[n];
	}
	public static void main(String[] args) {
		int n = 5;
		int[] dp = new int[n+1];
		Arrays.fill(dp, -1);
		System.out.println(fibDp(n,dp));
	}
}
*/
/*
package DP;
import java.util.*;
public class fibinocciRecrusion{
	public static int fibTab(int n) {
		int[] dp = new int[n+1];
		
		dp[0] = 0;
		if(n>=1) {
			dp[1] = 1;
		}
		for(int i=2 ; i<=n ; i++) {
			dp[i] = dp[i-1] + dp[i-2];
		}
		return dp[n];
	}
	public static void main(String[] args) {
		System.out.println(fibTab(5));
	}
}
*/
package DP;
import java.util.*;
public class fibinocciRecrusion{
	public static int fibSpace(int n) {
		int prev2 = 0;
		int prev1 = 1;
	
	for(int i=2 ; i<=n ; i++) {
		int current = prev1 + prev2;
		prev2 = prev1;
		prev1 = current;
	}
	
	return prev1;
	}
	public static void main(String[] args) {
		System.out.println(fibSpace(5));
	}
	
}f
