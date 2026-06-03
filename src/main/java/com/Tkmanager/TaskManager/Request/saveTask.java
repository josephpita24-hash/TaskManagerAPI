package com.Tkmanager.TaskManager.Request;

public class saveTask {
    
    private String taskTitle;
    private String task_content;
    private String task_categories;
    private String task_status;
    

   public String gettaskTitle(){return taskTitle;}
   public void settaskTitle(String taskTitle){this.taskTitle = taskTitle;}

   public String gettask_content(){return task_content;}
   public void settask_content(String task_content){this.task_content = task_content;}
 
   public String gettask_categories(){return task_categories;}
   public void settask_categories(String task_categories){this.task_categories = task_categories;}

   public String gettask_status(){return task_status;}
   public void settask_status(String task_status){this.task_status = task_status;}


    
 

}
