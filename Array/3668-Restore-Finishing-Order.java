// Problem Number: 3668
// Problem Name: Restore Finishing Order
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/restore-finishing-order/
// Time Complexity: O(n²)
// Space Complexity: O(n)

class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int ans[]=new int[friends.length];
        int k=0;
        for(int i=0;i<order.length;i++)
        {
            for(int j=0;j<friends.length;j++)
            {
                if(order[i]==friends[j])
                {
                    ans[k]=order[i];
                    k++;
                }
            }
        }
        return ans;
    }
}