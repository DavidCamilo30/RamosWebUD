# RamosWebUD - Sistema de Gestión Académica y Financiera

## Descripción General
**RamosWebUD** es una aplicación web sencilla desarrollada con **Jakarta EE 10**. El proyecto incluye un módulo para registrar aspirantes y una calculadora de CDT.

---

## Información del Proyecto
- **Estudiante:** David Camilo García Ramos
- **Institución:** Universidad Distrital Francisco José de Caldas
- **Asignatura:** Programación Web
- **Grupo:** 01
- **Año:** 2026

---

## Especificaciones
Herramientas utilizadas:
- **Eclipse IDE** para Java Web Developers.
- **Apache Tomcat 10.1**.
- **JDK 21**.
- **Jakarta Faces 4.0** (JSF).
- **Maven**.
- **CSS Básico** (sin frameworks).

---

## Módulos

### 1. Registro de Aspirantes
Formulario para capturar datos de aspirantes. 
- No tiene validaciones forzadas para mayor flexibilidad.
- Almacenamiento en memoria mediante un DAO.

### 2. Simulador de CDT
Calculadora de inversiones.
- Calcula ganancias e impuestos (4% GMF).
- Actualización mediante AJAX.

---

## 📂 Estructura

```text
RamosWebUD/
├── src/main/java/ramos/
│   ├── bean/                 # Controladores
│   └── modelo/               # Clases de datos
├── src/main/webapp/
│   ├── index.xhtml           # Inicio (Registro)
│   ├── listado.xhtml         # Ver registros
│   ├── cdt.xhtml             # Simulador
│   └── style.css             # Estilos simples
└── pom.xml
```

---

## Cómo ejecutar

1. Importar en Eclipse como `Existing Maven Project`.
2. Configurar con Tomcat 10.1.
3. Ejecutar y entrar a `http://localhost:8080/RamosWebUD/`.

---
