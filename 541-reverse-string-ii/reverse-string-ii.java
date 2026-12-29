
class Solution {
    public String reverseStr(String s, int k) {
        char[] a = s.toCharArray();
        for (int i = 0; i < a.length; i = i + 2 * k) {
            int left = i;
            int right = i + k - 1;
            if (right >= a.length) {
                right = a.length - 1;
            }
            while (left < right) {
        char temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
            }
}
        return new String(a);
    }
}
