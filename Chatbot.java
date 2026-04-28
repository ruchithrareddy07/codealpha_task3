import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class Chatbot extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private static Map<String, String> responses = new HashMap<>();

    static {
        // Rule-based responses for FAQs
        responses.put("hello", "Hi there! How can I help you?");
        responses.put("hi", "Hello! What can I do for you?");
        responses.put("how are you", "I'm doing well, thank you! How about you?");
        responses.put("what is java", "Java is a high-level, object-oriented programming language developed by Sun Microsystems.");
        responses.put("what is ai", "AI stands for Artificial Intelligence, which is the simulation of human intelligence in machines.");
        responses.put("bye", "Goodbye! Have a great day!");
        responses.put("thank you", "You're welcome!");
        responses.put("help", "I can answer questions about Java, AI, and general topics. Try asking me something!");
    }

    public Chatbot() {
        // Set up GUI
        setTitle("AI Chatbot - CodeAlpha Task 3");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Action listener for send button
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userInput = inputField.getText().trim();
                if (!userInput.isEmpty()) {
                    chatArea.append("You: " + userInput + "\n");
                    String response = getResponse(userInput);
                    chatArea.append("Bot: " + response + "\n\n");
                    inputField.setText("");
                }
            }
        });

        // Enter key listener
        inputField.addActionListener(sendButton.getActionListeners()[0]);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Simple NLP: keyword matching with normalization
    private String getResponse(String input) {
        String lowerInput = input.toLowerCase();
        // Normalize common abbreviations and remove punctuation
        String normalized = lowerInput
            .replace("r", "are")
            .replace("u", "you")
            .replace("?", "")
            .replace("!", "")
            .replace(".", "")
            .trim();
        for (String key : responses.keySet()) {
            if (normalized.contains(key)) {
                return responses.get(key);
            }
        }
        // If no match, provide a default response
        return "I'm sorry, I don't understand that. Can you rephrase or ask about Java, AI, or general topics?";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Chatbot());
    }
}