package quiz;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class QuizEngine {
    protected final List<Question> questions = new ArrayList<>();
    protected int score = 0;
    protected int currentIndex = 0;

    // Load questions for the specific mode (implemented by subclasses)
    public abstract void loadQuestions() throws SQLException;

    // Basic start method to reset state; subclasses can extend/override
    public void startQuiz() {
        score = 0;
        currentIndex = 0;
    }

    // Calculate score (simple return; hook for more advanced policies)
    public int calculateScore() {
        return score;
    }

    public boolean hasNext() {
        return currentIndex < questions.size();
    }

    public Question getCurrentQuestion() {
        if (!hasNext()) return null;
        return questions.get(currentIndex);
    }

    // Default answer submission for Normal Mode; StoryMode will override as needed
    public void submitAnswer(int selectedIndex) {
        Question q = getCurrentQuestion();
        if (q == null) return;
        if (q.isCorrect(selectedIndex)) {
            score += 1;
        }
        currentIndex += 1;
    }

    // Helper to map a ResultSet row into a Question
    protected Question mapRowToQuestion(ResultSet rs) throws SQLException {
        String text = rs.getString("question_text");
        String[] options = new String[] {
            rs.getString("option1"),
            rs.getString("option2"),
            rs.getString("option3"),
            rs.getString("option4")
        };
        // DB stores 1..4; convert to 0-based
        int correctIndex = Math.max(1, Math.min(4, rs.getInt("correct_option"))) - 1;
        return new Question(text, options, correctIndex);
    }

    // Template DB loader for a given mode
    protected void loadFromDbByMode(String mode) throws SQLException {
        questions.clear();
        String sql = "SELECT question_text, option1, option2, option3, option4, correct_option " +
                     "FROM questions WHERE mode = ? ORDER BY id ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    questions.add(mapRowToQuestion(rs));
                }
            }
        }
    }

    public int totalQuestions() {
        return questions.size();
    }
}
