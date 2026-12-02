// Problem Number: 139
// Problem Name: Word Break
// Difficulty: Medium
// Topic: Array
// Problem Link: https://leetcode.com/problems/word-break/
// Time Complexity: O(n²)
// Space Complexity: O(n)

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean dp[]=new boolean[s.length()];
        for(int i=0;i<s.length();i++)
        {
            for(int j=0;j<=i;j++)
            {
                String sub=s.substring(j,i+1);
                if(wordDict.contains(sub) && (j==0 || dp[j-1]))
                {
                    dp[i]=true;
                    break;
                }
            }
        }
        return dp[s.length()-1];
    }
}