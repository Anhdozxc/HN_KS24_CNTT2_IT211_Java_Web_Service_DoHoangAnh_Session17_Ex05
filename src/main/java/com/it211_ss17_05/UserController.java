package com.it211_ss17_05;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @PreAuthorize(
            "#username == authentication.name " +
                    "or hasRole('ADMIN')"
    )
    @GetMapping("/{username}")
    public String getProfile(
            @PathVariable String username) {

        return "Profile";
    }

    @PreAuthorize(
            "hasRole('ADMIN') or " +
                    "hasRole('MODERATOR')"
    )
    @DeleteMapping("/comments/{id}")
    public String moderateComment(
            @PathVariable Long id) {

        return "Comment deleted";
    }

    @Secured("ROLE_ADMIN")
    @GetMapping("/system-statistics")
    public String getSystemStatistics() {

        return "Statistics";
    }

    @Secured("ROLE_ADMIN")
    @DeleteMapping("/{id}")
    public String deleteUser(
            @PathVariable Long id) {

        return "User deleted";
    }
}