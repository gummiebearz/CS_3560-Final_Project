package trivia.game.question;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MultipleChoiceQuestionTest {
    private final Question question = new MultipleChoiceQuestion(
            "Largest planet?", "easy", "Jupiter", List.of("Mars", "Venus", "Earth"));

    @Test
    void getTextAndDifficultyReturnValues() {
        assertEquals("Largest planet?", question.getText());
        assertEquals("easy", question.getDifficulty());
    }

    @Test
    void getChoicesReturnsAllAnswersSorted() {
        assertEquals(List.of("Earth", "Jupiter", "Mars", "Venus"), question.getChoices());
    }

    @Test
    void isCorrectIgnoresCaseAndSpacesAndRejectsWrongAnswer() {
        assertTrue(question.isCorrect(" jupiter "));
        assertFalse(question.isCorrect("Mars"));
    }
}
