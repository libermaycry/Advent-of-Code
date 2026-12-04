package advent_of_code.y2026.day4;

import advent_of_code.y2026.AbstractRunnable;

import java.util.regex.Pattern;

public class PerilousPier2 extends AbstractRunnable {

    public static void main(String[] args) {
        new PerilousPier2().start();
    }

    private String INPUT_BARCODE;

    @Override
    protected String source() { return "input.txt"; }

    @Override
    protected void init() {
        INPUT_BARCODE = "";
        for (String line : readLines().toList()) {
            INPUT_BARCODE = INPUT_BARCODE.concat(line);
        }
    }

    @Override
    protected Object run() {

        for (int i = 1; i < INPUT_BARCODE.length(); i++) {
            String sequence = INPUT_BARCODE.substring(0, i);
            if (isValidSequence(sequence)) {
                return sequence.length();
            }
        }

        return INPUT_BARCODE.length();
    }

    private boolean isValidSequence(String sequence) {

        String replaced = INPUT_BARCODE;

        while (!replaced.isEmpty()) {

            if (replaced.length() < sequence.length()) {
                return areCompatible(replaced, sequence);
            }

            String inputSequence = replaced.substring(0, sequence.length());
            if (!areCompatible(inputSequence, sequence)) {
                return false;
            }

            replaced = replaced.replaceFirst(Pattern.quote(inputSequence), "");
        }

        return true;
    }

    private boolean areCompatible(String inputSequence, String sequence) {
        for (int i = 0; i < inputSequence.length(); i++) {
            char inputChar = inputSequence.charAt(i);
            char seqChar = sequence.charAt(i);
            if (seqChar == '?' || inputChar == '?')
                continue;
            if (inputChar != seqChar)
                return false;
        }
        return true;
    }
}
