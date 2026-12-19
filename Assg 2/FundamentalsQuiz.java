import javax.swing.*;
import java.awt.*;

public class FundamentalsQuiz extends JFrame {

    private final String[] questions = {
        "What does CPU stand for?",
        "Which of the following is an input device?",
        "Which memory is volatile?",
        "1 Kilobyte (KB) is equal to:",
        "Which of the following is system software?",
        "What is the brain of the computer?",
        "Which number system do computers use internally?",
        "Which of these is an output device?",
        "What does ALU stand for?",
        "Which of the following is a secondary storage device?"
    };

    private final String[][] options = {
        {"Central Processing Unit", "Computer Personal Unit", "Central Program Utility", "Control Processing User"},
        {"Monitor", "Printer", "Keyboard", "Speaker"},
        {"ROM", "RAM", "Hard Disk", "DVD"},
        {"1000 Bytes", "1024 Bytes", "1024 Bits", "1000 Bits"},
        {"MS Word", "Operating System", "Photoshop", "Web Browser"},
        {"Monitor", "Hard Disk", "CPU", "Mouse"},
        {"Decimal", "Octal", "Hexadecimal", "Binary"},
        {"Scanner", "Microphone", "Plotter", "Joystick"},
        {"Arithmetic Logic Unit", "Array Logic Unit", "Application Logic Utility", "Arithmetic Long Unit"},
        {"Cache", "Register", "RAM", "Hard Disk"}
    };

    // Index of the correct option for each question (0 to 3)
    private final int[] answers = {0, 2, 1, 1, 1, 2, 3, 2, 0, 3};

    // Stores the user's choices (-1 means not answered)
    private final int[] selected = new int[questions.length];

    private int current = 0;

    private final JLabel numberLabel = new JLabel();
    private final JLabel questionLabel = new JLabel();
    private final JRadioButton[] radios = new JRadioButton[4];
    private final ButtonGroup group = new ButtonGroup();
    private final JButton prevButton = new JButton("Previous");
    private final JButton nextButton = new JButton("Next");

    public FundamentalsQuiz() {
        super("Fundamentals of Computer - MCQ Quiz");

        JPanel main = new JPanel(new BorderLayout(10, 15));
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Top: question number and question
        JPanel top = new JPanel(new GridLayout(2, 1, 0, 8));
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        top.add(numberLabel);
        top.add(questionLabel);
        main.add(top, BorderLayout.NORTH);

        // Center: four radio buttons
        JPanel center = new JPanel(new GridLayout(4, 1, 0, 5));
        for (int i = 0; i < radios.length; i++) {
            radios[i] = new JRadioButton();
            radios[i].setFont(new Font("SansSerif", Font.PLAIN, 14));
            group.add(radios[i]);   // only one can be selected
            center.add(radios[i]);
        }
        main.add(center, BorderLayout.CENTER);

        // Bottom: navigation buttons
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(prevButton);
        bottom.add(nextButton);
        main.add(bottom, BorderLayout.SOUTH);

        prevButton.addActionListener(e -> {
            saveAnswer();
            current--;
            showQuestion();
        });

        nextButton.addActionListener(e -> {
            saveAnswer();
            if (selected[current] == -1) {
                JOptionPane.showMessageDialog(this, "Please select an option.");
                return;
            }
            if (current < questions.length - 1) {
                current++;
                showQuestion();
            } else {
                showResult();
            }
        });

        add(main);
        restart();

        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void showQuestion() {
        numberLabel.setText("Question " + (current + 1) + " of " + questions.length);
        questionLabel.setText(questions[current]);

        group.clearSelection();
        for (int i = 0; i < radios.length; i++) {
            radios[i].setText(options[current][i]);
        }
        if (selected[current] != -1) {
            radios[selected[current]].setSelected(true);
        }

        prevButton.setEnabled(current > 0);
        nextButton.setText(current == questions.length - 1 ? "Submit" : "Next");
    }

    private void saveAnswer() {
        for (int i = 0; i < radios.length; i++) {
            if (radios[i].isSelected()) {
                selected[current] = i;
            }
        }
    }

    private void showResult() {
        int score = 0;
        StringBuilder review = new StringBuilder();

        for (int i = 0; i < questions.length; i++) {
            boolean correct = selected[i] == answers[i];
            if (correct) {
                score++;
            }
            review.append(i + 1).append(". ").append(questions[i])
                  .append("\n   Your answer: ").append(options[i][selected[i]])
                  .append(correct ? "  (Correct)" : "  (Wrong)");
            if (!correct) {
                review.append("\n   Correct answer: ").append(options[i][answers[i]]);
            }
            review.append("\n\n");
        }

        String header = "Your score: " + score + " / " + questions.length
                + "  (" + (score * 100 / questions.length) + "%)\n\n";

        JTextArea area = new JTextArea(header + review, 15, 45);
        area.setEditable(false);
        area.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Quiz Result", JOptionPane.INFORMATION_MESSAGE);

        int again = JOptionPane.showConfirmDialog(this, "Do you want to try again?",
                "Restart", JOptionPane.YES_NO_OPTION);
        if (again == JOptionPane.YES_OPTION) {
            restart();
        } else {
            dispose();
        }
    }

    private void restart() {
        for (int i = 0; i < selected.length; i++) {
            selected[i] = -1;
        }
        current = 0;
        showQuestion();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FundamentalsQuiz().setVisible(true));
}
}