import java.util.HashMap;
import java.util.Map;

public class Minimum_Window_Substring {
    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        if (t.length() > s.length()) {
            System.out.println("");
            return;
        }
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {

            tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
        }

        int low = 0, high = 0;

        int n = s.length();

        int minLen = n + 1;
        int startIndex = 0;

        int formed = 0;

        while (high < n) {

            char toAdd = s.charAt(high);

            sMap.put(toAdd, sMap.getOrDefault(toAdd, 0) + 1);

            if (tMap.containsKey(toAdd) &&
                    sMap.get(toAdd).equals(tMap.get(toAdd))) {
                formed++;
            }

            while (formed == tMap.size()) {

                int currLen = high - low + 1;

                if (currLen < minLen) {
                    minLen = currLen;
                    startIndex = low;
                }

                char toRemove = s.charAt(low);

                sMap.put(toRemove, sMap.get(toRemove) - 1);

                if (sMap.get(toRemove) == 0) {
                    sMap.remove(toRemove);
                }

                if (tMap.containsKey(toRemove) &&
                        sMap.getOrDefault(toRemove, 0) < tMap.get(toRemove)) {
                    formed--;
                }

                low++;
            }

            high++;

        }

        String result = minLen == n + 1
                ? ""
                : s.substring(startIndex, startIndex + minLen);

        System.out.println(result);
    }

}
