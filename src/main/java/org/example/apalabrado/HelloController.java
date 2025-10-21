package org.example.apalabrado;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;

public class HelloController {

    @FXML private Label DECUBRIR;
    @FXML private Label oportunidad;
    @FXML private Label puntuación;
    @FXML private TextField COMPLETA;
    @FXML private Label Continuar;


    private final String[] palabras = {
            "CASA", "PERRO", "GATO", "SOL", "LUNA", "ESTRELLA", "CIELO", "MAR",
            "MONTAÑA", "RIO", "BOSQUE", "FLORES", "ARBOL", "HOJA", "TIERRA",
            "FUEGO", "AGUA", "AIRE", "VIENTO", "LLUVIA", "ARENA", "NIEVE",
            "HIELO", "NUBE", "CAMPO", "JARDIN", "SEMILLA", "FRUTA", "VERANO",
            "INVIERNO", "OTONO", "PRIMAVERA", "DIA", "NOCHE", "AMIGO", "FAMILIA",
            "NIÑO", "NIÑA", "HOMBRE", "MUJER", "CIUDAD", "PUEBLO", "CALLE",
            "PLAZA", "PUENTE", "LIBRO", "PINTURA", "MUSICA", "CANCION", "DANZA",
            "ARTE", "DEPORTE", "JUEGO", "PELOTA", "COCHE", "BICICLETA", "AVION",
            "TREN", "BARCO", "RUTA", "ESCUELA", "UNIVERSIDAD", "CLASE", "PROFESOR",
            "ESTUDIANTE", "LECCION", "EXAMEN", "NOTA", "LUZ", "SOMBRA", "SONRISA",
            "RISA", "LLANTO", "SUEÑO", "PENSAMIENTO", "IDEA", "CORAZON", "AMOR",
            "PAZ", "FELICIDAD", "TRISTEZA", "MIEDO", "VALOR", "SUELO", "MONEDA",
            "RELOJ", "VENTANA", "PUERTA", "MESA", "SILLA", "COMIDA", "BEBIDA",
            "PAN", "QUESO", "CARNE", "PESCADO", "FRUTA", "VERDURA", "POSTRE", "HELADO"
    };

    private String palabraSecreta;
    private char[] Oculto;
    private int oportunidades;
    private int puntos;

    @FXML
    public void initialize() {
        iniciarNuevaPalabra();
    }

    private void iniciarNuevaPalabra() {



        int aleatorio = (int)(Math.random() * palabras.length);
        palabraSecreta = palabras[aleatorio];

        int tamaño = palabraSecreta.length();
        Oculto = new char[tamaño];
        for (int i = 0; i < tamaño; i++) {
            Oculto[i] = '-';
        }

        oportunidades = 5;

        DECUBRIR.setText("");
        for (int i = 0; i < tamaño; i++) {
            DECUBRIR.setText(DECUBRIR.getText() + Oculto[i]);
        }

        oportunidad.setText("" + oportunidades);
        puntuación.setText("" + puntos);
    }

    @FXML
    private void manejarLetra(ActionEvent pulsar) {

        Button boton = (Button) pulsar.getSource();

        char letra = boton.getText().charAt(0);



        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                Oculto[i] = letra;
                acierto = true;
            }
        }


        DECUBRIR.setText("");
        for (int i = 0; i < Oculto.length; i++) {
            DECUBRIR.setText(DECUBRIR.getText() + Oculto[i]);
        }

        if (!acierto) {
            oportunidades--;
        }

        oportunidad.setText("" + oportunidades);


        boolean completa = true;
        for (int i = 0; i < Oculto.length; i++) {
            if (Oculto[i] != palabraSecreta.charAt(i)) {
                completa = false;
            }
        }

        if (completa) {
            puntos += 8;
            puntuación.setText("" + puntos);
            iniciarNuevaPalabra();
        } else if (oportunidades == 0) {
            puntos -= 2;
            iniciarNuevaPalabra();
        }

        if (oportunidades==0){
            boton.setVisible(true);

        }
    }

    @FXML
    private void enviarPalabra(ActionEvent enviar) {
        String intento = COMPLETA.getText().toUpperCase();
        COMPLETA.clear();



        if (intento.length() != palabraSecreta.length()) {
            oportunidades--;
        } else {
            boolean igual = true;
            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) != intento.charAt(i)) {
                    igual = false;
                }
            }
            if (igual) {
                puntos += 8;
                puntuación.setText("" + puntos);
                iniciarNuevaPalabra();
                return;
            } else {
                oportunidades--;
            }
        }
        oportunidad.setText("" + oportunidades);
        if (oportunidades == 0) {
            iniciarNuevaPalabra();
        }
    }
}
