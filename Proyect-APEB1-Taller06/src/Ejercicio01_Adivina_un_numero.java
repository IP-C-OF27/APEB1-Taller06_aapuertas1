import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01: "Adivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N, y 
 * solicite al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra 
 * adivinar, muestre el mensaje "GAME OVER"."
 * @author Ariel Puertas
 * @version 1.0
 */
public class Ejercicio01_Adivina_un_numero {
    public static void main(String[] args){
        Scanner tcl = new Scanner(System.in);   
        Random ale = new Random();
        int numAle = ale.nextInt(21);
        int numAdv = 0;
        int i = 0;
        System.out.print("Adivina un numero, cuantos intentos quieres?: ");
        int intentos = tcl.nextInt();
        System.out.println("Ahora pon un numero, adivina del 0 al 20: ");
        while(i < intentos){
            numAdv = tcl.nextInt();
            if (numAdv == numAle)
            {
                System.out.println("BIEN, ADIVINASTE");
                break;
            }
            else
                if (numAle > numAdv)
                    System.out.println("MAl, es mayor!!!!");
                else
                    System.out.println("MAL, es menor!!!!");
            i++;
            int restantes = intentos - i;
            if (restantes > 0)
                System.out.println("Te quedan " + restantes + " intentos.");
        }
        if (numAdv != numAle)
            System.out.println("GAME OVER!");
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Adivina un numero, cuantos intentos quieres?: 6
Ahora pon un numero, adivinas del 0 al 20: 
7
MAl, es mayor!!!!
Te quedan 5 intentos.
16
MAL, es menor!!!!
Te quedan 4 intentos.
10
MAl, es mayor!!!!
Te quedan 3 intentos.
13
BIEN, ADIVINASTE
BUILD SUCCESSFUL (total time: 59 seconds)
 */