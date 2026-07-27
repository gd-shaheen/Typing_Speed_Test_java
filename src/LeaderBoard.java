import java.util.*;
public class LeaderBoard {

    public LeaderBoard(){
    }

    public  ArrayList<Record> getTop(){
        ArrayList<Record> list = Record.readRecords();
        if (list.isEmpty())
            return new ArrayList<Record>();

        // sorting remaining
         list.sort(Comparator.comparing(Record :: getScore));
         Collections.reverse(list);

        // Displaying LeaderBoard
         ArrayList<Record> top5 = new ArrayList<>();
        for (int i = 0; i < Math.min(5, list.size()); i++){
            top5.add(list.get(i));
        }
        return top5;
    }
}

