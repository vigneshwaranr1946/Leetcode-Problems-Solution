class Solution {
    public char findTheDifference(String s, String t) {
        char result = ' ';
        int freq[] = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch]++;
        }
        for (int j = 0; j < t.length(); j++) {
            char ch = t.charAt(j);
            freq[ch]--;
        }
        for (int k = 0; k < freq.length; k++) {
            if (freq[k] < 0) {
                result = (char) k;
            }
        }
        return result;
    }
}
