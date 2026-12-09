# Java DSA Problem Solving (Medium to Hard)

A curated Java practice repository for interview and competitive-programming preparation. The solutions are grouped by topic and include time/space complexity comments.

## Topics and problems

| Topic | Problems |
|---|---|
| Arrays | Maximum Subarray, Product Except Self, Trapping Rain Water, Merge Intervals, Find Duplicate Number |
| Strings | Longest Substring Without Repeating, Group Anagrams, Longest Palindromic Substring, Minimum Window Substring, Decode String |
| Hashing | Subarray Sum Equals K, Longest Consecutive Sequence, Top K Frequent Elements |
| Two Pointers / Sliding Window | 3Sum, Container With Most Water, Character Replacement, Sliding Window Maximum |
| Binary Search | Search Rotated Array, Minimum Eating Speed, Median of Two Sorted Arrays |
| Stack / Queue | Daily Temperatures, Largest Rectangle in Histogram, Evaluate RPN |
| Linked Lists | Reverse List, Detect Cycle, Merge Sorted Lists, Remove Nth From End |
| Trees | Level Order Traversal, Diameter, Validate BST, Lowest Common Ancestor |
| Graphs | Number of Islands, Course Schedule, Dijkstra Shortest Paths |
| Dynamic Programming | Coin Change, Longest Increasing Subsequence, 0/1 Knapsack, Edit Distance, Word Break |
| Backtracking | Subsets, Combination Sum, N-Queens |

**Total: 42 implementations** across 11 core DSA areas.

## Repository structure

```text
Java-DSA-Problem-Solving/
├── README.md
└── src/
    ├── Arrays.java
    ├── Strings.java
    ├── Hashing.java
    ├── TwoPointersSlidingWindow.java
    ├── BinarySearch.java
    ├── StackQueue.java
    ├── LinkedLists.java
    ├── Trees.java
    ├── Graphs.java
    ├── DynamicProgramming.java
    └── Backtracking.java
```

## How to use

1. Install JDK 8 or later.
2. Open a terminal in the `src` folder.
3. Compile all source files:

   ```bash
   javac *.java
   ```

4. Call the required `public static` method from a small driver class or from your own test harness.

These are reusable method implementations rather than one `main` program per problem. For coding-platform submissions, copy the relevant method into the platform's required class/signature.

## Important notes

- Inputs are expected to satisfy each problem's usual constraints (for example, sorted arrays for binary-search methods and non-negative edge weights for Dijkstra).
- `Graphs.numIslands` modifies the supplied grid by marking visited land cells as water.
- `Arrays.findDuplicate` assumes the standard duplicate-number constraints: values are in `1..n`, with an array of length `n+1`.
- `Backtracking.combinationSum` assumes positive candidate values.
- `BinarySearch.searchRotated` assumes distinct values.
- Add unit tests and edge-case checks before presenting these solutions as production code.

## Suggested next additions

For a stronger public portfolio, add a `tests/` directory with sample inputs/outputs, a short explanation for each problem, and links to your own accepted submissions. Only claim problems you have personally understood and can explain in an interview.
