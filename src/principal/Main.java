package principal;

// Importamos todas las cajitas para poder usarlas aquí
import interfaces.DocumentoEnvio;
import interfaces.Embalaje;
import interfaces.LogisticaFactory;
import nacional.LogisticaNacionalFactory;
import internacional.LogisticaInternacionalFactory;

public class Main {

    // El procesador de envíos trabaja únicamente con interfaces.
    // No sabe (ni le importa) si el envío es nacional o internacional.
    public static void procesarDespacho(LogisticaFactory fabrica) {
        Embalaje empaque = fabrica.crearEmbalaje();
        DocumentoEnvio documentacion = fabrica.crearDocumento();

        System.out.println("Iniciando protocolo de despacho...");
        empaque.prepararEmpaque();
        documentacion.generarDocumentos();
        System.out.println("Protocolo finalizado con éxito. Listo para ruta.\n");
    }

    public static void main(String[] args) {
        System.out.println("=== SISTEMA INTEGRAL DE LOGÍSTICA CORPORATIVA ===\n");

        // Llega un requerimiento de un cliente dentro del país
        System.out.println("[Orden #001 - Destino Local]");
        LogisticaFactory logisticaNacional = new LogisticaNacionalFactory();
        procesarDespacho(logisticaNacional);

        // Llega un requerimiento para exportación
        System.out.println("[Orden #002 - Destino Internacional]");
        LogisticaFactory logisticaInternacional = new LogisticaInternacionalFactory();
        procesarDespacho(logisticaInternacional);
    }
}