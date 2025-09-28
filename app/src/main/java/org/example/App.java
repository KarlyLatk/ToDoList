package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    TaskList list = new TaskList();
    System.out.println("Welcome to the A Simple Todo List Program!");

    System.out.print("Input what you would like to add to your list and type done when finished ");
    String s = in.nextLine();
    while(!s.equalsIgnoreCase("done")){
      if(s.isEmpty()){
        System.out.println("Cannot enter an empty task, please enter a valid task.");
      }
      else {
        if(!list.canAdd(s)){
          System.out.println("Cannot have a duplicate of an incomplete task.");
        }
        else {
          list.add(s);
          list.all();
          list.complete();
          list.incomplete();
        }
      }
      System.out.print("Input what you would like to add to your list and type done when finished ");
      s = in.nextLine();
    }

  }
}
