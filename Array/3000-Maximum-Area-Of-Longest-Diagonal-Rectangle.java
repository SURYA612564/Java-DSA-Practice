// Problem Number: 3000
// Problem Name: Maximum Area Of Longest Diagonal Rectangle
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/
// Time Complexity: O(n)
// Space Complexity: O(n²)

class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
    double max=Double.MIN_VALUE;
    int area=0;
    for(int[]rect : dimensions)
    {
        int l=rect[0];
        int b=rect[1];
        double diagonal=Math.sqrt(l*l + b*b);
        if(max<diagonal)
        {
            max=diagonal;
            area=l*b;
        }
        else if(diagonal==max && l*b>area)
        {
            area=l*b;
        }
    }
    return area;
    }
}