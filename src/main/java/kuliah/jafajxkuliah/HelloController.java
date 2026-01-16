package kuliah.jafajxkuliah;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private TextField tfNama;

    @FXML
    private PasswordField pfPassword;

    @FXML
    private ComboBox<String> cbJurusan;

    @FXML
    private RadioButton rbL;

    @FXML
    private RadioButton rbP;

    @FXML
    private CheckBox cbSetuju;

    private ToggleGroup genderGroup;

    @FXML
    public void initialize() {
        // Isi ComboBox
        cbJurusan.getItems().addAll("TI", "SI", "MI");

        // Set ToggleGroup RadioButton
        genderGroup = new ToggleGroup();
        rbL.setToggleGroup(genderGroup);
        rbP.setToggleGroup(genderGroup);
    }

    @FXML
    private void handleSimpan() {
        if (tfNama.getText().isEmpty()) {
            showAlert("Nama tidak boleh kosong", Alert.AlertType.ERROR);
        } else {
            showAlert("Data berhasil disimpan", Alert.AlertType.INFORMATION);
        }
    }

    private void showAlert(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setContentText(msg);
        alert.show();
    }
}
