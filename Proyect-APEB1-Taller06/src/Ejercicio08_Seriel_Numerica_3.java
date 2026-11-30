import java.util.Scanner;
public class Ejercicio08_Seriel_Numerica_3 {
     public static void main(String[] args) {
         Scanner tcl = new Scanner(System.in);
        int nume = 1, deno = 0, signo = -1;
        double sumatoria = 0;
        System.out.print("sumatoria = ");
        while (deno < 10) {
            deno++;
                System.out.print("-(" + nume + "/" + deno + ")");
            sumatoria += signo * (1.0 / deno);
            signo *= -1;
        }
        System.out.printf("\nResultado de la sumatoria = %f\n", sumatoria);
    }
}
/***
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
Resultado de la sumatoria = -0,645635
BUILD SUCCESSFUL (total time: 0 seconds)*/