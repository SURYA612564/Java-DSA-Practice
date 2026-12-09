// Problem Number: 2639
// Problem Name: Find The Width Of Columns Of A Grid
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/find-the-width-of-columns-of-a-grid/
// Time Complexity: O(n²)
// Space Complexity: O(n²)

class Solution {
    public int[] findColumnWidth(int[][] grid) {
        int arr[]=new int[grid[0].length];
        int k=0;
         for(int i=0;i<grid[0].length;i++)
         {
            int max=Integer.MIN_VALUE;
            for(int j=0;j<grid.length;j++)
            {
                int length=String.valueOf(grid[j][i]).length();
                max=Math.max(max,length);
            }
            arr[k]=max;
            k++;
         }
        return arr;
    }
}