package com.example;

import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableColumn<Koltseg, Integer> IdColumn;

    @FXML
    private Button addButton;

    @FXML
    private TableColumn<Koltseg, String> chefNameColumn;

    @FXML
    private TableView<Koltseg> chefTable;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableColumn<Koltseg, LocalDate> datumColumn;

    @FXML
    private TableColumn<Koltseg, String> kategoriaColumn;

    @FXML
    private ComboBox<String> kategoriaComboBox;

    @FXML
    private TextArea megjegyzesArea;

    @FXML
    private TableColumn<Koltseg, String> megjegyzesColumn;

    @FXML
    private TableColumn<Koltseg, Double> osszegColumn;

    @FXML
    private TextField osszegField;

    @FXML
    private TextField sefNevField;

    private Storage storage = new Storage();
    private ObservableList<Koltseg> koltsegLista;

    @FXML
    public void initialize() {
        IdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        chefNameColumn.setCellValueFactory(new PropertyValueFactory<>("chefname"));
        datumColumn.setCellValueFactory(new PropertyValueFactory<>("datum"));
        kategoriaColumn.setCellValueFactory(new PropertyValueFactory<>("kategoria"));
        osszegColumn.setCellValueFactory(new PropertyValueFactory<>("osszeg"));
        megjegyzesColumn.setCellValueFactory(new PropertyValueFactory<>("megjegyzes"));

        kategoriaComboBox.setItems(FXCollections.observableArrayList(
            "Travel", "Ingredients", "Accommodation", "Equipment", "Other"
        ));

        koltsegLista = FXCollections.observableArrayList(storage.readKoltsegek());
        chefTable.setItems(koltsegLista);
    }

    @FXML
    void onClickAdd(ActionEvent event) {
        if (sefNevField.getText().isEmpty() || 
            datePicker.getValue() == null || 
            kategoriaComboBox.getValue() == null || 
            osszegField.getText().isEmpty()) {
            System.err.println("Hiba: Minden kötelező mezőt ki kell tölteni!");
            return;
        }

        try {
            String chefname = sefNevField.getText().trim();
            LocalDate datum = datePicker.getValue();
            String kategoria = kategoriaComboBox.getValue();
            double osszeg = Double.parseDouble(osszegField.getText().trim());
            
            String megjegyzes = megjegyzesArea.getText() != null ? megjegyzesArea.getText().trim() : "";

            int ujId = koltsegLista.stream()
                    .mapToInt(Koltseg::getId)
                    .max()
                    .orElse(0) + 1;

            Koltseg ujKoltseg = new Koltseg(ujId, chefname, datum, kategoria, osszeg, megjegyzes);

            koltsegLista.add(ujKoltseg);

            saveKoltsegekToCSV(koltsegLista);

            sefNevField.clear();
            datePicker.setValue(null);
            kategoriaComboBox.setValue(null);
            osszegField.clear();
            megjegyzesArea.clear();

            System.out.println("Új költség sikeresen hozzáadva és elmentve! ID: " + ujId);

        } catch (NumberFormatException e) {
            System.err.println("Hiba: Az összeg mezőbe csak számot szabad írni!");
        }
    }

    private void saveKoltsegekToCSV(List<Koltseg> lista) {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream("chef_koltsegek_2025.csv"), StandardCharsets.UTF_8))) {
            
            pw.println("id;chefname;datum;kategoria;osszeg;megjegyzes");
            
            for (Koltseg k : lista) {
                pw.println(k.getId() + ";" +
                           k.getChefname() + ";" +
                           k.getDatum() + ";" +
                           k.getKategoria() + ";" +
                           k.getOsszeg() + ";" +
                           k.getMegjegyzes());
            }
        } catch (Exception e) {
            System.err.println("Hiba történt a CSV fájl mentésekor: " + e.getMessage());
        }
    }

}
