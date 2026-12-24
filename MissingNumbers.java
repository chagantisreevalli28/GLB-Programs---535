class MissingNumbers {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        // Sum of numbers from 0 to n
        int total = n * (n + 1) / 2;

        // Calculate the sum of array elements
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        // Missing number = Expected sum - Actual sum
        return total - sum;
    }
}
