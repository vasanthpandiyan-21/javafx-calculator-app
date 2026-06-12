package calculater;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FXMLDocumentController implements Initializable {

    @FXML
    private TextField display;

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        display.setText("0");
    }

    @FXML
    private void numbers(ActionEvent event) {
        Button btn = (Button) event.getSource();
        String value = btn.getText();

        if (startNewNumber) {
            display.setText(value);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + value);
        }
    }

    @FXML
    private void operators(ActionEvent event) {
        Button btn = (Button) event.getSource();
        operator = btn.getText();
        firstNumber = Double.parseDouble(display.getText());
        startNewNumber = true;
    }

    @FXML
    private void equals(ActionEvent event) {
        double secondNumber = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    display.setText("Error");
                    return;
                }
                break;
        }

        display.setText(String.valueOf(result));
        startNewNumber = true;
    }

    @FXML
    private void clear(ActionEvent event) {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }
}
