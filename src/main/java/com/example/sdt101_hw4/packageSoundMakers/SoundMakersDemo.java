package com.example.sdt101_hw4.packageSoundMakers;

import java.util.ArrayList;

public class SoundMakersDemo {
    public static void main(String[] args) {
        // ArrayList<SoundMaker> with Cat, Dog, Cow, Pig, Bee, Cricket, Frog
        ArrayList<SoundMaker> list = new ArrayList<>();
        list.add(new Cat());
        list.add(new Dog());
        list.add(new Cow());
        list.add(new Pig());
        list.add(new Bee());
        list.add(new Cricket());
        list.add(new Frog());

        for (SoundMaker s : list) {
            s.makeSound();
        }
    }
}