package mx.com.cuh.documentos.real;

/**
 * Objeto Real (RealSubject): representa un expediente estrategico pesado
 * cuyo descifrado y carga desde almacenamiento seguro conlleva un alto costo
 * en tiempo y memoria.
 */
public class DocumentoConfidencialReal implements DocumentoConfidencial {
    private final String codigoDocumento;
    private final String titulo;
    private final String contenidoDescifrado;

    public DocumentoConfidencialReal(String codigoDocumento, String titulo) {
        this.codigoDocumento = codigoDocumento;
        this.titulo = titulo;
        this.contenidoDescifrado = cargarYDescifrarDesdeBoveda();
    }

    private String cargarYDescifrarDesdeBoveda() {
        System.out.println("  [ObjetoReal] Iniciando carga pesada y descifrado AES-256 para " + codigoDocumento + "...");
        try {
            Thread.sleep(450); // Simula costo real de E/S y descifrado
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("  [ObjetoReal] Recurso real cargado en memoria y listo.");
        return "CONFIDENCIAL - Plan Maestro de Arquitectura 2026 | Presupuesto aprobado: $4,850,000 MXN.";
    }

    @Override
    public void mostrarContenido(UsuarioSolicitante solicitante) {
        System.out.println("  [ObjetoReal] Entregando contenido a " + solicitante.getNombre() + ":");
        System.out.println("               \"" + contenidoDescifrado + "\"");
    }

    @Override
    public String obtenerResumenMetadatos() {
        return "Codigo: " + codigoDocumento + " | Titulo: " + titulo + " (Instancia Real Activa)";
    }
}
