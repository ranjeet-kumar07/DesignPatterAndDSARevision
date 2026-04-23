🚀 DSA REVISION — SLIDING WINDOW (WITH CODE + INTUITION)

==================================================

🔥 PATTERN 1: FIXED SLIDING WINDOW
Problem: Maximum Sum Subarray of Size K

🧠 Goal:
Find maximum sum of subarray of size k

----------------------------------

❌ BRUTE FORCE

Idea:
Try all subarrays of size k and compute sum

public int maxSumSubarrayBrute(int[] nums, int k) {
int n = nums.length;
int maxSum = Integer.MIN_VALUE;

    for (int start = 0; start <= n - k; start++) {
        int currentWindowSum = 0;

        for (int i = start; i < start + k; i++) {
            currentWindowSum += nums[i];
        }

        maxSum = Math.max(maxSum, currentWindowSum);
    }

    return maxSum;
}

Time: O(n * k)

----------------------------------

✅ OPTIMAL (SLIDING WINDOW)

Idea:
Reuse previous window sum

Variables:
- currentWindowSum → sum of current window
- maxSum → best answer
- windowEnd → right pointer

public int maxSumSubarrayOptimal(int[] nums, int k) {
int n = nums.length;

    // Step 1: build first window
    int currentWindowSum = 0;
    for (int i = 0; i < k; i++) {
        currentWindowSum += nums[i];
    }

    int maxSum = currentWindowSum;

    // Step 2: slide window
    for (int windowEnd = k; windowEnd < n; windowEnd++) {

        // remove leftmost element of previous window
        currentWindowSum -= nums[windowEnd - k];

        // add new element
        currentWindowSum += nums[windowEnd];

        maxSum = Math.max(maxSum, currentWindowSum);
    }

    return maxSum;
}

Time: O(n)

💡 INTUITION:
Fixed size → just slide
No shrinking condition needed

==================================================

🔥 PATTERN 2: VARIABLE SLIDING WINDOW
Problem: Minimum Size Subarray Sum

🧠 Goal:
Find minimum length subarray with sum ≥ target

----------------------------------

❌ BRUTE FORCE

public int minSubArrayLenBrute(int target, int[] nums) {
int n = nums.length;
int minLength = Integer.MAX_VALUE;

    for (int start = 0; start < n; start++) {
        int currentSum = 0;

        for (int end = start; end < n; end++) {
            currentSum += nums[end];

            if (currentSum >= target) {
                int currentLength = end - start + 1;
                minLength = Math.min(minLength, currentLength);
                break; // no need to expand more
            }
        }
    }

    return minLength == Integer.MAX_VALUE ? 0 : minLength;
}

Time: O(n²)

----------------------------------

✅ OPTIMAL (SLIDING WINDOW)

Variables:
- windowStart → left pointer
- windowEnd → right pointer
- currentSum → sum of window
- minLength → answer

public int minSubArrayLenOptimal(int target, int[] nums) {
int windowStart = 0;
int currentSum = 0;
int minLength = Integer.MAX_VALUE;

    for (int windowEnd = 0; windowEnd < nums.length; windowEnd++) {

        // expand window
        currentSum += nums[windowEnd];

        // shrink window while valid
        while (currentSum >= target) {

            int currentLength = windowEnd - windowStart + 1;
            minLength = Math.min(minLength, currentLength);

            // remove left element
            currentSum -= nums[windowStart];
            windowStart++;
        }
    }

    return minLength == Integer.MAX_VALUE ? 0 : minLength;
}

Time: O(n)

----------------------------------

💡 INTUITION:
Expand → sum increases  
Valid → shrink → minimize length

--------------------------------------------------

⚠️ CRITICAL RULE:

Sliding window works only when numbers are POSITIVE

Reason:
- Expand → sum always increases
- Shrink → sum always decreases

If negatives exist → ❌ sliding window breaks

--------------------------------------------------

🔁 IF vs WHILE

if → shrink once ❌  
while → shrink fully ✅ (required for minimum)

--------------------------------------------------

🧠 VARIABLE NAMING GUIDE (VERY IMPORTANT)

windowStart → left pointer  
windowEnd → right pointer  
currentSum → tracks sum of window  
minLength / maxSum → final answer

👉 Use meaningful names → helps in interview thinking

--------------------------------------------------

🧪 INTERVIEW QUESTIONS TO REVISE

1. Why do we use while instead of if?
2. Why does sliding window fail with negative numbers?
3. What defines a valid window?
4. When do we shrink the window?

--------------------------------------------------

⚡ MEMORY HOOK:

Expand → satisfy → shrink → repeat

==================================================