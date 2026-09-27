class Solution {

    public int myAtoi(String s) {

        // Remove leading whitespace.
        s = s.trim();

        int n = s.length();

        // If the string contains only whitespace, return 0.
        if (n == 0) return 0;

        // Stores the number while we are constructing it.
        // We keep it positive initially, even for negative numbers.
        int result = 0;

        // Pointer used to traverse the string.
        int i = 0;

        // Keeps track of whether the final number should be negative.
        boolean isNegative = false;

        /*
         * Check whether the first non-whitespace character
         * is a sign.
         *
         * '+' -> positive number
         * '-' -> negative number
         */
        if (s.charAt(i) == '-' || s.charAt(i) == '+') {

            // true only when the sign is '-'.
            isNegative = s.charAt(i) == '-';

            // Move past the sign.
            i++;
        }

        /*
         * Process digits until:
         * 1. We reach the end of the string, or
         * 2. We encounter a non-digit character.
         */
        while (i < n) {

            /*
             * Convert the current character into its numeric value.
             *
             * Example:
             * '5' - '0' = 5
             * '8' - '0' = 8
             */
            int val = s.charAt(i) - '0';

            /*
             * If the character is not a digit, stop processing.
             *
             * Example:
             * "123abc" -> process 123 and stop at 'a'.
             */
            if (val < 0 || val > 9) {
                break;
            }

            /*
             * Check for integer overflow BEFORE doing:
             *
             * result = result * 10 + val
             *
             * We check whether result*10 + val would exceed
             * Integer.MAX_VALUE.
             *
             * Rearranging:
             *
             * result * 10 + val > MAX
             *
             * result > (MAX - val) / 10
             *
             * If overflow would occur, return the appropriate
             * boundary value.
             */
            if (result > (Integer.MAX_VALUE - val) / 10) {

                // Negative numbers can go down to Integer.MIN_VALUE.
                // Positive numbers can go up to Integer.MAX_VALUE.
                return isNegative
                        ? Integer.MIN_VALUE
                        : Integer.MAX_VALUE;
            }

            // Append the current digit to the number.
            //
            // Example:
            // result = 12, val = 3
            // result = 12 * 10 + 3
            //        = 123
            result = result * 10 + val;

            // Move to the next character.
            i++;
        }

        /*
         * Apply the sign at the end.
         *
         * Example:
         * "123"  -> 123
         * "-123" -> -123
         */
        return isNegative ? -result : result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna