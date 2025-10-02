package co.edu.uniquindio.fx10.controllers;

import co.edu.uniquindio.fx10.App;
import co.edu.uniquindio.fx10.models.Producto;
import co.edu.uniquindio.fx10.repositories.ProductoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controlador para el Dashboard principal
 */
public class DashboardController  {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    private Button btnVerProductos;

    @FXML
    public void initialize() {
    }

    @FXML
    private void onVerProductos() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/Dashboard.fxml"));
            Parent listado = loader.load();

            ListadoProductoController controller = loader.getController();
            controller.setDashboardController(this);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(listado);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public VBox getContenedorPrincipal() {
        return contenedorPrincipal;
    }
}

