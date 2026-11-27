package cl.duocuc.metavetproyect.controlador;

import cl.duocuc.metavetproyect.modelo.AtencionExamen;
import cl.duocuc.metavetproyect.modelo.AtencionPeluqueria;
import cl.duocuc.metavetproyect.modelo.AtencionVeterinaria;
import cl.duocuc.metavetproyect.modelo.Tutor;
import cl.duocuc.metavetproyect.repository.AtencionRepository;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class MainController {

    @FXML private ComboBox<String> cmbTipoAtencion;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombreMascota;
    @FXML private TextField txtPesoMascota;

    @FXML private TextField txtRutTutor;
    @FXML private TextField txtNombreTutor;
    @FXML private TextField txtTelefonoTutor;

    @FXML private TextField txtTipoExamen;
    @FXML private CheckBox chkUrgente;
    @FXML private CheckBox chkCorteUnas;

    @FXML private Label lblMensaje;

    @FXML private TableView<AtencionVeterinaria> tblAtenciones;
    @FXML private TableColumn<AtencionVeterinaria, Number> colId;
    @FXML private TableColumn<AtencionVeterinaria, String> colTipo;
    @FXML private TableColumn<AtencionVeterinaria, String> colCodigo;
    @FXML private TableColumn<AtencionVeterinaria, String> colMascota;
    @FXML private TableColumn<AtencionVeterinaria, String> colTutor;
    @FXML private TableColumn<AtencionVeterinaria, Number> colCosto;

    private final AtencionRepository repository = new AtencionRepository();

    @FXML
    public void initialize() {
        cmbTipoAtencion.setItems(FXCollections.observableArrayList(
                AtencionExamen.TIPO,
                AtencionPeluqueria.TIPO
        ));
        cmbTipoAtencion.getSelectionModel().selectFirst();
        actualizarCamposPorTipo();

        colId.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getId()));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipo()));
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigo()));
        colMascota.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombreMascota()));
        colTutor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTutor().getNombreCompleto()));
        colCosto.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularCostoFinal()));

        cargarTabla();
    }

    @FXML
    private void actualizarCamposPorTipo() {
        String seleccionado = cmbTipoAtencion.getValue();
        boolean esExamen = AtencionExamen.TIPO.equals(seleccionado);

        txtTipoExamen.setDisable(!esExamen);
        chkUrgente.setDisable(!esExamen);
        chkCorteUnas.setDisable(esExamen);

        if (esExamen) {
            chkCorteUnas.setSelected(false);
        } else {
            txtTipoExamen.clear();
            chkUrgente.setSelected(false);
        }
    }

    @FXML
    private void Registrar() {
        try {
            String tipo = cmbTipoAtencion.getValue();
            String codigo = txtCodigo.getText();
            String nombreMascota = txtNombreMascota.getText();
            double peso = Double.parseDouble(txtPesoMascota.getText().trim());

            Tutor tutor = new Tutor(
                    txtRutTutor.getText(),
                    txtNombreTutor.getText(),
                    txtTelefonoTutor.getText()
            );

            AtencionVeterinaria atencion;
            if (AtencionExamen.TIPO.equals(tipo)) {
                atencion = new AtencionExamen(
                        codigo,
                        nombreMascota,
                        peso,
                        tutor,
                        txtTipoExamen.getText(),
                        chkUrgente.isSelected()
                );
            } else {
                atencion = new AtencionPeluqueria(
                        codigo,
                        nombreMascota,
                        peso,
                        tutor,
                        chkCorteUnas.isSelected()
                );
            }

            repository.guardar(atencion);
            limpiarFormulario();
            cargarTabla();
            mostrarMensaje("Atención registrada.");

        } catch (NumberFormatException e) {
            mostrarMensaje("El peso debe ser un número válido.");
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage());
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar: " + e.getMessage());
        }
    }

    @FXML
    private void Eliminar() {
        AtencionVeterinaria seleccionada = tblAtenciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarMensaje("Selecciona una atención de la tabla.");
            return;
        }

        try {
            repository.eliminarPorId(seleccionada.getId());
            cargarTabla();
            mostrarMensaje("Atención eliminada.");
        } catch (SQLException e) {
            mostrarMensaje("Error al eliminar: " + e.getMessage());
        }
    }

    @FXML
    private void limpiarFormulario() {
        txtCodigo.clear();
        txtNombreMascota.clear();
        txtPesoMascota.clear();
        txtRutTutor.clear();
        txtNombreTutor.clear();
        txtTelefonoTutor.clear();
        txtTipoExamen.clear();
        chkUrgente.setSelected(false);
        chkCorteUnas.setSelected(false);
        lblMensaje.setText("");
    }

    private void cargarTabla() {
        try {
            tblAtenciones.setItems(FXCollections.observableArrayList(repository.listar()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}