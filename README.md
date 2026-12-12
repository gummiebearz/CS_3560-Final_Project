# CS 3560 Final Project

Two separate applications built with TDD (Java 21, JUnit 5, Maven):

| Part | App | Type | Folder |
|------|-----|------|--------|
| 1 | Restaurant Ordering | Monolith (console app, runnable JAR) | [`monolith/`](monolith) |
| 2 | Survival Trivia | Distributed (2 Spring Boot services + RabbitMQ) | [`distributed/`](distributed) |

Design decisions, pattern locations, refactoring notes and **every LLM prompt used** are logged in [`VIDEO_NOTES.md`](VIDEO_NOTES.md).

---

## Part 1 — Restaurant Ordering (Monolith)

### Context

A small counter-service restaurant needs a simple console system. Customers build, pay for and place an order, and the kitchen updates its status until it's served.

### Functional requirements

1. View the menu (entrées, drinks, desserts) — *Factory Method*
2. Add items to an order with optional add-ons (extra cheese, large size); add-ons depend on the item's category — *Decorator*
3. Remove an item, undo the last change — *Memento*
4. View the order summary and total — *Builder*
5. Pay by cash or card, then place the order — *Strategy*
6. The kitchen is notified when an order is placed — *Observer*
7. The kitchen moves the order through Placed → Preparing → Ready → Served — *State*
8. Invalid status changes are rejected (e.g. Served → Preparing) — *State*

**Non-functional:** one deployable app (runnable JAR) with a console UI, data kept in memory, unit + acceptance tests (JUnit 5).

### Use cases

| # | Use case | Actor | Pattern(s) |
| --- | ---------- | ------- | ------------ |
| 1 | View menu | Customer | Factory Method |
| 2 | Build order (add / customize / remove / undo) | Customer | Builder, Decorator, Memento |
| 3 | Pay and place order | Customer | Strategy, Observer |
| 4 | Update order status | Kitchen | State, Observer |
| 5 | View order status | Customer | State |
| – | All requests go through one entry point | – | Facade |

### Architecture

`Main` (console) → `RestaurantFacade` (single entry point) → `menu`, `addon`, `order`, `payment`, `kitchen` packages, all in one process.

![Use case diagram](monolith/docs/uml/use-case-diagram.png)
![Class diagram](monolith/docs/uml/class-diagram.png)

PlantUML sources: [`monolith/docs/uml/`](monolith/docs/uml)

### Design patterns (8)

| Pattern | Where | Why it fits |
| --------- | ------- | ------------- |
| Factory Method | `menu/MenuItemFactory` → `EntreeFactory`, `DrinkFactory`, `DessertFactory` | Each category decides which concrete item to create; a new category doesn't change `Menu` |
| Builder | `order/OrderBuilder` → `Order` | The order is assembled one item at a time before it's final |
| Decorator | `addon/AddOnDecorator` → `ExtraCheese`, `LargeSize` | Add-ons stack in any combination without a subclass per combo |
| Memento | `OrderBuilder.save()/restore()`, `OrderMemento`, `OrderHistory` | Undo restores the last snapshot; the snapshot stays private to the order package |
| Strategy | `payment/PaymentStrategy` → `CashPayment`, `CardPayment` | The counter doesn't care how the customer pays |
| Observer | `order/OrderCounter` → `OrderObserver` ← `kitchen/Kitchen` | The kitchen is notified after payment without the counter depending on it |
| State | `order/Order` + `PlacedState`, `PreparingState`, `ReadyState`, `ServedState` | No status if/else; invalid moves are rejected automatically |
| Facade | `RestaurantFacade` | The console only calls simple methods and never touches the classes behind them |

### Refactoring summary

| # | Before → After | Benefit |
| --- | ---------------- | --------- |
| R1 | Item names listed twice in each factory → one name→price map; subclasses only implement `newItem()` | No duplication; adding an item is one line |
| R2 | Facade searched the menu itself → `Menu.findItem()` | Menu owns its lookup (Single Responsibility) |
| R3 | Save / change / push repeated in add and remove → `recordChange()` + `createOrderItem()` | Memento flow in one place; small functions |
| R4 | Bare add-on prices → named `PRICE` constants | Self-explaining code |
| R6 | Any add-on on any item ("Soda + Extra Cheese") → each item declares its add-ons | Realistic orders; invalid combos rejected |

### Run it

Requires JDK 21+ and Maven.

```bash
cd monolith
mvn test                                         # unit + acceptance tests
mvn package
java -jar target/restaurant-ordering-1.0-SNAPSHOT.jar
```

---

## Part 2 — Survival Trivia (Distributed)

