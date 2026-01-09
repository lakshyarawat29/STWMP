package main.java.com.lakshya.taskmanager;

import main.java.com.lakshya.taskmanager.domain.user.User;

import main.java.com.lakshya.taskmanager.domain.enums.*;

import main.java.com.lakshya.taskmanager.domain.task.*;

import main.java.com.lakshya.taskmanager.domain.project.*;

public class Main {
    public static void main(String[] args) {
        User u1 = new User("Lakshya", "lakshya@mail.com", Role.DEVELOPER);

        Task t1 = new BugTask("Login crash", "App crashes on login", Priority.CRITICAL, 10);
        Task t2 = new FeatureTask("Add dark mode", "Implement dark theme", Priority.MEDIUM, "UI Revamp");

        t1.assignTo(u1);

        Project p = new Project("Smart Task Manager");
        p.addTask(t1);
        p.addTask(t2);

        p.getTasks().forEach(System.out::println);
    }
}
