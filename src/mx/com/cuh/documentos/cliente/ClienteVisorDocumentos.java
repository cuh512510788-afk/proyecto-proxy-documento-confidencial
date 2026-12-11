package mx.com.cuh.documentos.cliente;

import mx.com.cuh.documentos.real.DocumentoConfidencial;
import mx.com.cuh.documentos.real.UsuarioSolicitante;

/**
 * Cliente que depende exclusivamente de la interfaz comun DocumentoConfidencial.
 * Desconoce si interactua directamente con el recurso real o con un Proxy.
 */
public class ClienteVisorDocumentos {
    private final DocumentoConfidencial documento;

    public ClienteVisorDocumentos(DocumentoConfidencial documento) {
        this.documento = documento;
    }

    public void abrirDocumento(UsuarioSolicitante usuario) {
        documento.mostrarContenido(usuario);
    }

    public void imprimirEstado() {
        System.out.println("[Cliente] Metadatos actuales -> " + documento.obtenerResumenMetadatos());
    }
}
