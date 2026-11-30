package trabajofinal;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author tiven
 */
public class TrabajoFinalNevits {

    public static void main(String[] args) {
        // TODO code application logic here

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        double meta;
        double tiempoTotal;
        double tiempoAcademico;
        int limite = 7;
        int cont = 1;
        double tiempoRecreativo;
        double sumaTotal = 0;
        double sumaAcademico = 0;
        double sumaRecreativo = 0;
        int diasSuperados = 0;
        double promedio;
        double porcentajeAcademico;
        double porcentajeRecreativo;
        String valoracion;

        // Ingreso de la meta diaria
        System.out.println("Ingrese la meta diaria de uso recreativo en horas:");
        meta = entrada.nextDouble();

        // Validar la meta diaria
        while (meta < 0 || meta > 24) {
            System.out.println("Meta incorrecta. Ingrese un valor entre 0 y 24:");
            meta = entrada.nextDouble();
        }

        // Registro de los siete días
        while (cont <= limite) {

            System.out.println("\nDía: " + cont);

            System.out.println("Ingrese el tiempo total de uso en horas:");
            tiempoTotal = entrada.nextDouble();

            System.out.println("Ingrese el tiempo académico en horas:");
            tiempoAcademico = entrada.nextDouble();

            // Validar los tiempos ingresados
            if (tiempoTotal >= 0 && tiempoTotal <= 24
                    && tiempoAcademico >= 0
                    && tiempoAcademico <= tiempoTotal) {

                // Calcular el tiempo recreativo
                tiempoRecreativo = tiempoTotal - tiempoAcademico;

                // Verificar el cumplimiento de la meta diaria
                if (tiempoRecreativo > meta) {
                    diasSuperados = diasSuperados + 1;
                    System.out.println("Meta diaria superada");
                } else {
                    System.out.println("Dentro de la meta diaria");
                }

                // Acumular los tiempos de uso
                sumaTotal = sumaTotal + tiempoTotal;
                sumaAcademico = sumaAcademico + tiempoAcademico;
                sumaRecreativo = sumaRecreativo + tiempoRecreativo;

                cont = cont + 1;

            } else {
                System.out.println("Tiempos incorrectos. Ingrese nuevamente "
                        + "los datos del día");
            }
        }

        // Calcular el promedio diario
        promedio = sumaTotal / limite;

        // Calcular los porcentajes
        if (sumaTotal > 0) {
            porcentajeAcademico = (sumaAcademico * 100) / sumaTotal;
            porcentajeRecreativo = (sumaRecreativo * 100) / sumaTotal;
        } else {
            porcentajeAcademico = 0;
            porcentajeRecreativo = 0;
        }

        // Determinar la valoración general
        if (diasSuperados == 0) {
            valoracion = "Meta cumplida todos los días";
        } else {
            if (diasSuperados == limite) {
                valoracion = "Meta superada todos los días";
            } else {
                valoracion = "Cumplimiento parcial de la meta";
            }
        }

        // Presentar el reporte semanal
        System.out.printf("\nREPORTE SEMANAL\n"
                + "Tiempo total: %.2f horas\n"
                + "Tiempo académico: %.2f horas\n"
                + "Tiempo recreativo: %.2f horas\n"
                + "Promedio diario: %.2f horas\n"
                + "Días en que se superó la meta: %d\n"
                + "Porcentaje académico: %.2f%s\n"
                + "Porcentaje recreativo: %.2f%s\n"
                + "Valoración general: %s\n",
                sumaTotal,
                sumaAcademico,
                sumaRecreativo,
                promedio,
                diasSuperados,
                porcentajeAcademico, "%",
                porcentajeRecreativo, "%",
                valoracion);

    }

}
