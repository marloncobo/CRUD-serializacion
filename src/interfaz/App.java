package interfaz;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import modelo.Empleado;
import modelo.Cargo;
import persistencia.Archivo;

import java.util.ArrayList;

public class App extends Application {
    private ArrayList<Empleado> empleados;
    private ListView<String> listaView;
    private int nextId = 1;

    @Override
    public void start(Stage stage) {
        empleados = Archivo.cargar();
        listaView = new ListView<>();
        actualizarLista();

        if (!empleados.isEmpty()) {
            int maxId = empleados.stream().mapToInt(Empleado::getId).max().orElse(0);
            nextId = maxId + 1;
        }

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        TextField txtEdad = new TextField();
        txtEdad.setPromptText("Edad");

        ComboBox<Cargo> cmbCargo = new ComboBox<>();
        cmbCargo.getItems().setAll(Cargo.values());
        cmbCargo.setPromptText("Cargo");

        Button btnAgregar = new Button("Agregar");
        btnAgregar.setOnAction(e -> {
            try {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    mostrarAlerta("Error", "El nombre no puede estar vacío.");
                    return;
                }
                int edad = Integer.parseInt(txtEdad.getText().trim());
                if (edad < 0) {
                    mostrarAlerta("Error", "La edad no puede ser negativa.");
                    return;
                }
                Cargo cargo = cmbCargo.getValue();
                if (cargo == null) {
                    mostrarAlerta("Error", "Debes seleccionar un cargo.");
                    return;
                }

                empleados.add(new Empleado(nextId++, nombre, edad, cargo));
                actualizarLista();
                Archivo.guardar(empleados);

                txtNombre.clear();
                txtEdad.clear();
                cmbCargo.setValue(null);
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "La edad debe ser un número.");
            }
        });

        Button btnActualizar = new Button("Actualizar seleccionado");
        btnActualizar.setOnAction(e -> {
            int idx = listaView.getSelectionModel().getSelectedIndex();
            if (idx < 0) {
                mostrarAlerta("Atención", "Selecciona un elemento para actualizar.");
                return;
            }
            try {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    mostrarAlerta("Error", "El nombre no puede estar vacío.");
                    return;
                }
                int edad = Integer.parseInt(txtEdad.getText().trim());
                Cargo cargo = cmbCargo.getValue();
                if (cargo == null) {
                    mostrarAlerta("Error", "Debes seleccionar un cargo.");
                    return;
                }

                int idActual = empleados.get(idx).getId();
                empleados.set(idx, new Empleado(idActual, nombre, edad, cargo));

                actualizarLista();
                listaView.getSelectionModel().select(idx);
                Archivo.guardar(empleados);

                txtNombre.clear();
                txtEdad.clear();
                cmbCargo.setValue(null);
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "La edad debe ser un número.");
            }
        });

        Button btnEliminar = new Button("Eliminar seleccionado");
        btnEliminar.setOnAction(e -> {
            int idx = listaView.getSelectionModel().getSelectedIndex();
            if (idx >= 0) {
                empleados.remove(idx);
                actualizarLista();
                Archivo.guardar(empleados);
            } else {
                mostrarAlerta("Atención", "Selecciona un elemento para eliminar.");
            }
        });

        listaView.getSelectionModel().selectedIndexProperty().addListener((obs, oldV, newV) -> {
            int i = newV == null ? -1 : newV.intValue();
            if (i >= 0 && i < empleados.size()) {
                Empleado emp = empleados.get(i);
                txtNombre.setText(emp.getNombre());
                txtEdad.setText(String.valueOf(emp.getEdad()));
                cmbCargo.setValue(emp.getCargo());
            }
        });

        HBox hbox = new HBox(10, txtNombre, txtEdad, cmbCargo, btnAgregar);
        VBox vbox = new VBox(10, hbox, btnActualizar, btnEliminar, listaView);
        vbox.setPadding(new Insets(15));

        Scene scene = new Scene(vbox, 650, 420);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setTitle("CRUDFX - Gestor de Empleados");
        stage.setScene(scene);
        stage.show();
    }

    private void actualizarLista() {
        listaView.getItems().clear();
        for (Empleado emp : empleados) {
            listaView.getItems().add(emp.toString());
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
