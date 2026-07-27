import java.util.Random;

public class SentenceGen implements Igenerator {
    private String currentSent;
    private String[] sentence;
    private Random index;
    public SentenceGen(){
        sentence = new String[] {"Typing Speed test project is made by Gul Daraz and M " +
                "Sheraz Khan", "As you sow, so shall you reap", "The Rome was not built in a day",
                "Practice makes a man perfect", "The harder you work, the luckier you get"};
        index = new Random();
    }

    @Override
    public String generate() {
        currentSent =  sentence[index.nextInt(sentence.length)];
        return currentSent;
    }
}

