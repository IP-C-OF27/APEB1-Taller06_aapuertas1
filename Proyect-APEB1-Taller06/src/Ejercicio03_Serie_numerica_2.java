import java.util.Scanner;
/**
 * Ejercicio 03: Serie numérica 2: Realice un programa Java que permita presentar
en pantalla la siguiente secuencia:
	2/11
	3/12
	4/13
	5/14
	6/15.
 * @author Ariel Puertas
 * @version 1.0
 */
public class Ejercicio03_Serie_numerica_2 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contNum=5,contDeno=10;
        for (int i = 1; i <= 6; i++) {
        System.out.println(contNum+"/"+contDeno);   
            contNum+=5;
            contDeno+=2;
        }
    }
}
