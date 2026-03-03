package com.example.sdt101_hw4.package_3;

public class PolymorphismDemo {
    public static void main(String[] args) {
        // Superclass a = new Subclass()
        PolySuper a = new PolySub();

        System.out.println(a.theMethod());

        // The method of subclass (PolySub.theMethod) will be called because Java uses dynamic dispatch
        // for overridden instance methods: the runtime type of the object decides which override runs.
    }
}