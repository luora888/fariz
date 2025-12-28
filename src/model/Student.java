package model;

public final class Student extends Human implements IStudy {

    public final String university;

    public Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying");
    }

    @Override
    public void takeExam() {
        System.out.println(name + " is taking an exam");
    }

    @Override
    public void getInfo() {
        System.out.println("Student: " + name + ", age: " + age);
    }

    public final void showUniversity() {
        System.out.println("University: " + university);
    }
}
