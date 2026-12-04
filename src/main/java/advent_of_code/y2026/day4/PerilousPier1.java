package advent_of_code.y2026.day4;

import advent_of_code.utils.Permutations;
import advent_of_code.y2026.AbstractRunnable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PerilousPier1 extends AbstractRunnable {

    public static void main(String[] args) {
        new PerilousPier1().start();
    }

    @Override
    protected String source() { return "input.txt"; }

    @Override
    protected Object run() {
        int total = 0;
        for (String barcode : readLines().toList()) {
            total += shortestSequence(barcode);
        }
        return total;
    }

    private int shortestSequence(String barcode) {

        if (!barcode.contains("?"))
            return shortestSequenceNoWildcards(barcode).length();

        if (barcode.replaceAll("\\?", "").isEmpty())
            return 1;

        Set<Character> distinctChars = new HashSet<>();
        List<Integer> wildcardIndexes = new ArrayList<>();

        for (int i = 0; i < barcode.length(); i++) {
            char c = barcode.charAt(i);
            if (c == '?') {
                wildcardIndexes.add(i);
            } else {
                distinctChars.add(c);
            }
        }

        List<List<Character>> permutations = Permutations.of(new ArrayList<>(distinctChars), wildcardIndexes.size());

        int shortest = Integer.MAX_VALUE;

        for (List<Character> permutation : permutations) {
            String newBarcode = getUpdatedBarcode(barcode, permutation, wildcardIndexes);
            shortest = Math.min(shortest, shortestSequenceNoWildcards(newBarcode).length());
        }

        return shortest;
    }

    private String getUpdatedBarcode(String barcode,
                                     List<Character> permutation,
                                     List<Integer> wildcardIndexes) {
        char[] charArray = barcode.toCharArray();
        for (int i = 0; i < permutation.size(); i++) {
            charArray[wildcardIndexes.get(i)] = permutation.get(i);
        }
        return new String(charArray);
    }

    private String shortestSequenceNoWildcards(String barcode) {
        for (int i = 1; i < barcode.length(); i++) {
            String sequence = barcode.substring(0, i);
            String replaced = barcode;
            while (replaced.startsWith(sequence)) {
                replaced = replaced.replaceFirst(sequence, "");
            }
            if (replaced.isEmpty() || sequence.startsWith(replaced)) {
                return sequence;
            }
        }
        return barcode;
    }

}
