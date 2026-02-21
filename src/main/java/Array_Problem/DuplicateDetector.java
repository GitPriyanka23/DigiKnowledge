package Array_Problem;

import java.util.HashSet;
import java.util.Set;

public class DuplicateDetector {

    public static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int value : arr) {
            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }
        return duplicates;
    }
}

