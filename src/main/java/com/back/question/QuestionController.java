package com.back.question;

import com.back.user.SiteUser;
import com.back.user.UserService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/question")
public class QuestionController {

    private final QuestionService questionService;

    private final UserService userService;

    public QuestionController(QuestionService questionService, UserService userService) {
        this.questionService = questionService;
        this.userService = userService;
    }

    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(value = "page", defaultValue = "0") int page) {
        model.addAttribute("paging", questionService.getList(page));
        return "question_list";
    }

    @GetMapping("/create")
    public String createForm() {
        return "question_form";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        model.addAttribute("question", questionService.getQuestion(id));
        return "question_detail";
    }

    @PostMapping("/create")
    public String create(@RequestParam String subject,
                         @RequestParam String content,
                         Principal principal) {
        SiteUser user = userService.getUser(principal.getName());
        questionService.create(subject, content, user);
        return "redirect:/";
    }
}

