public class MatrixProcessor {
    public static void main(String[] args) {
        // Matriz A de tamaño 2x3
        double[][] matrizA = {
            {2, 4, 3},
            {2, 6, 7}
        };
        // Matriz B de tamaño 2x3
        double[][] matrizB = {
            {8, 8, 2},
            {3, 9, 2}
        };
        // Realizar la operación seleccionada
        double[][] resultado = restar(matrizA, matrizB);
        // Mostrar resultado en consola
        System.out.println("--- Resultado ---");
        imprimir(resultado);
    }
    /**
     * Resta dos matrices de dimensiones idénticas.
     */
    public static double[][] restar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        double[][] res = new double[filas][columnas];
        for (int i = 0; i < filas; i++) { 
            for (int j = 0; j < columnas; j++) { 
                res[i][j] = a[i][j] - b[i][j]; 
            }
        }
        return res;
    }
    /**
     * Imprime de forma ordenada la matriz resultante en consola.
     */
    public static void imprimir(double[][] matriz) {
        for (double[] fila : matriz) {
            System.out.print("[ ");
            for (double val : fila) {
                System.out.print(val + "  ");
            }
            System.out.println("]");
        }
    }
}