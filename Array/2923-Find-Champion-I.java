// Problem Number: 2923
// Problem Name: Find Champion I
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/find-champion-i/
// Time Complexity: O(n²)
// Space Complexity: O(n²)

class Solution {
    public int findChampion(int[][] grid) {
        int champion=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<grid.length;i++)
        {
            int c=0;
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==1)c++;
                if(max<c)
                {
                 max=c;
                 champion=i;
                }
            }
        }
        return champion;
    }
}