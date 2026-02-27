package nacional;

import interfaces.DocumentoEnvio;
import interfaces.Embalaje;
import interfaces.LogisticaFactory;

public class LogisticaNacionalFactory implements LogisticaFactory {
    @Override
    public Embalaje crearEmbalaje() {
        return new CajaEstandar();
    }

    @Override
    public DocumentoEnvio crearDocumento() {
        return new GuiaNacional();
    }
}
