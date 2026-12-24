import java.util.HashSet;

class ContainsDuplicants {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            // If the element already exists, return true
            if (set.contains(num)) {
                return true;
            }

            // Otherwise, add the element
            set.add(num);
        }

        // No duplicate elements found
        return false;
    }
}
