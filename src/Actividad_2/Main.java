package Actividad_2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Caja<String> cajaString = new Caja<>();
        cajaString.setContenido("Hola");

        Caja<Integer> cajaNumero = new Caja<>();
        cajaNumero.setContenido(22);

        List lista = new ArrayList<>();
        lista.add(1223);
        lista.add("Hola");

    }
}
