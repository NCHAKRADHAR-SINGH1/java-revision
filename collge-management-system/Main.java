import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Student students[]=new Student[100];
        Teacher teachers[]=new Teacher[100];
        int studentCount=0;
        String topper=" ";
        int teacherCount=0;
        String name,course,subject;
        int age,rollNo,marks,teacherId;
        double salary;
        boolean running=true;
        do{
            System.out.println("=====college Management=====");
            System.out.println("1.Add Student");
            System.out.println("2.Add teacher");
            System.out.println("3.Display Students");
            System.out.println("4.Display Teachers");
            System.out.println("5.Search Student");
            System.out.println("6.search teacher");
            System.out.println("7.update marks");
            System.out.println("8.update salary");
            System.out.println("9.Delete Student");
            System.out.println("10.Delete Teacher");
            System.out.println("11.find Topper");
            System.out.println("12.Exit");
            System.out.print("enter your choice:");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                     System.out.print("Enter your name:");
                     name=sc.nextLine();
                     System.out.print("Enter your age: ");
                     age=sc.nextInt();
                     System.out.print("Enter your rollNo:");
                     rollNo=sc.nextInt();
                     sc.nextLine();
                     System.out.print("enter your course:");
                     course=sc.nextLine();
                     System.out.print("Enter your marks:");
                     marks=sc.nextInt();
                     students[studentCount]=new Student(name,age,rollNo,course,marks);
                     studentCount++;
                     System.out.println("succesfully added student details");
                     break;
                case 2:
                    System.out.print("Enter your name:");
                    name=sc.nextLine();
                    System.out.print("Enter your age: ");
                    age=sc.nextInt();
                    System.out.print("Enter your teacherid: ");
                    teacherId=sc.nextInt();
                    System.out.print("enter the salary: ");
                    salary=sc.nextDouble();
                    sc.nextLine();
                    System.out.println("enter subject:");
                    subject=sc.nextLine();
                    teachers[teacherCount]=new Teacher(name,age,teacherId,subject,salary);
                    teacherCount++;
                    System.out.println("succesfully added teacher details");
                    break;
                case 3:
                    System.out.println("Displaying student details");
                    if(studentCount == 0){
                        System.out.println("no student is added");
                    }else{
                      for(int i=0; i < studentCount;i++){
                        students[i].studentDetails();
                      }
                    }
                    break;
                case 4:
                    System.out.println("Displaying teacher details");
                    if(teacherCount == 0){
                        System.out.print("no teacher is added");
                    }else{
                      for(int i=0; i <teacherCount;i++){
                         teachers[i].teacherDetails();
                      }
                    }
                    break;
                case 5:
                   System.out.println("Enter your rollno:");
                   rollNo=sc.nextInt();
                   for(int i=0; i < studentCount;i++){
                       if(students[i].getRollNo() ==  rollNo){
                           students[i].studentDetails();
                       }
                   }
                   System.out.println("loaded your details");
                   break;
                case 6:
                    System.out.println("Enter your teacherid:");
                    teacherId=sc.nextInt();
                    for(int i=0;i < teacherCount ; i++){
                         if(teachers[i].getTeacherId() ==  teacherId){
                            teachers[i].teacherDetails();
                         }
                    }
                    System.out.println("loaded teacher details");
                    break;
                case 7:
                    System.out.print("Enter your rollno:");
                    rollNo=sc.nextInt();
                    System.out.print("Enter the marks that needed to be updated:");
                    marks=sc.nextInt();
                    for(int i=0;i < studentCount; i++){
                         if(students[i].getRollNo() == rollNo){
                            students[i].setMarks(marks);
                         }
                    }
                    System.out.println("marks updated");
                    break;
                case 8:
                    System.out.print("Enter your teacherId:");
                    teacherId=sc.nextInt();
                    System.out.print("Enter the salary needed to be updated:");
                    salary=sc.nextInt();
                    for(int i=0;i < teacherCount ; i++){
                        if(teachers[i].getTeacherId() ==  teacherId){
                            teachers[i].setSalary(salary);
                        }
                    }
                    System.out.println("salary updated");
                    break;
                case 9:
                   System.out.print("Enter your rollNo  to delete the student:");
                   rollNo=sc.nextInt();
                   boolean found=false;
                   for(int i=0; i< studentCount; i++){
                        if(students[i].getRollNo() == rollNo){
                          for(int j = i; j < studentCount -1 ;j++){
                            students[j]=students[j+1];
                          }
                          found=true;
                          students[studentCount - 1]=null;
                          studentCount -- ;
                          System.out.print("Student deleted successfully.");
                        }
                   }
                   break;
                case 10:
                    System.out.print("Enter the teacherid to delete the teacher:");
                    teacherId=sc.nextInt();
                    boolean teacherFound=false;
                    for(int i=0; i< teacherCount ; i++){
                          if(teachers[i].getTeacherId() == teacherId){
                              for(int j=i; j < teacherCount - 1 ; j++){
                                  teachers[i] = teachers[i+1];
                              }
                              teacherFound=true;
                              teachers[teacherCount - 1]=null;
                              teacherCount --;
                              System.out.println("teacher deleted succesfully");
                          }
                    }
                    break;
                case 11:
                   if(studentCount > 1){
                      int highestMarks=students[0].getMarks();
                      topper = students[0].getName();
                      for(int i = 1 ; i < studentCount ; i++){
                          if(students[i].getMarks() > highestMarks){
                              highestMarks = students[i].getMarks(); 
                              topper = students[i].getName();
                          }
                      }
                      System.out.println(topper +" got highest marks with "+ highestMarks);
                   }else{
                      System.out.println("student count be greater than 1 ");
                   }
                   break;
                case  12:
                   running=false;
                   System.out.println("operations are terminated");
                   break;
                default:
                  System.out.println("wrong choice selected");
                  

            }

        }while(running != false);

    }
}