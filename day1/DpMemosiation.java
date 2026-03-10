package day1;
import java.util.Arrays;
public class DpMemosiation{
   static int[] dp;
    static int fibR(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        if(dp[n]!=-1)
            return dp[n];
        dp[n]= fibR(n-1)+fibR(n-2);
        return dp[n];
       
    }
     
    static int tribR(int n){
        if(n==0)
            return 0;
        if(n==1||n==2)
            return 1;
        if(dp[n]!=-1)
            return dp[n];
        dp[n]=tribR(n-1)+tribR(n-2)+tribR(n-3);
        return dp[n];
    }
    public static void main(String[] args) {
        dp=new int[8];
        Arrays.fill(dp,-1);
        int b=fibR(7);
        int c=tribR(7);
      
        System.out.println(b);
        System.out.println(c);
;
    }
}

    

