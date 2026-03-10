package day1;

public class SpaceEfficient {

    static int fibSE(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        int a=0,b=1,c=0;
        for(int i=2;i<=n;i++){
            c=a+b;
            a=b;
            b=c;
        }
        return c;
    }
     

    public static void main(String[] args) {
        
        int b=fibSE(7);
        int c=fibSE(9);
       System.out.println(c);
        System.out.println(b);
    
}
}
