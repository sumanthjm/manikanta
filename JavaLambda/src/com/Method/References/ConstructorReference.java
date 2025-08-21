package com.Method.References;

import java.util.function.Supplier;
import java.util.function.Function;
import java.util.Optional;
import java.util.function.BiFunction;

class Student {
    String name;
    int age;

    // No-arg constructor
    public Student() {
        this.name = null;
        this.age = 0;
    }

    // Parameterized constructor (1 arg)
    public Student(String name) {
        this.name = name;
        this.age = 18;  // default age
    }

    // Parameterized constructor (2 args)
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class ConstructorReference {
    public static void main(String[] args) {
        
        // 1) Using Supplier (no-arg constructor)
        Supplier<Student> s1 = () -> new Student();   // Lambda
        System.out.println("Lambda: " + s1.get());

//        Supplier<Student> s1Ref = Student::new;       // Constructor Reference
//        System.out.println("Method Ref: " + s1Ref.get());
//
//        
//        // 2) Using Function (1-arg constructor)
//        Function<String, Student> f1 = (name) -> new Student(name);  // Lambda
//        System.out.println("Lambda: " + f1.apply("Sumanth"));
//
//        Function<String, Student> f1Ref = Student::new;              // Constructor Reference
//        System.out.println("Method Ref: " + f1Ref.apply("Kiran"));
//
//        
//        // 3) Using BiFunction (2-arg constructor)
//        BiFunction<String, Integer, Student> f2 = (name, age) -> new Student(name, age); // Lambda
//        System.out.println("Lambda: " + f2.apply("Rahul", 22));
//
//        BiFunction<String, Integer, Student> f2Ref = Student::new;   // Constructor Reference
//        System.out.println("Method Ref: " + f2Ref.apply("Anjali", 21));
    }
}
