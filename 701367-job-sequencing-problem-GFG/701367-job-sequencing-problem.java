class Solution {
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {

        int n = deadline.length;
        Job[] jobs = new Job[n];
        int maxdeadline = -1;

        for (int i = 0; i < n; i++) {
            Job job = new Job(deadline[i], profit[i]);
            jobs[i] = job;
            maxdeadline = Math.max(maxdeadline, deadline[i]);
        }

        // Highest profit first
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        boolean[] slots = new boolean[maxdeadline + 1];

        int todo = 0;
        int total = 0;

        for (Job job : jobs) {
            for (int j = job.deadline; j > 0; j--) {
                if (!slots[j]) {
                    slots[j] = true;
                    todo++;
                    total += job.profit;
                    break;
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(todo);
        ans.add(total);

        return ans;
    }
}

class Job {
    int deadline;
    int profit;

    public Job(int deadline, int profit) {
        this.deadline = deadline;
        this.profit = profit;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna