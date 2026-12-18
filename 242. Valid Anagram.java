class Solution {
    public boolean isAnagram(String s, String t) {
        int freq[] = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch]++;
        }
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            freq[ch]--;
        }
        int len1 = s.length();
        int len2 = t.length();
        int max = Math.max(len1, len2);
        for (int i = 0; i < max; i++) {
            char ch = ' ';
            if (len1 > len2) {
                ch = s.charAt(i);
            } else {
                ch = t.charAt(i);
            }
            if (freq[ch] != 0) {
                return false;
            }
        }
        return true;

    }
}
