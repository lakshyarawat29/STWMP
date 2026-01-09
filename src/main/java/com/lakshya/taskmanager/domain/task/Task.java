package main.java.com.lakshya.taskmanager.domain.task;

import java.util.PriorityQueue;

import main.java.com.lakshya.taskmanager.domain.base.BaseEntity;
import main.java.com.lakshya.taskmanager.domain.enums.Priority;
import main.java.com.lakshya.taskmanager.domain.enums.Status;
import main.java.com.lakshya.taskmanager.domain.user.User;

public abstract class Task extends BaseEntity {
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private User assignee;

    protected Task(String title,String description,Priority priority){
        super();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status.TODO;
    }

    public abstract String getType(); //polymorphism hook;
    public String getTitle(){
        return title;
    }

    public Priority getPriority(){
        return priority;
    }

    public String getDescription(){
        return description;
    }

    public Status getStatus(){
        return status;
    }

    public User getAssignee(){
        return assignee;
    }

    public void assignTo(User user){
        this.assignee = user;
    }

    public void changeStatus(Status newStatus){
        this.status = newStatus;
    }

    @Override
    public String toString(){
        return "[" + getType() + "] " + title + " (" + status + ", " + priority + ")";
    }
}
