package pe.edu.upeu;

import io.micronaut.context.ApplicationContext;
import io.micronaut.runtime.Micronaut;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ManagementApplication extends Application {

    private static ApplicationContext mlContext;

    @Override
    public void start(Stage stage) throws Exception {
        // 1. Asegúrate de que la ruta coincida con tu carpeta resources.
        // Si el FXML está suelto en resources, usa "/vehiculo_gui.fxml"
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/vehiculo_gui.fxml"));

        // 2. VITAL: Esto permite que @Inject funcione en el Controller
        loader.setControllerFactory(mlContext::getBean);

        Parent root = loader.load();
        stage.setScene(new Scene(root));
        stage.setTitle("Gestión de Vehículos - Micronaut & H2");
        stage.show();
    }

    // 3. NUEVO: Cerramos el contexto de Micronaut cuando se cierra la ventana de JavaFX
    @Override
    public void stop() throws Exception {
        if (mlContext != null) {
            mlContext.stop();
        }
        super.stop();
    }

    public static void main(String[] args) {
        // 4. Iniciamos Micronaut y guardamos el contexto
        mlContext = Micronaut.run(ManagementApplication.class, args);
        // 5. Lanzamos JavaFX
        launch(args);
    }
}