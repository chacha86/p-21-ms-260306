package back.prac.answer.service;

import back.prac.DataNotFoundException;
import back.prac.answer.dto.CreateAnswerDto;
import back.prac.answer.dto.UpdateAnswerDto;
import back.prac.answer.entity.Answer;
import back.prac.answer.repository.AnswerRepository;
import back.prac.question.entity.Question;
import back.prac.user.entity.SiteUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
@Service
@Transactional
public class AnswerService {

    private final AnswerRepository answerRepository;

    public Answer create(Question question, CreateAnswerDto dto, SiteUser author) {
        Answer answer = new Answer(
                dto.content(),
                question,
                author
        );
        return this.answerRepository.save(answer);
    }

    @Transactional(readOnly = true)
    public Answer getAnswer(Integer id) {
        Optional<Answer> answer = this.answerRepository.findById(id);
        if (answer.isPresent()) {
            return answer.get();
        } else {
            throw new DataNotFoundException("answer not found");
        }
    }

    public void modify(Answer answer, UpdateAnswerDto dto) {
        answer.update(dto.content());
        this.answerRepository.save(answer);
    }

    public void delete(Answer answer) {
        this.answerRepository.delete(answer);
    }

    public void vote(Answer answer, SiteUser siteUser) {
        answer.getVoter().add(siteUser);
        this.answerRepository.save(answer);
    }
}
