package basworlddashboard.api.eventgenerator.buisness;

import java.security.SecureRandom;
import java.util.Random;


public class StringGenerator {
    static String characters = "abcdefghijklmnopqrstuvwxyz";

    public static String generateString (int letters) {

        Random random = new SecureRandom();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < letters; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }
        return sb.toString();
    }
}
