package com.Tkmanager.TaskManager.Controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import com.Tkmanager.TaskManager.Repository.userDataRepository;
import com.Tkmanager.TaskManager.Request.EditTask;
import com.Tkmanager.TaskManager.Request.LockTasks;
import com.Tkmanager.TaskManager.Request.saveTask;
import com.Tkmanager.TaskManager.Request.unlockTask;
import com.Tkmanager.TaskManager.Services.TaskServices;
import com.Tkmanager.TaskManager.taskCollection.tasksEntity;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/api/tasks")
public class taskController {

    @Autowired
    private TaskServices taskServices;

    public taskController(TaskServices taskServices) {
        this.taskServices = taskServices;
    }

    @PostMapping("/saveTask")
    public ResponseEntity<String> saveUserTask(@RequestBody saveTask task, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }

        try {

            String result = taskServices.SaveTask(email, task.gettaskTitle(), task.gettask_categories(),
                    task.gettask_content(), task.gettask_status());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while saving user Task: " + e.getMessage());
        }

    }

    @GetMapping("/userTask")
    public ResponseEntity<?> Usertask(Authentication authentication) throws Exception {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }

        try {
            return ResponseEntity.accepted().body(taskServices.GetUsertasks(email));
        } catch (Exception e) {
            throw new Exception("Fail to Load User Task data " + e.getMessage());
        }

    }

    @GetMapping("/PinnTask")
    public ResponseEntity<String> Pinned(@RequestParam("taskTitle") String taskTitle, Authentication authentication)
            throws Exception {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername();
        } else {
            email = authentication.getName();
        }

        try {
            String result = taskServices.PinnTask(taskTitle, email);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/unPinnTask")
    public ResponseEntity<String> unPinn(@RequestParam("taskTitle") String taskTitle, Authentication authentication)
            throws Exception {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername();
        } else {
            email = authentication.getName();
        }

        try {
            String result = taskServices.upPinnTask(taskTitle, email);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Error: " + e.getMessage());
        }
    }

    // Get all Pinned Task
    @GetMapping("/allPinnedTask")
    public ResponseEntity<List<tasksEntity>> allPinnedTask(Authentication authentication) throws Exception {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }
        try {
            return ResponseEntity.accepted().body(taskServices.GetPinnedTaskOfUser(email));
        } catch (Exception e) {
            throw new Exception("Fail to Load User Task data " + e.getMessage());
        }
    }

    @PostMapping("/Locktask")
    public ResponseEntity<String> Locktask(@RequestBody LockTasks lockTask, Authentication authentication)
            throws Exception {
        // Check if LockTask object is null
        
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }

        try {
            String lockTaskObjectPrint = lockTask.getPassword() + lockTask.getpasswordHit();
            String result = taskServices.Locktask(email,lockTask.gettaskTitle(), lockTask.getPassword(), lockTask.getpasswordHit());
            return ResponseEntity.ok(result + lockTaskObjectPrint);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while Locking Task: " + e.getMessage());
        }
    }

    @PostMapping("/unlocktask")
    public ResponseEntity<String> unlockTask(@RequestBody unlockTask unlockTask, Authentication authentication) throws Exception {
        if (unlockTask == null) {
            return ResponseEntity.badRequest().body("UnlockTask data is required");
        }
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }

        try {
            String result = taskServices.UnlockTask(email, unlockTask.gettaskTitle(), unlockTask.getuserpassword());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while Unlocking Task: " + e.getMessage());
        }
    }

    @GetMapping("/isLocked")
    public Boolean LockedtaskCheck(@RequestParam("taskTitle") String taskTitle) {
        Boolean isLocked = taskServices.isLocked(taskTitle);
        return isLocked;
    }

    @GetMapping("/allLockedTask")
    public ResponseEntity<List<tasksEntity>> allLockedTask(Authentication authentication) throws Exception{
         if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }
        
        try {
           return  ResponseEntity.accepted().body(taskServices.allLockedTask(email));
        } catch (Exception e) {
              throw new Exception("Error while fetch locked Task: " + e.getMessage());
        }
    }

    @PostMapping("/editTask")
    public ResponseEntity<String> Edittask(@RequestBody EditTask editTask, Authentication authentication)
            throws Exception {
        if (editTask == null) {
            return ResponseEntity.badRequest().body("EditTask data is required");
        }
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }

        try {
            String result = taskServices.EditTask(email, editTask.gettaskTitle(), editTask.getnewTaskTitle(),
                    editTask.getnewtaskCategory(), editTask.getnewtask_content());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while Editing Task: " + e.getMessage());
        }
    }

    @GetMapping("/deleteTask")
    public ResponseEntity<String> deleteTask(@RequestParam("taskTitle") String taskTitle, Authentication authentication)
            throws Exception {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Exception("User is not authenticated");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");

            if (email == null || email.isBlank()) {
                email = authentication.getName();
            }
        } else if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername(); // Typically returns the email or username
        } else {
            email = authentication.getName();
        }

        try {
            String result = taskServices.deleteTask(email, taskTitle);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while Deleting Task: " + e.getMessage());
        }
    }

}
