package internacional;

import interfaces.DocumentoEnvio;

public class DeclaracionAduanera implements DocumentoEnvio {
    @Override
    public void generarDocumentos() {
        System.out.println("Generando: Declaración de aduanas, manifiesto de carga y permisos de exportación.");
    }
}