# Sistema de Gestión de Productos - TP6 Ejercicio 1

## Descripción
Aplicación de escritorio en Java que permite gestionar una lista de productos. Desarrollada para el Trabajo Práctico 6 del Laboratorio 1.

## Funcionalidades
- Seleccionar categoría del producto desde un ComboBox
- Ingresar nombre y precio del producto
- Agregar productos a una tabla
- Ver lista de productos agregados
- Validación de campos vacíos y formato de precio

## Estructura del Proyecto
```
tp6_ej1/
├── src/main/java/com/gestionproductos/
│   ├── Main.java                    # Clase principal
│   ├── modelo/
│   │   ├── Producto.java            # Clase que representa un producto
│   │   └── ProductoTableModel.java  # Modelo para la tabla
│   └── vista/
│       └── GestionProductos.java    # Ventana principal (GUI)
└── README.md
```

## Componentes Utilizados
- **JFrame**: Ventana principal
- **JPanel**: Para organizar la interfaz
- **JComboBox**: Selección de categorías
- **JTextField**: Entrada de nombre y precio
- **JButton**: Botón para agregar productos
- **JTable**: Tabla que muestra los productos

## Cómo Ejecutar
1. Abrir el proyecto en NetBeans
2. Hacer click derecho en Main.java
3. Seleccionar "Run File"

## Validaciones Implementadas
- Los campos nombre y precio no pueden estar vacíos
- El precio debe ser un número válido
- El precio debe ser mayor a 0

## Datos de Ejemplo
La aplicación inicia con algunos productos de ejemplo para mostrar cómo funciona la tabla.

## Autor
Trabajo Práctico 6 - Ejercicio 1
Laboratorio 1