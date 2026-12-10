//fibonacci 
public class leet_509 {
    public static void main(String[] args) {
        int number=23;
        System.out.println(fib(number));
        
    }
    static int fib(int n) {
            if(n==0) return 0;
            if(n==1) return 1;
            int a=0;
            int b=1;
            for(int i=2;i<=n;i++){
            int c=a+b;
                a=b;
                b=c;
            }
            return b;
    }
 }
