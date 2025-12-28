import model.*;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Fariza", 18, "AITU");

        Human employee1 = new Employee("Asylbek", 25, 300000);

        IWork employee2 = new Employee("Daniyar", 42, 550000);

        student1.sayHello();
        student1.study();
        student1.takeExam();
        student1.getInfo();
        student1.showUniversity();

        System.out.println();

        employee1.sayHello();
        employee1.getInfo();

        System.out.println();

        employee2.work();
        employee2.getSalary();
    }
}
