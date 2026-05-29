public class Student extends Person {

    private String studentId;

    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void enrollCourse(String courseName) {
        System.out.println(getName() + " enrolled in " + courseName);
    }

    public void enrollCourse(String courseName, int duration) {
        System.out.println(getName() + " enrolled in "
                + courseName + " for " + duration + " months");
    }

    @Override
    public void displayRole() {
        System.out.println("I am a student");
    }
}