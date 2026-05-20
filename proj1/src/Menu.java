import java.util.Scanner;  // Import the Scanner class

import java.util.ArrayList;

public class Menu {

    private AttendanceLog attendanceLog;
    private StudentRoster studentRoster;
    private AttendanceApp attendanceApp;
    private String filename1;
    private String filename2;
    
    public Menu(){
        System.out.println("Please enter the attendence data: ");
        Scanner input = new Scanner(System.in);
        filename1 = input.nextLine();
        System.out.println("Please enter the student roster data: ");
        filename2 = input.nextLine();
        attendanceLog = new AttendanceLog(filename1);
        studentRoster = new StudentRoster(filename2);
        attendanceApp = new AttendanceApp(filename2, filename1);
    }

    public void callMenu(){
        boolean exit = false;
        do{
            System.out.println("0 - Exit program");
            System.out.println("(attendanceApp)");
            System.out.println("A - load_log()");
            System.out.println("B - print_collection()");
            System.out.println("C - print_count()");
            System.out.println("(StudentRoster)");
            System.out.println("D - load_log()");
            System.out.println("E - print_collection()");
            System.out.println("F - print_count()");
            System.out.println("(AttendanceApp)");
            System.out.println("G - list_students_not_in_class()");
            System.out.println("H - list_all_times_checking_in_and_out()");
            System.out.println("I - list_all_times_checked_in()");
            System.out.println("J - list_students_late_to_class()");
            System.out.println("K - get_first_student_to_enter()");
            System.out.println("L - print_attendance_data_for_student()");
            System.out.println("M - is_present()");
            System.out.println("N - list_all_students_checked_in()");
            System.out.println("O - list_all_students_checked_in_before()");
            System.out.println("P - list_students_attendance_count()");
            System.out.println("Q - get_first_student_to_enter()");
            System.out.println("R - print_query_list()");
            System.out.println("S - print_count()");
            Scanner sc = new Scanner(System.in);  // Create a Scanner object
            System.out.println("Enter a command: ");
            String command = sc.nextLine();  // Read user input
            if(command.equals("0")){
                exit = true;
            } else{
                if(command.equals("A")){
                    System.out.println("Enter a filename: ");
                    String filename = sc.nextLine();
                    attendanceLog.load_log(filename);
                } else if(command.equals("B")){
                    attendanceLog.print_collection();
                } else if(command.equals("C")){
                    attendanceLog.print_count();
                } else if(command.equals("D")){
                    System.out.println("Enter a filename: ");
                    String filename = sc.nextLine();
                    studentRoster = new StudentRoster(filename);
                } else if(command.equals("E")){
                    studentRoster.print_collection();
                } else if(command.equals("F")){
                    studentRoster.print_count();
                } else if(command.equals("G")){
                    attendanceApp.list_students_not_in_class();
                } else if(command.equals("H")){
                    System.out.println("Enter first name: ");
                    String first = sc.nextLine();
                    System.out.println("Enter last name: ");
                    String last = sc.nextLine();
                    attendanceApp.list_all_times_checking_in_and_out(first, last);
                } else if(command.equals("I")){
                    attendanceApp.list_all_times_checked_in();
                } else if(command.equals("J")){
                    System.out.println("Enter a time: ");
                    String time = sc.nextLine();
                    attendanceApp.list_students_late_to_class(time);
                } else if(command.equals("K")){
                    System.out.println("Enter a date: ");
                    String date = sc.nextLine();
                    attendanceApp.get_first_student_to_enter(date);        
                } else if(command.equals("L")){
                    System.out.println("Enter first name: ");
                    String first = sc.nextLine();
                    System.out.println("Enter last name: ");
                    String last = sc.nextLine();
                    attendanceApp.print_attendance_data_for_student(first, last);
                } else if(command.equals("M")){
                    System.out.println("Enter first name: ");
                    String first = sc.nextLine();
                    System.out.println("Enter last name: ");
                    String last = sc.nextLine();
                    System.out.println("Enter a date: ");
                    String date = sc.nextLine();
                    attendanceApp.is_present(first, last, date);
                } else if(command.equals("N")){
                    System.out.println("Enter a date: ");
                    String date = sc.nextLine();
                    attendanceApp.list_all_students_checked_in(date);
                } else if(command.equals("O")){
                    System.out.println("Enter a time: ");
                    String time = sc.nextLine();
                    System.out.println("Enter a date: ");
                    String date = sc.nextLine();
                    attendanceApp.list_all_students_checked_in_before(date, time);
                } else if(command.equals("P")){
                    System.out.println("Enter a count: ");
                    int count = sc.nextInt();
                    attendanceApp.list_students_attendance_count(count);
                } else if(command.equals("Q")){
                    System.out.println("Enter a date: ");
                    String date = sc.nextLine();
                    attendanceApp.get_first_student_to_enter(date);
                } else if(command.equals("R")){
                    ArrayList<String> query = new ArrayList<String>();
                    for(int i = 0; i < 3; i++){
                        System.out.println("Enter a query: ");
                        String q = sc.nextLine();
                        query.add(q);
                    }
                    attendanceApp.print_query_list(query);
                } else if(command.equals("S")){
                    System.out.println("Enter a count: ");
                    int count = sc.nextInt();
                    attendanceApp.print_count(count);
                } else{
                    System.out.println("Invalid command");
                }
            }
        } while(!exit);
    }
}
