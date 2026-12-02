
/*
 * LeetCode 349 - Intersection of Two Arrays
 *
 * Pattern: Hashing (HashSet)
 *
 * Method Used: Optimized - Store elements of nums1 in a
 * HashSet. Traverse nums2 and check for common elements
 * using contains(). Store unique common elements in
 * another HashSet and convert it into an integer array.
 *
 * TC: O(n + m) [Average Case]
 * SC: O(n + k)
 * n = nums1.length, m = nums2.length,
 * k = number of unique common elements
 */

import java.util.HashSet;

class LC349_IntersectionOfTwoArrays {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);
        }

        for (int j = 0; j < nums2.length; j++) {
            if (set.contains(nums2[j])) {
                result.add(nums2[j]);
            }
        }

        int[] answer = new int[result.size()];
        int index = 0;

        for (int num : result) {
            answer[index] = num;
            index++;
        }

        return answer;
    }
}
