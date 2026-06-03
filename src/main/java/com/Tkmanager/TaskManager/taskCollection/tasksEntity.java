package com.Tkmanager.TaskManager.taskCollection;

import java.util.HashMap;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.Tkmanager.TaskManager.User.userData;

@Document("userTask")
public class tasksEntity {
    
    @Id
    private String taskId;
    private String userEmail;
    private String taskCategory;
    private String taskTitle;
    private String task_content;
    private String status;
    private Boolean ispinned;
    private HashMap<String,String> isLocked;

    public tasksEntity(){
        HashMap<String,String> Lockedtask = new HashMap<>();
        Lockedtask.put("isLocked", "false");
        Lockedtask.put("Password", null);
        Lockedtask.put("PasswordHit", null);

        this.isLocked = Lockedtask;

    }

    public String getuserEmail(){return userEmail;}
    public void setuserEmail(String userEmail){this.userEmail = userEmail;}

    public String getstatus(){return status;}
    public void setstatus(String status){this.status = status;}


    public String gettaskCategory(){return taskCategory;}
    public void settaskCategory(String taskCategory){this.taskCategory = taskCategory;}

    public String gettaskTitle(){return taskTitle;}
    public void settaskTitle(String taskTitle){this.taskTitle = taskTitle;}

    public String gettask_content(){return task_content;}
    public void settask_content(String task_content){this.task_content = task_content;}

    public Boolean getispinned(){return ispinned;}
    public void setispinned(Boolean ispinned){this.ispinned = ispinned;}

    public HashMap<String,String> getisLocked(){return isLocked;}
    public void setisLocked(HashMap<String,String> isLocked){this.isLocked = isLocked;}


    















}
