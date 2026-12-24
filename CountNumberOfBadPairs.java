import java.util.HashMap;

class CountNumberOfBadPairs {
    public long countBadPairs(int[] nums) {

        HashMap<Long, Long> map = new HashMap<>();

        long totalPairs = 0;
        long goodPairs = 0;

        for (int i = 0; i < nums.length; i++) {

            long key = (long) nums[i] - i;

            // Count previous matching elements
            goodPairs += map.getOrDefault(key, 0L);

            // Update frequency
            map.put(key, map.getOrDefault(key, 0L) + 1);
        }

        // Calculate total possible pairs
        long n = nums.length;
        totalPairs = n * (n - 1) / 2;

        // Bad pairs = Total pairs - Good pairs
        return totalPairs - goodPairs;
    }
}
