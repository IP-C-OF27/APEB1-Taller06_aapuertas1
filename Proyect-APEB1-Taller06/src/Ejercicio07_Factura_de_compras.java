/**
 * Ejercicio 07: Factura de compras: Una empresa de comercialización de computadoras realiza el proceso de venta haciendo un descuento por tipo de cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso de que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los siguientes datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente informe:
Cliente tipo 1, compra computadora con precio $100" .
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