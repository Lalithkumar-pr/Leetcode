class Solution {
    public char[][] rotateTheBox(char[][] mat) {
        int r = mat.length;
        int c = mat[0].length;

        // 1. Apply gravity from right to left for each row
        for (int i = 0; i < r; i++) {
            int fallPos = c - 1; // Tracks the furthest right empty spot
            for (int j = c - 1; j >= 0; j--) {
                if (mat[i][j] == '*') {
                    // Obstacle resets the landing spot to just before it
                    fallPos = j - 1;
                } else if (mat[i][j] == '#') {
                    // Swap the stone to the furthest available empty spot
                    char temp = mat[i][j];
                    mat[i][j] = mat[i][fallPos];
                    mat[i][fallPos] = temp;
                    fallPos--;
                }
            }
        }

        // 2. Rotate 90 degrees clockwise (Your original logic)
        char[][] mat2 = new char[c][r];
        int k = 0;
        int l = 0;
        for (int j = 0; j < c; j++) {
            for (int i = r - 1; i >= 0; i--) {
                mat2[k][l] = mat[i][j];
                l++;
            }
            k++;
            l = 0;
        }

        return mat2;
    }
}
