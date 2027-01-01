abstract class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        setName(name);
        setAge(age);
    }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) {
        if (age <= 0) throw new IllegalArgumentException("Age must be positive");
        this.age = age;
    }
    public abstract String role();

    public void display() {
        System.out.println(name + " (" + age + ") - " + role());
    }
}

class Student extends Person {
    private String course;
    Student(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }
    @Override
    public String role() { return "Student of " + course; }
}

class Teacher extends Person {
    private String subject;
    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }
    @Override
    public String role() { return "Teacher of " + subject; }
}

public class OOPDemo {
    public static void main(String[] args) {
        Person[] people = {
            new Student("Asha", 19, "Computer Science"),
            new Teacher("Ravi", 40, "Java")
        };
        for (Person p : people) p.display();

        people[0].setAge(20);
        System.out.println("Updated age: " + people[0].getAge());
        try {
            people[0].setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
