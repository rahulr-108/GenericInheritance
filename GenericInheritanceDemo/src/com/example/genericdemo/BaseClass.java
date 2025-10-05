package com.example.genericdemo;

public class BaseClass<T> {
    private T data;
    public BaseClass(T data) {
        this.data = data;
    }
    public void showData() {
        System.out.println("Data: " + data);
    }
    public T getData() {
        return data;
    }
}