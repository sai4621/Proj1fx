
import java.util.ArrayList;

public class AttendanceApp {
    AttendanceLog log;
    StudentRoster roster;

    public AttendanceApp(String studentRoster, String data) {
        log = new AttendanceLog(data);
        roster = new StudentRoster(studentRoster);
    }

    public void list_students_not_in_class() {
        System.out.println("****** Students that did not attend class ********************");
        ArrayList<Student> students = roster.getStudentList();
        ArrayList<Log> AttendanceLog = log.getLogList();
        for (int i = 0; i < students.size(); i++) {
            boolean present = false;
            for (int j = 0; j < AttendanceLog.size(); j++) {
                if (students.get(i).toString().equals(AttendanceLog.get(j).lastAndFirst())) {
                    present = true;
                }
            }
            if (!present) {
                System.out.println(students.get(i).toString());
            }
        }

        System.out.println("...");
    }
    public void list_all_times_checking_in_and_out(String firstName, String lastName) {
        System.out.println("****** List all swipe in and out for a student *******");
        Log l = log.getLog(firstName, lastName);
        if(l == null){
            System.out.println("");
        }
        else{
            for (int i = 0; i < l.getTime().size(); i++) {
                System.out.println(l.lastAndFirst() + "," + l.getTime().get(i) + ", " + l.getDate().get(i));
            }
        }
        System.out.println("********************************");
    }

    public void list_all_times_checked_in() {
        System.out.println("****** Check in times for all students who attended***");
        ArrayList<Log> AttendanceLog = log.getLogList();
        for (int i = 0; i < AttendanceLog.size(); i++) {
            System.out.println(AttendanceLog.get(i).lastAndFirst() + ", " + AttendanceLog.get(i).getTime().get(0) + ", " + AttendanceLog.get(i).getDate().get(0));
        }
        System.out.println("********************************");
    }

    public void list_students_late_to_class(String timestamp) {
        System.out.println("****** Students that arrived late ********************");
        ArrayList<Log> AttendanceLog = log.getLogList();
        for (int i = 0; i < AttendanceLog.size(); i++) {
            if (convertTime(AttendanceLog.get(i).getTime().get(0)) > convertTime(timestamp)) {
                System.out.println(AttendanceLog.get(i).lastAndFirst() + ", " + AttendanceLog.get(i).getTime().get(0) + ", " + AttendanceLog.get(i).getDate().get(0));
            }
        }
        System.out.println("********************************");
    }


    public void print_attendance_data_for_student(String firstName, String lastName) {
        System.out.println("********* Looking up Student Attendance Data ***********");
        Log l = log.getLog(firstName, lastName);
        if(l == null){
            System.out.println("No student of this name in the attendance log");
        }
        else{
            System.out.println(l.toString());
        }
        System.out.println("********************************");
    }

    public boolean is_present(String firstName, String lastName, String date) {
        ArrayList<Log> AttendanceLog = log.getLogList();
        for (int i = 0; i < AttendanceLog.size(); i++) {
            if (firstName.equals(AttendanceLog.get(i).getFirstName()) && lastName.equals(AttendanceLog.get(i).getLastName()) && date.equals(AttendanceLog.get(i).findDate(date))) {
                System.out.println("True");
                return true;
            }
        }
        System.out.println("False");
        return false;
    }

    public void list_all_students_checked_in(String date) {
        System.out.println("**** Students present on this date ****");
        ArrayList<Log> AttendanceLog = log.getLogList();
        for (int i = 0; i < AttendanceLog.size(); i++) {
            if (date.equals(AttendanceLog.get(i).findDate(date))) {
                System.out.println(AttendanceLog.get(i).lastAndFirst());
            }
        }
    }

    public void list_all_students_checked_in_before(String date, String time) {
        System.out.println("**** Those present on date & before a time assigned ****");
        ArrayList<Log> AttendanceLog = log.getLogList();
        int count = 0;
        for (int i = 0; i < AttendanceLog.size(); i++) {
            if (date.equals(AttendanceLog.get(i).findDate(date)) && convertTime(AttendanceLog.get(i).findTime(date)) < convertTime(time)) {
                System.out.println(AttendanceLog.get(i).lastAndFirst());
                count++;
            }
        }
        print_count(count);
    } 

    public void list_students_attendance_count(int count) {
        System.out.println("**** Those who attended BOTH classes ****");
        ArrayList<Log> AttendanceLog = log.getLogList();
        int counter = 0;
        for (int i = 0; i < AttendanceLog.size(); i++) {
            if (AttendanceLog.get(i).getTime().size() == count) {
                System.out.println(AttendanceLog.get(i).lastAndFirst());
                counter++;
            }
        }
        print_count(counter);

    }
    
    public void get_first_student_to_enter(String date) {
        System.out.println("**** First student to enter on " + date + " ****");
        ArrayList<Log> AttendanceLog = log.getLogList();
        int time = 0;
        int earliestTime = 0;
        int index = 0;
        for (int i = 0; i < AttendanceLog.size(); i++) {
            if (date.equals(AttendanceLog.get(i).findDate(date))) {
                time = convertTime(AttendanceLog.get(i).findTime(date));
                if(time < earliestTime){
                    earliestTime = time;
                    index = i;
                }
            }
        }
        System.out.println(AttendanceLog.get(index).lastAndFirst());
    }
    
    public void print_query_list(ArrayList<String> list) {
        System.out.println("**** Printing Query List ****");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.toString());
        }
    }

    public void print_count(int count){
        System.out.println("There were " + count + " records for this query");
    }

    public int convertTime(String time) {
        if (time.equals("")){
            return 0;
        }
        String[] timeSplit = time.split(":");
        int hour = Integer.parseInt(timeSplit[0]);
        int minute = Integer.parseInt(timeSplit[1]);
        int second = Integer.parseInt(timeSplit[2]);
        int timeConvert = hour * 3600 + minute * 60 + second;
        return timeConvert;
    }

}