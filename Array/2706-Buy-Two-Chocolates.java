// Problem Number: 2706
// Problem Name: Buy Two Chocolates
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/buy-two-chocolates/
// Time Complexity: O(n log n)
// Space Complexity: O(1)

class Solution {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int sum=prices[0]+prices[1];
        if(money-sum>=0)return Math.abs(sum-money);
        return money;
    }
}