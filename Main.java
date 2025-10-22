package quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class Main extends JFrame {
    private static final String CARD_HOME = "HOME";
    private static final String CARD_QUIZ = "QUIZ";
    private static final String CARD_RESULT = "RESULT";

    // State
    private QuizEngine engine;

    // Layout
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel root = new JPanel(cardLayout);

    // Home UI
    private final JPanel homePanel = new JPanel(new GridBagLayout());
    private final JButton normalBtn = new JButton("Normal Mode");
    private final JButton storyBtn = new JButton("Story Mode");

    // Quiz UI
    private final JPanel quizPanel = new JPanel(new BorderLayout(12, 12));
    private final JLabel questionLabel = new JLabel("Question will appear here");
    private final JRadioButton[] optionButtons = new JRadioButton[] {
        new JRadioButton(), new JRadioButton(), new JRadioButton(), new JRadioButton()
    };
    private final ButtonGroup optionsGroup = new ButtonGroup();
    private final JButton nextBtn = new JButton("Next");
    private final JButton submitBtn = new JButton("Submit");
    private final JLabel helperLabel = new JLabel(""); // for Story Mode lives

    // Result UI
    private final JPanel resultPanel = new JPanel(new GridBagLayout());
    private final JLabel resultLabel = new JLabel("Your score: 0");
    private final JLabel storyEndingLabel = new JLabel("");
    private final JButton playAgainBtn = new JButton("Play Again");

    public Main() {
        super("Mood-Based Quiz System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 480);
        setLocationRelativeTo(null);

        buildHome();
        buildQuiz();
        buildResult();

        root.add(homePanel, CARD_HOME);
        root.add(quizPanel, CARD_QUIZ);
        root.add(resultPanel, CARD_RESULT);
        setContentPane(root);

        wireEvents();
    }

    private void buildHome() {
        var c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.insets = new Insets(8, 8, 8, 8);
        JLabel title = new JLabel("Mood-Based Quiz System");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        homePanel.add(title, c);

        c.gridy++;
        homePanel.add(normalBtn, c);

        c.gridy++;
        homePanel.add(storyBtn, c);
    }

    private void buildQuiz() {
        JPanel top = new JPanel(new BorderLayout());
        questionLabel.setFont(questionLabel.getFont().deriveFont(Font.BOLD, 16f));
        top.add(questionLabel, BorderLayout.CENTER);
        top.add(helperLabel, BorderLayout.EAST);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        for (JRadioButton rb : optionButtons) {
            rb.setAlignmentX(Component.LEFT_ALIGNMENT);
            optionsGroup.add(rb);
            center.add(rb);
            center.add(Box.createVerticalStrut(6));
        }

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(nextBtn);
        bottom.add(submitBtn);

        quizPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        quizPanel.add(top, BorderLayout.NORTH);
        quizPanel.add(center, BorderLayout.CENTER);
        quizPanel.add(bottom, BorderLayout.SOUTH);
    }

    private void buildResult() {
        var c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.insets = new Insets(8, 8, 8, 8);

        resultLabel.setFont(resultLabel.getFont().deriveFont(Font.BOLD, 18f));
        resultPanel.add(resultLabel, c);

        c.gridy++;
        storyEndingLabel.setFont(storyEndingLabel.getFont().deriveFont(14f));
        resultPanel.add(storyEndingLabel, c);

        c.gridy++;
        resultPanel.add(playAgainBtn, c);
    }

    private void wireEvents() {
        normalBtn.addActionListener((ActionEvent e) -> startMode(new NormalMode()));
        storyBtn.addActionListener((ActionEvent e) -> startMode(new StoryMode()));

        nextBtn.addActionListener((ActionEvent e) -> {
            handleAnswerAndAdvance(false);
        });

        submitBtn.addActionListener((ActionEvent e) -> {
            handleAnswerAndAdvance(true);
        });

        playAgainBtn.addActionListener((ActionEvent e) -> {
            engine = null;
            cardLayout.show(root, CARD_HOME);
        });
    }

    private void startMode(QuizEngine newEngine) {
        this.engine = newEngine;
        try {
            engine.loadQuestions();
            if (engine.totalQuestions() == 0) {
                JOptionPane.showMessageDialog(this, "No questions found. Please seed the database.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            engine.startQuiz();
            // Story helper label
            if (engine instanceof StoryMode sm) {
                helperLabel.setText("Lives: " + sm.getLives());
                JOptionPane.showMessageDialog(this, sm.getStoryContext(), "Story Intro", JOptionPane.INFORMATION_MESSAGE);
            } else {
                helperLabel.setText("");
            }
            showCurrentQuestion();
            cardLayout.show(root, CARD_QUIZ);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int getSelectedOptionIndex() {
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) return i;
        }
        return -1;
    }

    private void handleAnswerAndAdvance(boolean forceSubmit) {
        if (engine == null) return;
        int sel = getSelectedOptionIndex();
        if (sel == -1) {
            JOptionPane.showMessageDialog(this, "Please select an option.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (engine instanceof StoryMode sm) {
            engine.submitAnswer(sel);
            helperLabel.setText("Lives: " + sm.getLives());
            if (sm.isGameOver() || !engine.hasNext() || forceSubmit) {
                showResults(sm.endingMessage());
                return;
            }
        } else {
            engine.submitAnswer(sel);
            if (!engine.hasNext() || forceSubmit) {
                showResults(null);
                return;
            }
        }

        optionsGroup.clearSelection();
        showCurrentQuestion();
    }

    private void showCurrentQuestion() {
        Question q = engine.getCurrentQuestion();
        if (q == null) return;
        questionLabel.setText("<html><body style='width:600px'>" + q.getText() + "</body></html>");
        String[] opts = q.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText(opts[i]);
        }
    }

    private void showResults(String storyEnding) {
        int score = engine.calculateScore();
        resultLabel.setText("Your score: " + score + " / " + engine.totalQuestions());
        if (engine instanceof StoryMode && storyEnding != null) {
            storyEndingLabel.setText("<html><body style='width:600px'>" + storyEnding + "</body></html>");
        } else {
            storyEndingLabel.setText("");
        }
        cardLayout.show(root, CARD_RESULT);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
