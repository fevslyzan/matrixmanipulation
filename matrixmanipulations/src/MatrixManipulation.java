import java.util.Scanner;
import java.util.Random;

public class MatrixManipulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(); //ввод размерности матрицы

        // создание матрицы
        double[][] matrix = new double[n][n];
        Random random = new Random();

        // заполнение
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = -n + (random.nextDouble() * 2 * n); //от -n до n
            }
        }
        System.out.println("Исходная матрица:");
        DemoMatrixManipulations(matrix);
        subtractRowValue(matrix);
        System.out.println("\nМатрица после вычитания средних значений:");
        DemoMatrixManipulations(matrix);
        countSaddlePoints(matrix);
        System.out.println("\nМатрица после вычисления седловых точек");
        DemoMatrixManipulations(matrix);
    }

    //вычитание среднего арифметического значения, параметор n
    public static void subtractRowValue(double[][] matrix) {
        int n = matrix.length;

        // вычисление среднего и вычитание его из всех элементов
        for (int i = 0; i < n; i++) {
            double value = 0;
            for (int j = 0; j < n; j++) {
                value += matrix[i][j];
            }
            double sum = value / n; //среднее
            for (int j = 0; j < n; j++) { //вычитаем
                matrix[i][j] -= sum;
            }
        }
    }
//вычисление седловых точек, параметр n
    public static int countSaddlePoints(double[][] matrix) {
        int n = matrix.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                boolean MinInRow = true;
                boolean MaxInCol = true;

                // проверка минимума в строке
                for (int k = 0; k < n; k++) {
                    if (matrix[i][k] < matrix[i][j]) {
                        MinInRow = false;
                        break;
                    }
                }

                // проверка максимума в столбце
                for (int k = 0; k < n; k++) {
                    if (matrix[k][j] > matrix[i][j]) {
                        MaxInCol = false;
                        break;
                    }
                }

                if (MinInRow && MaxInCol) { //проверка условия, что если Аi, j является минимальным элементом в
                    // i-й строке и максимальным в j-м столбце
                    count++;
                }
            }
        }
        return count;
    }
    //вывод данных, параметор матрица
    public static void DemoMatrixManipulations(double[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%6.1f", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
// rows - строки сols - столбцы
