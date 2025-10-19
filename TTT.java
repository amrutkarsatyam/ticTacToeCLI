import java.util.*;

public class TTT {
    static char[][] b = new char[3][3];
    static char p = 'X';

    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);

        for (int i=0; i<3; i++)
            for (int j=0; j<3; j++)
                b[i][j] = '_';

        int c = 0;
        while (true) {
            for (int i=0; i<3; i++) {
                for (int j=0; j<3; j++)
                    System.out.print(b[i][j]);
                System.out.println();
            }

            System.out.println("Player " + p + " move:");
            int r = s.nextInt(), co = s.nextInt();

            if (r<0 || r>2 || co<0 || co>2 || b[r][co] != '_') {
                System.out.println("Nope.");
                continue;
            }

            b[r][co] = p;
            c++;

            if (win()) {
                System.out.println("Player " + p + " wins");
                for (int i=0; i<3; i++) {
                    for (int j=0; j<3; j++)
                        System.out.print(b[i][j]);
                    System.out.println();
                }
                break;
            }

            if (c == 9) {
                System.out.println("Draw");
                for (int i=0; i<3; i++) {
                    for (int j=0; j<3; j++)
                        System.out.print(b[i][j]);
                    System.out.println();
                }
                break;
            }

            p = p == 'X' ? 'O' : 'X';
        }
    }

    static boolean win() {
        for (int i=0; i<3; i++)
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p)
                return true;

        for (int i=0; i<3; i++)
            if (b[0][i] == p && b[1][i] == p && b[2][i] == p)
                return true;

        if (b[0][0] == p && b[1][1] == p && b[2][2] == p)
            return true;

        if (b[0][2] == p && b[1][1] == p && b[2][0] == p)
            return true;

        return false;
    }
}
