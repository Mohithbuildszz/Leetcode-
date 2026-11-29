class Solution {
    public boolean areNumbersAscending(String s) {
        String[] words = s.split(" ");
        int prev = 0;
        for (int i = 0; i < words.length; i++) {
            if (Character.isDigit(words[i].charAt(0))) {
                int curr = Integer.parseInt(words[i]);
                        if (curr <= prev) {
                        return false;
                    }
                    prev = curr;

            }
        }

        return true;
    }
}