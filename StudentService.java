package StudentResultManagement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class StudentService {
    private Scanner sc;
    public StudentService(Scanner sc){
        this.sc=sc;
    }
    static ArrayList<Student> students=new ArrayList<>();
    //ADD STUDENT
    public void addStudent(){
        int id;
        try{
                System.out.print("Enter Student ID: ");
                id=sc.nextInt();
                sc.nextLine();
                
        }
        catch (Exception e){
            System.out.println("Invalid Input!");
            return;
        }

        if(id<=0){
            System.out.println("Invalid Student ID!");
            return ;
        }
        if(isIdExists(id)){
            System.out.println("Student ID already exists!");
            return ;
        }

        System.out.print("Enter Student Name: ");
        String name=sc.nextLine();
        if(name.trim().isEmpty() || !name.matches("[a-zA-Z ]+")){
            System.out.println("Invalid Student Name!");
            return;
        }
        System.out.print("Enter student Marks: ");
        double marks=sc.nextDouble();
        Student student=new Student(id, name, marks);
        student.calculateGrade();
        students.add(student);
        System.out.println("Student Added Successfully!");
    }
    //VIEW ALL STUDENTS
    public void viewAllStudents(){
        if(students.isEmpty()){
            System.out.println("No Student Record Found!");
            return ;
        }
        System.out.println("========================================================================");
        System.out.printf("%-10s %-15s %-10s %-10s%n","ID","NAME","MARKS","GRADE");
        System.out.println("------------------------------------------------------------------------");
        for(Student s:students){
            System.out.printf("%-10d %-15s %-10.2f %-10s%n",
            s.getStudentId(),
            s.getName(),
            s.getMarks(),
            s.getGrade());
        }
    }
    //SEARCH STUDENT BY ID
    public void searchStudent(){
        System.out.print("Enter Student ID to search:");
        int searchId=sc.nextInt();
        boolean found=false;
        for(Student s:students){
            if(searchId==s.getStudentId()){
                System.out.println("Student Found!");
                System.out.println("ID: "+s.getStudentId());
                System.out.println("Name: "+s.getName());
                System.out.println("Marks: "+s.getMarks());
                System.out.println("Grade: "+s.getGrade());
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Student not found!");
        }

    }
    //DELETE STUDENT BY ID
    public void deleteStudent(){
        System.out.print("Enter Student ID for delete:");
        int deleteId=sc.nextInt();
        boolean found=false;
        for(Student s:students){
            if(deleteId==s.getStudentId()){
                students.remove(s);
                System.out.println("Student deleted successfully!");
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Student not found!");
        }

    }
    //UPDATE STUDENT
    public void updateStudent(){
        System.out.print("Enter Student ID to update:");
        int updateId=sc.nextInt();
        sc.nextLine();
        boolean found=false;
        for(Student s:students){
            if(updateId==s.getStudentId()){
                System.out.print("Enter new Name: ");
                String name=sc.nextLine();
                System.out.print("Enter new Marks: ");
                double marks=sc.nextDouble();
                s.setName(name);
                s.setMarks(marks);
                s.calculateGrade();
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Student not found!");
        }
    }
    //SORT STUDENT BY NAME
    public void sortByName(){
        Collections.sort(students,new Comparator<Student>(){
            @Override 
            public int compare(Student s1,Student s2){
                return s1.getName().compareToIgnoreCase(s2.getName());
            }
        });
        System.out.println("Students sorted by name!");
        viewAllStudents();
    }
    //SORT STUDENT BY MARKS
    public void sortByMarks(){
        Collections.sort(students,new Comparator<Student>() {
            public int compare(Student s1,Student s2){
                return Double.compare(s2.getMarks(),s1.getMarks());
                
            }
            
            
        });
        viewAllStudents();
        System.out.println("Student sorted by marks!");
    }

    public boolean isIdExists(int id) {

    for (Student s : students) {

        if (s.getStudentId() == id) {
            return true;
        }
    }

    return false;
  }

}
