# 📚 Implementación de Pila (Stack) con Arreglos

## Objetivo del Proyecto
El objetivo principal de este proyecto es demostrar la implementación fundamental de la estructura de datos **Pila (Stack)** utilizando un **arreglo (array)** como su base de almacenamiento. Se busca ilustrar cómo las operaciones LIFO (Last-In, First-Out) se gestionan eficientemente con memoria estática.

## Descripción General
Este programa de consola simula un sistema de gestión de herramientas donde los elementos se manejan siguiendo el principio de una pila. Las operaciones disponibles reflejan las acciones típicas de una pila:
- **Meter (Push):** Agrega una nueva herramienta a la cima de la pila.
- **Sacar (Pop):** Elimina y devuelve la herramienta que se encuentra en la cima de la pila.
- **Vaciar Pila:** Muestra el contenido actual de la pila.
- **Verificar estado:** Comprueba si la pila está vacía o llena.

Este proyecto es un ejemplo claro de cómo una estructura de datos abstracta como la Pila puede ser construida sobre una estructura de datos lineal y estática como el arreglo.

## Estructura de Datos Principal
- **Pila (Stack):** Implementada sobre un arreglo de tamaño fijo. La gestión de la cima de la pila se realiza mediante un índice que apunta al último elemento insertado.
- **Arreglo (Array):** Utilizado como el contenedor subyacente para almacenar los elementos de la pila, proporcionando acceso directo y una capacidad predefinida.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans (Proyecto Maven)

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto (Maven se encargará de las dependencias).
3.  Ejecuta la clase `App.java` (que contiene el método `main`).
4.  Sigue las opciones del menú en la consola para interactuar con la implementación de la pila.