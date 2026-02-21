package String_Problem;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepitingChar {

    public static Character firstNonRepeatingChar(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }

        Map<Character, Integer> map = new LinkedHashMap<>();

        // Count frequency
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Find first non-repeating
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }


        }

        return null;
    }




    public static void main(String[] args) {
        System.out.println(firstNonRepeatingChar("swiss"));     // w
        System.out.println(firstNonRepeatingChar("4882276"));   // 4
        System.out.println(firstNonRepeatingChar("aabb"));      // null
    }




}
