package StudentResultManagement;
import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StudentService service=new StudentService(sc);
        int choice;
        do{
            try{
                System.out.println("===== STUDENT RESULT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Update Student");
                System.out.println("6. Sort by Name");
                System.out.println("7. Sort by Marks");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice=sc.nextInt();
                switch(choice){
                    case 1:
                        service.addStudent();
                        break;
                    case 2:
                        service.viewAllStudents();
                        break;
                    case 3:
                        service.searchStudent();
                        break;
                    case 4:
                        service.deleteStudent();
                        break;
                    case 5:
                        service.updateStudent();
                        break;
                    case 6:
                        service.sortByName();
                        break;
                    case 7:
                        service.sortByMarks();
                        break;
                    case 8:
                        System.out.println("===== Thank you! =====");
                        break;
                    default:
                        System.out.println("Invalid choice! please try again.");
                }
            }
            catch(Exception e){
                System.out.println("Invalid Input Type Enter Number!");
                sc.nextLine();
                choice=0;
            }
        }
        while (choice!=8);
    }
    
}
