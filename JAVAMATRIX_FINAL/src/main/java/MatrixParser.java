/**
 * Класс для парсинга матриц из текстового представления.
 * Поддерживает преобразование строкового ввода в объекты Matrix.
 */
public class MatrixParser {

    /**
     * Парсит матрицу из текстового представления.
     * Текст должен содержать числа, разделенные пробелами внутри строк,
     * и символы новой строки между строками матрицы.
     *
     * @param text текстовое представление матрицы
     * @return объект Matrix, созданный из текста
     * @throws IllegalArgumentException если текст пустой, содержит некорректные данные
     *                                  или строки имеют разное количество элементов
     * @throws NullPointerException если text равен null
     */

    public static Matrix parseMatrix(String text) throws IllegalArgumentException {
        String[] lines = text.trim().split("\n");
        if (lines.length == 0) { //проверка на то, пустая матрица или нет
            throw new IllegalArgumentException("Ну это за гранью математики... Матрица не может быть пустой!");
        }

        //определение размеров матрицы
        int rows = lines.length;
        int cols = lines[0].trim().split("\\s+").length;

        //создание пустой матрицы (для заполнения элементов)
        Matrix matrix = new Matrix(rows, cols);

        //сам парсинг
        for (int i = 0; i < rows; i++) {
            String[] elements = lines[i].trim().split("\\s+");

            if (elements.length != cols) { // проверка на то, чтоб в каждой строке было одинаковое кол-во элементов
                throw new IllegalArgumentException("Какая досада... Согласно правилам математики - так нельзя! Все строки матрицы должны иметь одинаковое количество чисел (элементов матрицы)");
            }

            for (int j = 0; j < cols; j++) {
                try {
                    double value = Double.parseDouble(elements[j]);
                    matrix.setValue(i, j, value);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Некорректный элемент матрицы: " + elements[j]);
                }
            }
        }

        return matrix;
    }
}