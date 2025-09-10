package Actividad_3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List lista = new ArrayList<>();
        lista.add("Juan");
        lista.add(32);
        lista.add("Psicologo");
        lista.add(29888634);

        Util.imprimirLista(lista);

    }
}
