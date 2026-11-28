package com.zidio;

import java.util.concurrent.ThreadLocalRandom;

public class TestZidio {
    public static void main(String[] args) {
        String unique = generateWorkOrderNumber();
        System.out.println("UNIQUE NUMBER : " + unique);
    }


    public static String generateWorkOrderNumber() {
        String workOrderNumber;
            workOrderNumber =
                    String.format("KS%06d", ThreadLocalRandom.current()
                            .nextInt(100000, 1000000));

        return workOrderNumber;
    }
}
