import java.util.*;
import java.io.*;
import java.util.ArrayList;


public class StudentRoster {
	private ArrayList<Student> studentList;

	public StudentRoster(String filename){
	    studentList = new ArrayList<Student>();
		load_roster(filename);
	}

	public void load_roster(String filename){
	    try{
	        Scanner input = new Scanner(new File(filename));
	        while(input.hasNextLine()){
	            String line = input.nextLine();
	            String[] names = line.split(",");
	            String lastName = names[0];
	            String firstName = names[1];
	            Student student = new Student(firstName, lastName);
	            studentList.add(student);
	        }
	    }
	    catch(FileNotFoundException e){
	        System.out.println("File not found");
	    }
	}

	public void print_collection(){
	    System.out.println("**** Those students on roster ****");
	    for (Student student : studentList) {
	        System.out.println(student.toString());
	    }
	}

	public void print_count(){
	    System.out.println(studentList.size());
	}

	public void setStudentList(ArrayList<Student> studentList){
	    this.studentList = studentList;
	}

	public ArrayList<Student> getStudentList(){
	    return studentList;
	}
}
