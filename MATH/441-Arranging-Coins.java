// Problem Number: 441
// Problem Name: Arranging Coins
// Difficulty: Easy
// Topic: Math
// Problem Link: https://leetcode.com/problems/arranging-coins/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int arrangeCoins(int n) {
        int ans=n;
        if(n==1)return 1;
        for(int i=1;i<=n;i++)
        {
            ans=ans-i;
            if(ans<=-1)return i-1;
        }
         return -1;
    }
}