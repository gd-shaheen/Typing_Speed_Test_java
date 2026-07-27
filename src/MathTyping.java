import javax.swing.*;

public class MathTyping extends TypingTest {

    public MathTyping(Igenerator gen , String name){
        super(gen , name);
    }

    @Override
    public void processResult(String input, long start, long end) {

        double timeSec = (end - start) / 1000.0;
        double timemin = timeSec / 60.0;

        // Making User sentence spaces free and then count each digit and sign
        String tempuser = input.replace(" ", "");
        int entitycount = tempuser.length();

        // Each digit or sign per Minute
            double epm =  entitycount / timemin;

            // Making Problem equation without spaces
            String tempprob = text.replace(" ", "");

            //Finding Accuracy
        int correctentity = 0;
        for (int i = 0; i < Math.min(tempprob.length(), tempuser.length()); i++){
            if (tempprob.charAt(i) == tempuser.charAt(i)){
                     correctentity++;
            }
        }
        double accuracy = (correctentity * 100.0) / tempprob.length();
        //Finding Score
        double Sc = (epm * accuracy) / 100;
        double Score = Math.round(Sc * 100.0) / 100.0;

        // Show result for this test ONLY

        JOptionPane.showMessageDialog(null,
                "Typing Test Result:\n" +"Name: "+userName +"\nScore: "+ Score +
                        "\nWPM: " + String.format("%.2f", epm) + "\n" +
                        "Accuracy: " + String.format("%.2f", accuracy) + "%");


        Record r = new Record(userName , "MathTyping", (int) epm, (int)timeSec, accuracy,
                Score );
        r.storeRecords();



    }
}

