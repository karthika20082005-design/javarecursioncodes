public class fibonacci {
    static int fibo(int n)
    {
        if(n==0)return 0;
        if(n==1)return 1;
        return fibo(n-1)+fibo(n-2);
    }
     public static void main(String[] args)
    {
        int n=7;
        for(int i=1;i<n;i++)
        {
            int ans=fibo(i);
            System.out.println(ans);
        }
    }
}
