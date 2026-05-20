
import java.util.ArrayList;
import java.io.*;
import java.util.*;


public class AttendanceLog {

	private ArrayList<Log> logList;

	public AttendanceLog(String filename) {
		logList = new ArrayList<Log>();
		load_log(filename);
	}

	public void load_log(String filename) {
		try {
			File file = new File(filename);
			Scanner sc = new Scanner(file);
			while (sc.hasNextLine()) {
				String line = sc.nextLine();
				String[] lineArray = line.split(",");
				String lastName = lineArray[0].trim();
				String firstName = lineArray[1].trim();
				String time = lineArray[2].trim();
				String date = lineArray[3].trim();
				if(findLog(firstName, lastName) != -1) {
					int index = findLog(firstName, lastName);
					logList.get(index).addTime(time);
					logList.get(index).addDate(date);
				} else{
					Log log = new Log(lastName, firstName, time, date);
					logList.add(log);
				}
			}
			sc.close();
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}

	public void print_collection() {
		System.out.println("** This is the entire Collection Data currently stored **");
		for (Log log : logList) {
			System.out.println(log.toString());
		}
	}

	public void print_count() {
		System.out.println("The number of logs read into the collection is " + logList.size());
	}

	public ArrayList<Log> getLogList() {
		return logList;
	}

	public void setLogList(ArrayList<Log> logList) {
		this.logList = logList;
	}

	public Log getLog(String firstName, String lastName) {
		int index = findLog(firstName, lastName);
		if (index != -1) {
			return logList.get(index);
		} else {
			return null;
		}

	}

	public int findLog(String firstName, String lastName) {
		for (int i = 0; i < logList.size(); i++) {
			if (logList.get(i).getFirstName().equals(firstName) && logList.get(i).getLastName().equals(lastName)) {
				return i;
			}
		}
		return -1;
	}

	
}

