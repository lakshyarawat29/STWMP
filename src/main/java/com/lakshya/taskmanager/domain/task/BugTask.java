package main.java.com.lakshya.taskmanager.domain.task;

import main.java.com.lakshya.taskmanager.domain.enums.Priority;

public class BugTask extends Task {
    private final int severity;
    public BugTask(String title,String description,Priority priority,int severity){
        super(title,description,priority);
        this.severity = severity;
    }

    public int getSeverity(){
        return severity;
    }

    @Override
    public String getType(){
        return "BUG";
    }
}
