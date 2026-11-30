/**
 * Ejercicio 04: Nómina empresa: Realizar un programa Java que permita pedir por
 * teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el 
 * nombre, número de días trabajados y costo del día de trabajo. Calcular el
 * valor a cancelar por la empresa para cada empleado. Presentar un informe como
 * el siguiente:
 * NOMBRE	NUMERO DE DÍAS TRABAJADOS      COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10	                           2,5 $	   25 $
Nombre 2	11	                           2 dólares	   22 dólares
Nombre 3	9	                           $3	           27 dólares
Nombre 4	5	                           4 dólares	   20 $
Nombre 5	12	                            2 dólares	   24 dólares" .
 * @author Ariel Puertas
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio04_Nomina_de_empresaa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String name,tabla="";
        int numtraba=0;
        double cosdia=0,limi=0;
        while (limi < 5) {            
            System.out.printf("nombre: ");
            name=tcl.nextLine();
            System.out.printf("numeros de dias trabajados: ");
            numtraba=tcl.nextInt();
            System.out.printf("costo del dia: ");
            cosdia=tcl.nextDouble();
            tcl.nextLine();
            double cantcance=numtraba*cosdia;
            limi++; 
            tabla += name + "\t\t" + numtraba + "\t\t\t\t$" + cosdia + "\t\t$" +
                    cantcance + "\n";
        }
        System.out.println("\nNOMBRE\t\tNUMEROS DE DIAS TRABAJADOS\tCOSTO DEL "
                + "DIA\tCANTIDAD A CANCELAR");
        System.out.println(tabla);
    }
}
/***
 * EVIDENCIA DEL RUN:
nombre: alex
numeros de dias trabajados: 10
costo del dia: 2,5
nombre: juan
numeros de dias trabajados: 11
costo del dia: 2
nombre: raul
numeros de dias trabajados: 9
costo del dia: 3
nombre: bruce
numeros de dias trabajados: 5
costo del dia: 4
nombre: luis
numeros de dias trabajados: 12
costo del dia: 2

NOMBRE		NUMEROS DE DIAS TRABAJADOS	COSTO DEL DIA	CANTIDAD A CANCELAR
alex		10				$2.5		$25.0
juan		11				$2.0		$22.0
raul		9				$3.0		$27.0
bruce		5				$4.0		$20.0
luis		12				$2.0		$24.0*/