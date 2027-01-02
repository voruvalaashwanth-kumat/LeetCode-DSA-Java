import java.util.*;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> result = new ArrayList<>();

        int i = 0;
        int n = words.length;

        while (i < n) {

            // Step 1: Find maximum words that fit in this line
            int j = i;
            int totalLetters = 0;

            while (j < n &&
                   totalLetters + words[j].length() + (j - i) <= maxWidth) {

                totalLetters += words[j].length();
                j++;
            }

            int wordCount = j - i;
            int gaps = wordCount - 1;

            StringBuilder line = new StringBuilder();

            // Step 2: Last line or only one word
            if (j == n || gaps == 0) {

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {
                        line.append(" ");
                    }
                }

                // Add remaining spaces at the end
                while (line.length() < maxWidth) {
                    line.append(" ");
                }
            }

            // Step 3: Normal fully-justified line
            else {

                int totalSpaces = maxWidth - totalLetters;

                int spacesPerGap = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {

                        int spaces = spacesPerGap;

                        // Give extra spaces to left-side gaps
                        if (k - i < extraSpaces) {
                            spaces++;
                        }

                        for (int s = 0; s < spaces; s++) {
                            line.append(" ");
                        }
                    }
                }
            }

            result.add(line.toString());

            // Move to the next group of words
            i = j;
        }

        return result;
    }
}