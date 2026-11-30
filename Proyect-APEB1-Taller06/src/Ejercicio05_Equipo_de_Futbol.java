/**
 * Ejercicio 05: Equipo de fútbol: Generar una solución que permita ingresar
 * jugadores de fútbol; por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida.
* Se debe imprimir el siguiente informe (usar una cadena de acumulación) :
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87" .
 * @author Ariel Puertas
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio05_Equipo_de_Futbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int inic=1,edad,numEst=0;
        String acumulador="",name,posicion;
        double estatura,acumuEstatu=0,acumuEdad=0;
        while (inic==1) {
            System.out.print("Nombre del Jugador:");
            name=tcl.nextLine();
            System.out.print("Posicion del campo:");
            posicion=tcl.nextLine();
            System.out.print("Edad:");
            edad=tcl.nextInt();
            System.out.print("Estatura:");
            estatura=tcl.nextDouble();
            numEst++;
            acumulador+=numEst+"."+ name + "-"+posicion+"-," + "edad "+edad+","+ "estatura "+estatura+"\n";
            System.out.println("Quiere seguir con el informe= (1= SI) O (2= NO)");
            inic=tcl.nextInt();
            acumuEdad+=edad;
            acumuEstatu+=estatura;
            tcl.nextLine();
        }
        double promEdad=acumuEdad/numEst,promEstatu=acumuEstatu/numEst;
        System.out.println("Listado de jugadores");
        System.out.println(acumulador);
        System.out.printf("Promedio de Edades= %.2f\n Promedio de estatura= %.2f\n",promEdad,promEstatu);
    }
}
/***
 * EVIDENCIA DEL RUN:
Nombre del Jugador: Alexander Dominguez
Posicion del campo: Arquero
Edad: 32
Estatura: 1,95
Quiere seguir con el informe= (1= SI) O (2= NO)
1
Nombre del Jugador: Xavier Arreaga
Posicion del campo: Defensa
Edad: 24
Estatura: 1,85
Quiere seguir con el informe= (1= SI) O (2= NO)
1
Nombre del Jugador: Moises Caicedo
Posicion del campo: Mediocentro
Edad: 19
Estatura: 1,88
Quiere seguir con el informe= (1= SI) O (2= NO)
1
Nombre del Jugador: Angel Mena
Posicion del campo: Delantero
Edad: 27
Estatura: 1,93
Quiere seguir con el informe= (1= SI) O (2= NO)
1
Nombre del Jugador: Michael Estrada
Posicion del campo: Delantero
Edad: 32
Estatura: 1,75
Quiere seguir con el informe= (1= SI) O (2= NO)
2
Listado de jugadores
1.Alexander Dominguez-Arquero-,edad 32,estatura 1.95
2.Xavier Arreaga-Defensa-,edad 24,estatura 1.85
3.Moises Caicedo-Mediocentro-,edad 19,estatura 1.88
4.Angel Mena-Delantero-,edad 27,estatura 1.93
5.Michael Estrada-Delantero-,edad 32,estatura 1.75

Promedio de Edades= 26,80
 Promedio de estatura= 1,87
BUILD SUCCESSFUL (total time: 3 minutes 24 seconds)*/