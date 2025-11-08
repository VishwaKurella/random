import java.util.Random;

public class RandomStore {
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println(Math.abs(random.nextLong()));
    }

}
