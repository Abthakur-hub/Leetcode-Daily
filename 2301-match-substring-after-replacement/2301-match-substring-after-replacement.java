
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] a = new boolean[128][128];

        for (char[] p : mappings) {
            a[p[0]][p[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean f = true;

            for (int j = 0; j < m; j++) {
                char x = sub.charAt(j);
                char y = s.charAt(i + j);

                if (x != y && !a[x][y]) {
                    f = false;
                    break;
                }
            }

            if (f) return true;
        }

        return false;
    }
}
