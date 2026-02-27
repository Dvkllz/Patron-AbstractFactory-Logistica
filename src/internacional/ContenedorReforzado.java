package internacional;

import interfaces.Embalaje;

public class ContenedorReforzado implements Embalaje {
    @Override
    public void prepararEmpaque() {
        System.out.println("Preparando: Contenedor reforzado de madera con sellos de seguridad internacionales.");
    }
}