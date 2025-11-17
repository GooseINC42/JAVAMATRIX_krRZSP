/**
 * Класс для работы с матрицами.
 * Представляет собой математическую матрицу с основными операциями хранения данных.
 */
public class Matrix {
    private final double[][] data;
    private final int rows;
    private final int cols;

    /**
     * Создает новую пустую матрицу указанного размера.
     * Все элементы инициализируются нулями.
     *
     * @param rows количество строк в матрице
     * @param cols количество столбцов в матрице
     * @throws IllegalArgumentException если rows или cols меньше или равно 0
     */

    // создаём пустую матрицу
    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }
    /**
     * Создает матрицу из готового двумерного массива.
     *
     * @param data двумерный массив чисел, представляющий матрицу
     * @throws IllegalArgumentException если data null или пустой
     * @throws IllegalArgumentException если строки массива имеют разную длину
     */
    // создаём матрицу из готового массива чисел
    public Matrix(double[][] data) {
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = data;
    }
    /**
     * Возвращает количество строк в матрице.
     *
     * @return количество строк
     */

    public int getRows() { return rows; }

    /**
     * Возвращает количество столбцов в матрице.
     *
     * @return количество столбцов
     */

    public int getCols() { return cols; }

    /**
     * Получает значение элемента матрицы по указанным индексам.
     *
     * @param row индекс строки (начинается с 0)
     * @param col индекс столбца (начинается с 0)
     * @return значение элемента матрицы
     * @throws IndexOutOfBoundsException если индексы выходят за границы матрицы
     */

    public double getValue(int row, int col) { return data[row][col]; }

    /**
     * Устанавливает значение элемента матрицы по указанным индексам.
     *
     * @param row индекс строки (начинается с 0)
     * @param col индекс столбца (начинается с 0)
     * @param value новое значение элемента
     * @throws IndexOutOfBoundsException если индексы выходят за границы матрицы
     */

    public void setValue(int row, int col, double value) { data[row][col] = value; }

    /**
     * Проверяет, имеет ли текущая матрица такой же размер, как и другая матрица.
     *
     * @param other другая матрица для сравнения
     * @return true если матрицы одинакового размера, false в противном случае
     */

    //проверка одинакового размера
    public boolean isSameSize(Matrix other) {
        return this.rows == other.rows && this.cols == other.cols;
    }

    /**
     * Проверяет, можно ли умножить текущую матрицу на другую матрицу.
     * Умножение возможно если количество столбцов текущей матрицы равно
     * количеству строк другой матрицы.
     *
     * @param other матрица, на которую нужно умножить
     * @return true если умножение возможно, false в противном случае
     */

    //проверка возможности умножения
    public boolean canMultiply(Matrix other) {
        return this.cols == other.rows;
    }

    /**
     * Проверяет, является ли матрица квадратной.
     * Квадратная матрица имеет одинаковое количество строк и столбцов.
     *
     * @return true если матрица квадратная, false в противном случае
     */

    //проверка квадратная ли матрица (число строк = числу столбцов)
    public boolean isSquare() {
        return rows == cols;
    }

    /**
     * Возвращает строковое представление матрицы.
     * Элементы форматируются с двумя знаками после запятой.
     *
     * @return строковое представление матрицы
     */

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(String.format("%8.2f", data[i][j]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}