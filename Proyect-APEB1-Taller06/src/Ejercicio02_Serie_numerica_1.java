import java.util.Scanner;
/**
 * Ejercicio 01: Serie numérica 1: Realice un programa Java que permita
 * presentar en pantalla la siguiente secuencia: 1/10
	2/11
	3/12
	4/13
	5/14
	6/15.
 * @author Ariel Puertas
 * @version 1.0
 */
public class Ejercicio02_Serie_numerica_1 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contNum=1, contDeno=10;
        do{
            System.out.println(contNum+"/"+contDeno);
            contNum++;
            contDeno++;                    
        }
        while(contNum<=6); 
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */