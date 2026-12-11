import java.util.*;

public class Main {

    static char[][] applyGravity(char[][] box) {
        int m = box.length;
        int n = box[0].length;

        for (int col = 0; col < n; col++) {
            int write = m - 1;

            for (int row = m - 1; row >= 0; row--) {
                if (box[row][col] == '*') {
                    box[row][col] = '.';
                    box[write][col] = '*';
                    write--;
                }
            }

            while (write >= 0) {
                box[write][col] = '.';
                write--;
            }
        }
        return box;
    }

    static char[][] rotateRight(char[][] box) {
        int m = box.length;
        int n = box[0].length;

        char[][] res = new char[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                res[j][m - 1 - i] = box[i][j];
            }
        }

        return res;
    }

    static char[][] rotateLeft(char[][] box) {
        int m = box.length;
        int n = box[0].length;

        char[][] res = new char[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                res[n - 1 - j][i] = box[i][j];
            }
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();

        char[][] box = new char[M][N];

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                box[i][j] = sc.next().charAt(0);
            }
        }

        int K = sc.nextInt();

        for (int i = 0; i < K; i++) {
            String dir = sc.next();

            box = applyGravity(box);

            if (dir.equals("right")) {
                box = rotateRight(box);
            } else {
                box = rotateLeft(box);
            }
        }

        box = applyGravity(box);

        for (int i = 0; i < box.length; i++) {
            for (int j = 0; j < box[0].length; j++) {
                System.out.print(box[i][j]);
                if (j < box[0].length - 1)
                    System.out.print(" ");
            }
            System.out.println();
        }

        sc.close();
    }
}
