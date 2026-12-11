package mx.com.cuh.documentos.proxy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import mx.com.cuh.documentos.real.DocumentoConfidencial;
import mx.com.cuh.documentos.real.DocumentoConfidencialReal;
import mx.com.cuh.documentos.real.UsuarioSolicitante;

/**
 * Proxy combinado de Proteccion y Carga Diferida (Virtual Proxy):
 * 1. Verifica permisos del solicitante antes de permitir cualquier operacion.
 * 2. Retrasa la creacion del DocumentoConfidencialReal hasta la primera lectura autorizada.
 * 3. Reutiliza la instancia real creada para lecturas autorizadas posteriores.
 */
public class ProxyDocumentoConfidencial implements DocumentoConfidencial {
    private static final Set<String> ROLES_AUTORIZADOS = new HashSet<>(
        Arrays.asList("DIRECTOR_TI", "ARQUITECTO_JEFE", "AUDITOR_SEGURIDAD")
    );

    private final String codigoDocumento;
    private final String titulo;
    private DocumentoConfidencialReal documentoReal; // Inicializado bajo demanda
    private int lecturasAutorizadas = 0;
    private int intentosDenegados = 0;

    public ProxyDocumentoConfidencial(String codigoDocumento, String titulo) {
        this.codigoDocumento = codigoDocumento;
        this.titulo = titulo;
        System.out.println("[Proxy] Proxy registrado para " + codigoDocumento + " (Objeto real aun NO instanciado).");
    }

    @Override
    public void mostrarContenido(UsuarioSolicitante solicitante) {
        System.out.println("\n[Proxy] Solicitud de lectura recibida de: " + solicitante);

        if (!tienePermiso(solicitante)) {
            intentosDenegados++;
            System.out.println("[Proxy] ACCESO DENEGADO: El rol '" + solicitante.getRol()
                    + "' no tiene autorizacion para leer " + codigoDocumento + ".");
            System.out.println("[Proxy] Proteccion aplicada: el objeto real no fue expuesto ni instanciado innecesariamente.");
            return;
        }

        if (documentoReal == null) {
            System.out.println("[Proxy] Acceso autorizado. Primera lectura: creando instancia real bajo demanda...");
            documentoReal = new DocumentoConfidencialReal(codigoDocumento, titulo);
        } else {
            System.out.println("[Proxy] Acceso autorizado. Reutilizando instancia real previamente cargada en memoria.");
        }

        lecturasAutorizadas++;
        documentoReal.mostrarContenido(solicitante);
    }

    @Override
    public String obtenerResumenMetadatos() {
        String estadoInstancia = (documentoReal == null) ? "NO_CARGADA (Diferida)" : "CARGADA_EN_MEMORIA";
        return "Codigo: " + codigoDocumento + " | Titulo: " + titulo
                + " | EstadoReal: " + estadoInstancia
                + " | LecturasOK: " + lecturasAutorizadas
                + " | Denegadas: " + intentosDenegados;
    }

    private boolean tienePermiso(UsuarioSolicitante solicitante) {
        if (solicitante == null || solicitante.getRol() == null) {
            return false;
        }
        return ROLES_AUTORIZADOS.contains(solicitante.getRol().toUpperCase());
    }
}
