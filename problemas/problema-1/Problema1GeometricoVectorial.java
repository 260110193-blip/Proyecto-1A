import java.util.Scanner;

/**
 * Problema 1 — Módulo Geométrico-Vectorial (SIMUVECTOR-TIC)
 * Calcula los incrementos (deltaX, deltaY) y la distancia entre dos puntos
 * P1(x1, y1) y P2(x2, y2) utilizando únicamente variables y condicionales.
 */
public class Problema1GeometricoVectorial {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // Entrada de coordenadas del punto inicial P1(x1, y1)
        System.out.println("Punto inicial P1");
        System.out.print("x1: ");
        double x1 = lector.nextDouble();
        System.out.print("y1: ");
        double y1 = lector.nextDouble();

        // Entrada de coordenadas del punto final P2(x2, y2)
        System.out.println("Punto final P2");
        System.out.print("x2: ");
        double x2 = lector.nextDouble();
        System.out.print("y2: ");
        double y2 = lector.nextDouble();

        // Cálculo de incrementos en los ejes y magnitud/distancia del vector
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;
        double distancia = Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));

        // Validación condicional básica de coincidencia de puntos
        if (deltaX == 0 && deltaY == 0) {
            System.out.println("Aviso: P1 y P2 coinciden en el mismo punto.");
        }

        // Salida de resultados
        System.out.println("Incremento en x (deltaX): " + deltaX);
        System.out.println("Incremento en y (deltaY): " + deltaY);
        System.out.println("Distancia entre P1 y P2: " + distancia);

        lector.close();
    }
}
