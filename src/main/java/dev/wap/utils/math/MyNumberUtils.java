package dev.wap.utils.math;

import java.util.concurrent.ThreadLocalRandom;

public class MyNumberUtils {

    public static int getRandomNumber(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

}
