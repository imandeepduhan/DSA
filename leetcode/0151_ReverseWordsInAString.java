/*
Problem Name : 151. Reverse Words in a String
Problem Link : https://leetcode.com/problems/reverse-words-in-a-string/description/

My Approach : First, I use trim() to remove spaces from the beginning and end of the string.
Then, I use split("\s+") to separate the words into a String array.I create a StringBuilder
and append all words in reverse order with a single space between them.
Finally, I return the string.

*/

class Solution {
    public String reverseWords(String s) {
        String[] arr = s.trim().split("\\s+");

        StringBuilder str = new StringBuilder();

        for(int i = arr.length - 1; i >= 0; i--) {
            str.append(arr[i]);
            if(i != 0) {
                str.append(" ");
            }
        }

        return str.toString();

    }
}
