public class powerrev {
    static int reverse(int n,int rev)
    {
        if(n==0)
        {
            return rev;
        }
        return reverse(n/10,rev*10+(n%10));
    }
    static int power(int base,int exp)
    {
        if(exp==0)
        {
            return 1;
        }
        return base*power(base,exp-1);
    }
     public static void main(String[] args)
    {
        int n=10;
        int rev=reverse(n,0);
        int ans=power(n,rev);
        System.out.println(ans);
    }
}
