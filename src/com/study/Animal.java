package com.study;

public class Animal {
    void sound() {
        System.out.print("Animal sound is very high,");
    }

    public static void main(String[] args) {
        Play dan = new Play();
        dan.sound();  // from Animal
        dan.shout();  // from Dog
        dan.dance();  // from Play
    }
}

class Dog extends Animal {
    void shout() {
        System.out.print("When animal shouts, dog is fearing,");
    }
}

class Play extends Dog {
    void dance() {
        System.out.print("When dog is afraid, children are dancing,");
    }
}