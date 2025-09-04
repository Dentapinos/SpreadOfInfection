package ru.javanumba.pox;

import ru.javanumba.pox.utils.FieldUtils;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

/**
 * Панель для визуализации поля с людьми.
 */
public class AnimatedHumanInField extends JPanel {

    private int[][] data;
    private final int rows;
    private final int cols;
    private final int cellSize = Settings.SIZE_CELL;

    private JFrame frame;

    // Новые поля для информации сверху
    private static int tick = 0;

    // Иконки для информации сверху — можно переиспользовать те же иконки, что и в поле
    private final Image iconBarrier = new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/icon_BARRIER.png"))).getImage();
    private final Image iconSusceptible = new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/icon_SUSCEPTIBLE.png"))).getImage();
    private final Image iconInfected = new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/icon_INFECTED.png"))).getImage();
    private final Image iconInfectious = new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/icon_INFECTIOUS.png"))).getImage();
    private final Image iconRecovered = new ImageIcon(Objects.requireNonNull(getClass().getResource("/icons/icon_RECOVERED.png"))).getImage();

    // Размер строки информации сверху
    private final int infoHeight = 30;

    public AnimatedHumanInField(int[][] data) {
        this.data = data;
        this.rows = data.length;
        this.cols = data[0].length;

        // Добавляем высоту для строки информации сверху
        setPreferredSize(new Dimension(cols * cellSize, rows * cellSize + infoHeight));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Сначала рисуем строку информации сверху
        drawInfoLine(g);

        // Смещаем начало отрисовки поля вниз на infoHeight
        int yOffset = infoHeight;

        // Отрисовка клеток
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int value = data[row][col];

                Image icon = getIconByValue(value);

                // Граница ячейки
                g.setColor(Color.BLACK);
                g.drawRect(col * cellSize, yOffset + row * cellSize, cellSize, cellSize);

                if (icon != null) {
                    int x = col * cellSize;
                    int y = yOffset + row * cellSize;
                    g.drawImage(icon, x, y, cellSize, cellSize, null);
                }
            }
        }
    }

    private void drawInfoLine(Graphics g) {
        // Заливка фона строки информации
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), infoHeight);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));

        int x = 5;
        int y = 20; // базовая линия текста (пример)

        // Рисуем "Tick: N"
        g.drawString("Tick: " + tick, x, y);
        x += 70;

        // Подсчёт количества для каждого типа
        int countSusceptible = FieldUtils.countValue(data, 1);
        int countInfected = FieldUtils.countValue(data, 2);
        int countInfectious = FieldUtils.countValue(data, 3);
        int countRecovered = FieldUtils.countValue(data, 4);

        // Размер иконки в info line (можно меньше cellSize)
        int iconSize = 20;

        // Рисуем иконку + количество для 4 типов (например: Susceptible, Infected, Infectious, Recovered)
        // Если нужно Barrier тоже, добавьте

        // 1. Susceptible
        g.drawImage(iconSusceptible, x, y - iconSize + 4, iconSize, iconSize, null);
        x += iconSize + 5;
        g.drawString("Подвержены: " + countSusceptible, x, y);
        x += 130;

        // 2. Infected
        g.drawImage(iconInfected, x, y - iconSize + 4, iconSize, iconSize, null);
        x += iconSize + 5;
        g.drawString("Заражены: " + countInfected, x, y);
        x += 130;

        // 3. Infectious
        g.drawImage(iconInfectious, x, y - iconSize + 4, iconSize, iconSize, null);
        x += iconSize + 5;
        g.drawString("Заразные: " + countInfectious, x, y);
        x += 130;

        // 4. Recovered
        g.drawImage(iconRecovered, x, y - iconSize + 4, iconSize, iconSize, null);
        x += iconSize + 5;
        g.drawString("Выздоровели/Иммунитет: " + countRecovered, x, y);
    }

    // Подсчёт количества клеток с заданным значением
    private int countValue(int val) {
        int count = 0;
        for (int[] row : data) {
            for (int cell : row) {
                if (cell == val) count++;
            }
        }
        return count;
    }

    // Метод для получения иконки по значению (оставляем ваш)
    private Image getIconByValue(int value) {
        return switch (value) {
            case -1 -> iconBarrier;
            case 1 -> iconSusceptible;
            case 2 -> iconInfected;
            case 3 -> iconInfectious;
            case 4 -> iconRecovered;
            default -> null;
        };
    }

    // Метод для обновления тика
    public void setTick(int tick) {
        this.tick = tick;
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
     */
    public void repaintField() {
        tick++;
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

