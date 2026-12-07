
/*
 * LeetCode 242 - Valid Anagram
 *
 * QUESTION:
 * Given two strings s and t, return true if t is an anagram
 * of s, and false otherwise.
 *
 * An anagram contains exactly the same characters with
 * the same frequencies, but the order can be different.
 *
 * Example 1:
 * Input: s = "anagram", t = "nagaram"
 * Output: true
 *
 * Example 2:
 * Input: s = "rat", t = "car"
 * Output: false
 *
 * Example 3:
 * Input: s = "aabb", t = "abbb"
 * Output: false
 *
 * -------------------------------------------------------
 * PATTERN:
 * Hashing (HashMap - Frequency Counting)
 *
 * METHOD USED:
 * Optimized - Count character frequencies in string s
 * using HashMap, then decrease frequencies while
 * traversing string t.
 *
 * -------------------------------------------------------
 * APPROACH:
 * 1. Check whether both string lengths are equal.
 * 2. Create a HashMap to store character frequencies.
 * 3. Traverse string s and count each character.
 * 4. Traverse string t and check character availability.
 * 5. If frequency is zero, return false.
 * 6. Otherwise, decrease the frequency by one.
 * 7. If all characters match, return true.
 *
 * -------------------------------------------------------
 * DRY RUN:
 *
 * Input:
 * s = "anagram"
 * t = "nagaram"
 *
 * Step 1: Count characters in s.
 *
 * HashMap:
 * a = 3
 * n = 1
 * g = 1
 * r = 1
 * m = 1
 *
 * Step 2: Traverse t = "nagaram".
 *
 * n: frequency 1 -> 0
 * a: frequency 3 -> 2
 * g: frequency 1 -> 0
 * a: frequency 2 -> 1
 * r: frequency 1 -> 0
 * a: frequency 1 -> 0
 * m: frequency 1 -> 0
 *
 * All characters matched successfully.
 *
 * Output: true
 *
 * -------------------------------------------------------
 * COMPLEXITY ANALYSIS:
 *
 * TC: O(N) average
 *     N = length of each string.
 *     We traverse both strings once.
 *
 * SC: O(K)
 *     K = number of distinct characters in string s.
 *     HashMap stores K character-frequency pairs.
 *
 * -------------------------------------------------------
 */

import java.util.HashMap;

class LC242_ValidAnagram {

    public boolean isAnagram(String s, String t) {

        // Step 1: Check whether both string lengths are equal
        if (s.length() != t.length()) {
            return false;
        }

        // Step 2: Create a HashMap
        HashMap<Character, Integer> map = new HashMap<>();

        // Step 3: Count character frequencies in string s
        for (var ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 4: Traverse string t
        for (var ch : t.toCharArray()) {

            // Check whether the character is available
            if (map.getOrDefault(ch, 0) == 0) {
                return false;
            }

            // Decrease frequency after using the character
            map.put(ch, map.get(ch) - 1);
        }

        // Step 5: All characters matched
        return true;
    }
}
