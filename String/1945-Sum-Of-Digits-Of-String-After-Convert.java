// Problem Number: 1945
// Problem Name: Sum of Digits of String After Convert
// Difficulty: Easy
// Topic: String
// Problem Link: https://leetcode.com/problems/sum-of-digits-of-string-after-convert/
// Time Complexity: O(n³)
// Space Complexity: O(1)

class Solution {
    public int getLucky(String s, int k) {
        String str="";
        int x=1;
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            str+=s.charAt(i)-96;
        }
        while(k>0)
        {
           sum=0;
           for(int i=0;i<str.length();i++)
           {
            sum+=str.charAt(i)-'0';
           }
           str=String.valueOf(sum);
           k--;
        }
        return Integer.parseInt(str);
    }
}