package ru.javanumba.pox;

import javax.swing.*;
import java.awt.*;

/**
 * Панель для визуализации поля с людьми.
 */
public class AnimatedHumanInField extends JPanel {

    private int[][] data;
    private final int rows;
    private final int cols;
    private final int cellSize = Settings.SIZE_CELL;

    private JFrame frame;

    /**
     * Конструктор панели с данными поля.
     *
     * @param data двумерный массив с данными поля
     */
    public AnimatedHumanInField(int[][] data) {
        this.data = data;
        this.rows = data.length;
        this.cols = data[0].length;

        setPreferredSize(new Dimension(cols * cellSize, rows * cellSize));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Отрисовка клеток
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int value = data[row][col];
                Color color = getColorByValue(value);

                if (color != null) {
                    g.setColor(color);
                    g.fillRect(col * cellSize, row * cellSize, cellSize, cellSize);
                }

                // Граница ячейки
                g.setColor(Color.BLACK);
                g.drawRect(col * cellSize, row * cellSize, cellSize, cellSize);
            }
        }
    }

    /**
     * Возвращает цвет для значения клетки.
     *
     * @param val значение клетки
     * @return цвет или null, если пусто
     */
    private Color getColorByValue(int val) {
        return switch (val) {
            case -1 -> Color.GRAY;
            case 0 -> null;
            case 1 -> Color.BLUE;
            case 2 -> Color.ORANGE;
            case 3 -> Color.RED;
            case 4 -> Color.GREEN;
            default -> null;
        };
    }

    /**
     * Создаёт и показывает окно с панелью.
     * Если окно уже создано, делает его видимым.
     */
    public void showWindow() {
        if (frame == null) {
            SwingUtilities.invokeLater(() -> {
                frame = new JFrame("Animated Grid");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.getContentPane().add(this);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            });
        } else {
            SwingUtilities.invokeLater(() -> frame.setVisible(true));
        }
    }

    /**
     * Обновляет данные поля и перерисовывает панель.
     * Должен вызываться из EDT.
     */
    public void repaintField() {
        SwingUtilities.invokeLater(() -> {
            repaint();
        });
    }

    /**
     * Обновляет поле новыми данными.
     *
     * @param newData новый массив данных
     */
    public void updateData(int[][] newData) {
        this.data = newData;
    }
}

