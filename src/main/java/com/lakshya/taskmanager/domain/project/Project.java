package main.java.com.lakshya.taskmanager.domain.project;

import main.java.com.lakshya.taskmanager.domain.base.BaseEntity;

import main.java.com.lakshya.taskmanager.domain.task.Task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Project extends BaseEntity{
    private String name;
    private final List<Task> tasks = new ArrayList<>();

    public Project(String name){
        this.name = name;
    }

    public List<Task> getTasks(){
        return Collections.unmodifiableList(tasks);
    }

    public void addTask(Task task){
        tasks.add(task);
    }
}
