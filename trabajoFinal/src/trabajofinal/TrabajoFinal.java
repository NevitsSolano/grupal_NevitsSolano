package trabajofinal;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author tiven
 */
public class TrabajoFinal {

    public static void main(String[] args) {
        // TODO code application logic here

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        double meta;
        double tiempo_total;
        double tiempo_academico;
        int limite = 7;
        int cont = 1;
        double tiempo_recreativo;
        double suma_total = 0;
        double suma_academico = 0;
        double suma_recreativo = 0;
        int dias_superados = 0;
        double promedio;
        double porcentaje_academico;
        double porcentaje_recreativo;

        System.out.println("Ingrese la meta diaria de uso recreativo en horas:");
        meta = entrada.nextDouble();

        while (meta < 0 || meta > 24) {
            System.out.println("Meta incorrecta. Ingrese un valor entre 0 y 24:");
            meta = entrada.nextDouble();
        }

        while (cont <= limite) {
            System.out.println("\nDía " + cont);

            System.out.println("Ingrese el tiempo total de uso en horas:");
            tiempo_total = entrada.nextDouble();

            System.out.println("Ingrese el tiempo académico en horas:");
            tiempo_academico = entrada.nextDouble();

            if (tiempo_total >= 0 && tiempo_total <= 24
                    && tiempo_academico >= 0
                    && tiempo_academico <= tiempo_total) {

                tiempo_recreativo = tiempo_total - tiempo_academico;

                if (tiempo_recreativo > meta) {
                    dias_superados = dias_superados + 1;
                    System.out.println("Meta diaria superada.");
                } else {
                    System.out.println("Dentro de la meta diaria.");
                }

                suma_total = suma_total + tiempo_total;
                suma_academico = suma_academico + tiempo_academico;
                suma_recreativo = suma_recreativo + tiempo_recreativo;

                cont = cont + 1;

            } else {
                System.out.println("Tiempos incorrectos. Ingrese nuevamente "
                        + "los datos del día.");
            }
        }

        promedio = suma_total / limite;

        if (suma_total > 0) {
            porcentaje_academico = (suma_academico * 100) / suma_total;
            porcentaje_recreativo = (suma_recreativo * 100) / suma_total;
        } else {
            porcentaje_academico = 0;
            porcentaje_recreativo = 0;
        }

        System.out.printf("\nREPORTE SEMANAL\n"
                + "Tiempo total: %.2f horas\n"
                + "Tiempo académico: %.2f horas\n"
                + "Tiempo recreativo: %.2f horas\n"
                + "Promedio diario: %.2f horas\n"
                + "Días en que se superó la meta: %d\n"
                + "Porcentaje académico: %.2f\n"
                + "Porcentaje recreativo: %.2f\n",
                suma_total,
                suma_academico,
                suma_recreativo,
                promedio,
                dias_superados,
                porcentaje_academico,
                porcentaje_recreativo);

        if (dias_superados == 0) {
            System.out.println("Valoración general: Meta cumplida todos los días.");
        } else {
            if (dias_superados == limite) {
                System.out.println("Valoración general: Meta superada todos los días.");
            } else {
                System.out.println("Valoración general: Cumplimiento parcial de la meta.");
            }
        }
    }
}
