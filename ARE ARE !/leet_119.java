import java.util.*;
public class leet_119 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row index: ");
        int rowIndex = sc.nextInt();
        System.out.println(getRow(rowIndex));
        sc.close();
    }
    static List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        for (int s = 1; s <= rowIndex; s++) {
            for (int k = ans.size() - 1; k > 0; k--) {ans.set(k, ans.get(k) + ans.get(k - 1));}
            ans.add(1);
        }
        return ans;
    }
}


// 119. Pascal's Triangle II
// Given an integer rowIndex, return the rowIndexth (0-indexed) row of the Pascal's triangle.
// In Pascal's triangle, each number is the sum of the two numbers directly above it as shown:

// Example 1:
// Input: rowIndex = 3
// Output: [1,3,3,1]

// Example 2:
// Input: rowIndex = 0
// Output: [1]

// Example 3:
// Input: rowIndex = 1
// Output: [1,1]
 
// Constraints
// 0 <= rowIndex <= 33