// Problem Number: 4061
// Problem Name: Minimum Queen Moves to Reach Target
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/minimum-queen-moves-to-reach-target/
// Time Complexity: O(1)
// Space Complexity: O(1)

class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        if(Arrays.equals(source,target))return 0;
        
        if(Math.abs(source[0]-target[0])==Math.abs(source[1]-target[1]) ||
        (source[0]==target[0] || source[1]==target[1]))return 1;
        return 2;
    }
}