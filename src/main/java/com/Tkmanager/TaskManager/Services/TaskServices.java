package com.Tkmanager.TaskManager.Services;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.Tkmanager.TaskManager.Repository.taskCollectionRepository;
import com.Tkmanager.TaskManager.User.userData;
import com.Tkmanager.TaskManager.taskCollection.tasksEntity;

@Service
public class TaskServices {

    @Autowired
    private taskCollectionRepository TaskRepository;

    public TaskServices(taskCollectionRepository TaskRepository) {
        this.TaskRepository = TaskRepository;
    }

    public String SaveTask( String userEmail, String taskTitle, String taskCategory, String taskContent,String taskStatus) {
       // 1. Check if task exist in database with same title and user email
        if (TaskRepository.existsBytaskTitleAnduserEmail(taskTitle, userEmail).isPresent()) {
            return "Task with title: " + taskTitle + " already exist for user: " + userEmail;
        }
       // 1.Continue if taskTitle is unique and save task to database
        tasksEntity Task = new tasksEntity();

        try {
            Task.setisLocked(null);
            Task.setispinned(false);
            Task.settaskCategory(taskCategory);
            Task.settaskTitle(taskTitle);
            Task.settask_content(taskContent);
            Task.setuserEmail(userEmail);;
            Task.setstatus(taskStatus);

            TaskRepository.save(Task);
            return "Task: " + taskTitle + " Saved Successfully";

        } catch (Exception e) {
            return "Fail to save Task :" + e.getMessage();
        }

    }

    public List<tasksEntity> GetUsertasks(String userEmail){
        List<tasksEntity> tasks = TaskRepository.findByuserEmail(userEmail);
        if (tasks == null || tasks.isEmpty()) {
            throw new UsernameNotFoundException("Hi We did not found tasks for user: " + userEmail);
        }
        return tasks;
    }

    public tasksEntity SearchUserTask(String userEmail, String searchText){

        return null;
    }

    public Long totalTaskOfUser(String userEmail){
        Long Tasks = TaskRepository.findTotalTaskOfUser(userEmail);
        return Tasks;
    }

    

    public String PinnTask(String tasktilte , String email) {
        try {
            tasksEntity Task = TaskRepository.existsBytaskTitleAnduserEmail(tasktilte, email).orElseThrow(
                    () -> new UsernameNotFoundException("Hi We did not found task with title: " + tasktilte));
            Task.setispinned(true);

            TaskRepository.save(Task);

            return "Task: " + tasktilte + " Pinned Successfully";
        } catch (Exception e) {
            return "Fail to Pinn Task :" + e.getMessage();
        }
    }

    public String upPinnTask(String taskTitle, String email){
        try {
            tasksEntity Task = TaskRepository.existsBytaskTitleAnduserEmail(taskTitle, email).orElseThrow(
                    () -> new UsernameNotFoundException("Hi We did not found task with title: " + taskTitle));
            Task.setispinned(false);

            TaskRepository.save(Task);

            return "Task: " + taskTitle + "unPinned Successfully";
        } catch (Exception e) {
            return "Fail to unPinn Task :" + e.getMessage();
        }
    }

    // Get all pinned task of user
    public List<tasksEntity> GetPinnedTaskOfUser(String userEmail){
        List<tasksEntity> tasks = TaskRepository.findByuserEmail(userEmail);
        if (tasks == null || tasks.isEmpty()) {
            throw new UsernameNotFoundException("Hi We did not found tasks for user: " + userEmail);
        }
        return tasks.stream().filter(task -> task.getispinned() != null && task.getispinned()).toList();
    }

    public String Locktask(String email ,String taskTitle, String password, String PasswordHit) {

        // Check if password and password hit are not null and not empty
        if (password == null || password.isEmpty() || PasswordHit == null || PasswordHit.isEmpty()) {
            return "Password and Password Hit are required to lock the task For: " + taskTitle + " with string password & passwordHit: " + password + " & " + PasswordHit  ;
        }

        try {
            tasksEntity Task = TaskRepository.existsBytaskTitleAnduserEmail(taskTitle, email).orElseThrow(
                    () -> new UsernameNotFoundException("Hi We did not found task with title: " + taskTitle));

            if (isLocked(taskTitle)) {
                return "Task Already Locked !";

            } else {
                HashMap<String, String> Lockedtask = new HashMap<>();
                Lockedtask.put("isLocked", "true");
                Lockedtask.put("Password", password);
                Lockedtask.put("PasswordHit", PasswordHit);

                Task.setisLocked(Lockedtask);

                TaskRepository.save(Task);
            }
            return "Task: " + taskTitle + " Locked Successfully";
        } catch (Exception e) {
            return "Fail to Lock Task :" + e.getMessage();
        }
    }

    public Boolean isLocked(String taskTitle) {
        tasksEntity Task = TaskRepository.findBytaskTitle(taskTitle).orElseThrow(
                () -> new UsernameNotFoundException("Hi We did not found task with title: " + taskTitle));
        if (Task.getisLocked().get("isLocked").equals("true")) {
            return true;
        } else {
            return false;
        }
    }

    public String UnlockTask(String email ,String taskTitle, String userpassword) {
        tasksEntity Task = TaskRepository.existsBytaskTitleAnduserEmail(taskTitle, email).orElseThrow(
                () -> new UsernameNotFoundException("Hi We did not found task with title: " + taskTitle));
        if (Task.getisLocked().get("Password").equals(userpassword)) {

            HashMap<String, String> Lockedtask = new HashMap<>();
            Lockedtask.put("isLocked", "false");
            Lockedtask.put("Password", null);
            Lockedtask.put("PasswordHit", null);
            Task.setisLocked(Lockedtask);
            TaskRepository.save(Task);
            return "Password Unlocked successfully";
        } else {
            return "Wrong Password, Please try again";
        }
    }
    public List<tasksEntity> allLockedTask(String email){
         List<tasksEntity> tasks = TaskRepository.findByuserEmail(email);
         if (tasks == null || tasks.isEmpty()) {
            throw new UsernameNotFoundException("Hi We did not found tasks for user: " + email);
        }
        // filter only when isLocked == true
       return tasks.stream().filter( locked -> locked.getisLocked().containsValue("true")).toList();
    }

    public String EditTask(String email,String taskTitle, String newTaskTitle, String newtaskCategory, String newtask_content) {

        try {
            tasksEntity Task = TaskRepository.existsBytaskTitleAnduserEmail(taskTitle, email).orElseThrow(
                    () -> new UsernameNotFoundException("Hi We did not found task with title: " + taskTitle));

            Task.settaskTitle(newTaskTitle);
            Task.settaskCategory(newtaskCategory);
            Task.settask_content(newtask_content);

            TaskRepository.save(Task);

            return "Task: " + taskTitle + "Edited Successfully";
        } catch (Exception e) {
            return "Fail to Edit Task :" + e.getMessage();
        }

    }

    public String deleteTask(String email,String taskTitle) {

        tasksEntity Task = TaskRepository.existsBytaskTitleAnduserEmail(taskTitle, email).orElseThrow(
                () -> new UsernameNotFoundException("Hi We did not found task with title: " + taskTitle));

        if (Task != null) {
            TaskRepository.delete(Task);
        }

        return "Task Deleted Successfully";

    }

}
