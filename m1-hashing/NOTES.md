
# M1 - Counting and Hashing

## Objective
Identify frequently reported complaints in hostel mess feedback.

## Brute Force Approach
- Compare each feedback with other feedback records.
- Count the number of occurrences.
- Avoid counting the same complaint twice.

Time Complexity: O(n^2)

## Efficient Approach
- Use HashMap to store complaints and their frequencies.
- Use getOrDefault() to update counts.

Average Time Complexity: O(n)

## Space Complexity
O(k), where k is the number of unique complaints.

## Testing
Both approaches are tested using the same sample feedback records.

## Expected Result
Food is too spicy: 2
Food quality is poor: 2
Water is not clean: 1
