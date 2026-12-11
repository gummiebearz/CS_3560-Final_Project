package trivia.game.question;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrueFalseQuestionTest {
    private final Question question = new TrueFalseQuestion("The sun is a star.", "medium", "True");

    @Test
    void getChoicesReturnsTrueAndFalse() {
        assertEquals(List.of("True", "False"), question.getChoices());
    }

    @Test
    void isCorrectChecksAnswer() {
        assertTrue(question.isCorrect("True"));
        assertFalse(question.isCorrect("False"));
    }
}
