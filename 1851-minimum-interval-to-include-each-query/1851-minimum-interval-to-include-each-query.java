
import java.util.*;

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        Arrays.sort(intervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        int n = intervals.length;
        int m = queries.length;

        int[][] sortedQueries = new int[m][2];

        for (int i = 0; i < m; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        Arrays.sort(sortedQueries,
            (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int[] answer = new int[m];

        int i = 0;

        for (int j = 0; j < m; j++) {

            int q = sortedQueries[j][0];
            int originalIndex = sortedQueries[j][1];

            while (i < n && intervals[i][0] <= q) {

                int left = intervals[i][0];
                int right = intervals[i][1];

                int size = right - left + 1;

                pq.offer(new int[]{size, right});

                i++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < q) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                answer[originalIndex] = pq.peek()[0];
            } else {
                answer[originalIndex] = -1;
            }
        }

        return answer;
    }
}
