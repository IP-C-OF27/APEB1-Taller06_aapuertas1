/**
 * Ejercicio 02: Serie numérica 1: Realice un programa Java que permita 
 * presentar en pantalla la siguiente secuencia:1/10, 2/11, 3/12, 4/13, 5/14, 6/15" .
 * @author Ariel Puertas
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio02_Serie_numerica_1 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contNum=0,contDeno=9;
        do{            
            contNum++;
            contDeno++;
         System.out.println(contNum+"/"+contDeno);     
        }while(contNum<6);
    }
}
/***
 * EVIDENCIA DEL RUN:
1/10
2/11
3/12
4/13
5/14
6/15
BUILD SUCCESSFUL (total time: 0 seconds) */