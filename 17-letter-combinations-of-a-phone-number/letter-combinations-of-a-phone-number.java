import java.util.*;

class Solution {

    String[] mapping = {
        "", "", "abc", "def",
        "ghi", "jkl", "mno",
        "pqrs", "tuv", "wxyz"
    };

    List<String> result = new ArrayList<>();

    public List<String> letterCombinations(String digits) {

        if (digits.length() == 0) {
            return result;
        }

        backtrack(digits, 0, new StringBuilder());

        return result;
    }

    void backtrack(String digits, int index, StringBuilder current) {

        // All digits processed
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Get letters for current digit
        int digit = digits.charAt(index) - '0';

        String letters = mapping[digit];

        for (int i = 0; i < letters.length(); i++) {

            // Choose a letter
            current.append(letters.charAt(i));

            // Move to next digit
            backtrack(digits, index + 1, current);

            // Backtrack: remove last letter
            current.deleteCharAt(current.length() - 1);
        }
    }
}