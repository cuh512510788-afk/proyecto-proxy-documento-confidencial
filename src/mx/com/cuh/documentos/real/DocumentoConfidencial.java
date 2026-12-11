package mx.com.cuh.documentos.real;

/**
 * Interfaz comun (Subject) implementada tanto por el Objeto Real
 * como por el Proxy de proteccion y carga diferida.
 */
public interface DocumentoConfidencial {
    void mostrarContenido(UsuarioSolicitante solicitante);
    String obtenerResumenMetadatos();
}
