package converter.controller;

import converter.model.ConverterModel;
import converter.util.InputValidator;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ConverterController implements Initializable {

    @FXML
    private TextField valueField;

    @FXML
    private ComboBox<String> fromComboBox;

    @FXML
    private ComboBox<String> toComboBox;

    @FXML
    private Label resultLabel;

    private final ConverterModel model = new ConverterModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fromComboBox.getItems().setAll(model.getUnits());
        toComboBox.getItems().setAll(model.getUnits());

        fromComboBox.setValue(ConverterModel.DAYS);
        toComboBox.setValue(ConverterModel.HOURS);

        showInfo(
                "\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438 " +
                "\u0432\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0435\u0434\u0438\u043d\u0438\u0446\u044b " +
                "\u0438\u0437\u043c\u0435\u0440\u0435\u043d\u0438\u044f.\n" +
                "\u0414\u043e\u043f\u043e\u043b\u043d\u0438\u0442\u0435\u043b\u044c\u043d\u043e \u0431\u0443\u0434\u0443\u0442 " +
                "\u043f\u043e\u043a\u0430\u0437\u0430\u043d\u044b Unix Timestamp, " +
                "\u0447\u0435\u043b\u043e\u0432\u0435\u043a\u043e\u0447\u0438\u0442\u0430\u0435\u043c\u044b\u0439 " +
                "\u0444\u043e\u0440\u043c\u0430\u0442 \u0438 \u0434\u0430\u0442\u0430/\u0432\u0440\u0435\u043c\u044f."
        );
    }

    @FXML
    private void handleConvert() {
        String input = valueField.getText();

        if (InputValidator.isEmpty(input)) {
            showError("\u041e\u0448\u0438\u0431\u043a\u0430: \u043f\u043e\u043b\u0435 \u0432\u0432\u043e\u0434\u0430 " +
                    "\u043f\u0443\u0441\u0442\u043e\u0435.");
            return;
        }

        if (!InputValidator.isNumeric(input)) {
            showError("\u041e\u0448\u0438\u0431\u043a\u0430: \u0432\u0432\u0435\u0434\u0438\u0442\u0435 " +
                    "\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u043e\u0435 \u0447\u0438\u0441\u043b\u043e. " +
                    "\u0420\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u044b \u0444\u043e\u0440\u043c\u0430\u0442\u044b " +
                    "1.5 \u0438 1,5.");
            return;
        }

        if (!InputValidator.isPositive(input)) {
            showError("\u041e\u0448\u0438\u0431\u043a\u0430: \u0447\u0438\u0441\u043b\u043e \u0434\u043e\u043b\u0436\u043d\u043e " +
                    "\u0431\u044b\u0442\u044c \u0431\u043e\u043b\u044c\u0448\u0435 0.");
            return;
        }

        if (!InputValidator.isWithinMax(input, ConverterModel.MAX_INPUT_VALUE)) {
            showError("\u041e\u0448\u0438\u0431\u043a\u0430: \u0447\u0438\u0441\u043b\u043e \u0441\u043b\u0438\u0448\u043a\u043e\u043c " +
                    "\u0431\u043e\u043b\u044c\u0448\u043e\u0435. \u041c\u0430\u043a\u0441\u0438\u043c\u0443\u043c: "
                    + model.formatNumber(ConverterModel.MAX_INPUT_VALUE) + ".");
            return;
        }

        String fromUnit = fromComboBox.getValue();
        String toUnit = toComboBox.getValue();

        if (fromUnit == null || toUnit == null) {
            showError("\u041e\u0448\u0438\u0431\u043a\u0430: \u0432\u044b\u0431\u0435\u0440\u0438\u0442\u0435 " +
                    "\u0435\u0434\u0438\u043d\u0438\u0446\u044b \u0438\u0437\u043c\u0435\u0440\u0435\u043d\u0438\u044f.");
            return;
        }

        double value = InputValidator.parseDouble(input);

        try {
            showInfo(model.buildDetailedResult(value, fromUnit, toUnit));
        } catch (IllegalArgumentException exception) {
            showError("\u041e\u0448\u0438\u0431\u043a\u0430: " + exception.getMessage());
        }
    }

    private void showError(String message) {
        resultLabel.setStyle(
                "-fx-text-fill: #b42318;" +
                "-fx-background-color: #fff1f3;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 14;"
        );
        resultLabel.setText(message);
    }

    private void showInfo(String message) {
        resultLabel.setStyle(
                "-fx-text-fill: #0f172a;" +
                "-fx-background-color: #eff6ff;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 14;"
        );
        resultLabel.setText(message);
    }
}
