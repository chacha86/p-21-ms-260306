package back.prac.answer.entity;

import back.prac.global.jpa.entity.BaseEntity;
import back.prac.question.entity.Question;
import back.prac.user.entity.SiteUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@NoArgsConstructor
public class Answer extends BaseEntity {
    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    private Question question;

    @ManyToOne(fetch = FetchType.LAZY)
    private SiteUser author;

    @ManyToMany
    Set<SiteUser> voter = new HashSet<>();

    public Answer(String content, Question question, SiteUser author) {
        this.content = content;
        this.question = question;
        this.author = author;
    }

    public void update(String content) {
        this.content = content;
    }
}
