// Problem Number: 3120
// Problem Name: Count the Number of Special Characters I
// Difficulty: Easy
// Topic: Hash Table
// Problem Link: https://leetcode.com/problems/count-the-number-of-special-characters-i/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int numberOfSpecialChars(String word) {
       int c=0;
       for(char ch='a';ch<='z';ch++)
       {
         char letter=(char)(ch-32);
         if(word.contains(String.valueOf(ch)) && word.contains(String.valueOf(letter)))c++;
       }
       return c;
    }
}