package com.example.sdt101_hw4.package_1;

public class InheritanceDemo {
    public static void main(String[] args) {
        SubClass sub = new SubClass();
        System.out.println("Created: " + sub.getClass());

        SuperClass a = new SubClass();

        // This is not an error because a variable of a superclass type can reference an object of any subclass type.
        // polymorphism: using a common parent type to handle specialized objects.
        System.out.println("a.getClass() = " + a.getClass());

        sub.showAccessToParentFields();

        // Overloading: same class
        System.out.println("SuperClass overload greet(): " + a.greet());
        System.out.println("SuperClass overload greet(String): " + a.greet("Misha"));

        // Overloading: inherited class extra overload
        System.out.println("SubClass overload greet(int): " + sub.greet(3));

        // Overriding: ensure correct method is called
        System.out.println("a.identity() (should call SubClass override): " + a.identity());

        // Constructors: prove default super() is called even if not present explicitly
        System.out.println("--- ctor test (implicit super) ---");
        new SubClass();

        System.out.println("--- ctor test (non-default super) ---");
        new SubClass("AbstractBase(custom)", "priv(custom)", "prot(custom)", "pub(custom)");

        // Abstract method implementation available through inheritance chain
        System.out.println("a.describeAbstractBase(): " + a.describeAbstractBase());
    }
}