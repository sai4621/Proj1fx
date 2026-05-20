import java.util.ArrayList;


public class Log {
    private String lastName;
    private String firstName;
    private ArrayList<String> time;
    private ArrayList<String> date;


    public Log(String lastName, String firstName, String entranceTime, String entrancedDate) {
        this.lastName = lastName;
        this.firstName = firstName;
        time = new ArrayList<String>();
        date = new ArrayList<String>();
        this.time.add(entranceTime);
        this.date.add(entrancedDate);
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public ArrayList<String> getTime() {
        return time;
    }

    public ArrayList<String> getDate() {
        return date;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName= firstName;
    }

    public void addTime(String time) {
        this.time.add(time);
    }

    public void addDate(String date) {
        this.date.add(date);
    }

    public void setTime(ArrayList<String> time) {
        this.time = time;
    }

    public void setDate(ArrayList<String> date) {
        this.date = date;
    }

    public String findDate(String date) {
        for (int i = 0; i < this.date.size(); i++) {
            if (this.date.get(i).equals(date)) {
                return this.date.get(i);
            }
        }
        return "";
    }

    public String toString() {
        String toString = lastName + ", " + firstName + " [";
        for (int i = 0; i < time.size(); i++) {
            toString += "'";
            toString += time.get(i) + ", ";
            toString += date.get(i) + "'";
            if (i != time.size() - 1) {
                toString += ", ";
            }
        }
        toString += "]";
        return toString;
    }

    public String lastAndFirst() {
        return lastName + ", " + firstName;
    }

    public String findTime(String date) {
        int index = 0;
        for (int i = 0; i < this.date.size(); i++) {
            if (this.date.get(i).equals(date)) {
                index = i;
            }
        }
        if(index == 0) {
            return "";
        } else {
            return time.get(index);
        }
    }
}