### Context

A player starts a survival trivia game: 10 questions pulled live from **Open Trivia DB** and **3 lives**. A wrong answer costs a life and resets the streak; the game is over at 0 lives or when the questions run out. The player picks a scoring mode: **classic** (points by difficulty) or **streak** (points grow with consecutive correct answers).

### Requirements → how they're met

| Requirement | How |
| ------------- | ----- |
| Open public API | `game-service` fetches questions from Open Trivia DB (`OpenTriviaClient` + `OpenTriviaAdapter`) |
| Own REST API | `game-service`: `POST /games`, `POST /games/{id}/start`, `GET /games/{id}/question`, `POST /games/{id}/answers`; `scoring-service`: `GET /scores` |
| Message broker | RabbitMQ: `game-service` publishes `AnswerSubmitted` to the fanout exchange `trivia.answers`; `scoring-service` consumes it from the queue `scoring.answers` |

### Use cases

| # | Use case | Service |
| --- | ---------- | --------- |
| 1 | Create a game (choose scoring mode) | game-service |
| 2 | Start the game | game-service |
| 3 | Get the current question | game-service |
| 4 | Submit an answer (lives / streak / GameOver) | game-service → RabbitMQ → scoring-service |
| 5 | View the leaderboard | scoring-service |

### Architecture and data ownership

| Service | Responsibility | Owns |
|---------|----------------|------|
| `game-service` (:8080) | REST API, Open Trivia DB, game rules, publishes answers, serves the web UI | Games and questions |
| `scoring-service` (:8081) | Consumes answers, scores them with the game's mode, `GET /scores` | Scoreboard |

The services never call each other directly — they only share the JSON message format through RabbitMQ.

![Component diagram](distributed/docs/uml/component-diagram.png)
![Sequence diagram](distributed/docs/uml/sequence-diagram.png)
![Use case diagram](distributed/docs/uml/use-case-diagram.png)

PlantUML sources: [`distributed/docs/uml/`](distributed/docs/uml)

### Design patterns (8)

| Pattern | Where | Why it fits |
| --------- | ------- | ------------- |
| Adapter | `api/OpenTriviaAdapter` (Open Trivia DB format → `QuestionSource`) | The game never sees the API's URL-encoded, snake_case format |
| Factory Method | `question/QuestionFactory` → `MultipleChoiceQuestionFactory`, `TrueFalseQuestionFactory` | The question type from the API decides which class is created |
| State | `session/Game` + `WaitingState`, `InProgressState`, `GameOverState` | Lives / streak and game-over rules without if/else on status |
| Builder | `event/AnswerSubmittedEvent.Builder` | A 7-field message built step by step; incomplete messages are refused |
| Facade | `GameFacade` | The REST controller only calls create / start / question / answer |
| Observer | `RabbitAnswerPublisher` → RabbitMQ fanout → `AnswerListener` | game-service doesn't know who listens; any service can subscribe |
| Strategy | `strategy/ScoringStrategy` → `ClassicScoring`, `StreakScoring` | The player chooses the scoring rule at runtime |
| Template Method | `messaging/MessageHandler` → `AnswerScoringHandler` | Every message is validated, then processed, in a fixed order |

### Refactoring summary

| # | Before → After | Benefit |
| --- | ---------------- | --------- |
| R1 | 9 lines of message building inside `submitAnswer()` → `toAnswerEvent()` | `submitAnswer` reads as 3 clear steps |
| R2 | Routes and HTTP error mapping in `GameController` → errors moved to `ApiExceptionHandler` | Controller only handles routes (Single Responsibility) |
| R3 | `switch` with bare 1/2/3 in `ClassicScoring` → named `POINTS_BY_DIFFICULTY` map | Points table visible in one place |

### Run it

Requires JDK 21+, Maven and Docker.

```bash
cd distributed
docker compose up -d                         # RabbitMQ; dashboard: http://localhost:15672 (guest / guest)

cd game-service && mvn spring-boot:run       # terminal 1
cd scoring-service && mvn spring-boot:run    # terminal 2
```

Open **<http://localhost:8080>** to play (the leaderboard comes from scoring-service on port 8081).

Tests (no RabbitMQ or internet needed):

```bash
cd distributed/game-service && mvn test
cd distributed/scoring-service && mvn test
```

---

## How the code was built

- **TDD:** every feature was written as stubs + failing tests first (red), then implemented (green), as shown in the commit history
- **LLM-assisted:** code was generated with Claude from the prompts listed in [`VIDEO_NOTES.md`](VIDEO_NOTES.md), then reviewed, run and committed step by step
