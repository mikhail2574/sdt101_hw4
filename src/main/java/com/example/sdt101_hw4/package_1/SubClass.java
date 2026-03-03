package com.example.sdt101_hw4.package_1;

public class SubClass extends SuperClass {

    private String childOnly = "childOnly(sub)";

    //default superclass constructor is called even when no direct superclass constructor call present
    public SubClass() {
        // Java calls super() implicitly.
        System.out.println("SubClass(): constructor called (super() was called implicitly)");
    }

    public SubClass(String abstractBaseName, String privateVar, String protectedVar, String publicVar) {
        super(abstractBaseName, privateVar, protectedVar, publicVar);
        System.out.println("SubClass(...): constructor called (non-default super(...) used)");
    }

    // access superclass instance variables inside child class methods.
    public void showAccessToParentFields() {
        System.out.println("Cannot access SuperClass.privateVar directly because it is private.");

        // protected and public are accessible:
        System.out.println("Accessing protectedVar from parent: " + protectedVar);
        System.out.println("Accessing publicVar from parent: " + publicVar);

        // private can be accessed via public getter:
        System.out.println("Accessing privateVar via getter: " + getPrivateVar());
    }

    // overloading in inherited class
    public String greet(int times) {
        return "Hello x" + times + " from SubClass.greet(int)";
    }

    // Overridden method
    @Override
    public String identity() {
        // super keyword => call overridden method (superclass method) inside overriding method
        return "I am SubClass. Also, parent says: [" + super.identity() + "]";
    }

    public String childInfo() {
        return childOnly;
    }
}