package day5;

public class LongestIncreasingSequence {
    public int LengthofLIS(int[] nums){
        int n=nums.length;
        int[] dp=new int[n];
        for(int i=0;i<n;i++) dp[i]=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    dp[i]=Math.max(dp[i],1+dp[j]);
                }
            }
        }
        int maxLength = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            maxLength = Math.max(maxLength, dp[i]);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        LongestIncreasingSequence solution = new LongestIncreasingSequence();
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        int result = solution.LengthofLIS(nums);
        System.out.println("Length of longest increasing subsequence: " + result);
    }
}
