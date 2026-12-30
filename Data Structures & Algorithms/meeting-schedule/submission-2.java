/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        if (intervals.size() == 0) return true;

        Interval firstEntry = intervals.get(0);
        int lastStart = firstEntry.start;
        int lastEnd = firstEntry.end;
        for (int i = 1; i < intervals.size(); i++) {
            Interval entry = intervals.get(i);
            if (entry.start < lastEnd) {
                return false;
            } 

            lastStart = entry.start;
            lastEnd = entry.end;
        }

        return true;
    }
}
