package edu.anant.security.service;

import edu.anant.entity.User;
import edu.anant.security.model.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {

    public User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User not authenticated");
        }

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof CustomUserDetails userDetails)) {
            throw new RuntimeException("Invalid authentication");
        }

        return userDetails.getUser();
    }

    public Long getUserId() {
        return getCurrentUser().getId();
    }

    public String getEmail() {
        return getCurrentUser().getEmail();
    }

    public String getFullName() {

        User user = getCurrentUser();

        return user.getFirstName() + " " + user.getLastName();
    }

    public String getRole() {
        return getCurrentUser().getRole().getName().name();
    }



}