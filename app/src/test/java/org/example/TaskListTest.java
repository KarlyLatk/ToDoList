package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskListTest {
    TaskList taskList;

    @BeforeEach
    void setUp(){taskList = new TaskList(); taskList.add("Buy milk"); taskList.add("Buy eggs"); taskList.add("Prepare a lesson for CSC 122");
        taskList.add("Sow beet seeds"); }

    @Test
    void testsWhetherTaskIsComplete(){
        taskList.complete("Buy eggs");
        assertEquals(taskList.getTask(1).isComplete(), true);}

    @Test
    void testWhetherTaskStartsIncomplete(){
        assertEquals(taskList.getTask(1).isComplete(), false);
    }
    @Test
    void testAddFunctionIsCorrect(){
        taskList.add("Buy chicken");
        assertEquals(taskList.getTask(4).getTask(), "Buy chicken");}

    @Test
    void testClearFunction(){
        taskList.clear();
        assertEquals(taskList.getSize(), 0);}

    @Test
    void testIsTheTaskDuplicate(){
        assertEquals(taskList.canAdd("Buy milk"), false);
    }
}
