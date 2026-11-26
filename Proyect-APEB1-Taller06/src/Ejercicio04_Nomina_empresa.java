import java.util.Scanner;
/**
 * Ejercicio 04: Nómina empresa: Realizar un programa Java que permita pedir por
teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el
nombre, número de días trabajados y costo del día de trabajo. Calcular el valor 
a cancelar por la empresa para cada empleado. Presentar un informe como el siguiente:
NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10	2,5 $	25 $
Nombre 2	11	2 dólares	22 dólares
Nombre 3	9	$3	27 dólares
Nombre 4	5	4 dólares	20 $
Nombre 5	12	2 dólares	24 dólares
 * @author Ariel Puertas
 * @version 1.0
 */
public class Ejercicio04_Nomina_empresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nom, informe = "";
        int dias;
        double costo, total;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese el nombre del empleado " + i + ": ");
            nom = tcl.nextLine();
            System.out.print("Ingrese el numero de dias trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Ingrese el costo del día de trabajo: ");
            costo = tcl.nextDouble();
            tcl.nextLine();
            total = dias * costo;
            informe += nom + "\t\t" + dias + "\t\t\t$" + costo + "\t\t$" + total + "\n";
        }
        System.out.println("\nNOMBRE\t\tNUMERO DE DÍAS TRABAJADOS\tCOSTO DEL DÍA\tCANTIDAD A CANCELAR");
        System.out.println(informe);
    }
}
/***
 * EVIDENCIA DEL RUN:
Ingrese el nombre del empleado 1: po
Ingrese el numero de dias trabajados: 10
Ingrese el costo del dia: 2,5
Cantidad a cancelar: $25.0

Ingrese el nombre del empleado 2: pi
Ingrese el numero de dias trabajados: 11
Ingrese el costo del dia: 2
Cantidad a cancelar: $22.0

Ingrese el nombre del empleado 3: paco
Ingrese el numero de dias trabajados: 9
Ingrese el costo del dia: 3
Cantidad a cancelar: $27.0

Ingrese el nombre del empleado 4: joel
Ingrese el numero de dias trabajados: 5
Ingrese el costo del dia: 4
Cantidad a cancelar: $20.0

Ingrese el nombre del empleado 5: aljandro
Ingrese el numero de dias trabajados: 12
Ingrese el costo del dia: 2
Cantidad a cancelar: $24.0

BUILD SUCCESSFUL (total time: 1 minute 15 seconds)*/