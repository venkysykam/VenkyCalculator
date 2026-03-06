import javax.swing.*;
import java.awt.*;

public class Calculator extends JFrame {
    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Display Panel
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setText("0");
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        mainPanel.add(display, BorderLayout.NORTH);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBackground(new Color(240, 240, 240));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C", "DEL", "()", "√"
        };

        for (String buttonText : buttons) {
            JButton button = createButton(buttonText);
            buttonPanel.add(button);
        }

        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        add(mainPanel);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Color coding
        if (text.matches("[0-9.]")) {
            button.setBackground(new Color(255, 255, 255));
            button.setForeground(Color.BLACK);
        } else if (text.equals("=")) {
            button.setBackground(new Color(76, 175, 80));
            button.setForeground(Color.WHITE);
        } else if (text.equals("C") || text.equals("DEL")) {
            button.setBackground(new Color(244, 67, 54));
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(new Color(255, 152, 0));
            button.setForeground(Color.WHITE);
        }

        button.addActionListener(e -> handleButtonClick(text));
        return button;
    }

    private void handleButtonClick(String text) {
        String currentText = display.getText();

        switch (text) {
            case "C":
                display.setText("0");
                firstNumber = 0;
                operator = "";
                isNewNumber = true;
                break;

            case "DEL":
                if (currentText.length() > 1) {
                    display.setText(currentText.substring(0, currentText.length() - 1));
                } else {
                    display.setText("0");
                }
                break;

            case "=":
                if (!operator.isEmpty()) {
                    double secondNumber = Double.parseDouble(currentText);
                    double result = calculate(firstNumber, secondNumber, operator);
                    display.setText(formatResult(result));
                    firstNumber = result;
                    operator = "";
                    isNewNumber = true;
                }
                break;

            case "+":
            case "-":
            case "*":
            case "/":
                if (!currentText.equals("0")) {
                    firstNumber = Double.parseDouble(currentText);
                }
                operator = text;
                isNewNumber = true;
                break;

            case "√":
                double num = Double.parseDouble(currentText);
                display.setText(formatResult(Math.sqrt(num)));
                isNewNumber = true;
                break;

            case "()":
                if (currentText.equals("0")) {
                    display.setText("(");
                } else {
                    display.setText(currentText + ")");
                }
                break;

            default:
                if (isNewNumber) {
                    display.setText(text);
                    isNewNumber = false;
                } else {
                    if (text.equals(".") && currentText.contains(".")) {
                        return;
                    }
                    display.setText(currentText + text);
                }
                break;
        }
    }

    private double calculate(double num1, double num2, String op) {
        switch (op) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if (num2 == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!", "Error", JOptionPane.ERROR_MESSAGE);
                    return 0;
                }
                return num1 / num2;
            default:
                return 0;
        }
    }

    private String formatResult(double num) {
        if (num == (long) num) {
            return String.format("%d", (long) num);
        } else {
            return String.format("%.2f", num);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}