package com.Tkmanager.TaskManager.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tkmanager.TaskManager.Services.AuthServices;
import com.Tkmanager.TaskManager.User.userData;

@RequestMapping("/auth")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
public class UserController {

    @Autowired
    private AuthServices services;

    public UserController(AuthServices services) {
        this.services = services;
    }

    @GetMapping("/userData")
    public ResponseEntity<?> userData(Authentication authentication) {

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
            userData userDatas = services.getUserData(email);
            return ResponseEntity.ok(userDatas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error retrieving database record: " + e.getMessage());
        }
    }
}
