import java.util.*;
public class leet_46 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        System.out.println(permute(arr));
    }
    static  List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int i = 0; i < nums.length; i++) {
            List<List<Integer>> temp = new ArrayList<>();
            for (List<Integer> arr : result) {
                for (int j = 0; j <= arr.size(); j++) {
                    List<Integer> newArr = new ArrayList<>(arr);
                    newArr.add(j, nums[i]);
                    temp.add(newArr);}
            }
            result = temp;}
        return result;}
}
// 46. Permutation
// Given an array nums of distinct integers, return all the possible permutations. You can return the answer in any order.

// Example 1:
// Input: nums = [1,2,3]
// Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]

// Example 2:
// Input: nums = [0,1]
// Output: [[0,1],[1,0]]

// Example 3:
// Input: nums = [1]
// Output: [[1]]
 
// Constraints:
// 1 <= nums.length <= 6
// -10 <= nums[i] <= 10
// All the integers of nums are unique.