package com.Tkmanager.TaskManager.User;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("userData")
public class userData {

    @Id
    private String userId;
    private String userName;
    private String userEmail;
    private String password;
    private String userRole;
    private LocalDateTime registerDate;

    public userData(){
        this.userRole = "USER";
        this.registerDate = LocalDateTime.now();
    }

    public String getuserName(){return userName;}
    public void setuserName(String userName){this.userName = userName;}

    public String getuserEmail(){return userEmail;}
    public void setuserEmail(String userEmail){this.userEmail= userEmail;}

    public String getpassword(){return password;}
    public void setpassword(String password){this.password= password;}


    public String getuserRole(){return userRole;}
    public void setuserRole(String userRole){this.userRole= userRole;}

    public LocalDateTime getregisterDate(){return registerDate;}
    public void setregisterDate(LocalDateTime registerDate){this.registerDate= registerDate;}




    
    
}
