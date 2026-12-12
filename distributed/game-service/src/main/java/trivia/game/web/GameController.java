package trivia.game.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import trivia.game.GameFacade;

/** Our own REST API. Only translates HTTP to Facade calls. */
@RestController
@RequestMapping("/games")
public class GameController {
    private final GameFacade facade;

    public GameController(GameFacade facade) {
        this.facade = facade;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameResponse createGame(@RequestBody CreateGameRequest request) {
        return GameResponse.from(facade.createGame(request.player(), request.scoringMode()));
    }

    @PostMapping("/{id}/start")
    public GameResponse startGame(@PathVariable("id") String id) {
        return GameResponse.from(facade.startGame(id));
    }

    @GetMapping("/{id}/question")
    public QuestionResponse getQuestion(@PathVariable("id") String id) {
        return QuestionResponse.from(facade.getCurrentQuestion(id));
    }

    @PostMapping("/{id}/answers")
    public AnswerResponse submitAnswer(@PathVariable("id") String id, @RequestBody AnswerRequest request) {
        boolean correct = facade.submitAnswer(id, request.answer());
        return AnswerResponse.from(correct, facade.getGame(id));
    }
}
