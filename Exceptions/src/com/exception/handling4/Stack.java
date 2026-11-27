package com.exception.handling4;

public class Stack {

    public void main() {
        main1();
    }

    public void main1() {
        main();
    }

    public static void main(String[] args) {

        Stack stack = new Stack();

        stack.main();

    }
}