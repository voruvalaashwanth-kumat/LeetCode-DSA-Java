class Solution {
    public String minimizeResult(String expression) {

        int plus = expression.indexOf('+');

        int minValue = Integer.MAX_VALUE;
        String answer = "";

        for (int i = 0; i < plus; i++) {

            for (int j = plus + 2; j <= expression.length(); j++) {

                String left = expression.substring(i, plus);
                String right = expression.substring(plus + 1, j);

                String prefix = expression.substring(0, i);
                String suffix = expression.substring(j);

                int leftNum = Integer.parseInt(left);
                int rightNum = Integer.parseInt(right);

                int prefixNum = prefix.isEmpty()
                        ? 1 : Integer.parseInt(prefix);

                int suffixNum = suffix.isEmpty()
                        ? 1 : Integer.parseInt(suffix);

                int value = prefixNum * (leftNum + rightNum) * suffixNum;

                if (value < minValue) {

                    minValue = value;

                    answer = prefix + "(" + left + "+" + right + ")" + suffix;
                }
            }
        }

        return answer;
    }
}