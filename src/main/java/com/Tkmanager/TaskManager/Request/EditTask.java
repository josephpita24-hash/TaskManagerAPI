package com.Tkmanager.TaskManager.Request;

public class EditTask {
    
    private String taskTitle;
    private String newTaskTitle;
    private String newtaskCategory;
    private String newtask_content;

    public String gettaskTitle(){return taskTitle;}
    public void settaskTitle(String taskTitle){this.taskTitle = taskTitle;}

    public String getnewTaskTitle(){return newTaskTitle;}
    public void setnewTaskTitle(String newTaskTitle){this.newTaskTitle = newTaskTitle;}

    public String getnewtaskCategory(){return newtaskCategory;}
    public void setnewtaskCategory(String newtaskCategory){this.newtaskCategory= newtaskCategory;}

    public String getnewtask_content(){return newtask_content;}
    public void setnewtask_content(String newtask_content){this.newtask_content= newtask_content;}
    




}
