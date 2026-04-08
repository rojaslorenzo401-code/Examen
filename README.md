# Sistema de Control de Acceso a Laboratorio

## Descripción del sistema

Aplicación en Java que gestiona el acceso de usuarios a un laboratorio técnico.

### Funciones principales

* Registro de usuarios
* Control de entradas y salidas
* Historial de accesos
* Cálculo de tiempo dentro del laboratorio

---

## Cómo ejecutarlo

1. Abrir el proyecto en NetBeans
2. Ejecutar **Clean and Build**
3. Ejecutar la clase principal:

   ```
   Presentacion.Main
   ```

---

## Estructura del proyecto

El sistema está organizado en las siguientes capas:

* Entidades
* AccesoDatos
* LogicaNegocio
* Presentacion

---

## Tecnologías utilizadas

* Java
* Apache NetBeans
* Manejo de archivos `.txt`

---

## Notas

* No se utiliza base de datos
* Se respeta la arquitectura por capas
* La capa Presentación no accede directamente a AccesoDatos

