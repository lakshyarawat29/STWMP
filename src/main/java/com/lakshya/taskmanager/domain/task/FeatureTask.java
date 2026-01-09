package main.java.com.lakshya.taskmanager.domain.task;

import main.java.com.lakshya.taskmanager.domain.enums.Priority;

public class FeatureTask extends Task {
    private final String epic;

    public FeatureTask(String title,String description,Priority priority,String epic){
        super(title,description,priority);
        this.epic = epic;
    }

    public String getEpic(){
        return epic;
    }

    @Override
    public String getType(){
        return "FEATURE";
    }
}
