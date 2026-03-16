package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.File;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    public static String calcularIMC(double peso, double altura) {
        double imc = peso / (altura * altura);

        String classificacao = "";
        if (imc < 18.5) {
            classificacao = "Abaixo do peso normal";
        } else if (imc <= 24.9) {
            classificacao = "Peso normal";
        } else if (imc <= 30.4 ) {
            classificacao = "Excesso de peso";
        } else if (imc <= 34.9) {
            classificacao = "Obesidade classe 1";
        } else if (imc <= 39.9) {
            classificacao = "Obesidade classe 2";
        } else {
            classificacao = "Obesidade classe 3";
        }

        return String.format("Seu IMC é %.2f (%s)", imc, classificacao);
     }

    @Override
    public void start(Stage stage) throws Exception {
        //campos de entrada
        Label titulo = new Label("Calculadora de IMC");
        HBox header = new HBox(titulo);
        header.setAlignment(Pos.CENTER);
        header.getStyleClass().add("header");

        Label etiquetaPeso = new Label("Peso: ");
        etiquetaPeso.getStyleClass().add("etiqueta");
        Label etiquetaAltura = new Label("Altura: ");
        etiquetaAltura.getStyleClass().add("etiqueta");

        //campos de texto
        TextField campoPeso = new TextField();
        campoPeso.setPromptText("Peso em kg");
        campoPeso.getStyleClass().add("campo-texto");
        TextField campoAltura = new TextField();
        campoAltura.setPromptText("Altura em metros");
        campoAltura.getStyleClass().add("campo-texto");

        //resultado
        Label etiquetaResultado = new Label();
        etiquetaResultado.getStyleClass().add("resultado");

        //botao
        Button botaoCalcular = new Button("Calcular");
        botaoCalcular.getStyleClass().add("botao");

        //trabalhando o layout
        GridPane layout = new GridPane();
        layout.addRow(0, etiquetaPeso, campoPeso);
        layout.addRow(1, etiquetaAltura, campoAltura);
        layout.addRow(2, botaoCalcular);
        layout.add(etiquetaResultado, 0, 3, 2, 1);

        layout.setAlignment(Pos.CENTER);
        layout.setHgap(8);
        layout.setVgap(15);
        layout.setPadding(new Insets(5));

        botaoCalcular.setOnAction(e -> {
            try {
                double peso = Double.parseDouble(campoPeso.getText().replace(",", "."));
                double altura = Double.parseDouble(campoAltura.getText().replace(",", "."));

                etiquetaResultado.setText(calcularIMC(peso, altura));
            } catch (NumberFormatException err) {
                etiquetaResultado.setText("Por favor, insira números válidos para peso e altura");
            }
        });

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(layout);

        Scene scene = new Scene(root, 500, 500);
        File file = new File("src/main/java/org/example/style.css");
        scene.getStylesheets().add(file.toURI().toString());
        stage.setTitle("Calculadora de IMC");
        stage.setScene(scene);
        stage.show();

    }
}