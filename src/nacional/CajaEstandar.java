package nacional;

import interfaces.Embalaje;

public class CajaEstandar implements Embalaje {
    @Override
    public void prepararEmpaque() {
        System.out.println("Preparando: Caja de cartón estándar con cinta de seguridad corporativa.");
    }
}