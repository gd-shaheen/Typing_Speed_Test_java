
public abstract class TypingTest {
    protected Igenerator generator;
    protected String userName;
    protected String text;

    public TypingTest(Igenerator gen , String name){
        this.generator = gen;
        this.userName = name;
        this.text = gen.generate();
    }

    public String getText() {
        return text;
    }

    //public abstract void start();
    public abstract void processResult(String input, long start, long end);

}

