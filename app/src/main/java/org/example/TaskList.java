package org.example;

import java.util.ArrayList;

public class TaskList{
    //private ArrayList<Task>
    //createNewTask(description, ...)
    //public printAll()

    private ArrayList<Task> tasks;

    public Task getTask(int index){
        return tasks.get(index);
    }
    //marks a task as complete
    public void complete(String task){
        for(int i = 0; i < tasks.size(); i++){
            if(tasks.get(i).getTask().equals(task)){
                if(!tasks.get(i).isComplete()){
                    tasks.get(i).setComplete(true);
                    return;
                }

            }
        }
    }
    //print out the completed tasks
    public void complete(){
        System.out.println("Complete list: ");
        for(int i = 0; i < tasks.size(); i++){
            if(tasks.get(i).isComplete()){
                System.out.println((i+1) + ": " + tasks.get(i).getTask());
            }
        }
    }
    //shows any incomplete tasks in the Tasklist
    public void incomplete(){
        System.out.println("Incomplete list: ");
        for(int i = 0; i < tasks.size(); i++){
            if(!tasks.get(i).isComplete()){
                System.out.println((i+1) + ": " + tasks.get(i).getTask());
            }
        }
    }

    public TaskList(){
        tasks = new ArrayList<Task>();
    }

    //Creates a new task
    public void add(String description){
        tasks.add(new Task(description));
    }
    //tests if you can add the task
    //checks whether it is on the list or not first, then checks if it is incomplete
    //if it is a duplicate of an incomplete task (a task that is already existing), it should not add
    //if it is a duplicate of a complete task (a task that has been finished), it should add it
    public boolean canAdd(String task){
        for(int i = 0; i < tasks.size(); i++){
            if(tasks.get(i).getTask().equals(task)){
                if(!tasks.get(i).isComplete()){
                    return false;
                }
            }
        }
        return true;
    }


    public void all(){
        for(int i = 0; i < tasks.size(); i++){
            int taskNumber = i + 1;
            System.out.println(taskNumber + ": " + tasks.get(i).getTask());
        }
    }

    public void clear(){
        tasks.clear();
    }


    public int getSize() {
        return tasks.size();
    }
}
