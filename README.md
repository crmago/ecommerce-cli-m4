# Ecommerce CLI - Módulo 4

Este es un sistema de comercio electrónico por consola desarrollado en Java. Permite gestionar un catálogo de productos, administrar un carrito de compras y aplicar reglas de descuento automáticas.

## 🚀 Requisitos y Ejecución
1. Tener instalado **Java 17** o superior.
2. Clonar el repositorio: `git clone https://github.com/TU_USUARIO/ecommerce-cli-m4.git`
3. Compilar: `javac -d bin src/**/*.java`
4. Ejecutar: `java -cp bin ui.Main`

## 🛠️ Funcionalidades
- **Módulo Admin:** Crear, editar, eliminar y listar productos.
- **Módulo Usuario:** Buscar productos, gestionar carrito y confirmar compra.
- **Descuentos Automáticos:** - 10% de descuento en compras superiores a $500.
  - Reglas basadas en categorías específicas.

## 📝 Ejemplo de Compra
1. El usuario selecciona **2) USUARIO**.
2. Agrega una **Laptop** (ID: 1) con cantidad **1**.
3. Consulta **4) Ver descuentos activos** (Se muestra: "10% por compras > $500").
4. Selecciona **5) Confirmar Compra**.
5. Salida:
   - Total Base: $1000.0
   - Descuento aplicado: -$100.0
   - **TOTAL FINAL: $900.0**