public class Student extends Person {
    private int rollNo;
    private String course;
    private int marks;

    
    Student(String name, int age, int rollNo, String course, int marks) {
        super(name, age);
        setRollNo(rollNo);
        setCourse(course);
        setMarks(marks);
    }

    public void setRollNo(int rollNo) {
        if (rollNo <= 0) {
            throw new IllegalArgumentException("Roll number must be greater than 0.");
        }
        this.rollNo = rollNo;
    }

    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid course added or no course mentioned.");
        }
        this.course = course;
    }

    public void setMarks(int marks) {
        if (marks < 0 || marks > 100) { 
            throw new IllegalArgumentException("Invalid marks. Must be 0 or higher.");
        }
        this.marks = marks;
    }

  
    public int getRollNo() {
        return rollNo;
    }

    public String getCourse() {
        return course;
    }

    public int getMarks() {
        return marks;
    }
    

    void studentDetails() {
        System.out.println("----student Details-----");
        System.out.println("Name: " + getName()); 
        System.out.println("Age: " + getAge());   
        System.out.println("RollNo: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }
}