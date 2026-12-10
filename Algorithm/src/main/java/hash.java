import java.util.HashMap;
import java.util.Map;

public class hash {

    // *************************   两束之和    ***************************
    // 我的
    public int[] twoSum(int[] nums, int t) {
        Map<Integer, Integer> hash = new HashMap<>(); // (nums[i], i)
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (hash.containsKey(t - nums[i])) { // 哈希表中是否存在 t - cur
                result[0] = i;
                result[1] = hash.get(t - nums[i]);
                return result;
            }
            // 此处应放入当前元素, 而不是前一个元素, 否则会错过相连情况
            hash.put(nums[i], i);
        }
        return result;
    }
}
