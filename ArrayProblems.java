import java.util.*;

/** Medium/Hard array problems. Each method is independent and can be tested separately. */
public class ArrayProblems {
    // 1. Maximum subarray sum (Kadane) — O(n)
    public static int maxSubArray(int[] a) {
        int best = a[0], cur = a[0];
        for (int i = 1; i < a.length; i++) {
            cur = Math.max(a[i], cur + a[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    // 2. Product of array except self — O(n), no division
    public static int[] productExceptSelf(int[] a) {
        int n = a.length;
        int[] ans = new int[n];
        int prefix = 1;
        for (int i = 0; i < n; i++) { ans[i] = prefix; prefix *= a[i]; }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) { ans[i] *= suffix; suffix *= a[i]; }
        return ans;
    }

    // 3. Trapping rain water — O(n)
    public static int trap(int[] h) {
        int l = 0, r = h.length - 1, leftMax = 0, rightMax = 0, water = 0;
        while (l < r) {
            if (h[l] < h[r]) {
                leftMax = Math.max(leftMax, h[l]);
                water += leftMax - h[l++];
            } else {
                rightMax = Math.max(rightMax, h[r]);
                water += rightMax - h[r--];
            }
        }
        return water;
    }

    // 4. Merge overlapping intervals — O(n log n)
    public static int[][] mergeIntervals(int[][] intervals) {
        if (intervals.length == 0) return new int[0][];
        java.util.Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> out = new ArrayList<>();
        int[] current = intervals[0].clone();
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) current[1] = Math.max(current[1], intervals[i][1]);
            else { out.add(current); current = intervals[i].clone(); }
        }
        out.add(current);
        return out.toArray(new int[out.size()][]);
    }

    // 5. Find duplicate number using Floyd cycle detection — O(n), O(1) extra space
    public static int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do { slow = nums[slow]; fast = nums[nums[fast]]; } while (slow != fast);
        slow = nums[0];
        while (slow != fast) { slow = nums[slow]; fast = nums[fast]; }
        return slow;
    }
}
