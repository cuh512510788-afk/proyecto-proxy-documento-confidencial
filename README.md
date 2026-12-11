# Acceso Controlado a Documento Confidencial — Patrón de Diseño Proxy

## 1. Problema y Caso de Uso
En sistemas empresariales, existen recursos pesados y sensibles —como documentos confidenciales cifrados— cuya carga desde almacenamiento seguro consume tiempo y memoria significativa, y cuyo acceso debe restringirse según el rol del usuario. Si el cliente instancia y consulta directamente el objeto real (`DocumentoConfidencialReal`), se producen dos problemas: el recurso costoso se carga incluso si nadie autorizado lo consulta, y la lógica de control de acceso queda dispersa o ausente.

Este proyecto implementa en Java el patrón estructural **Proxy** (`ProxyDocumentoConfidencial`), combinando control de acceso (**Protection Proxy**) y creación bajo demanda con reutilización (**Virtual Proxy**) tras una interfaz común (`DocumentoConfidencial`).

---

## 2. Patrón Aplicado y Control Centralizado
* **Interfaz Común (`DocumentoConfidencial`):** Define el contrato uniforme (`mostrarContenido` y `obtenerResumenMetadatos`) del que depende `ClienteVisorDocumentos`.
* **Objeto Real (`DocumentoConfidencialReal`):** Simula la carga y descifrado costoso de un documento estratégico.
* **Proxy (`ProxyDocumentoConfidencial`):** Intercepta todas las peticiones del cliente para:
  1. **Control de acceso centralizado:** Valida si el rol del `UsuarioSolicitante` pertenece a la lista autorizada (`DIRECTOR_TI`, `ARQUITECTO_JEFE`, `AUDITOR_SEGURIDAD`). En la demostración, la petición de `BECARIO_SOPORTE` es rechazada antes de tocar el recurso real.
  2. **Carga diferida (*Lazy Loading*):** Posterga la instanciación de `DocumentoConfidencialReal` hasta que ocurre la primera lectura autorizada (`ARQUITECTO_JEFE`).
  3. **Reutilización en caché:** Conserva la referencia al objeto real para atender lecturas autorizadas posteriores (`AUDITOR_SEGURIDAD`) sin repetir el costo de carga y descifrado.

### Costo de la Capa Adicional y Riesgos de una Política Mal Definida
* **Sobrecarga de indirección y memoria:** Introducir un Proxy añade una capa extra de llamadas y mantiene estado adicional en memoria (referencia al objeto real, contadores de auditoría y reglas de autorización). Si la instancia real permanece retenida indefinidamente sin estrategia de expiración o liberación, puede consumir memoria innecesaria a largo plazo.
* **Riesgos de una política mal definida:**
  * *Política demasiado restrictiva:* Bloquea usuarios legítimos o interrumpe flujos operativos críticos por reglas rígidas o desactualizadas.
  * *Política demasiado permisiva o inconsistente:* Si existen rutas alternativas que permiten instanciar `DocumentoConfidencialReal` sin pasar por el Proxy, la seguridad queda vulnerada.
  * *Concurrencia:* En entornos multihilo, si la creación diferida no se sincroniza adecuadamente, dos hilos autorizados simultáneos podrían instanciar dos veces el recurso costoso.

---

## 3. Estructura de Carpetas
```text
proyecto-proxy-documento-confidencial/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/documentos/
        ├── Main.java
        ├── cliente/
        │   └── ClienteVisorDocumentos.java
        ├── proxy/
        │   └── ProxyDocumentoConfidencial.java
        └── real/
            ├── DocumentoConfidencial.java
            ├── DocumentoConfidencialReal.java
            └── UsuarioSolicitante.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. No requiere dependencias externas.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.documentos.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.documentos.Main
```
