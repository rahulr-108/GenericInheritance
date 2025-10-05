package com.example.genericdemo;
public class SubClass<T> extends BaseClass<T> {
    public SubClass(T data) {
        super(data);
    }
    public void displayType() {
        System.out.println("Type of T is: " + getData().getClass().getName());
    }
}