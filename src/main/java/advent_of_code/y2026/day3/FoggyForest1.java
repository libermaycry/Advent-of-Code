package advent_of_code.y2026.day3;

import advent_of_code.utils.Matrix;
import advent_of_code.y2026.AbstractRunnable;

public class FoggyForest1 extends AbstractRunnable {

    public static void main(String[] args) {
        new FoggyForest1().start();
    }

    @Override
    protected String source() { return "input.txt"; }

    Matrix matrix;
    private static final char TREE = '#';

    @Override
    protected void init() {
        matrix = new Matrix(readLinesToMatrix());
    }

    @Override
    protected Object run() {
        int total = 0;
        for (int rowIdx = 0; rowIdx < matrix.length() - 1; rowIdx++) {
            char[] row = matrix.get(rowIdx);
            for (int i = 0; i < row.length - 1; i++) {
                if (!matrix.check(rowIdx, i, TREE)) continue;
                for (int j = i + 1; j < row.length; j++) {
                    if (matrix.check(rowIdx, j, TREE)) {
                        int side = j - i;
                        if (matrix.check(rowIdx + side, i, TREE)
                                && matrix.check(rowIdx + side, j, TREE)) {
                            total ++;
                        }
                    }
                }
            }
        }
        return total;
    }

}
