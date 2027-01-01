import java.util.*;
public class leet_350 {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int[] b={2,3};
        System.out.println(Arrays.toString(intersect(a, b)));
    }
    static int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> ans=new ArrayList<>();
        for(int s=0;s<nums1.length;s++){
            for(int k=0;k<nums2.length;k++){
                if(nums1[s]==nums2[k]){
                    ans.add(nums1[s]);
                    nums2[k] = -1;
                    break;
                }
            }
        }
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {result[i] = ans.get(i);}
    return result;
    }
}

// 350. Intersection of Two Arrays II
// Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must appear as many times as it shows in both arrays and you may return the result in any order.

// Example 1:
// Input: nums1 = [1,2,2,1], nums2 = [2,2]
// Output: [2,2]

// Example 2:
// Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
// Output: [4,9]
// Explanation: [9,4] is also accepted.
 
// Constraints:
// 1 <= nums1.length, nums2.length <= 1000
// 0 <= nums1[i], nums2[i] <= 1000