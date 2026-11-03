class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair> q = new LinkedList<>();
        Set<String> set = new HashSet<>(wordList);
        if(!set.contains(endWord)) return 0;
        q.offer(new Pair(beginWord, 1));
        set.remove(beginWord);

        while(!q.isEmpty()) {
            Pair p = q.poll();
            String word = p.f;
            int steps = p.s;
            if(word.equals(endWord)) return steps;

            for(int i=0; i<word.length(); i++) {
                for(char j='a'; j<='z'; j++) {
                    char[] wordChars = word.toCharArray();
                    wordChars[i] = j;
                    String replacedWord = new String(wordChars);
                    if(set.contains(replacedWord)) {
                        set.remove(replacedWord);
                        q.offer(new Pair(replacedWord, steps+1));
                    }
                }
            }
        }

        return 0;
    }
}

class Pair{
    String f;
    int s;

    Pair(String f, int s){
        this.f = f;
        this.s = s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna