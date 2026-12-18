Documento de Alcance: TodoPago (MVP)
-------------------------
**1. Objetivo del Proyecto**
-------------------------
Construir y desplegar la primera versión funcional (MVP) de TodoPago, una aplicación web responsive que permite gestionar gastos mensuales por categorías de prioridad, registrar pagos realizados, arrastrar saldos impagos al mes siguiente y comparar aumentos entre períodos.

**2. Entregables**
--------------------------
El proyecto se considera finalizado en su v1.0 cuando existan:
* [ ] **Repositorio en Git ordenado y documentado:** código del backend y del frontend en el repositorio, junto con el README.md con las instrucciones para levantarlo y el documento de alcance.
* [ ] **Base de datos PostgreSQL configurada:** tablas creadas y conectadas, con las 3 categorías de prioridad precargadas (Esenciales, Servicios y Tarjetas/Cuotas).
* [ ] **Backend (API REST en Spring Boot) funcional y seguro:** Registro y login con JWT funcionando, mas los endpoints para cargar gastos, marcar pagados, arrastrar impagos e historial mensual. 
* [ ] **Aplicación web responsive (Angular) desplegada:** interfaz adaptada a PC y celular con el logo de TodoPago, conectada al backend y accesible mediante una **URL pública**.

**3. Dentro del Alcance (In-Scope — Lo que SI voy a hacer)**
--------------------------
* **Autenticación: Autenticación:** Login y registro mediante email y contraseña (con contraseñas encriptadas y sesión protegida por JWT).
* **Funcionalidad Core (CRUD):** Listar gastos del mes (GET /api/gastos?/mes=YYYY), crear gastos con nombre, monto y categoría (POST /api/gastos) y editarlos con (PUT /api/gastos/{id} o eliminarlos con DELETE /api/gastos/{id}, alternar rápidamente el estado entre "Pagado/Pendiente" y por ultimo un endpoint o lógica de cierre/inicio de mes para copiar gastos del mes anterior al mes nuevo.
* **Vista principal:** [Ej: Panel con el listado ordenado por fecha y un buscador simple].
* **Diseño:** [Ej: Interfaz funcional, limpia y adaptable a celular, usando una librería de componentes como Tailwind/Bootstrap sin diseño custom complejo].

**4. Fuera del Alcance (Out-of-Scope — Lo que NO haré en la v1.0)**
--------------------------
Para evitar retrasos, estas ideas quedan congeladas para una futura v2.0:
* [Ej: Notificaciones push o envío de correos automáticos].
* [Ej: Modo oscuro (Dark Mode) o personalización de temas].
* [Ej: Panel de administración avanzado o métricas complejas].
* [Ej: Soporte offline o sincronización en tiempo real].
* [Ej: Integraciones con APIs de terceros no esenciales].

**5. Criterios de Aceptación (Pruebas mínimas)**
--------------------------
* [Ej: Puedo completar el flujo principal de principio a fin sin errores en consola].
* [Ej: Los datos persisten correctamente al recargar la página].
* [Ej: La app carga en menos de 3 segundos y no se rompe en pantallas de celular].

**6. Restricciones y Stack Técnico**
--------------------------
• Presupuesto: $0 (solo uso de herramientas, hosting y bases de datos con capa gratuita).
• Stack definido: [Ej: Backend en Java/Spring Boot, Frontend en React, Base de datos PostgreSQL]. (Regla: No cambiar de tecnología a mitad del desarrollo).
• Disponibilidad de tiempo: [Ej: 1 hora diaria de lunes a viernes].
