package quiz;

import java.sql.SQLException;

public class NormalMode extends QuizEngine {

    @Override
    public void loadQuestions() throws SQLException {
        loadFromDbByMode("NORMAL");
    }

    @Override
    public void startQuiz() {
        super.startQuiz();
        // Additional setup for Normal Mode could go here
    }

    // Uses default submitAnswer and scoring from base class
}
