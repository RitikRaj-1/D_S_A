class Solution {
    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
        // code here
        int n = s.length;
        Meeting[] meetings = new Meeting[n];
        for (int i=0; i<n; i++) {
            meetings[i] = new Meeting(
                s[i], f[i], i+1);
        }
        Arrays.sort(meetings, (a,b) -> a.end - b.end);
        ArrayList<Integer> order = new ArrayList<>();
        order.add(meetings[0].position);
        int freeTime = meetings[0].end;
        for (int i=1; i<n; i++) {
            if (meetings[i].start > freeTime) {
                order.add(meetings[i].position);
                freeTime = meetings[i].end;
            }
        }
        Collections.sort(order);
        return order;
    }
}
class Meeting {
    int start;
    int end;
    int position;

    Meeting(int start, int end, int position) {
        this.start = start;
        this.end = end;
        this.position = position;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna