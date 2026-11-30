package ui;

import service.AgenciaService;

public class Main {

    public static void main(String[] args) {
        AgenciaService agencia = new AgenciaService();
        MenuConsola menu = new MenuConsola(agencia);
        menu.iniciar();
    }
}
