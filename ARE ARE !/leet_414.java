import java.util.*;
public class leet_414 {
    public static void main(String[] args) {
     int[] nums1={1,2,2,3,3,4}   ;
     System.out.println(thirdMax(nums1));
    }
    static int thirdMax(int[] nums) {
        Arrays.sort(nums);
        List<Integer> ans=new ArrayList<>();
        // int cnt=0;
        for(int s=0;s<nums.length;s++){
            if(s<nums.length-1 && nums[s]==nums[s+1]){continue;}
            else{ans.add(nums[s]);}
        }
        if(ans.size()>=3){return ans.get(ans.size()-3);}
        else{return ans.get(ans.size()-1);}
    }
}

// 414. Third Maximum Number
// Return the third distinct maximum number in this array. If the third maximum does not exist, return the maximum number.

// Example 1:
// Input: nums = [3,2,1]
// Output: 1
// Explanation:
// The first distinct maximum is 3.
// The second distinct maximum is 2.
// The third distinct maximum is 1.

// Example 2:
// Input: nums = [1,2]
// Output: 2
// Explanation:
// The first distinct maximum is 2.
// The second distinct maximum is 1.
// The third distinct maximum does not exist, so the maximum (2) is returned instead.

// Example 3:
// Input: nums = [2,2,3,1]
// Output: 1
// Explanation:
// The first distinct maximum is 3.
// The second distinct maximum is 2 (both 2's are counted together since they have the same value).
// The third distinct maximum is 1.

// Constraints:
// 1 <= nums.length <= 104
// -231 <= nums[i] <= 231 - 1