class Solution {
    public boolean isNumber(String s) {

        boolean digitSeen = false;
        boolean dotSeen = false;
        boolean eSeen = false;
        boolean digitAfterE = true;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Case 1: Digit
            if (ch >= '0' && ch <= '9') {

                digitSeen = true;

                if (eSeen) {
                    digitAfterE = true;
                }
            }

            // Case 2: Decimal point
            else if (ch == '.') {

                if (dotSeen || eSeen) {
                    return false;
                }

                dotSeen = true;
            }

            // Case 3: Exponent
            else if (ch == 'e' || ch == 'E') {

                if (eSeen || !digitSeen) {
                    return false;
                }

                eSeen = true;
                digitAfterE = false;
            }

            // Case 4: Plus or minus
            else if (ch == '+' || ch == '-') {

                if (i != 0 && s.charAt(i - 1) != 'e'
                        && s.charAt(i - 1) != 'E') {
                    return false;
                }
            }

            // Case 5: Invalid character
            else {
                return false;
            }
        }

        return digitSeen && digitAfterE;
    }
}