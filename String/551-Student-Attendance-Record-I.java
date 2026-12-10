// Problem Number: 551
// Problem Name: Student Attendance Record I
// Difficulty: Easy
// Topic: String
// Problem Link: https://leetcode.com/problems/student-attendance-record-i/
// Time Complexity: O(n²)
// Space Complexity: O(1)

class Solution {
    public boolean checkRecord(String s) {
        int c=0;
        for(int i=0;i<s.length();i++)
        {
           if(s.charAt(i)=='A')c++; 
        }
        if(c>=2)return false;
        int max=Integer.MIN_VALUE;
        int late=0;
        for(int i=0;i<s.length()-1;i++)
        {
            if(s.charAt(i)=='L' && s.charAt(i+1)=='L')late++;
            else late =0;
            max=Math.max(max,late);
        }
        return (c<2 && max<2);
    }
}