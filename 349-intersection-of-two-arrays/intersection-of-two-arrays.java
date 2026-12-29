class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] nums3 = new int[nums1.length];
        int k = 0;
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    nums3[k] = nums1[i];
                    k++;
                    break;
                }
            }
        }
        int[] result = new int[k];
        int m = 0;
        for (int i = 0; i < k; i++) {
            int count = 0;
            for (int j = 0; j < m; j++) {
                if (result[j] == nums3[i]) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                result[m] = nums3[i];
                m++;
            }
        }
        return java.util.Arrays.copyOf(result, m);
    }
}
