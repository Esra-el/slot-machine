public class SlotMachine {

    public static int[][] rotate(int[][] S, int[] r) {

        int[][] S_rotated = new int[S.length][S[0].length];

        for (int j = 0; j < S[0].length; j++) {
            for (int i = 0; i < S.length; i++) {
                S_rotated[(i + r[j]) % S.length][j] = S[i][j];
            }
        }

        return S_rotated;
    }

    public static boolean checkWin(int[][] S) {

        int middleRow = S.length / 2;

        for (int j = 0; j < S[0].length; j++) {
            if (S[middleRow][j] != 1) return false;
        }

        return true;
    }

    public static boolean completeGame(int[][] S, int[] r, int k) {

        if (k == 0) return false;

        int[][] S_rotated = rotate(S, r);

        if (checkWin(S_rotated)) return true;
        else return completeGame(S_rotated, r, k - 1);
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {0, 1, 0},
                {1, 0, 1},
                {0, 1, 0}
        };

        int[] rotations = {1, 2, 1};

        int maxSpins = 5;

        boolean result = completeGame(matrix, rotations, maxSpins);

        if (result) {
            System.out.println("Jackpot! You won!");
        } else {
            System.out.println("No win after " + maxSpins + " spins.");
        }
    }
}