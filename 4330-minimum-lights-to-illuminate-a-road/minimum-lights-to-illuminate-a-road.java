
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = i - lights[i];
                int end = i + lights[i];

                if (start < 0) {
                    start = 0;
                }

                if (end >= n) {
                    end = n - 1;
                }

                diff[start]++;
                diff[end + 1]--;
            }
        }

        boolean[] visible = new boolean[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active = active + diff[i];

            if (active > 0) {
                visible[i] = true;
            }
        }

        int count = 0;
        int i = 0;

        while (i < n) {
            if (visible[i] == false) {
                int pos = i + 1;

                if (pos >= n) {
                    pos = n - 1;
                }

                count++;

                int start = pos - 1;
                int end = pos + 1;

                if (start < 0) {
                    start = 0;
                }

                if (end >= n) {
                    end = n - 1;
                }

                for (int j = start; j <= end; j++) {
                    visible[j] = true;
                }

                i = end + 1;
            } else {
                i++;
            }
        }

        return count;
    }
}
