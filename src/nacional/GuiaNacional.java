package nacional;

import interfaces.DocumentoEnvio;

public class GuiaNacional implements DocumentoEnvio {
    @Override
    public void generarDocumentos() {
        System.out.println("Generando: Guía de remisión nacional y código de barras de rastreo local.");
    }
}