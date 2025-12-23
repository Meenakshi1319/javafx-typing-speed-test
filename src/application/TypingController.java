package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class TypingController {

    @FXML
    private Label textLabel;

    @FXML
    private TextArea typingArea;

    @FXML
    private Button startButton;

    @FXML
    private Label resultLabel;

    private final String sampleText =
            "JavaFX is a powerful framework for building desktop applications.";

    private long startTime;
    private boolean running = false;

    @FXML
    public void initialize() {
        textLabel.setText(sampleText);
        typingArea.clear();
        typingArea.setDisable(true);
        resultLabel.setText("Click Start Test to begin");
    }

    @FXML
    private void startTest() {
        typingArea.clear();
        typingArea.setDisable(false);
        typingArea.requestFocus();
        resultLabel.setText("");
        startTime = System.currentTimeMillis();
        running = true;
    }

    @FXML
    private void checkTyping() {
        if (!running) return;

        String typedText = typingArea.getText();

        if (typedText.equals(sampleText)) {
            long endTime = System.currentTimeMillis();

            double timeMinutes =
                    (endTime - startTime) / 1000.0 / 60.0;

            int words = sampleText.split(" ").length;
            int wpm = (int) (words / timeMinutes);

            resultLabel.setText("Completed! WPM: " + wpm);
            typingArea.setDisable(true);
            running = false;
        }
    }
}
