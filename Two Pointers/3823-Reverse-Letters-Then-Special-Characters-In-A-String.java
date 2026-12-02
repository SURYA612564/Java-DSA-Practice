// Problem Number: 3823
// Problem Name: Reverse Letters Then Special Characters in a String
// Difficulty: Easy
// Topic: Two Pointers
// Problem Link: https://leetcode.com/problems/reverse-letters-then-special-characters-in-a-string/
// Time Complexity: O(n²)
// Space Complexity: O(1)

class Solution {
    public String reverseByType(String s) {
       Stack<Character>letter=new Stack<>();
       Stack<Character>special=new Stack<>();

       for(char ch : s.toCharArray())
       {
        if(Character.isLetter(ch))
        {
            letter.push(ch);
        }
        else
        {
            special.push(ch);
        }
       }
       String ans="";
       for(char ch : s.toCharArray())
       {
        if(Character.isLetter(ch))
        {
            ans+=letter.pop();
        }
        else
        {
            ans+=special.pop();
        }
       }
       return ans;
    }
}