package org.example.leetcode;

public class Q9_FloodFill {

    public static void main(String[] args) {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int sr = 1, sc = 1, color = 2;
        int[][] flood = floodFill(image, sr, sc, color);
        System.out.println(flood);
    }

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int oldColor = image[sr][sc];
        if (oldColor == color) {
            return image;
        }

        dfs(image, sr, sc, oldColor, color);
        return image;
    }

    private static void dfs(int[][] image, int r, int c, int oldColor, int newColor) {
        // 檢查邊界
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length
                || image[r][c] != oldColor) {
            return;
        }
        //塗色
        image[r][c] = newColor;

        //擴散
        dfs(image, r + 1, c, oldColor, newColor);
        dfs(image, r - 1, c, oldColor, newColor);
        dfs(image, r, c + 1, oldColor, newColor);
        dfs(image, r, c - 1, oldColor, newColor);
    }


}
