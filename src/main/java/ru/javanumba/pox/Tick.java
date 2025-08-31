package ru.javanumba.pox;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс, управляющий обновлением состояний всех подписанных людей.
 */
public class Tick {

    private final List<Human> humans = new ArrayList<>();

    /**
     * Выполняет движение для всех подписанных людей.
     */
    public void move() {
        for (Human human : humans) {
            human.move();
        }
    }

    public void updateTick(){
        for (Human human : humans) {
            human.incrementCurrentTick();
        }
    }

    /**
     * Подписывает человека на обновления.
     *
     * @param human человек для подписки
     */
    public void subscribe(Human human) {
        humans.add(human);
    }

    /**
     * Отписывает человека от обновлений.
     *
     * @param human человек для отписки
     */
    public void unsubscribe(Human human) {
        humans.remove(human);
    }
}

