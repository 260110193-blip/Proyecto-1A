import java.util.Scanner;

/**
 * Problema 2 — Módulo Financiero-Lógico (SIMUVECTOR-TIC)
 * Evalúa la tasa de impuesto (0%, 8% o 16%) a partir de las proposiciones
 * lógicas p (estudiante acreditado) y q (equipo de catálogo educativo),
 * calcula el monto de impuesto y el costo final usando variables y condicionales.
 */
public class Problema2FinancieroLogico {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Precio base: ");
        double precioBase = lector.nextDouble();

        System.out.print("Comprador estudiante acreditado (1=si, 0=no): ");
        int p = lector.nextInt();

        System.out.print("Equipo de catalogo educativo (1=si, 0=no): ");
        int q = lector.nextInt();

        if ((p != 0 && p != 1) || (q != 0 && q != 1)) {
            System.out.println("Error: escribe solo 1 o 0.");
        } else {
            boolean esEstudiante = (p == 1);
            boolean esEducativo = (q == 1);
            int porcentaje;

            if (esEstudiante && esEducativo) {
                porcentaje = 0;
            } else if (esEstudiante || esEducativo) {
                porcentaje = 8;
            } else {
                porcentaje = 16;
            }

            double montoImpuesto = precioBase * (porcentaje / 100.0);
            double costoFinal = precioBase + montoImpuesto;

            System.out.println("Tasa de impuesto: " + porcentaje + "%");
            System.out.println("Monto de impuesto: $" + montoImpuesto);
            System.out.println("Costo final: $" + costoFinal);
        }

        lector.close();
    }
}
