import java.util.*;
import java.io.*;

public class FileManager<T> {
    private final String fileName;

    public FileManager(String fln) {
        this.fileName = fln;
    }
    public <T> void save(ArrayList<T> list){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName));
            oos.writeObject(list);
            oos.close();
        }
        catch (IOException e){
            System.out.println("Error occured while saving records: " + e.getMessage());
        }
    }
    public ArrayList<T> load(){
        File fl = new File(fileName);
        if (!fl.exists()){
            return new ArrayList<T>();
        }
        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName));
            return (ArrayList<T>)ois.readObject();
        }
        catch (Exception e){
            return new ArrayList<T>();
        }
    }
}
