/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Surah;

/**
 * FXML Controller class
 *
 * @author H P
 */
public class BacaanAlQuranController implements Initializable {

    @FXML
    private TextField txtSurah;
    @FXML
    private TextField txtAyat;
    @FXML
    private DatePicker datePickerTanggal;
    @FXML
    private TableView<Surah> tvSurah;
    @FXML
    private TableColumn<Surah, String> colSurah;
    @FXML
    private TableColumn<Surah, Integer> colAyat;
    @FXML
    private TableColumn<Surah, LocalDate> colTanggal;
    
    private ObservableList<Surah> dataSurah;



    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dataSurah = FXCollections.observableArrayList();
        // Setup TableView Columns (Mencocokkan nama Property di Model)
        // Note: Gunakan "nim" dan "nama" karena kita membuat Getter untuk Property-nya di Mahasiswa.java
        colSurah.setCellValueFactory(new PropertyValueFactory<>("surah"));
        colAyat.setCellValueFactory(new PropertyValueFactory<>("ayat"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
    
        //Bind data ke TableView
        tvSurah.setItems(dataSurah);
        
        //Tambahkan Listener untuk menampilkan detail saat baris dipilih
        tvSurah.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> showSurahDetails(newValue));

    }    
    
     private void showSurahDetails(Surah surah) {
        if (surah != null) {
            txtSurah.setText(surah.getSurah());
            txtAyat.setText(String.valueOf(surah.getAyat()));
            datePickerTanggal.setValue(surah.getTanggal());
        } else {
            txtSurah.setText("");
            txtAyat.setText("");
            datePickerTanggal.setValue(null);
        }
    }


    @FXML
    private void handleAddSurah(ActionEvent event) {
        String surah = txtSurah.getText();
        String ayatText = txtAyat.getText();
        LocalDate tanggal = datePickerTanggal.getValue();

        if (surah.isEmpty() || ayatText.isEmpty() || tanggal==null) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Surah, ayat, dan tanggal tidak boleh kosong.");
            return;
        }
        
        int ayat;
        try {
            ayat = Integer.parseInt(ayatText);
        }
        catch (NumberFormatException e){
            showAlert(Alert.AlertType.ERROR, "Format salah.", "Ayat harus berupa angka.");
            return;
        }
        
        Surah baru = new Surah(surah, ayat, tanggal);
        dataSurah.add(baru);
        clearFields();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data bacaan berhasil ditambahkan.");
        }

    
    @FXML
    private void handleEditSurah(ActionEvent event) {
        Surah selectedSurah = tvSurah.getSelectionModel().getSelectedItem();

        if (selectedSurah != null) {
            try {
            selectedSurah.setSurah(txtSurah.getText()); 
            selectedSurah.setAyat(Integer.parseInt(txtAyat.getText())); 
            selectedSurah.setTanggal(datePickerTanggal.getValue());

            tvSurah.refresh();
            
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data bacaan berhasil diubah.");
            }
            catch(NumberFormatException e){
                showAlert(Alert.AlertType.ERROR, "Format salah.", "Ayat harus berupa angka.");
            }
        }
        else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih bacaan yang ingin diubah.");
        }
    }

    @FXML
    private void handleDeleteSurah(ActionEvent event) {
         Surah selectedSurah = tvSurah.getSelectionModel().getSelectedItem();

        if (selectedSurah != null) {
            dataSurah.remove(selectedSurah);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data bacaan berhasil dihapus.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih bacaan yang ingin dihapus.");
        }

    }

      private void clearFields() {
        txtSurah.clear();
        txtAyat.clear();
        datePickerTanggal.setValue(null);
        tvSurah.getSelectionModel().clearSelection();
    }
    
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    
}
