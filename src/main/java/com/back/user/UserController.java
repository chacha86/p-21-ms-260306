package com.back.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/signup")
    public String signupForm() {
        return "signup_form";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                         @RequestParam String email,
                         @RequestParam String password1,
                         @RequestParam String password2) {
        if (!password1.equals(password2)) {
            return "signup_form";
        }

        userService.create(username, email, password1);
        return "redirect:/user/login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login_form";
    }
}

