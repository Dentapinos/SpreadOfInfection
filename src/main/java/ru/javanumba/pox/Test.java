package ru.javanumba.pox;

import java.util.Random;

public class Test {
    public static void main(String[] args) {

        Random rand = new Random();

        int v = (int)(rand.nextDouble() * 10);
        System.out.println(v);

    }
}
