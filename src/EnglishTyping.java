import javax.swing.*;

public class EnglishTyping extends TypingTest{

    public EnglishTyping(Igenerator gen , String name){

        super(gen, name);
        }
        @Override
        public void processResult(String input, long start, long end) {

            double timeSec = (end - start) / 1000.0;
            double timeMin = timeSec / 60.0;

            // counting words in sentence
            input = input.trim();
            int wordCount = text.split("\\s+").length;
            double wpm;
            double accuracy;

            if (input.isEmpty()){
                wpm = 0;
                accuracy = 0;
            }else {
                wpm = wordCount / timeMin;

                int correctChars = 0;
                for (int i = 0; i < Math.min(text.length(), input.length()); i++) {
                    if (text.charAt(i) == input.charAt(i))
                        correctChars++;
                }

                accuracy = (correctChars * 100.0) / text.length();
            }
             double Sc = (wpm * accuracy) / 100.0;
             double Score = Math.round(Sc * 100.0) / 100.0;

            // Show result for current test

            JOptionPane.showMessageDialog(null,
                    "Typing Test Result:\n" +"Name: "+userName +"\nScore: "+ Score +
                            "\nWPM: " + String.format("%.2f", wpm) + "\n" +
                            "Accuracy: " + String.format("%.2f", accuracy) + "%");

            Record r = new Record(userName,"English Typing",(int)wpm, (int)timeSec, accuracy,
                    Score);
            r.storeRecords();


        }
    }


