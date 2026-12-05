// Problem Number: 4034
// Problem Name: Minimum Bishop Moves to Reach Target
// Difficulty: Medium
// Topic: Array
// Problem Link: https://leetcode.com/problems/minimum-bishop-moves-to-reach-target/
// Time Complexity: O(1)
// Space Complexity: O(1)

class Solution {
    public int minBishopMoves(int[] source, int[] target) {
        if(Arrays.equals(source,target))return 0;
        if((source[0]+source[1])%2 != (target[0]+target[1])%2)return -1;
        if(Math.abs(source[0]-target[0])== Math.abs(source[1]-target[1]))return 1;
        return 2;
    }
}