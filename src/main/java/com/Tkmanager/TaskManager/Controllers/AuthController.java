package com.Tkmanager.TaskManager.Controllers;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Tkmanager.TaskManager.Request.updatePassword;
import com.Tkmanager.TaskManager.Request.userRegister;
import com.Tkmanager.TaskManager.Services.AuthServices;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AuthController {

    @Autowired
    private AuthServices services;

    public AuthController(AuthServices services) {
        this.services = services;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody userRegister register) throws Exception {
        try {
            String result = services.registerUser(register.getuserName(), register.getuserEmail(),
                    register.getpassword());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.ok(e.getCause() + e.getMessage());
        }
    }

    // UserMus login First TO change Password
    @PostMapping("/auth/updatePassword")
    public ResponseEntity<String> updateUserPassword(@RequestBody updatePassword Updated,
            Authentication authentication) {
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
            String result = services.updatePassword(email, Updated.getcurrentPassword(), Updated.getnewPassword());
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Fail to UpdatePassword: " + e.getMessage());
        }

    }

}
