package StudentResultManagement;

import java.util.ArrayList;

public class Student{
    private int studentId;
    private String name;
    private double marks;
    private String grade;

       public Student(int studentId,String name,double marks){
        this.studentId=studentId;
        this.name=name;
        this.marks=marks;
        // this.grade=grade;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }


    public void calculateGrade(){
        if(marks>=90){
            grade="A+";
        }
        else if(marks>=80){
            grade="A";
        }
        else if(marks>=70){
            grade="B+";
        }
        else if(marks>=60){
            grade="B";
        }
         else if(marks>=50){
            grade="C";
        }
        else{
            grade="F";
        }
        
    }

    // @Override 
    //     public String toString(){
    //         return "Id: "+studentId+" Name: "+name+" Marks: "+marks;
    //     }


  
}