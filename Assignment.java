package com.tka.Operator;

public class Assignment {
	Assignment(int a) {
        System.out.println("Initial value: " + a);

        a += 5;
        System.out.println("After += : " + a);

        a -= 2;
        System.out.println("After -= : " + a);

        a *= 3;
        System.out.println("After *= : " + a);

        a /= 2;
        System.out.println("After /= : " + a);
    }

}
