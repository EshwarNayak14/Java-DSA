/*
 * LeetCode 217 - Contains Duplicate
 *
 * Pattern: Hashing (HashSet)
 *
 * Method Used: Optimized - Store array elements in a HashSet.
 *              If add() returns false, a duplicate exists.
 *              Return true immediately.
 *
 * TC: O(n) = O(n) [Average Case]
 * SC: O(n)
 */

import java.util.HashSet;

class LC217_ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++) {
            if(!set.add(nums[i])) {
                return true;
            }
        }

        return false;
    }
}