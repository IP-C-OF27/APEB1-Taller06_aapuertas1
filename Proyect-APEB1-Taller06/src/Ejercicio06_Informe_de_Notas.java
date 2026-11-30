/**
 * Ejercicio 07: Factura de compras: Una empresa de comercialización de 
 * computadoras realiza el proceso de venta haciendo un descuento por tipo de
 * cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso de que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
* siguientes datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente informe:
Cliente tipo 1, compra computadora con precio $100)" .
 * @author Ariel Puertas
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