
# M2 - Recursion and Backtracking

## Objective
Analyze hostel mess feedback category-wise using recursion.

## Brute Force Approach
- Recursively count each category separately.
- Traverse the complete dataset for every category.
- Base case: Stop when the index reaches the array length.

Time Complexity: O(c * n)

## Efficient Approach
- Recursively traverse the dataset once.
- Store category frequencies using HashMap.
- Avoid repeatedly scanning the dataset.

Average Time Complexity: O(n)

## Space Complexity
O(n) for recursive call stack in the worst case.
O(c) for category frequency storage.

## Testing
Both approaches are tested using the same sample dataset.

## Expected Results
Food Quality: 2
Taste: 2
Water: 1
Cleanliness: 1
