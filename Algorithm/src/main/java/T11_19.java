import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class T11_19 {
}

class Solution19 {
    class Solution {
        public List<Integer> findAnagrams(String s, String p) {
            List<Integer> result = new ArrayList<>();
            int m = p.length(); // 目标串长度
            // 目标串
            Map<Character, Integer> hash1 = new HashMap<>();
            for (int i = 0; i < m; i++) {
                hash1.put(p.charAt(i), hash1.getOrDefault(p.charAt(i), 0)+1);
            }
            // 判断串
            Map<Character, Integer> hash2 = new HashMap<>();

            int count = 0;
            for (int left = 0, right = 0; right < s.length(); right++) {
                // 进窗口
                char in = s.charAt(right);
                hash2.put(in, hash2.getOrDefault(in, 0) +1 );
                if (hash2.get(in) <= hash1.getOrDefault(in, 0)) count++;
                if (right - left + 1 > m) {
                    // 出窗口
                    char out = s.charAt(left);
                    if (hash2.get(out) <= hash1.getOrDefault(out, 0)) count--;
                    hash2.put(out, hash2.get(out) - 1);
                    left++;
                }
                if (count == m) {
                    result.add(left);
                }
            }
            return result;
        }
    }
}