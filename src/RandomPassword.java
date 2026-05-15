import java.util.Random;

public class RandomPassword {
    public static void main(String[] args){
        Random random = new Random();
        int password = random.nextInt(1000,9999);
        System.out.println(password);
    }
}
