import java.util.Random;
public class MathGen implements Igenerator {
    private String currenteq;
    private String[] equations;
    private Random index;
    public MathGen(){
        equations = new String[] {"(2x! - 3y!) + z% / 6" ,"(4 / 3) * 3.14 * r^2", "(l * w * " +
                "h) / w!", "cos^2 + sin^2 = 1", "H = (P^2 + B^2)^1/2"};
         index = new Random();
    }

    @Override
    public String generate() {
        currenteq = equations[index.nextInt(equations.length)];
        return currenteq;
    }
}

