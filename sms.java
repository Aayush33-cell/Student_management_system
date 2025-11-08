import java.util.ArrayList;
import java.util.Scanner;

class student{
    private String name;
    private int rollNumber;
    private String course;
    private int marks;

    public void setName(String n){
        this.name = n;
    }

    public String getName(){
        return name;
    }

    public void setRollNumber(int n){
        this.rollNumber = n;
    }

    public int getRollNumber(){
        return rollNumber;
    }

    public void setCourse(String n){
        this.course = n;
    }

    public String getCourse(){
        return course;
    }

    public void setMarks(int n){
        this.marks = n;
    }

    public int getMarks(){
        return marks;
    }

    @Override
    public String toString(){
        return "Name: "+ name +" Roll number: "+ rollNumber + " Course: "+ course +" Marks: "+ marks;
    }

}

class studentManager{
    ArrayList<student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    void addStudent(){
        student stud = new student();
        System.out.println("Enter Name of the student");
        stud.setName(sc.nextLine());
        System.out.println("Enter the Roll number of the student");
        stud.setRollNumber(sc.nextInt());
        sc.nextLine();
        System.out.println("Enter the Course name of the student");
        stud.setCourse(sc.nextLine());
        System.out.println("Enter the marks of the student");
        stud.setMarks(sc.nextInt());
        sc.nextLine();
        students.add(stud);
        System.out.println("======Student's Details Inserted======");
        
    }

    void viewStudents(){
        if (students.isEmpty()) {
            System.out.println("===========================================");
            System.out.println("Empty List");
            System.out.println("===========================================");
        }
        else{
            System.out.println("Student List:");
            for (int i = 0; i < students.size(); i++) {
                System.out.println("===========================================");
                System.out.println(students.get(i));
                System.out.println("===========================================");
            }
        }
    }

    void searchStudent(){
        System.out.println("Enter the Roll Number of the Student you want to Search......");
        int roll = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (roll == students.get(i).getRollNumber()) {
                System.out.println("===========================================");
                System.out.println(students.get(i));
                System.out.println("===========================================");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("===========================================");
            System.out.println("Student not found");
            System.out.println("===========================================");
        }
    }

    void updateStudent(){
        System.out.println("Enter the roll number of the student you want to update........");
        int roll = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (roll == students.get(i).getRollNumber()) {
                System.out.println("select what do you want to update in the student's details.........");
                System.out.println("1.Name\n2.Roll number\n3.Course\n4.Marks");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Enter the updated Name");
                        String updatedName = sc.nextLine();
                        students.get(i).setName(updatedName);
                        System.out.println("Name updated...........");
                        break;
                    case 2:
                        System.out.println("Enter the Updated Roll Number");
                        int updatedRoll = sc.nextInt();
                        students.get(i).setRollNumber(updatedRoll);
                        System.out.println("Roll Number Updated..........");
                        break;
                    case 3:
                        System.out.println("Enter the updated Course");
                        sc.nextLine();
                        String updatedCourse = sc.nextLine();
                        students.get(i).setCourse(updatedCourse);
                        System.out.println("Course Updated...........");
                        break;
                    case 4:
                        System.out.println("Enter the updated Marks");
                        int updatedMarks = sc.nextInt();
                        students.get(i).setMarks(updatedMarks);
                        System.out.println("Marks Updated..............");
                        break;
                    default:
                        break;
                }
                found = true;
            }
        }
        if (!found) {
            System.out.println("===========================================");
            System.out.println("No student found with such Roll Number");
            System.out.println("===========================================");
        }
        else{
            System.out.println("===========================================");
            System.out.println("Student Updated");
            System.out.println("===========================================");
        }
    }

    void deleteStudent(){
        System.out.println("Enter the Roll Number of the Student you want to delete");
        int roll = sc.nextInt();
        boolean deleted = false;
        for (int i = 0; i < students.size(); i++) {
            if (roll == students.get(i).getRollNumber()) {
                students.remove(i);
                System.out.println("===========================================");
                System.out.println("Student Removed................");
                System.out.println("===========================================");
                deleted = true;
            }
        }
        if (!deleted) {
            System.out.println("===========================================");
            System.out.println("No student found with such roll number");
            System.out.println("===========================================");
        }
    }


}

public class sms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentManager sm = new studentManager();
        int choice;
        do {
            System.out.println("=========Student Management System=========\n");
            System.out.println("1.Add a Student\n2.View Students\n3.Search a Student\n4.Update a Student\n5.Delete a Student\n6.Exit\n");
            System.out.println("Enter your choice");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    sm.addStudent();
                    break;
                case 2:
                    sm.viewStudents();
                    break;
                case 3:
                    sm.searchStudent();
                    break;
                case 4:
                    sm.updateStudent();
                    break;
                case 5:
                    sm.deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting....");
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        } while (choice != 6);
    }
}