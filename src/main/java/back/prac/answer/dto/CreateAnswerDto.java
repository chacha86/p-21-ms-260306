package back.prac.answer.dto;

import jakarta.validation.constraints.NotEmpty;

public record CreateAnswerDto (
        @NotEmpty(message="내용은 필수항목입니다.")
        String content
){
}
