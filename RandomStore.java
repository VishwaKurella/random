import java.util.Random;

public class RandomStore {
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println(Math.abs(random.nextLong()));

        // Examples:
        System.out.println(randomSeed(Integer.class));
        System.out.println(randomSeed(Long.class));
        System.out.println(randomSeed(Float.class));
        System.out.println(randomSeed(Double.class));
    }

    public static <T> Object randomSeed(Class<T> seedType) {
        if (seedType == Integer.class) {
            return random.nextInt();
        } else if (seedType == Long.class) {
            return random.nextLong();
        } else if (seedType == Float.class) {
            return random.nextFloat();
        } else if (seedType == Double.class) {
            return random.nextDouble();
        } else {
            throw new IllegalArgumentException("Unsupported type: " + seedType);
        }
    }
}
