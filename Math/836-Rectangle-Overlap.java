// Problem Number: 836
// Problem Name: Rectangle Overlap
// Difficulty: Easy
// Topic: Math
// Problem Link: https://leetcode.com/problems/rectangle-overlap/
// Time Complexity: O(1)
// Space Complexity: O(1)

class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        return rec1[0] < rec2[2] && rec1[2] > rec2[0] && 
        rec1[1] < rec2[3] && rec1[3] > rec2[1];
    }
}