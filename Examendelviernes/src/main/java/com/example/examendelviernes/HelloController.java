package com.example.examendelviernes;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.shape.*;


public class HelloController {
    @FXML
    private TextField radiobaselado;
    @FXML
    private TextField altura;
    @FXML
    private TextField resultado;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private Rectangle cuadrado;


    @FXML
    protected void onCirculo() {
        circulo.setVisible(true);
    }

    @FXML
    protected void onRectangulo() {
        rectangulo.setVisible(true);
    }

    @FXML
    protected void onCuadrado() {
        cuadrado.setVisible(true);
    }

    @FXML
    protected void clean() {
        circulo.setVisible(false);
        rectangulo.setVisible(false);
        cuadrado.setVisible(false);
        radiobaselado.setText("");
        altura.setText("");
        resultado.setText("");
    }

    @FXML
    protected void onCalcular() {
        double pi = 3.1416;
        double num1 = Double.parseDouble(radiobaselado.getText());
        double num2 = Double.parseDouble(altura.getText());
        double res = Double.parseDouble(resultado.getText());

    }

}
