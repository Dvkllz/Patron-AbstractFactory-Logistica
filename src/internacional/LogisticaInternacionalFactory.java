package internacional;

import interfaces.DocumentoEnvio;
import interfaces.Embalaje;
import interfaces.LogisticaFactory;

public class LogisticaInternacionalFactory implements LogisticaFactory {
    @Override
    public Embalaje crearEmbalaje() {
        return new ContenedorReforzado();
    }

    @Override
    public DocumentoEnvio crearDocumento() {
        return new DeclaracionAduanera();
    }
}