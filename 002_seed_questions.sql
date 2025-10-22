USE quizdb;

-- NORMAL mode (5)
INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, mode) VALUES
('Which emotion is often associated with calm breathing exercises?', 'Anger', 'Calm', 'Fear', 'Surprise', 2, 'NORMAL'),
('A short walk outside can most likely help you feel more...', 'Stressed', 'Dizzy', 'Relaxed', 'Angry', 3, 'NORMAL'),
('Listening to your favorite song can improve your...', 'Homework load', 'Mood', 'Weather', 'Screen brightness', 2, 'NORMAL'),
('Writing down worries can help you...', 'Forget how to write', 'Increase anxiety', 'Organize thoughts', 'Run faster', 3, 'NORMAL'),
('Which habit often supports better sleep and mood?', 'Caffeine at midnight', 'Scrolling in bed', 'Regular bedtime', 'Skipping meals', 3, 'NORMAL');

-- STORY mode (5)
INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, mode) VALUES
('You find a quiet clearing. What helps you focus?', 'Deep breaths', 'Yelling loudly', 'Ignoring the moment', 'Running away', 1, 'STORY'),
('A stream flows nearby. What soothes your mind?', 'Staring at the phone', 'Comparing yourself', 'Mindful listening', 'Counting likes', 3, 'STORY'),
('A path splits in two. Which guides you?', 'Rumors', 'Gratitude', 'Self-criticism', 'Guessing wildly', 2, 'STORY'),
('Clouds gather. What keeps you steady?', 'Catastrophizing', 'Name 3 things you see', 'Blaming others', 'Doomscrolling', 2, 'STORY'),
('You reach the hilltop. What anchors your mood?', 'Grounding exercise', 'Skipping breakfast', 'All-nighters', 'Arguing online', 1, 'STORY');
