class Solution {
    public String reverseWords(String s) {
        StringBuffer sb = new StringBuffer();
        String[] arr = s.split("\\s+");
        for (int i = arr.length - 1; i >= 0; i--) {
            sb = sb.append(arr[i] + " ");
        }
        return sb.toString().strip();
    }
}
