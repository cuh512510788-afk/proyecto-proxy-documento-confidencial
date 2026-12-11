# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar en Java un sistema de acceso controlado y carga diferida a un documento confidencial costoso mediante el patrón estructural **Proxy**, cumpliendo con todos los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: acceso controlado a un recurso costoso con verificación de permisos, creación bajo demanda y reutilización en lecturas posteriores.
* Criterios de aceptación: interfaz común entre Proxy y Objeto Real, cliente acoplado únicamente a la interfaz, demostración de acceso denegado, primera carga bajo demanda y reutilización posterior, más análisis en `README.md` sobre el control centralizado y el costo de la capa adicional o políticas mal definidas.
* Restricciones de entrega: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Modelado de roles:** Definición de `DocumentoConfidencial` (Subject), `DocumentoConfidencialReal` (RealSubject), `ProxyDocumentoConfidencial` (Proxy), `UsuarioSolicitante` y `ClienteVisorDocumentos`.
2. **Implementación en Java:** Codificación de la simulación de costo de carga/descifrado, validación de roles autorizados, instanciación diferida y reutilización de instancia.
3. **Diagramación UML en SVG:** Creación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y generación de `docs/infografia_patron.pdf`.
5. **Validación técnica:** Verificación de compilación, trazas de ejecución y estructura de carpetas.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño arquitectónico, generación de código fuente Java, redacción de documentación técnica y diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Generación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y ejecución de escenarios de prueba.

## 5. Archivos Generados
* `src/mx/com/cuh/documentos/Main.java`
* `src/mx/com/cuh/documentos/cliente/ClienteVisorDocumentos.java`
* `src/mx/com/cuh/documentos/proxy/ProxyDocumentoConfidencial.java`
* `src/mx/com/cuh/documentos/real/DocumentoConfidencial.java`
* `src/mx/com/cuh/documentos/real/DocumentoConfidencialReal.java`
* `src/mx/com/cuh/documentos/real/UsuarioSolicitante.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Control de interfaz común:** Se comprobó que `ClienteVisorDocumentos` depende exclusivamente de `DocumentoConfidencial`.
* **Comprobación de escenarios:** Se verificó que la solicitud denegada (`BECARIO_SOPORTE`) no instancia `DocumentoConfidencialReal`, la primera autorizada (`ARQUITECTO_JEFE`) ejecuta la carga pesada una sola vez y la segunda (`AUDITOR_SEGURIDAD`) reutiliza la instancia en memoria.
* **Revisión de formatos:** Se confirmó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y toda la nomenclatura en español.
