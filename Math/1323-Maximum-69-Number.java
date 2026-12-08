// Problem Number: 1323
// Problem Name: Maximum 69 Number
// Difficulty: Easy
// Topic: Math
// Problem Link: https://leetcode.com/problems/maximum-69-number/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int maximum69Number (int num) {
        String str=Integer.toString(num);
        String ans="";
        boolean flag=false;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='6' && flag==false)
            {
                ans+='9';
                flag=true;
            }
            else
            {
                ans+=str.charAt(i);
            }
        }
        return Integer.parseInt(ans);
    }
}