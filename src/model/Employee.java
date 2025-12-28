package model;

public class Employee extends Human implements IStudy, IWork {

    private double salary;

    public Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is learning new skills");
    }

    @Override
    public void takeExam() {
        System.out.println(name + " passed certification exam");
    }

    @Override
    public void work() {
        System.out.println(name + " is working");
    }

    @Override
    public void getSalary() {
        System.out.println("Salary: " + salary);
    }

    @Override
    public void getInfo() {
        System.out.println("Employee: " + name + ", age: " + age);
    }
}
