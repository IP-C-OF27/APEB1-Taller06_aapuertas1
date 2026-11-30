/**
 * Ejercicio 03: Serie numérica 2: Realice un programa Java que permita
 * presentar en pantalla la siguiente secuencia: 5/10, 10/12, 15/14, 20/16, 25/18
30/20" .
 * @author Ariel Puertas
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio03_Serie_numerica_2 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contNum=0,contDeno=8;
            for (int limite = 0; limite < 30; limite+=5) {
            contNum+=5;
            contDeno+=2;
            System.out.println(contNum+"/"+contDeno);
        }
        }
    }  
/***
 * EVIDENCIA DEL RUN:
5/10
10/12
15/14
20/16
25/18
30/20
BUILD SUCCESSFUL (total time: 0 seconds) */