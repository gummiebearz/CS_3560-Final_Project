package trivia.game.question;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MultipleChoiceQuestionFactoryTest {

    @Test
    void createQuestionReturnsMultipleChoiceQuestion() {
        Question question = new MultipleChoiceQuestionFactory()
                .createQuestion("Largest planet?", "easy", "Jupiter", List.of("Mars", "Venus", "Earth"));

        assertInstanceOf(MultipleChoiceQuestion.class, question);
        assertEquals("Largest planet?", question.getText());
        assertEquals(4, question.getChoices().size());
    }
}
