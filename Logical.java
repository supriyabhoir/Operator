package com.tka.Operator;

public class Logical {
	Logical(int a, int b) {
        System.out.println("AND (&&): " + (a > 10 && b > 10));
        System.out.println("OR (||): " + (a > 10 || b > 10));
        System.out.println("NOT (!): " + !(a > b));
    }
}
