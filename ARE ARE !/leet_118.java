// import java.util.ArrayList;
// import java.util.List;

// public class leet_118 {
//     public static void main(String[] args) {
//     }
//     public List<List<Integer>> generate(int numRows) {
//         List<List<Integer>> ans=new  ArrayList<>();
//         for(int s=0; s<numRows;s++){
//             List<Integer> rows=new ArrayList<>();
//             for(int k=0;k<=s;k++){
//                 if(k==0 || k==s){rows.add(1);}
//                 else{rows.add(ans.get(s-1).get(k-1)+ans.get(s-1).get(k));}
//             }
//             ans.add(rows);
//         }
//         return ans;
//     }
// }

import java.util.ArrayList;
import java.util.List;
public class leet_118 {
    public static void main(String[] args) {
        List<List<Integer>> result = generate(5);
        System.out.println(result);
    }
    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for (int s = 0; s < numRows; s++) {
            List<Integer> rows = new ArrayList<>();
            for (int k = 0; k <= s; k++) {
                if (k == 0 || k == s) {rows.add(1);}
                else{rows.add(ans.get(s-1).get(k-1) + ans.get(s-1).get(k));}
            }ans.add(rows);
        }return ans;
    }
}
