package com.example.sdt101_hw4.package_1;

// 1.1.1. Create a superclass (base class / parent class).
public class SuperClass extends MyAbstractClass {

    private String privateVar = "privateVar(super)";
    protected String protectedVar = "protectedVar(super)";
    public String publicVar = "publicVar(super)";

    public SuperClass() {
        super(); // implicit would also work, but explicit is fine.
        System.out.println("SuperClass(): default constructor called");
    }

    public SuperClass(String abstractBaseName, String privateVar, String protectedVar, String publicVar) {
        super(abstractBaseName);
        this.privateVar = privateVar;
        this.protectedVar = protectedVar;
        this.publicVar = publicVar;
        System.out.println("SuperClass(...): non-default constructor called");
    }

    // 1.1.4. Overloading inside the same class
    public String greet() {
        return "Hello from SuperClass.greet()";
    }

    public String greet(String name) {
        return "Hello, " + name + " from SuperClass.greet(String)";
    }

    public String identity() {
        return "I am SuperClass";
    }

    public String getPrivateVar() {
        return privateVar;
    }

    // 1.1.8. Implement abstract method in inherited class
    @Override
    public String describeAbstractBase() {
        return "Abstract base name = " + abstractBaseName;
    }
}