// Problem Number: 2149
// Problem Name: Rearrange Array Elements By Sign
// Difficulty: Medium
// Topic: Array
// Problem Link: https://leetcode.com/problems/rearrange-array-elements-by-sign/
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int ans[]=new int[nums.length];
        int k=1,y=0;
        for(int x : nums)
        {
            if(x>0)
            {
                ans[y]=x;
                y+=2;
            }
            else
            {
                ans[k]=x;
                k+=2;
            }
        }
        return ans;

    }
}