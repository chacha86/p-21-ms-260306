package back.prac.global.initData;

import back.prac.question.dto.CreateQuestionDto;
import back.prac.question.service.QuestionService;
import back.prac.user.dto.UserCreateDto;
import back.prac.user.entity.SiteUser;
import back.prac.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {

    @Autowired
    @Lazy
    private BaseInitData self;
    private final QuestionService questionService;
    private final UserService userService;

    @Bean
    public ApplicationRunner initData() {
        String testUser = "testUser";
        return args -> {
            if (this.questionService.count() > 0) {
                this.questionService.removeAll();
            }

            this.userService.deleteUser(testUser);
            this.userService.create(
                    new UserCreateDto(testUser,
                            "111",
                            "111",
                            "test@test.com"));
            SiteUser author = this.userService.getUser(testUser);

            for (int i = 1; i <= 300; i++) {
                String subject = String.format("테스트 데이터입니다:[%03d]", i);
                String content = "내용무";
                this.questionService.create(new CreateQuestionDto(
                        subject, content
                ), author);
            }
        };
    }

}
