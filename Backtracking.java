import java.util.*;

/** Backtracking problems. */
public class Backtracking {
    // 1. Generate all subsets — O(n * 2^n)
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        buildSubsets(0, nums, new ArrayList<>(), out);
        return out;
    }
    private static void buildSubsets(int i, int[] nums, List<Integer> path, List<List<Integer>> out) {
        if (i == nums.length) { out.add(new ArrayList<>(path)); return; }
        buildSubsets(i + 1, nums, path, out);
        path.add(nums[i]); buildSubsets(i + 1, nums, path, out); path.remove(path.size() - 1);
    }

    // 2. Combination sum (reuse candidates) — exponential
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> out = new ArrayList<>();
        Arrays.sort(candidates);
        combine(0, candidates, target, new ArrayList<>(), out);
        return out;
    }
    private static void combine(int start, int[] a, int remain, List<Integer> path, List<List<Integer>> out) {
        if (remain == 0) { out.add(new ArrayList<>(path)); return; }
        for (int i = start; i < a.length && a[i] <= remain; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            path.add(a[i]); combine(i, a, remain - a[i], path, out); path.remove(path.size() - 1);
        }
    }

    // 3. N-Queens — exponential; returns number of valid arrangements
    public static int totalNQueens(int n) {
        return place(0, n, new boolean[n], new boolean[2 * n], new boolean[2 * n]);
    }
    private static int place(int row, int n, boolean[] col, boolean[] diag1, boolean[] diag2) {
        if (row == n) return 1;
        int count = 0;
        for (int c = 0; c < n; c++) {
            int d1 = row - c + n, d2 = row + c;
            if (col[c] || diag1[d1] || diag2[d2]) continue;
            col[c] = diag1[d1] = diag2[d2] = true;
            count += place(row + 1, n, col, diag1, diag2);
            col[c] = diag1[d1] = diag2[d2] = false;
        }
        return count;
    }
}
