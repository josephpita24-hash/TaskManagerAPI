package com.Tkmanager.TaskManager.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Tkmanager.TaskManager.Repository.userDataRepository;
import com.Tkmanager.TaskManager.User.userData;

@Service
public class AuthServices {

    @Autowired
    private userDataRepository UserRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthServices(userDataRepository UserRepository, PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.UserRepository = UserRepository;
    }

    public String registerUser(String userName, String userEmail, String userPassword) {
        if (userEmail == null || userName == null || userPassword == null) {
            return "Please ensure all input are filled correct, Duble check : " + "UserEmail: " + userEmail
                    + "UserName: " + userName + "userPassword: " + userPassword;
        }
        if (UserRepository.findByuserEmail(userEmail).isPresent()) {
            return "Hi + " + userEmail + "  already register, Please login";
        }

        try {
            userData data = new userData();
            data.setuserEmail(userEmail);
            data.setuserName(userName);
            data.setpassword(passwordEncoder.encode(userPassword));

            UserRepository.save(data);

            return "User Register successfully!";

        } catch (Exception e) {
            return "User unable to register, " + e.getMessage();
        }
    }

    public String updatePassword(String userEmail, String currentPassoword, String newPassword) {
        userData data = UserRepository.findByuserEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("We could not find: " + userEmail));

       if (!passwordEncoder.matches(currentPassoword, data.getpassword())) {
        return "The current Password does not match with " + data.getpassword();
    }
        try {
            data.setpassword(passwordEncoder.encode(newPassword));
            UserRepository.save(data);

            return "Password, Updated successfully";
        } catch (Exception e) {
            return "Fail to save Password" + e.getMessage();
        }

    }
    
    public userData getUserData(String userEmail){
        userData data = UserRepository.findByuserEmail(userEmail)
        .orElseThrow(() -> new UsernameNotFoundException("We could not find: " + userEmail));
        return data;
    }

}
