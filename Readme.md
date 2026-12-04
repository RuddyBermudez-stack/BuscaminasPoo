# Buscaminas POO en Consola

Proyecto final de Programacion Orientada a Objetos desarrollado en Java (Eclipse) aplicando el patron MVC, herencia, polimorfismo, interfaces, excepciones personalizadas, persistencia de datos y pruebas unitarias con JUnit 5.

## Caracteristicas del Juego
- Tablero de 10x10 casillas (filas A-J, columnas 1-10) con 10 minas aleatorias.
- Descubrir casillas con expansion automatica de casillas vacias vecinas.
- Marcar y desmarcar casillas sospechosas.
- Caracteres en consola: X para mina y V para espacio vacio seleccionado.
- Guardado y carga de partida mediante serializacion binaria (partida_buscaminas.dat).

## Estructura del Proyecto
- modelo: Revelable, Casilla, CasillaMina, CasillaSegura, Tablero, Jugador y pruebas CasillaTest, TableroTest.
- excepciones: CasillaYaDescubiertaException.
- persistencia: GestorPartida.
- vista: ConsolaVista.
- controlador: JuegoControlador y prueba JuegoControladorTest.

## Como Ejecutar en Eclipse
1. Abre Eclipse e importa o abre el proyecto BuscaminasPoo.
2. Asegurate de tener la libreria JUnit 5 en el Build Path para ejecutar las pruebas.
3. Ejecuta JuegoControlador.java como Java Application.

## Ejemplo de Uso
- Ingresa tu nombre al iniciar.
- Elige 1 para descubrir y escribe por ejemplo A5.
- Elige 3 para guardar la partida y 4 para cargarla.
  
## Equipo y Colaboración
- **Marco Duche:** Diseño de lógica de resolución simplificada y apoyo en la implementación de métodos clave del proyecto.

## Control de versiones y colaboración

Durante el desarrollo del proyecto se utilizó Git y GitHub para registrar los cambios realizados. Los commits permiten mantener un historial de modificaciones, identificar las actualizaciones y facilitar el seguimiento del trabajo del equipo.
