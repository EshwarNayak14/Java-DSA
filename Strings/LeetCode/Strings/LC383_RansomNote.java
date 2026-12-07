
/*
 * LeetCode 383 - Ransom Note
 *
 * QUESTION:
 * Given two strings ransomNote and magazine, return true if
 * ransomNote can be constructed using the characters from magazine.
 *
 * Each character in magazine can be used only once.
 *
 * Example 1:
 * Input: ransomNote = "a", magazine = "b"
 * Output: false
 *
 * Example 2:
 * Input: ransomNote = "aa", magazine = "ab"
 * Output: false
 *
 * Example 3:
 * Input: ransomNote = "aa", magazine = "aab"
 * Output: true
 *
 * PATTERN: Hashing (HashMap - Frequency Counting)
 *
 * METHOD USED:
 * Optimized - Count magazine characters using HashMap and
 * decrease their frequencies while traversing ransomNote.
 *
 * TC: O(M + R) average
 *     M = magazine.length()
 *     R = ransomNote.length()
 *
 * SC: O(K)
 *     K = number of distinct characters in magazine.
 *
 * -------------------------------------------------------
 * APPROACH:
 * 1. Create a HashMap to store character frequencies.
 * 2. Traverse magazine and count each character.
 * 3. Traverse ransomNote and check character availability.
 * 4. If a character is unavailable, return false.
 * 5. Otherwise, decrease its frequency by one.
 * 6. If all characters are available, return true.
 *
 * -------------------------------------------------------
 * DRY RUN:
 *
 * Input:
 * ransomNote = "aa"
 * magazine   = "aab"
 *
 * Step 1: Count magazine characters.
 *
 * HashMap:
 * a = 2
 * b = 1
 *
 * Step 2: Traverse ransomNote.
 *
 * First 'a':
 * Available frequency = 2
 * Decrease frequency = 2 - 1 = 1
 *
 * Second 'a':
 * Available frequency = 1
 * Decrease frequency = 1 - 1 = 0
 *
 * All characters are available.
 *
 * Output: true
 *
 * -------------------------------------------------------
 * JAVA SOLUTION:
 */

import java.util.HashMap;

class LC383_RansomNote {

    public boolean canConstruct(String ransomNote, String magazine) {

        // Step 1: Create a HashMap
        HashMap<Character, Integer> map = new HashMap<>();

        // Step 2: Count character frequencies in magazine
        for (char ch : magazine.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 3: Check characters in ransomNote
        for (char ch : ransomNote.toCharArray()) {

            // If character is unavailable, return false
            if (map.getOrDefault(ch, 0) == 0) {
                return false;
            }

            // Decrease frequency after using the character
            map.put(ch, map.get(ch) - 1);
        }

        // Step 4: All characters are available
        return true;
    }
}
