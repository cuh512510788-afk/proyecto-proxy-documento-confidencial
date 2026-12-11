package mx.com.cuh.documentos;

import mx.com.cuh.documentos.cliente.ClienteVisorDocumentos;
import mx.com.cuh.documentos.proxy.ProxyDocumentoConfidencial;
import mx.com.cuh.documentos.real.DocumentoConfidencial;
import mx.com.cuh.documentos.real.UsuarioSolicitante;

public class Main {
    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("  DEMOSTRACION PATRON PROXY - ACCESO CONTROLADO Y CARGA DIFERIDA   ");
        System.out.println("===================================================================\n");

        // El cliente recibe la interfaz comun respaldada por el Proxy
        DocumentoConfidencial documentoProtegido = new ProxyDocumentoConfidencial(
            "DOC-CONF-2026",
            "Plan Estrategico de Infraestructura Critica"
        );
        ClienteVisorDocumentos visor = new ClienteVisorDocumentos(documentoProtegido);
        visor.imprimirEstado();

        // Usuarios con distintos niveles de privilegio
        UsuarioSolicitante becario = new UsuarioSolicitante("Luis Ortega", "BECARIO_SOPORTE");
        UsuarioSolicitante arquitecta = new UsuarioSolicitante("Valeria Mendoza", "ARQUITECTO_JEFE");
        UsuarioSolicitante auditor = new UsuarioSolicitante("Carlos Navarro", "AUDITOR_SEGURIDAD");

        // 1. Solicitud denegada (no crea el objeto real costoso)
        visor.abrirDocumento(becario);
        visor.imprimirEstado();

        // 2. Primera solicitud permitida (instancia el objeto real bajo demanda)
        visor.abrirDocumento(arquitecta);
        visor.imprimirEstado();

        // 3. Segunda solicitud permitida (reutiliza la instancia real ya cargada)
        visor.abrirDocumento(auditor);
        visor.imprimirEstado();
    }
}
