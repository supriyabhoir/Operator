package com.tka.Operator;

public class Unary {
	Unary(int a) {
        System.out.println("Original: " + a);
        System.out.println("Post Increment: " + (a++));
        System.out.println("After Post Increment: " + a);
        System.out.println("Pre Increment: " + (++a));
        System.out.println("Pre Decrement: " + (--a));
    }

}
