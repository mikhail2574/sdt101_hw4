package com.example.sdt101_hw4.package_4;

import java.util.ArrayList;

public class AnimalSoundsDemo {
    public static void main(String[] args) {
        // ArrayList<Animal> with different objects
        ArrayList<Animal> list = new ArrayList<>();
        list.add(new Cat());
        list.add(new Cow());
        list.add(new Dog());
        list.add(new Pig());

        // Iterate and call makeSound()
        for (Animal a : list) {
            a.makeSound();
        }
    }
}