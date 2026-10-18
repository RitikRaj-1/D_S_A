
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;

        // Initially, select all k cards from the left side.
        // IntStream.range(0, k) generates indices from 0 to k - 1.
        // map() converts each index into its corresponding card value,
        // and sum() calculates the total score of these k cards.
        int leftSum = IntStream.range(0, k)
                               .map(i -> cardPoints[i])
                               .sum();

        // Initially, no cards are selected from the right side.
        int rightSum = 0;

        // The initial selection (all k cards from the left) is one
        // possible combination, so use its score as the initial maximum.
        int maxSum = leftSum;

        // Start from the last index of the array to select cards
        // from the right end, moving towards the beginning.
        int rightInd = n - 1;

        // Gradually replace cards selected from the left with cards
        // selected from the right.
        // Each iteration removes one left card and adds one right card.
        // This checks every possible combination of taking k cards
        // from the two ends.
        for (int i = k - 1; i >= 0; i--) {

            // Remove the current rightmost card from our left selection.
            // This reduces the number of cards selected from the left by one.
            leftSum -= cardPoints[i];

            // Add the next available card from the right end.
            // This increases the number of cards selected from the right by one.
            rightSum += cardPoints[rightInd];

            // Move leftwards to the next card at the right end,
            // ready for the next iteration.
            rightInd--;

            // Calculate the score for this combination:
            // cards taken from the left + cards taken from the right.
            // Keep the maximum score found across all combinations.
            maxSum = Math.max(maxSum, leftSum + rightSum);
        }

        // Return the highest score obtainable by selecting exactly k cards.
        return maxSum;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna