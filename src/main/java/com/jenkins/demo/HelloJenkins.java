package com.jenkins.demo;

public class HelloJenkins {
    public String getGreeting() {
        return "Hello from Jenkins Maven Job!";
    }

    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        HelloJenkins hello = new HelloJenkins();
        System.out.println(hello.getGreeting());
        System.out.println("5 + 3 = " + hello.add(5, 3));
    }
}
