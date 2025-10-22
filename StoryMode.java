package quiz;

import java.sql.SQLException;

public class StoryMode extends QuizEngine {
    private String storyContext =
        "You wake up in a tranquil forest where choices shape your path. " +
        "Answer correctly to progress; each mistake costs a life. " +
        "Reach the end to reveal your story's ending.";
    private int lives = 3;

    public String getStoryContext() {
        return storyContext;
    }

    public int getLives() {
        return lives;
    }

    @Override
    public void loadQuestions() throws SQLException {
        loadFromDbByMode("STORY");
    }

    @Override
    public void startQuiz() {
        super.startQuiz();
        lives = 3;
    }

    @Override
    public void submitAnswer(int selectedIndex) {
        Question q = getCurrentQuestion();
        if (q == null) return;

        if (q.isCorrect(selectedIndex)) {
            score += 1;
        } else {
            lives = Math.max(0, lives - 1);
        }
        // Move to next question if lives remain, else fast-forward to end
        if (lives > 0) {
            currentIndex += 1;
        } else {
            // End quiz early
            currentIndex = questions.size();
        }
    }

    public boolean isGameOver() {
        return lives <= 0 || currentIndex >= questions.size();
    }

    public String endingMessage() {
        if (lives <= 0) {
            return "Your journey ends here. Reflect and return stronger.";
        }
        return "You navigated the forest with wisdom. A calm horizon awaits you.";
    }
}
