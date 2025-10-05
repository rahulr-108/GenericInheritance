package com.example.genericdemo;

public class MainDemo {
    public static void main(String[] args) {
        SubClass<Integer> intObj = new SubClass<>(100);
        SubClass<String> strObj = new SubClass<>("Hello Generics");

        intObj.showData();
        intObj.displayType();

        strObj.showData();
        strObj.displayType();
    }
}