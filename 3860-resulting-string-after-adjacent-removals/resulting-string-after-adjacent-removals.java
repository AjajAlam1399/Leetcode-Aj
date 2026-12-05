class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length(), i = 0;

        while (i < n) {
            int diff = sb.length() > 0 ? Math.abs((sb.charAt(sb.length() - 1) - 'a') - (s.charAt(i) - 'a')) : 0;
            if ( diff==1 || diff == 25) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(s.charAt(i));
            }
            i++;
        }

        return sb.toString();
    }
}