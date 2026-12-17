package epn.edu.ec.codequest;

import java.util.Scanner;

public class Modulo_Academico {

	private String tituloModulo;
	private String analogiaCotidiana;

	public Modulo_Academico(String tituloModulo, String analogiaCotidiana) {
		super();
		this.tituloModulo = tituloModulo;
		this.analogiaCotidiana = analogiaCotidiana;
	}

	public Modulo_Academico() {
	}

	// GETTERS Y SETTERS
	public String getTituloModulo() {
		return tituloModulo;
	}

	public void setTituloModulo(String tituloModulo) {
		this.tituloModulo = tituloModulo;
	}

	public String getAnalogiaCotidiana() {
		return analogiaCotidiana;
	}

	public void setAnalogiaCotidiana(String analogiaCotidiana) {
		this.analogiaCotidiana = analogiaCotidiana;
	}

	// METODOS
	public void rutaDeAprendizaje(String nivelEstudiante, Scanner sc) {

		System.out.println("\n==================== Iniciando Ruta de aprendizaje CodeQuest =====================");
	    System.out.println("Modulo Actual: " + this.tituloModulo);
	    System.out.println();

	    Reto[] retosBasicos;

	    switch (nivelEstudiante) {
	        case "Principiante":
	            System.out.println("Cargando el Modulo De nivel Basico.........");
	            System.out.println("Temas a evaluar: Conceptos básicos de variables, arreglos, impresión en consola y Scanner.\n");

	            retosBasicos = new Reto[] {
	                new Retos_teoricos("B-01", "¿Qué es una variable en programación?", false,
	                    new String[]{
	                        "Un espacio en memoria que almacena un dato que puede cambiar",
	                        "Un comando exclusivo para mostrar mensajes en pantalla",
	                        "Una regla que impide ejecutar un programa dos veces"
	                    }, "A"),
	                new Retos_teoricos("B-02", "¿Cuál es la diferencia entre declarar e inicializar una variable?", false,
	                    new String[]{
	                        "No existe ninguna diferencia, significan lo mismo",
	                        "Declarar define su tipo y nombre; inicializar le asigna su primer valor",
	                        "Inicializar borra la variable de la memoria"
	                    }, "B"),
	                new Retos_teoricos("B-03", "¿Qué tipo de dato se utiliza para representar únicamente valores de verdadero o falso?", false,
	                    new String[]{
	                        "Texto (String)",
	                        "Entero (int)",
	                        "Lógico o booleano (boolean)"
	                    }, "C"),
	                new Retos_teoricos("B-04", "¿Qué es un arreglo (vector) en Java?", false,
	                    new String[]{
	                        "Una estructura que agrupa varios elementos del mismo tipo en posiciones consecutivas",
	                        "Una variable que solo puede guardar un número negativo",
	                        "Un bucle que se repite de forma infinita"
	                    }, "A"),
	                new Retos_teoricos("B-05", "En Java, ¿en qué número de índice comienza siempre el primer elemento de un arreglo?", false,
	                    new String[]{
	                        "En el índice 1",
	                        "En el índice 0",
	                        "En el índice -1"
	                    }, "B"),
	                new Retos_teoricos("B-06", "¿Qué ocurre si intentas acceder a una posición que no existe dentro de un arreglo?", false,
	                    new String[]{
	                        "Java crea automáticamente nuevas posiciones vacías",
	                        "El programa ignora la línea y continúa normal",
	                        "Se produce un error en tiempo de ejecución por índice fuera de límites"
	                    }, "C"),
	                new Retos_teoricos("B-07", "¿Cuál es la diferencia principal entre imprimir con print y con println?", false,
	                    new String[]{
	                        "print mantiene el cursor en la misma línea; println hace un salto de línea al final",
	                        "print solo acepta números; println solo acepta texto",
	                        "println borra la consola antes de escribir"
	                    }, "A"),
	                new Retos_teoricos("B-08", "¿Para qué sirve la clase Scanner en un programa de consola en Java?", false,
	                    new String[]{
	                        "Para dibujar gráficos e imágenes en pantalla",
	                        "Para leer los datos que el usuario ingresa por teclado",
	                        "Para corregir errores de sintaxis automáticamente"
	                    }, "B"),
	                new Retos_teoricos("B-09", "¿Por qué es recomendable limpiar el buffer del Scanner después de leer un número si luego se leerá texto?", false,
	                    new String[]{
	                        "Porque si no se limpia, Java cierra el teclado",
	                        "Porque los números ocupan el doble de memoria que el texto",
	                        "Porque queda un salto de línea pendiente que puede hacer que la siguiente lectura se salte"
	                    }, "C"),
	                new Retos_teoricos("B-10", "¿Qué característica define a un algoritmo bien diseñado?", false,
	                    new String[]{
	                        "Es claro, ordenado y tiene un número finito de pasos para resolver un problema",
	                        "Siempre debe tener al menos cien líneas de código",
	                        "Solo funciona en una computadora específica"
	                    }, "A")
	            };
	            String[] respuestasBasicos = new String[retosBasicos.length];

	            for (int i = 0; i < retosBasicos.length; i++) {
	                retosBasicos[i].crearPregunta();
	                retosBasicos[i].presentarPregunta();
	                retosBasicos[i].analogiaPorPregunta();
	                System.out.println("Por favor ingrese su respuesta: ");
	                respuestasBasicos[i] = sc.nextLine().trim();
	                
	                System.out.println();
	            }
	            break;

	            // Caso Intermedio ============================================================================================================================
	        case "Intermedio":
	            System.out.println("Cargando el Modulo De nivel Intermedio.........");
	            System.out.println("Temas a evaluar: Condicionales, bucles (5 retos teóricos) y completación/lógica de código (5 retos prácticos).\n");

	            Reto[] retosIntermedio;
	            retosIntermedio = new Reto[] {
	                // 5 Retos teóricos
	                new Retos_teoricos("I-T01", "¿Cuándo se evalúa como verdadera una condición compuesta con el operador lógico &&?", false,
	                    new String[]{
	                        "Cuando todas las subcondiciones unidas por && son verdaderas",
	                        "Cuando al menos una de las condiciones es verdadera",
	                        "Únicamente cuando la primera condición es falsa"
	                    }, "A"),
	                new Retos_teoricos("I-T02", "En una estructura switch, ¿qué ventaja tiene agrupar varios case consecutivos sin break entre ellos?", false,
	                    new String[]{
	                        "Permite que distintos valores ejecuten un mismo bloque de instrucciones",
	                        "Evita que el programa evalúe la condición del switch",
	                        "Convierte automáticamente valores enteros en cadenas de texto"
	                    }, "A"),
	                new Retos_teoricos("I-T03", "¿Cuál es la diferencia fundamental entre un bucle while y un bucle do-while?", false,
	                    new String[]{
	                        "El bucle while solo funciona con números y do-while solo con arreglos",
	                        "do-while evalúa la condición al final, garantizando al menos una ejecución",
	                        "El bucle while no permite actualizar variables dentro del ciclo"
	                    }, "B"),
	                new Retos_teoricos("I-T04", "Dentro de un bucle, ¿qué efecto tiene la instrucción continue frente a break?", false,
	                    new String[]{
	                        "continue termina todo el bucle y break salta a la siguiente iteración",
	                        "Ambas detienen el programa por completo",
	                        "continue salta a la siguiente iteración del bucle y break corta el bucle"
	                    }, "C"),
	                new Retos_teoricos("I-T05", "En una estructura if / else if / else, ¿cuándo se ejecuta el bloque else final?", false,
	                    new String[]{
	                        "Cuando ninguna de las condiciones anteriores (if ni else if) se cumple",
	                        "Siempre al terminar de ejecutar un if verdadero",
	                        "Solo cuando la variable evaluada vale cero"
	                    }, "A"),

	                // 5 Retos prácticos
	                new Retos_Practicos("I-P01", "Completa el operador para que 'i' disminuya de 2 en 2 (valores: 5, 3, 1).", false,
	                    "int i = 5; while (i > 0) { i [COMPLETAR] 2; }", "-="),
	                new Retos_Practicos("I-P02", "Si 'x' inicia en 5 y quieres que el bloque se ejecute 1 vez, ¿qué condición falsa puedes poner?", false,
	                    "do { x++; } while ([COMPLETAR]);", "x < 0"),
	                new Retos_Practicos("I-P03", "Completa la palabra clave para omitir el valor 2 e imprimir 0134.", false,
	                    "for (int i = 0; i < 5; i++) { if (i == 2) [COMPLETAR]; System.out.print(i); }", "continue"),
	                new Retos_Practicos("I-P04", "Completa la instrucción para detener el bucle cuando 'contador' llegue a 3.", false,
	                    "while (activo) { if (contador == 3) [COMPLETAR]; contador++; }", "break"),
	                new Retos_Practicos("I-P05", "Si 'total' empieza en 0 al iniciar los bucles anidados, ¿qué valor tendrá al terminar?", false,
	                    "for (int f = 0; f < 2; f++) { for (int c = 0; c < 3; c++) { total++; } }", "6")
	            };
	            
	            String[] respuestasIntermedio = new String[retosIntermedio.length];

	            for (int i = 0; i < retosIntermedio.length; i++) {
	                retosIntermedio[i].crearPregunta();
	                retosIntermedio[i].presentarPregunta();
	                retosIntermedio[i].analogiaPorPregunta();
	                System.out.println("Por favor ingrese su respuesta: ");
	                respuestasIntermedio[i] = sc.nextLine().trim();
	             
	                System.out.println();
	            }
	            break;

	        case "Avanzado":
	            System.out.println("Cargando el Modulo De nivel avanzado.........");
	            System.out.println("Temas a evaluar: POO y referencias (3 retos teóricos) y lectura de código, complejidad y algoritmos (7 retos prácticos).\n");

	            Reto[] retosAvanzados;
	            retosAvanzados = new Reto[] {
	                // 3 Retos teóricos
	                new Retos_teoricos("A-T01", "En Java, ¿cuál es la diferencia entre comparar dos objetos String con '==' y con el método equals()?", false,
	                    new String[]{
	                        "Ambos comparan exactamente los caracteres internos del texto",
	                        "'==' compara si ambas referencias apuntan al mismo objeto en memoria; equals() compara el contenido",
	                        "'==' solo funciona con números y equals() lanza excepción en cadenas"
	                    }, "B"),
	                new Retos_teoricos("A-T02", "¿Cuál es el beneficio principal del encapsulamiento en Programación Orientada a Objetos?", false,
	                    new String[]{
	                        "Proteger el estado interno de un objeto y controlar o validar el acceso a sus atributos",
	                        "Hacer que todos los métodos de una clase sean estáticos y accesibles sin instancia",
	                        "Evitar el uso de constructores en la jerarquía de clases"
	                    }, "A"),
	                new Retos_teoricos("A-T03", "En herencia, ¿qué caracteriza a la sobrescritura de métodos (@Override)?", false,
	                    new String[]{
	                        "Definir varios métodos con el mismo nombre pero distintos parámetros en la misma clase",
	                        "Cambiar el tipo de retorno sin importar los parámetros recibidos",
	                        "Redefinir en una subclase un método heredado conservando su misma firma"
	                    }, "C"),

	                // 7 Retos prácticos
	                new Retos_Practicos("A-P01", "Calcula y escribe la salida exacta en consola de esta expresión.", false,
	                    "int x = 5; System.out.println(x++ + ++x);", "12"),
	                new Retos_Practicos("A-P02", "Indica el orden de complejidad temporal asintótica (Big-O) de estos bucles anidados.", false,
	                    "for (int i = 0; i < n; i++) { for (int j = i + 1; j < n; j++) { ... } }", "O(n^2)"),
	                new Retos_Practicos("A-P03", "Tras modificar 'b[1]', ¿qué valor numérico almacena 'a[1]'?", false,
	                    "int[] a = {2, 4, 6}; int[] b = a; b[1] = 99;", "99"),
	                new Retos_Practicos("A-P04", "Completa el operador lógico de cortocircuito para no evaluar metodoPesado() si condA es false.", false,
	                    "if (condA [COMPLETAR] metodoPesado())", "&&"),
	                new Retos_Practicos("A-P05", "Escribe la cadena exacta impresa en consola al ejecutar este bucle.", false,
	                    "int i = 0; while (i < 5) { if (i == 2) { i++; continue; } System.out.print(i); i++; }", "0134"),
	                new Retos_Practicos("A-P06", "Algoritmo (sin ordenar): buscar el segundo mayor con negativos y duplicados. ¿Qué variable clave rastreas además del mayor?", false,
	                    "Buscar primero y segundo mayor al recorrer el arreglo", "segundoMayor"),
	                new Retos_Practicos("A-P07", "Algoritmo (sin estructuras extras): detectar repetidos comparando elementos posteriores. ¿Qué bucle usas?", false,
	                    "Recorrer posiciones siguientes de un arreglo", "for")
	            };
	            String[] respuestasAvanzados = new String[retosAvanzados.length];

	            for (int i = 0; i < retosAvanzados.length; i++) {
	                retosAvanzados[i].crearPregunta();
	                retosAvanzados[i].presentarPregunta();
	                retosAvanzados[i].analogiaPorPregunta();
	                System.out.println("Por favor ingrese su respuesta: ");
	                respuestasAvanzados[i] = sc.nextLine().trim();
	                
	                System.out.println();
	            }
	            break;

	        default:
	            System.out.println("Nivel no reconocido: " + nivelEstudiante);
	            return;
	    }
	}

	public void analogias(String nivelEstudiante) {

		switch (nivelEstudiante) {
		case "Basico":
			System.out.println("Preguntas de nivel basico ");
			System.out.println(" ANALOGÍA COTIDIANA:");
			break;

		case "Intermedio":
			System.out.println("Preguntas de nivel avanzado");
			System.out.println(" ANALOGÍA COTIDIANA:");
			break;

		case "Avanzado":
			System.out.println("Preguntas");
			System.out.println(" ANALOGÍA COTIDIANA:");
			break;
		}
	}
}