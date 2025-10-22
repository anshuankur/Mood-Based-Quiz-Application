package quiz;

import java.util.Arrays;

public class Question {
    private final String text;
    private final String[] options; // exactly 4 options
    private final int answerIndex;  // 0-based index into options

    public Question(String text, String[] options, int answerIndex) {
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException("Options must contain exactly 4 items.");
        }
        if (answerIndex < 0 || answerIndex > 3) {
            throw new IllegalArgumentException("answerIndex must be in range [0..3]");
        }
        this.text = text;
        this.options = Arrays.copyOf(options, options.length);
        this.answerIndex = answerIndex;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return Arrays.copyOf(options, options.length);
    }

    public int getAnswerIndex() {
        return answerIndex;
    }

    // Checks if the selected 0-based index is correct
    public boolean isCorrect(int choiceIndex) {
        return choiceIndex == answerIndex;
    }

    // For debugging or CLI display
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append("Q: ").append(text).append("\n");
        for (int i = 0; i < options.length; i++) {
            sb.append("  ").append(i + 1).append(". ").append(options[i]).append("\n");
        }
        return sb.toString();
    }
}
