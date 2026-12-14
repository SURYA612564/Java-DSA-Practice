// Problem Number: 2515
// Problem Name: Shortest Distance To Target String In A Circular Array
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int closestTarget(String[] words, String target, int startIndex) {
        int min=Integer.MAX_VALUE;
        int n=words.length;
        for(int i=0;i<n;i++)
        {
            if(words[i].equals(target))
            {
            int index1=(i - startIndex + n)%n;
            int index2=(startIndex - i + n)%n;
            min= Math.min(min,Math.min(index2,index1));
            }
        }
        return min!=Integer.MAX_VALUE ? min : -1;
    }
}