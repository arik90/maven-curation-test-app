package com.example.rubiks;

public class RubiksCube {

    // Faces: 0=Front, 1=Back, 2=Left, 3=Right, 4=Up, 5=Down
    private char[][] faces = new char[6][9];

    private static final String[] FACE_NAMES = {"Front", "Back", "Left", "Right", "Up", "Down"};
    private static final char[] COLORS = {'R', 'O', 'G', 'B', 'W', 'Y'};

    public RubiksCube() {
        for (int f = 0; f < 6; f++) {
            for (int i = 0; i < 9; i++) {
                faces[f][i] = COLORS[f];
            }
        }
    }

    public boolean isSolved() {
        for (int f = 0; f < 6; f++) {
            char c = faces[f][0];
            for (int i = 1; i < 9; i++) {
                if (faces[f][i] != c) return false;
            }
        }
        return true;
    }

    private void rotateFaceCW(int f) {
        char[] old = (char[]) faces[f].clone();
        faces[f][0] = old[6];
        faces[f][1] = old[3];
        faces[f][2] = old[0];
        faces[f][3] = old[7];
        faces[f][4] = old[4];
        faces[f][5] = old[1];
        faces[f][6] = old[8];
        faces[f][7] = old[5];
        faces[f][8] = old[2];
    }

    private void rotateFaceCCW(int f) {
        rotateFaceCW(f);
        rotateFaceCW(f);
        rotateFaceCW(f);
    }

    public void moveR() {
        rotateFaceCW(3);
        char[] tmp = {faces[0][2], faces[0][5], faces[0][8]};
        faces[0][2] = faces[5][2]; faces[0][5] = faces[5][5]; faces[0][8] = faces[5][8];
        faces[5][2] = faces[1][6]; faces[5][5] = faces[1][3]; faces[5][8] = faces[1][0];
        faces[1][6] = faces[4][2]; faces[1][3] = faces[4][5]; faces[1][0] = faces[4][8];
        faces[4][2] = tmp[0]; faces[4][5] = tmp[1]; faces[4][8] = tmp[2];
    }

    public void moveL() {
        rotateFaceCW(2);
        char[] tmp = {faces[0][0], faces[0][3], faces[0][6]};
        faces[0][0] = faces[4][0]; faces[0][3] = faces[4][3]; faces[0][6] = faces[4][6];
        faces[4][0] = faces[1][8]; faces[4][3] = faces[1][5]; faces[4][6] = faces[1][2];
        faces[1][8] = faces[5][0]; faces[1][5] = faces[5][3]; faces[1][2] = faces[5][6];
        faces[5][0] = tmp[0]; faces[5][3] = tmp[1]; faces[5][6] = tmp[2];
    }

    public void moveU() {
        rotateFaceCW(4);
        char[] tmp = {faces[0][0], faces[0][1], faces[0][2]};
        faces[0][0] = faces[3][0]; faces[0][1] = faces[3][1]; faces[0][2] = faces[3][2];
        faces[3][0] = faces[1][0]; faces[3][1] = faces[1][1]; faces[3][2] = faces[1][2];
        faces[1][0] = faces[2][0]; faces[1][1] = faces[2][1]; faces[1][2] = faces[2][2];
        faces[2][0] = tmp[0]; faces[2][1] = tmp[1]; faces[2][2] = tmp[2];
    }

    public void moveD() {
        rotateFaceCW(5);
        char[] tmp = {faces[0][6], faces[0][7], faces[0][8]};
        faces[0][6] = faces[2][6]; faces[0][7] = faces[2][7]; faces[0][8] = faces[2][8];
        faces[2][6] = faces[1][6]; faces[2][7] = faces[1][7]; faces[2][8] = faces[1][8];
        faces[1][6] = faces[3][6]; faces[1][7] = faces[3][7]; faces[1][8] = faces[3][8];
        faces[3][6] = tmp[0]; faces[3][7] = tmp[1]; faces[3][8] = tmp[2];
    }

    public void moveF() {
        rotateFaceCW(0);
        char[] tmp = {faces[4][6], faces[4][7], faces[4][8]};
        faces[4][6] = faces[2][8]; faces[4][7] = faces[2][5]; faces[4][8] = faces[2][2];
        faces[2][2] = faces[5][0]; faces[2][5] = faces[5][1]; faces[2][8] = faces[5][2];
        faces[5][0] = faces[3][6]; faces[5][1] = faces[3][3]; faces[5][2] = faces[3][0];
        faces[3][0] = tmp[0]; faces[3][3] = tmp[1]; faces[3][6] = tmp[2];
    }

    public void moveB() {
        rotateFaceCW(1);
        char[] tmp = {faces[4][0], faces[4][1], faces[4][2]};
        faces[4][0] = faces[3][2]; faces[4][1] = faces[3][5]; faces[4][2] = faces[3][8];
        faces[3][2] = faces[5][8]; faces[3][5] = faces[5][7]; faces[3][8] = faces[5][6];
        faces[5][8] = faces[2][0]; faces[5][7] = faces[2][3]; faces[5][6] = faces[2][6];
        faces[2][0] = tmp[0]; faces[2][3] = tmp[1]; faces[2][6] = tmp[2];
    }

    public boolean applyMove(String move) {
        boolean prime = move.endsWith("'");
        char face = move.charAt(0);
        int times = prime ? 3 : 1;
        for (int t = 0; t < times; t++) {
            switch (face) {
                case 'R': moveR(); break;
                case 'L': moveL(); break;
                case 'U': moveU(); break;
                case 'D': moveD(); break;
                case 'F': moveF(); break;
                case 'B': moveB(); break;
                default: return false;
            }
        }
        return true;
    }

    public void shuffle(int n) {
        String[] moves = {"R", "L", "U", "D", "F", "B"};
        java.util.Random rng = new java.util.Random();
        for (int i = 0; i < n; i++) {
            String m = moves[rng.nextInt(moves.length)];
            if (rng.nextBoolean()) m += "'";
            applyMove(m);
        }
    }

    public String display() {
        StringBuffer sb = new StringBuffer();
        for (int f = 0; f < 6; f++) {
            sb.append(FACE_NAMES[f]).append(":\n");
            for (int r = 0; r < 3; r++) {
                sb.append("  ");
                for (int c = 0; c < 3; c++) {
                    sb.append(faces[f][r * 3 + c]).append(' ');
                }
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}
