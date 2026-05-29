public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("John", 20, "S101");
        Teacher t1 = new Teacher("Mr Smith", 45, "Programming");

        s1.displayRole();
        s1.enrollCourse("Java");

        t1.displayRole();
        t1.teachCourse();

        // Polymorphism
        Person p;

        p = s1;
        p.displayRole();

        p = t1;
        p.displayRole();
    }
}