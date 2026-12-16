class Solution {
    public int lengthOfLastWord(String s) {
        s = s.strip();
        String[] str = s.split(" ");
        int c = str.length - 1;
        int length = str[c].length();
        return length;

    }
}
