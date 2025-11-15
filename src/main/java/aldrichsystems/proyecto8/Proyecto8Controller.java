package aldrichsystems.proyecto8;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import aldrichsystems.proyecto8.PuntoLocal;
import aldrichsystems.proyecto8.LocalesRepository;
public class Proyecto8Controller {

    @FXML
    private Slider sliderX;

    @FXML
    private Label lblXValue;

    @FXML
    private Label lblFxValue;

    @FXML
    private Label lblResultado;

    @FXML
    private TableView<PuntoLocal> tablaPuntos;

    @FXML
    private TableColumn<PuntoLocal, Double> colX;

    @FXML
    private TableColumn<PuntoLocal, Double> colFx;

    @FXML
    private TableColumn<PuntoLocal, String> colTipo;

    private final LocalesRepository repo = new LocalesRepository();

    @FXML
    public void initialize() {
        // Configurar tabla
        colX.setCellValueFactory(new PropertyValueFactory<>("x"));
        colFx.setCellValueFactory(new PropertyValueFactory<>("fx"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        tablaPuntos.getItems().addAll(repo.obtenerPuntosCriticos());

        // Slider
        sliderX.valueProperty().addListener((obs, oldVal, newVal) -> {
            PuntoLocal punto = repo.evaluarPunto(newVal.doubleValue());
            lblXValue.setText(String.format("x = %.2f", punto.getX()));
            lblFxValue.setText(String.format("f(x) = %.2f", punto.getFx()));
            lblResultado.setText(punto.getTipo());
        });
    }
}
