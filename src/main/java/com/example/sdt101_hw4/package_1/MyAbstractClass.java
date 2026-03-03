package com.example.sdt101_hw4.package_1;

// Abstract base that will be extended by SuperClass.
public abstract class MyAbstractClass {
    protected String abstractBaseName;

    public MyAbstractClass() {
        this.abstractBaseName = "MyAbstractClass(default)";
    }

    public MyAbstractClass(String abstractBaseName) {
        this.abstractBaseName = abstractBaseName;
    }

    // 1.1.8. Add abstract method for the abstract class.
    public abstract String describeAbstractBase();
}