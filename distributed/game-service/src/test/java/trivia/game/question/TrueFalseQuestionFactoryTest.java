package trivia.game.question;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrueFalseQuestionFactoryTest {

    @Test
    void createQuestionReturnsTrueFalseQuestion() {
        Question question = new TrueFalseQuestionFactory()
                .createQuestion("The sun is a star.", "medium", "True", List.of("False"));

        assertInstanceOf(TrueFalseQuestion.class, question);
        assertEquals("The sun is a star.", question.getText());
        assertEquals(List.of("True", "False"), question.getChoices());
    }
}
