/**
 * Ejercicio 06: Informe de notas: Generar un programa Java que permita ingresar
 * 4 estudiantes; por cada uno de ellos ingresa el nombre del estudiante, el
 * promedio de ciclo. Presentar el siguiente informe

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1	10	Aprobado
Estudiante 2	6.9	Reprobado
Estudiante 3	7	Aprobado
Estudiante 4	5	Reprobado
Atención : con base al valor del promedio, usted debe asignar en cada registro 
* el ESTADO de: Aprobado o Reprobado . (Nota: se reprueba cuando la nota es 
* menor a 7 pts.) * @author Ariel Puertas
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio06_Informe_de_Notas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String name,estado,acumulador="";
        double prome;
        for (int estudi= 0; estudi < 4; estudi++) {
            System.out.print("Estudiante: ");
            name=tcl.nextLine();
            System.out.print("Promedio: ");
            prome=tcl.nextDouble();
            if(prome<7)
             estado="Reprobado";   
                else 
                estado="Aprobado";
            acumulador+= name+"\t\t\t\t"+prome+"\t\t"+estado+"\n";
            tcl.nextLine();
        }
        System.out.println("NOMBRE DEL ESTUDIANTE\t\t PROMEDIO\t ESTADO");
        System.out.println(acumulador);
    }
}
/***
Estudiante: Ariel
Promedio: 10
Estudiante: Tony
Promedio: 6,9
Estudiante: Pancho
Promedio: 7
Estudiante: Tony
Promedio: 5
NOMBRE DEL ESTUDIANTE		 PROMEDIO	 ESTADO
Ariel				10.0		Aprobado
Tony				6.9		Reprobado
Pancho				7.0		Aprobado
Tony				5.0		Reprobado
*/