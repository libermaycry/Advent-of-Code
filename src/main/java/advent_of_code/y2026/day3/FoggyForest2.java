package advent_of_code.y2026.day3;

import advent_of_code.utils.Matrix;
import advent_of_code.utils.Position;
import advent_of_code.y2026.AbstractRunnable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class FoggyForest2 extends AbstractRunnable {

    public static void main(String[] args) {
        new FoggyForest2().start();
    }

    record Square(List<Position> points) {}

    @Override
    protected String source() { return "input.txt"; }

    private static final char TREE = '#';
    Matrix matrix;
    int total = 0;
    List<Square> squares = new ArrayList<>();

    @Override
    protected void init() {
        matrix = new Matrix(readLinesToMatrix());
    }

    @Override
    protected Object run() {
        for (int i = 0; i < matrix.length(); i++) {
            for (int j = 0; j < matrix.length(); j++) {
                if (matrix.check(i,j,TREE)) {
                    process(i,j);
                }
            }
        }
        return total;
    }

    private void process(int I, int J) {
        for (int i = 0; i < matrix.length(); i++) {
            for (int j = 0; j < matrix.length(); j++) {
                if (i == I && j == J) continue;
                if (matrix.check(i,j,TREE)) {

                    int deltaJ = j - J;
                    int deltaI = i - I;

                    int k = i - deltaJ;
                    int z = j + deltaI;

                    int K = I - deltaJ;
                    int Z = J + deltaI;

                    List<Position> positions = List.of(
                            new Position(i, j),
                            new Position(I, J),
                            new Position(k, z),
                            new Position(K, Z));

                    if (matrix.check(k,z,TREE) && matrix.check(K,Z,TREE) && notAlreadyCounted(positions)) {
                        total++;
                        squares.add(new Square(positions));
                    }

                    k = i + deltaJ;
                    z = j - deltaI;

                    K = I + deltaJ;
                    Z = J - deltaI;

                    positions = List.of(
                            new Position(i, j),
                            new Position(I, J),
                            new Position(k, z),
                            new Position(K, Z));

                    if (matrix.check(k,z,TREE) && matrix.check(K,Z,TREE) && notAlreadyCounted(positions)) {
                        total++;
                        squares.add(new Square(positions));
                    }
                }
            }
        }
    }

    private boolean notAlreadyCounted(List<Position> positions) {
        return squares.stream().noneMatch(square -> new HashSet<>(positions).containsAll(square.points));
    }
}
