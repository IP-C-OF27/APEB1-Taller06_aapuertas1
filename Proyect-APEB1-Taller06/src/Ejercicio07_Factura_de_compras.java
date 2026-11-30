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
el ESTADO de: Aprobado o Reprobado . (Nota: se reprueba cuando la nota es menor 
* a 7 pts.)" .
 * @author Ariel Puertas
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio07_Factura_de_compras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String name,acumulador="";
        double costo,tipo,costodes,desc;
        for (int venta = 0; venta < 7; venta++) {
            System.out.print("Nombre del cliente: ");
            name=tcl.nextLine();
            System.out.print("Costo de la computadora: ");
            costo=tcl.nextDouble();
            System.out.print("Tipo de cliente: ");
            tipo=tcl.nextDouble();
            if (tipo==1)
                desc=costo*0.10;
            else if (tipo==2)
                desc=costo*0.20;
            else
                desc=0;
            costodes=costo-desc;
            acumulador+= String.format("%s  tipo %.0f, compra computadora con precio= %.2f\n",name,tipo,costodes);
            tcl.nextLine();
        }
        System.out.println(acumulador);
    }
}
/***
Tipo de cliente: 7
Kaiser  tipo 1, compra computadora con precio= 100,00
Joel  tipo 2, compra computadora con precio= 100,00
Ariel  tipo 3, compra computadora con precio= 130,00
Panchi  tipo 4, compra computadora con precio= 140,00
Jason  tipo 5, compra computadora con precio= 150,00
Lucia  tipo 6, compra computadora con precio= 160,00
Raul  tipo 7, compra computadora con precio= 170,00

BUILD SUCCESSFUL (total time: 1 minute 38 seconds)
*/