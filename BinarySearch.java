/** Binary search and answer-space search. */
public class BinarySearch {
    // 1. Search in rotated sorted array — O(log n), distinct values
    public static int searchRotated(int[] a, int target) {
        int l = 0, r = a.length - 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (a[m] == target) return m;
            if (a[l] <= a[m]) {
                if (a[l] <= target && target < a[m]) r = m - 1;
                else l = m + 1;
            } else {
                if (a[m] < target && target <= a[r]) l = m + 1;
                else r = m - 1;
            }
        }
        return -1;
    }

    // 2. Minimum eating speed to finish within h hours — O(n log maxPile)
    public static int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = 0;
        for (int p : piles) r = Math.max(r, p);
        while (l < r) {
            int m = l + (r - l) / 2;
            long hours = 0;
            for (int p : piles) hours += (p + (long)m - 1) / m;
            if (hours <= h) r = m; else l = m + 1;
        }
        return l;
    }

    // 3. Median of two sorted arrays — O(log(min(m,n)))
    public static double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) return findMedianSortedArrays(b, a);
        int m = a.length, n = b.length, low = 0, high = m;
        while (low <= high) {
            int i = low + (high - low) / 2, j = (m + n + 1) / 2 - i;
            int al = i == 0 ? Integer.MIN_VALUE : a[i - 1];
            int ar = i == m ? Integer.MAX_VALUE : a[i];
            int bl = j == 0 ? Integer.MIN_VALUE : b[j - 1];
            int br = j == n ? Integer.MAX_VALUE : b[j];
            if (al <= br && bl <= ar) {
                if ((m + n) % 2 == 1) return Math.max(al, bl);
                return ((long)Math.max(al, bl) + Math.min(ar, br)) / 2.0;
            } else if (al > br) high = i - 1;
            else low = i + 1;
        }
        throw new IllegalArgumentException("Inputs must be sorted.");
    }
}
