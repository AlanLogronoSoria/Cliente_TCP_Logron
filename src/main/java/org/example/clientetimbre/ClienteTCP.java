package org.example.clientetimbre;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.*;
import java.net.Socket;

public class ClienteTCP extends Application {
    private static final String HOST = "127.0.0.1"; // Conexión local
    private static final int PUERTO = 8080;

    private TextArea txtConsola;

    @Override
    public void start(Stage primaryStage) {
        Label lblId = new Label("ID del Empleado:");
        TextField txtId = new TextField();
        txtId.setPromptText("Ej. 12345");

        Button btnIngreso = new Button("1. Registrar Ingreso");
        Button btnSalidaAlmuerzo = new Button("2. Salida al Almuerzo");
        Button btnEntradaAlmuerzo = new Button("3. Retorno del Almuerzo");
        Button btnSalida = new Button("4. Registrar Salida Final");

        txtConsola = new TextArea();
        txtConsola.setEditable(false);
        txtConsola.setPrefRowCount(6);
        txtConsola.setWrapText(true);

        btnIngreso.setOnAction(e -> enviarPeticionTCP(txtId.getText(), 1));
        btnSalidaAlmuerzo.setOnAction(e -> enviarPeticionTCP(txtId.getText(), 2));
        btnEntradaAlmuerzo.setOnAction(e -> enviarPeticionTCP(txtId.getText(), 3));
        btnSalida.setOnAction(e -> enviarPeticionTCP(txtId.getText(), 4));

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        btnIngreso.setMaxWidth(Double.MAX_VALUE);
        btnSalidaAlmuerzo.setMaxWidth(Double.MAX_VALUE);
        btnEntradaAlmuerzo.setMaxWidth(Double.MAX_VALUE);
        btnSalida.setMaxWidth(Double.MAX_VALUE);

        root.getChildren().addAll(
                lblId, txtId,
                btnIngreso, btnSalidaAlmuerzo, btnEntradaAlmuerzo, btnSalida,
                new Label("Respuestas del Servidor:"), txtConsola
        );

        Scene scene = new Scene(root, 320, 450);
        primaryStage.setTitle("Control de Asistencia TCP");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void enviarPeticionTCP(String id, int accion) {
        if (id == null || id.trim().isEmpty()) {
            txtConsola.appendText("Aviso: Por favor, ingrese su ID.\n");
            return;
        }

        try (Socket socket = new Socket(HOST, PUERTO);
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            // Se envía el mensaje en crudo al servidor
            salida.println(id + "," + accion);

            // Se espera y se lee la respuesta
            String respuesta = entrada.readLine();
            txtConsola.appendText("Servidor: " + respuesta + "\n");

        } catch (IOException ex) {
            txtConsola.appendText("Error: No se pudo conectar al servidor. Asegúrate de que esté encendido.\n");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}