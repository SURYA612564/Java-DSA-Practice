// Problem Number: 1967
// Problem Name: Number Of Strings That Appear As Substrings In Word
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int c=0;
        for(int i=0;i<patterns.length;i++)
        {
            if(word.contains(patterns[i]))c++;
        }
        return c;
    }
}