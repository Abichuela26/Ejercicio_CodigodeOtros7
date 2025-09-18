/* Programa para aprender capitales de países
* Funciones:
* - Contiene un diccionario de paises con sus capitales.
* - Permite al usuario consultar la capital de un país.
* - Si no se encuentra la capital, permite al usuario ingresarla
* - El programa continua hasta que el usuario escriba salir
* 
* - Cambios realizados de sintaxis y tipado (Scanner, String, while, System.out.print)
* - Errores corregidos en el uso de HashMap y variables.
*/

//Se agregan los imports utilizados
import java.util.HashMap;
import java.util.Scanner;

public class Codigo7 {
	//Se agrega class main
	public static void main(String[] args) {
		//Crear Scanner para leer entrada del usuario
		//Se agrega System.in
		Scanner s = new Scanner(System.in);
		// HashMap que almacena país -> capital
		// Se cambia <Byte, Double> por <String, String>
	    HashMap<String, String> capitales = new HashMap<>();
	    // Inicialización de capitales
	    capitales.put("Canadá", "Otawwa");
	    capitales.put("Estados Unidos", "Washington DC");
	    capitales.put("México", "México DF");
	    capitales.put("Belice", "Belmopán");
	    capitales.put("Costa rica", "San José");
	    //Se agrega capital de "El Salvador" , "San Salvador"
	    capitales.put("El Salvador", "San Salvador");
	    capitales.put("Guatemala", "Ciudad de Guatemala");
	    capitales.put("Honduras", "Tegucigalpa");
	    capitales.put("Nicaragua", "Managua");
	    capitales.put("Panamá", "Panamá");
	   
	    String c = "";

	    do {
	    	//Solicitar al usuario un país
	      System.out.print("Escribe el nombre de un país y te diré su capital: ");
	      c = s.nextLine().trim(); //Se usa nextLine() para leer Strings completos
	      
	      // Condición de salida
	      //Se cambia equal por equalsIgnoreCase
	      if (!c.equalsIgnoreCase("salir")) {
	    	  
	    	  //Si el país ya tiene capital registrada
	    	  //Se cambia containsValue por containsKey
	        if (capitales.containsKey(c)) {
	        	//Se cambia ca.put por capitales.get
	          System.out.println("La capital de " + c + " es " + capitales.get(c)+ ".");
	         
	        } else {
	        	
	        	//Permitir al usuario ingresar la capital
	          System.out.print("No conozco la respuesta. ¿Cuál es la capital de " + c + " ?: ");
	          
	          String nuevaCapital = s.nextLine().trim();
	          capitales.put(c, nuevaCapital);
	          System.out.println("Gracias por enseñarme nuevas capitales");
	        }
	      }
	      //Se cambia equal por equealIgnoreCase
	    } while (!c.equalsIgnoreCase("salir"));
	    
	    //Cerrar el Scanner
	    s.close();
	    System.out.println("Gracias por usar el programa. ¡Hata luego!");
	}//class main
} //class Cogido 7
