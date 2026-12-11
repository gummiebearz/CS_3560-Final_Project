package trivia.game.web;

import trivia.game.question.Question;

import java.util.List;

/** What the player sees: no correct answer included. */
public record QuestionResponse(String text, String difficulty, List<String> choices) {

    public static QuestionResponse from(Question question) {
        return new QuestionResponse(question.getText(), question.getDifficulty(), question.getChoices());
    }
}
