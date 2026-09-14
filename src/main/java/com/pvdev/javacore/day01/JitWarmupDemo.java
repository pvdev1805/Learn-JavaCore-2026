package com.pvdev.javacore.day01;

public class JitWarmupDemo {
    private static long square(long value){
        return value * value;
    }

    static void main() {
        long result = 0;
        for(long i = 0; i < 10_000_000L; i++){
            result += square(i);
        }

        System.out.println(result);
    }
}
