package com.back.answer;

import com.back.question.Question;
import com.back.question.QuestionService;
import com.back.user.SiteUser;
import com.back.user.UserService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/answer")
public class AnswerController {

    private final AnswerService answerService;
    private final QuestionService questionService;
    private final UserService userService;

    public AnswerController(AnswerService answerService, QuestionService questionService,
                            UserService userService) {
        this.answerService = answerService;
        this.questionService = questionService;
        this.userService = userService;
    }

    @PostMapping("/create/{id}")
    public String createAnswer(@PathVariable("id") Integer id,
                               @RequestParam String content,
                               Principal principal) {
        Question question = questionService.getQuestion(id);
        SiteUser user = userService.getUser(principal.getName());
        answerService.create(question, content, user);
        return String.format("redirect:/question/detail/%d", id);
    }
}

