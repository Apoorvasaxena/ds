package latest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/***
 * qq:You are given a 2D integer array tasks where tasks[i] = [start_i, duration_i] represents a recurring,
 * cyclic task that runs indefinitely on a loop over a fixed cycle horizon of $T$ hours (from time 0 to time T)
 * .start_i: The hour at which the task begins within the cycle (0 <= {start_i < T)
 * .duration_i: The total continuous runtime of the task in hours.Because the tasks are cyclic, if a task's execution timeline
 * exceeds the end of the cycle horizon $T$, it wraps around to the beginning of the cycle (time 0)
 * and continues executing until its total duration is met.
 * Return the minimum number of servers required to run all tasks such that no two tasks are assigned to the same server
 * at the same overlapping moment in time.
 * Note that if a task ends at time T and another task starts at time T, they can share/reuse the same server.
 *
 *Approach: traverse array and check for any 'next day" job -> add them to be procssed
 * for eg a job [22,4] will become [2,0]
 * sort by start and end
 * loop through and check con
 * o(nlogn)
 */

public class MinServerForCyclicTasks {
    public static int minServers(int[][] tasks, int T) {
        List<Integer> starts = new ArrayList<>();
        List<Integer> ends = new ArrayList<>();

        // 1. Traverse and handle wrap-arounds correctly
        for (int[] task : tasks) {
            int start = task[0];
            int duration = task[1];
            int end = start + duration;

            if (end <= T) {
                // Normal task
                starts.add(start);
                ends.add(end);
            } else {
                // Wrapped task: Split into TWO distinct job entries
                // Piece 1: From start to midnight
                starts.add(start);
                ends.add(T);

                // Piece 2: From midnight to the remaining wrapped duration
                starts.add(0);
                ends.add(end - T);
            }
        }

        // 2. Sort both arrays independently
        Collections.sort(starts);
        Collections.sort(ends);

        // 3. Two-pointer simulation
        int maxServers = 0;
        int currentServers = 0;

        int s = 0; // Pointer for starts array
        int e = 0; // Pointer for ends array
        int n = starts.size();

        while (s < n) {
            // If a job starts BEFORE the oldest active job ends,
            // we need a new server.
            if (starts.get(s) < ends.get(e)) {
                currentServers++;
                s++; // Move to next starting job
            }
            // If a job ends at or before the next job starts,
            // a server becomes free.
            else {
                currentServers--;
                e++; // Move to next ending job
            }

            maxServers = Math.max(maxServers, currentServers);
        }

        return maxServers;
    }
}
