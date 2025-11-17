import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Класс для работы c калькулятором.
 * Представляет собой основную программу с настройками дизайна.
 */
public class MatrixCalculator extends JFrame {
    //создаём переменные для интерфейса
    /**
     * Текстовое поле для ввода матрицы A
     */
    private JTextArea matrixATextArea;
    /**
     * Текстовое поле для ввода матрицы B
     */
    private JTextArea matrixBTextArea;
    /**
     * Текстовое поле для вывода результата
     */
    private JTextArea resultTextArea;
    /**
     * Комбобокс для выбора операции
     */
    private JComboBox<String> operationComboBox;

    /**
     * Объект матрицы A
     */
    private Matrix matrixA;
    /**
     * Объект матрицы B
     */
    private Matrix matrixB;

    /**
     * Конструктор класса MatrixCalculator.
     * Инициализирует графический интерфейс.
     */
    public MatrixCalculator() {
        initializeGUI();
    }

    /**
     * Инициализирует графический интерфейс.
     * Устанавливает заголовок, размер, расположение элементов.
     */
    private void initializeGUI() {
        setTitle("Калькулятор для работы с матрицами");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(800, 600);

        createInputPanel();
        createControlPanel();
        createResultPanel();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Создаёт панель ввода матриц.
     * Содержит текстовые области для ввода матриц A и B.
     */
    private void createInputPanel() {
        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //текст в текстовых областях
        matrixATextArea = createTextArea("Введите элементы через пробел.\nДля новой строки используйте клавишу enter.\nПример:\n1 2 3\n4 5 6");
        matrixBTextArea = createTextArea("Введите элементы через пробел.\nДля новой строки используйте клавишу enter.\nПример:\n10 11 12\n13 14 15");

        inputPanel.add(createMatrixPanel("Матрица A", matrixATextArea));
        inputPanel.add(createMatrixPanel("Матрица B", matrixBTextArea));

        add(inputPanel, BorderLayout.CENTER);
    }

    /**
     * Создаёт панель с текстовым полем и заголовком.
     *
     * @param title заголовок панели
     * @param textArea текстовое поле
     * @return JScrollPane с панелью
     */
    private JScrollPane createMatrixPanel(String title, JTextArea textArea) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));

        JScrollPane scrollPane = new JScrollPane(textArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        return new JScrollPane(panel);
    }

    /**
     * Создаёт текстовое поле с заданным плейсхолдером и настройками шрифта.
     *
     * @param placeholder текст-заглушка
     * @return JTextArea с настройками
     */
    private JTextArea createTextArea(String placeholder) {
        JTextArea textArea = new JTextArea(placeholder, 10, 20);
        textArea.setFont(new Font("Roboto", Font.PLAIN, 14));
        return textArea;
    }

    /**
     * Создаёт панель управления с кнопками и выпадающим списком операций.
     */
    private void createControlPanel() {
        JPanel controlPanel = new JPanel(new FlowLayout());

        String[] operations = {
                "Сложение", "Вычитание", "Умножение",
                "Определитель A", "Определитель B"
        };

        operationComboBox = new JComboBox<>(operations);
        JButton executeButton = new JButton("Выполнить");
        JButton clearButton = new JButton("Очистить");

        //оранжевые кнопочки
        executeButton.setBackground(new Color(255, 119, 0));
        executeButton.setForeground(Color.WHITE);
        executeButton.setOpaque(true);
        executeButton.setBorderPainted(false);

        clearButton.setBackground(new Color(255, 119, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setOpaque(true);
        clearButton.setBorderPainted(false);

        executeButton.addActionListener(this::executeOperation);
        clearButton.addActionListener(e -> clearAll());

        controlPanel.add(new JLabel("Операция:"));
        controlPanel.add(operationComboBox);
        controlPanel.add(executeButton);
        controlPanel.add(clearButton);

        add(controlPanel, BorderLayout.NORTH);
    }

    /**
     * Создаёт панель вывода результата.
     * Содержит текстовое поле, в которое выводится результат вычислений.
     */
    private void createResultPanel() {
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Результат:"));

        resultTextArea = new JTextArea(8, 60);
        resultTextArea.setEditable(false);
        resultTextArea.setFont(new Font("Roboto", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(resultTextArea);
        resultPanel.add(scrollPane, BorderLayout.CENTER);

        add(resultPanel, BorderLayout.SOUTH);
    }

    /**
     * Обработчик нажатия на кнопку "Выполнить".
     * Загружает матрицы, определяет выбранную операцию и выполняет её.
     *
     * @param e событие действия
     */
    private void executeOperation(ActionEvent e) {
        try {
            loadMatrices();
            String selectedOperation = (String) operationComboBox.getSelectedItem();

            switch (selectedOperation) {
                case "Сложение" -> performAddition();
                case "Вычитание" -> performSubtraction();
                case "Умножение" -> performMultiplication();
                case "Определитель A" -> calculateDeterminantA();
                case "Определитель B" -> calculateDeterminantB();
            }
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    /**
     * Загружает матрицы A и B из текстовых полей.
     */
    private void loadMatrices() {
        matrixA = MatrixParser.parseMatrix(matrixATextArea.getText());
        matrixB = MatrixParser.parseMatrix(matrixBTextArea.getText());
    }

    /**
     * Выполняет сложение матриц A и B.
     */
    private void performAddition() {
        Matrix result = MatrixOperations.add(matrixA, matrixB);
        displayResult("Результат сложения:\n" + result);
    }

    /**
     * Выполняет вычитание матриц A и B.
     */
    private void performSubtraction() {
        Matrix result = MatrixOperations.subtract(matrixA, matrixB);
        displayResult("Результат вычитания:\n" + result);
    }

    /**
     * Выполняет умножение матриц A и B.
     */
    private void performMultiplication() {
        Matrix result = MatrixOperations.multiply(matrixA, matrixB);
        displayResult("Результат умножения:\n" + result);
    }

    /**
     * Вычисляет определитель матрицы A.
     */
    private void calculateDeterminantA() {
        double determinant = MatrixOperations.calculateDeterminant(matrixA);
        displayResult("Определитель матрицы A: " + determinant);
    }

    /**
     * Вычисляет определитель матрицы B.
     */
    private void calculateDeterminantB() {
        double determinant = MatrixOperations.calculateDeterminant(matrixB);
        displayResult("Определитель матрицы B: " + determinant);
    }

    /**
     * Отображает результат в текстовом поле результата.
     *
     * @param message сообщение для отображения
     */
    private void displayResult(String message) {
        resultTextArea.setText(message);
    }

    /**
     * Отображает сообщение об ошибке в диалоговом окне.
     *
     * @param message сообщение об ошибке
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Очищает все текстовые поля.
     */
    private void clearAll() {
        matrixATextArea.setText("");
        matrixBTextArea.setText("");
        resultTextArea.setText("");
    }

    /**
     * Точка входа в приложение.
     * Запускает графический интерфейс в потоке событий Swing.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MatrixCalculator::new);
    }
}
