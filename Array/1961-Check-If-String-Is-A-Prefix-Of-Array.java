// Problem Number: 1961
// Problem Name: Check If String Is A Prefix Of Array
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++)
        {
            ans+=words[i];
            if(ans.equals(s))return true;
        }
        return false;
    }
}