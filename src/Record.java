import java.io.Serializable;
import java.util.ArrayList;

public class Record implements Serializable{
    private String userName;
    private String testType;
    private int wpm;
    private int time;
    private double accuracy;
    private double Score;
    private static final String fileName = "records.dat";


    public  Record(String name, String type, int wpm, int time, double acc, double s){
        this.userName = name;
        this.testType = type;
        this.wpm = wpm;
        this.time = time;
        this.accuracy = acc;
        this.Score = s;
    }

    //getter
   public void setUserName(String n){
        this.userName = n;
   }
    public String getUserName() {
        return userName;
    }

    public String getTestType() {
        return testType;
    }

    public int getWpm() {
        return wpm;
    }

    public int getTime() {
        return time;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public double getScore() {
        return Score;
    }
    // saving records to file

    public void storeRecords(){
        FileManager<Record> list = new FileManager<>(fileName);
        ArrayList<Record> ar = new ArrayList<>();
        ar = list.load();
        ar.add(this);
        list.save(ar); // add new record
    }

    public static ArrayList<Record> readRecords() {
        FileManager<Record> list = new FileManager<>(fileName);
        return list.load();
    }
      // Updated Record in table
      public static void updateRecord(String oldname, String newname){
        ArrayList<Record> ar = new ArrayList<Record>();
        ar = readRecords();
        for (Record r : ar) {
            if (r.getUserName().equalsIgnoreCase(oldname)) {
                r.setUserName(newname);
            }
        }
        FileManager<Record> list = new FileManager<>(fileName);
        list.save(ar);

    }

    //toString method
    @Override
    public String toString() {
        return  "Name: " + userName + "\nTest Type: " + testType + "\nWords per " +
                "minute: " + wpm + "\nTotal Time: " + time + " sec" +
                "\nAccuracy: " + accuracy + "%" +"\nScore: " + Score;
    }
}

