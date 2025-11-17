/**
 * Класс утилитарных методов для математических операций с матрицами.
 * Содержит статические методы для сложения, вычитания, умножения и вычисления определителя.
 */

public class MatrixOperations {

    /**
     * Выполняет сложение двух матриц.
     * Матрицы должны быть одинакового размера.
     *
     * @param a первая матрица
     * @param b вторая матрица
     * @return новая матрица - результат сложения
     * @throws IllegalArgumentException если матрицы разного размера
     * @throws NullPointerException если любая из матриц null
     */

    //СЛОЖЕНИЕ МАТРИЦ
    public static Matrix add(Matrix a, Matrix b) throws IllegalArgumentException {
        validateSameSize(a, b);

        Matrix result = new Matrix(a.getRows(), a.getCols());
        for (int i = 0; i < a.getRows(); i++) { //проход по строкам
            for (int j = 0; j < a.getCols(); j++) { //проход по столбцам
                double sum = a.getValue(i, j) + b.getValue(i, j); //само сложение
                result.setValue(i, j, sum);
            }
        }
        return result;
    }

    /**
     * Выполняет вычитание двух матриц (a - b).
     * Матрицы должны быть одинакового размера.
     *
     * @param a матрица, из которой вычитают
     * @param b матрица, которую вычитают
     * @return новая матрица - результат вычитания
     * @throws IllegalArgumentException если матрицы разного размера
     * @throws NullPointerException если любая из матриц null
     */

    //ВЫЧИТАНИЕ МАТРИЦ
    public static Matrix subtract(Matrix a, Matrix b) throws IllegalArgumentException {
        validateSameSize(a, b);

        Matrix result = new Matrix(a.getRows(), a.getCols());
        for (int i = 0; i < a.getRows(); i++) { //проход по строкам
            for (int j = 0; j < a.getCols(); j++) { //проход по столбцам
                double difference = a.getValue(i, j) - b.getValue(i, j); //вычитание
                result.setValue(i, j, difference);
            }
        }
        return result;
    }

    /**
     * Выполняет умножение двух матриц.
     * Количество столбцов первой матрицы должно равняться количеству строк второй матрицы.
     *
     * @param a первая матрица
     * @param b вторая матрица
     * @return новая матрица - результат умножения
     * @throws IllegalArgumentException если матрицы нельзя умножить
     * @throws NullPointerException если любая из матриц null
     */

    //УМНОЖЕНИЕ МАТРИЦ
    public static Matrix multiply(Matrix a, Matrix b) throws IllegalArgumentException {
        if (!a.canMultiply(b)) {
            throw new IllegalArgumentException(
                    "Какая досада... Согласно правилам математики - так нельзя умножить матрицы! Количество столбцов первой матрицы должно равняться количеству строк второй"
            );
        }

        Matrix result = new Matrix(a.getRows(), b.getCols());
        for (int i = 0; i < a.getRows(); i++) { //проход по строкам
            for (int j = 0; j < b.getCols(); j++) { //проход по столбцам
                double sum = 0;
                for (int k = 0; k < a.getCols(); k++) {
                    sum += a.getValue(i, k) * b.getValue(k, j); //произведение
                }
                result.setValue(i, j, sum);
            }
        }
        return result;
    }

    /**
     * Вычисляет определитель (детерминант) квадратной матрицы.
     * Использует рекурсивный алгоритм с разложением по строке.
     *
     * @param matrix квадратная матрица
     * @return значение определителя
     * @throws IllegalArgumentException если матрица не квадратная
     * @throws NullPointerException если матрица null
     */

    //DET МАТРИЦ
    public static double calculateDeterminant(Matrix matrix) throws IllegalArgumentException {
        if (!matrix.isSquare()) {
            throw new IllegalArgumentException("Какая досада... Согласно правилам математики - так нельзя! Определитель можно вычислить только для квадратной матрицы");
        }
        return calculateDeterminantRecursive(matrix);
    }

    /**
     * Рекурсивно вычисляет определитель матрицы.
     *
     * @param matrix матрица для вычисления определителя
     * @return значение определителя
     */

    private static double calculateDeterminantRecursive(Matrix matrix) {
        int size = matrix.getRows();

        if (size == 1) {
            return matrix.getValue(0, 0); //определитель для единичной (1 на 1) матрицы
        }
        if (size == 2) { //определитель для 2 на 2 матрицы
            return matrix.getValue(0, 0) * matrix.getValue(1, 1)
                    - matrix.getValue(0, 1) * matrix.getValue(1, 0);
        }

        //определитель для матрицы большей чем 2 на 2
        double determinant = 0;
        for (int col = 0; col < size; col++) {
            Matrix minor = createMinor(matrix, 0, col);
            double sign = (col % 2 == 0) ? 1 : -1;
            determinant += sign * matrix.getValue(0, col) * calculateDeterminantRecursive(minor);
        }
        return determinant;
    }

    /**
     * Создает минор матрицы путем исключения указанных строки и столбца.
     *
     * @param matrix исходная матрица
     * @param excludedRow индекс исключаемой строки
     * @param excludedCol индекс исключаемого столбца
     * @return новая матрица - минор
     */

    //СОЗДАНИЕ МИНОРА МАТРИЦЫ
    private static Matrix createMinor(Matrix matrix, int excludedRow, int excludedCol) {
        int minorSize = matrix.getRows() - 1;
        Matrix minor = new Matrix(minorSize, minorSize);

        int minorRow = 0;
        for (int row = 0; row < matrix.getRows(); row++) {
            if (row == excludedRow) continue;

            int minorCol = 0;
            for (int col = 0; col < matrix.getCols(); col++) {
                if (col == excludedCol) continue;

                minor.setValue(minorRow, minorCol, matrix.getValue(row, col));
                minorCol++;
            }
            minorRow++;
        }
        return minor;
    }

    /**
     * Проверяет, что матрицы одинакового размера.
     *
     * @param a первая матрица
     * @param b вторая матрица
     * @throws IllegalArgumentException если матрицы разного размера
     */

    private static void validateSameSize(Matrix a, Matrix b) {
        if (!a.isSameSize(b)) {
            throw new IllegalArgumentException("Какая досада... Согласно правилам математики - так нельзя! Матрицы должны быть одинакового размера");
        }
    }
}