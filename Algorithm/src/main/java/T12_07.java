public class T12_07 {

    // 二分查找

    class Solution1 {
        public int search(int[] nums, int t) {
            int left = 0, right = nums.length-1;

            while (left <= right) {
                int m = left + (right - left) / 2;;
                if (nums[m] < t) left = m + 1;
                else if (nums[m] > t) right = m - 1;
                else return m;
            }
            return -1;
        }
    }
}
