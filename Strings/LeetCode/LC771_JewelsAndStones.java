/*
 * LeetCode 771 - Jewels and Stones
 *
 * Pattern: Hashing (HashSet)
 *
 * Method Used: Optimized - Store all jewel characters in a
 * HashSet and traverse stones using contains() to count
 * matching characters.
 *
 * TC: O(J + S) = O(n + m) [Average Case]
 * SC: O(J) = O(n)
 */

import java.util.HashSet;

class LC771_JewelsAndStones{
    public int numJewelsInStones(String jewels, String stones) {

        int result = 0;
        HashSet<Character> set = new HashSet<>();

        for(int i = 0; i < jewels.length(); i++) {
            set.add(jewels.charAt(i));
        }

        for(int j = 0; j < stones.length(); j++) {
            if(set.contains(stones.charAt(j))) {
                result++;
            }
        }

        return result;
    }
}