
# M3 - Sorting

## Project
MessVoice - Hostel Feedback Analyzer

## Objective
Sort hostel complaint categories based on their frequency.
The most frequently reported category appears first.

## 1. Brute Force Approach
- Count each category using nested loops.
- Use Bubble Sort to arrange categories.
- Sort in descending order of frequency.
- Alphabetical order is used when frequencies are equal.

## 2. Efficient Approach
- Use HashMap to count category frequencies.
- Use Merge Sort to arrange categories.
- Sort in descending order of frequency.
- Alphabetical order is used when frequencies are equal.

## 3. Time Complexity

Let:
- n = Number of feedback records
- k = Number of unique complaint categories

| Operation | Brute Force | Efficient |
|---|---|---|
| Counting | O(n*k) | O(n) average |
| Sorting | O(k^2) | O(k log k) |
| Overall | O(n*k + k^2) | O(n + k log k) |

## 4. Space Complexity
- Brute Force: O(k)
- Efficient: O(k)

## 5. Correctness
Both algorithms count the occurrences of every
complaint category and sort them in descending
order of frequency.

The Test.java program checks whether both
algorithms produce identical results.

## 6. Conclusion
Merge Sort with HashMap provides a more efficient
approach for organizing frequently reported
hostel complaints compared with the brute-force
approach.
