import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int c : freq) {
            if (c > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] counts = new int[distinct];
        int idx = 0;
        for (int c : freq) {
            if (c > 0) {
                counts[idx++] = c;
            }
        }

        Arrays.sort(counts);

        int toDelete = distinct - k;
        int deletions = 0;
        for (int i = 0; i < toDelete; i++) {
            deletions += counts[i];
        }

        return deletions;
    }
}