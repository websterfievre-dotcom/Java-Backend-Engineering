# LeetCode — Java practice (Eclipse)

## Problem 001 — Two Sum

**Problem:** [LeetCode #1 — Two Sum](https://leetcode.com/problems/two-sum/)

Given an array of integers `nums` and an integer `target`, find the **indices** of two **different** elements whose sum equals `target`.

Example:

```text
nums = [2, 7, 11, 15]
target = 9
2 + 7 = 9
answer = [0, 1]   (indices, not values)
```

### Three solutions

| Method | Human thought | Time | Extra space |
|---|---|---|---|
| `bruteForce` | Try all pairs using two loops. | O(n²) | O(1) |
| `hashMap` | Calculate the missing number, check memory, store current number and index. | O(n) average | O(n) |
| `twoPointers` | Sort number/index pairs, then move left/right toward the target. | O(n log n) | O(n) |

**Why subtract?** If the target is 9 and the number I see is 2, I need `9 - 2 = 7`.

**Why HashMap?** It remembers `number -> original index`. `containsKey(complement)` asks, "Have I seen the missing number before?"

**Why check before storing?** The same array element cannot be used twice.

**Why preserve indices when sorting?** LeetCode asks for original array positions, not positions in the sorted array. The two-pointer implementation stores `{number, originalIndex}` pairs before sorting.

### Run in Eclipse

1. In the existing Git repository, **pull** the latest `main` using **Team > Pull** in Eclipse (or `git pull origin main` in the repository directory).
2. In Eclipse, choose **File > Import > General > Existing Projects into Workspace**.
3. Select the local `leetcode` folder as the **root directory** (or the repository root and select only `leetcode`).
4. Expand **leetcode > src > leetcode.twosum**.
5. Right-click `TwoSumDemo.java` and choose **Run As > Java Application**.
6. You should see the examples for all three approaches and `All test cases passed.`

The project needs only Java; there are **no external dependencies**.

### LeetCode submissions

LeetCode expects `class Solution` with `public int[] twoSum(int[] nums, int target)`. Copy one algorithm at a time into that method; the Eclipse project intentionally keeps all three methods together for learning.

### Exercises

- Explain every line in human thought before memorizing it.
- Trace `nums = [3, 2, 4]`, `target = 6` manually.
- Explain why `j = i + 1` prevents using the same element twice in brute force.
- Explain what `map.put(nums[i], i)` remembers.
- Explain why `left++` makes sense when the sorted-pair sum is too small.
