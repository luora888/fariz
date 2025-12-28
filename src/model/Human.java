package model;

public abstract class Human {

    protected String name;
    protected int age;

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void getInfo();

    public void sayHello() {
        System.out.println("Hello, my name is " + name);
    }
}
