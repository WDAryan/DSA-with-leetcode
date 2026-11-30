class Solution {
    public int lengthOfLastWord(String s) {

        int size = s.length() - 1;
        char a = s.charAt(size);
        int count = 0;

        while (a == ' ') {
            size--;
            a = s.charAt(size);
        }

        while (a != ' ') {
            count++;
            size--;

            if (size < 0) {
                break;
            }

            a = s.charAt(size);
        }

        return count;
    }
}