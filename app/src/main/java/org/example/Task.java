package org.example;

public class Task {
    //Class stores information of a particular task on the todo list
    //Allows todolist to manage its own state without having to rely on external classes to do it for task


    private boolean complete = false;
    private String task;
    public Task(String task){
        this.task = task;
    }

    //gives a description of the task in the Todolist
    public String getTask(){
        return task;
    }
    //takes a task and marks it as complete
    //it could be saved in a separate list, such as completed task list
    public void setComplete(boolean complete){
        this.complete = complete;
    }
    public boolean isComplete() {
        return complete;
    }

}
