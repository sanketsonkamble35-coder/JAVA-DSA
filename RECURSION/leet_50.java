import java.util.*;
public class leet_50 {
    
public static void main(String[] args) {
    int number=2;
    double val=1.2;
    System.out.println(myPow(val, number));
}
    static double myPow(double x, int n) {
        double result=Math.pow(x,n);
        return result;
        // System.out.println(result);
    }
}



// 50. Pow(x, n)
// Implement pow(x, n), which calculates x raised to the power n (i.e., xn).

// Example 1:
// Input: x = 2.00000, n = 10
// Output: 1024.00000

// Example 2:
// Input: x = 2.10000, n = 3
// Output: 9.26100

// Example 3:
// Input: x = 2.00000, n = -2
// Output: 0.25000
// Explanation: 2-2 = 1/22 = 1/4 = 0.25