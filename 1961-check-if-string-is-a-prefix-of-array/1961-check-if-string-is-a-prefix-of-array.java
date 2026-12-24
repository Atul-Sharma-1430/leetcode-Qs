class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder word = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            word.append(words[i]);

            if (word.toString().equals(s)) {
                return true;
            }

            if (word.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}