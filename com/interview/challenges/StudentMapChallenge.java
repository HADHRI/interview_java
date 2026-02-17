package com.interview.challenges;

import java.util.HashMap;
import java.util.Map;

// Challenge: Analyze this code. What does it print and why?

public class StudentMapChallenge {

    static class Student {
        private int id;
        private String name;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Map<Student, String> studentGrades = new HashMap<>();

        Student s1 = new Student(1, "Bob");
        studentGrades.put(s1, "A+");

        Student s2 = new Student(1, "Bob");
        String grade = studentGrades.get(s2);

        System.out.println("Retrieved Grade: " + grade);
    }
}
