package ru.javanumba.pox;

import ru.javanumba.pox.entity.Human;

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

    /**
     * Обновляет состояние всех подписанных людей (например, состояние инфекции).
     */
    public void updateStates(){
        for (Human human : humans) {
            human.updateState();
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

