public class Teacher extends Person {

    private int teacherId;
    private String subject;
    private double salary;

    public Teacher(String name, int age,
                   int teacherId,
                   String subject,
                   double salary) {

        super(name, age);

        this.teacherId = teacherId;
        this.subject = subject;
        this.salary = salary;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public String getSubject() {
        return subject;
    }

    public double getSalary() {
        return salary;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void teacherDetails() {
        System.out.println("----- Teacher Details -----");
        System.out.println("Name      : " + getName());
        System.out.println("Age       : " + getAge());
        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Subject   : " + subject);
        System.out.println("Salary    : " + salary);
    }
}