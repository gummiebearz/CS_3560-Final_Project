# VIDEO_NOTES.md — CS3560 Final Project

> Running log of design decisions, pattern locations, refactor notes, and prompts.
> Video: 1 recording, 2 labeled segments, each < 10 min, total ≤ 20 min.
> **Deadline: Fri 12/11/2026, 11:59 PM**

---

## 🎬 Video Script Checklist

### Part 1 — Restaurant Ordering (Monolith) — < 10 min
- [ ] Intro: context, problem, main use cases
- [ ] Architecture + UML walkthrough
- [ ] Live demo of running app
- [ ] Design patterns (8): name → code location → why it fits
- [ ] Request → response walkthrough of final code
- [ ] Refactoring: before → after → benefit
- [ ] Key LLM prompts used
- [ ] Run unit + acceptance tests

### Part 2 — Survival Trivia (Distributed) — < 10 min
- [ ] Intro + why distributed architecture
- [ ] Service boundaries + data ownership
- [ ] Message flow through RabbitMQ (show dashboard)
- [ ] Public API (Open Trivia DB) + own REST API demo
- [ ] Design patterns (8): name → code location → why it fits
- [ ] Refactoring: before → after → benefit
- [ ] Run unit + acceptance tests

---

## 🧭 Project-Wide Decisions
| # | Decision | Reason |
|---|----------|--------|
| 1 | Single repo with `/monolith` and `/distributed` | Simpler submission, one GitHub link |
| 2 | Java + JUnit 5 + Maven | Course standard; consistent tooling across both parts |
| 3 | Workflow: local setup + LLM-generated code in chat via TDD | Developer understands every piece; real incremental commits; LLM verifies tests pass before handing code over |
| 4 | Keep design minimal | Deliver all requirements within the timeline (12/08 → 12/11) |
| 5 | Only GoF patterns covered in class; nothing beyond the project instructions | Stay within course scope; every pattern is easy to justify |
| 6 | Target Java 21 (LTS), developed on JDK 26 | See "Why Java 21" below |

### 🎤 Talking Point: Why Java 21 (not 26)
- `maven.compiler.release=21` sets who can **run** the code; I still build with JDK 26
- **LTS:** 21 gets years of support; 26 is short-term (~6 months)
- **Compatibility:** code compiled for 26 crashes on a Java 21 machine (`UnsupportedClassVersionError`); compiled for 21, it runs on 21, 25, and 26
- **Libraries:** Spring Boot + Maven plugins are best tested on LTS versions
- **Nothing lost:** no Java 22–26 features needed
- *Analogy:* saving a Word file in a compatible format — newest Word, but anyone can open it

### Repo Layout
```
cs3560-final/
├── VIDEO_NOTES.md
├── README.md
├── monolith/        ← Maven, plain Java console app, JUnit 5
└── distributed/     ← game-service, scoring-service, docker-compose.yml (RabbitMQ)
```

---

## Part 1 — Restaurant Ordering (Monolith)

### Design Decisions
| # | Decision | Reason |
|---|----------|--------|
| 1 | Console app (no framework) | Minimal setup; patterns stay visible without framework magic |
| 2 | Roles: Customer + Kitchen only | Covers all use cases while keeping scope small |
| 3 | Pay before serving (pay → place order) | Counter-service style; kitchen only receives paid orders |
| 4 | Menu: 2 items per category (6 total) | Enough to demo every pattern without extra data |
| 5 | In-memory data, no database | Keeps the monolith minimal; persistence isn't required by the spec |
| 6 | Maven: `edu.cpp.cs3560:restaurant-ordering`, Java 21, JUnit 5 | Matches course tooling |
| 7 | Memento (not Command) for undo | See "Why Memento over Command" below |
| 8 | Package `restaurant` with one sub-package per feature (`restaurant.menu`, …) | Short and readable; sub-packages group classes by feature so each pattern is easy to find. Folders mirror packages (Java rule) |
| 9 | TDD red step = compiling stubs that return dummy values (`""`, `0.0`, `null`, empty list, `this`) | Tests compile and fail on wrong values, then the implementation turns them green |
| 10 | Cash payment takes the amount tendered and returns change; not enough cash is rejected | Gives the two strategies genuinely different behavior (otherwise Strategy would just be two print statements) |
| 11 | A built `Order` starts as **Placed** | `OrderBuilder` is the draft; an `Order` only exists once it's paid and placed, so no extra "New" status is needed (spec lists Placed → Preparing → Ready → Served only) |
| 12 | State classes are package-private in `restaurant.order` | Only `Order` can change its state (`setState` is package-private); outside code uses `startPreparing()` / `markReady()` / `serve()` |
| 13 | UC4's Observer = kitchen receives orders via `OrderCounter` (from UC3); no new observer | Keeps scope to the spec |
| 14 | Facade exposes `payByCash(amount)` / `payByCard()` instead of taking a `PaymentStrategy` | Console never needs to know the payment classes — that's the point of a Facade |
| 15 | Snapshot is saved only after an add/remove succeeds | A failed action (unknown item, bad index) doesn't leave an empty undo step |
| 16 | Placed orders are numbered from 1 (position in the kitchen's list); after paying, a fresh order + history start | Simple way for the kitchen/customer to pick an order in the console; next customer starts clean |
| 17 | Console `Main` only reads input and calls the Facade; errors are caught and printed | All logic is in tested classes, so `Main` needs no unit tests; bad input never crashes the demo |
| 18 | Runnable JAR via `maven-jar-plugin` (`mainClass = restaurant.Main`) | Meets the "one deployable app (runnable JAR)" requirement: `java -jar target/restaurant-ordering-1.0-SNAPSHOT.jar` |
| 19 | Add-ons depend on category: Extra Cheese → entrées; Large Size → entrées + drinks; desserts → none | Bug found while testing the console ("Soda + Extra Cheese" was possible). Each item knows its own add-ons (`getAvailableAddOns()`, polymorphism, no `instanceof`); the Facade rejects invalid combos. Large Size kept on entrées so add-on stacking (Decorator) is still demoable |
| 20 | Dropped refactor R5 (preview cart without building an `Order`) | On review it would duplicate the total calculation in `OrderBuilder` — trading one smell for another |
| 21 | Kept `double` for money (not `BigDecimal`) | Correct for real apps, but a change across every class; out of scope. Rounding handled with `%.2f` |

### 🎤 Talking Point: Why Memento over Command
- **Memento** = save/restore a snapshot of state; **Command** = wrap an action as an object (with `execute()` + `undo()`)
- Command extends better *if* we needed redo, action logging, or many action types
- For a counter-service order, customers just remove items or start over before placing it → no redo or log needed (YAGNI)
- The order state is small (a short item list), so snapshots are cheap
- Memento = less code: undo works for any change without writing per-action undo logic

### Project Context
A small counter-service restaurant needs a simple console system. Customers build, pay for, and place an order; the kitchen updates its status until it's served.

### Requirements
**Functional**
1. View the menu (entrées, drinks, desserts)
2. Add items to an order, with optional add-ons (extra cheese, large size)
3. Remove an item / undo the last action
4. View order summary + total
5. Pay by cash or card, then place the order
6. Kitchen is notified when an order is placed
7. Kitchen moves the order through Placed → Preparing → Ready → Served
8. Invalid status changes are rejected (e.g. Served → Preparing)

**Non-functional**
- One deployable app (runnable JAR), console UI
- In-memory data
- Unit tests + acceptance tests (JUnit 5)

### Use Cases
| # | Use Case | Actor | Pattern(s) |
|---|----------|-------|------------|
| UC1 | View menu | Customer | Factory Method |
| UC2 | Build order (add / customize / remove / undo) | Customer | Builder, Decorator, Memento |
| UC3 | Pay and place order | Customer | Strategy, Observer |
| UC4 | Update order status | Kitchen | State, Observer |
| UC5 | View order status | Customer | State |
| — | All requests go through one entry point | — | Facade |

**Acceptance tests:** one JUnit 5 test class per use case, written given/when/then (no extra tools like Cucumber).

### Design Patterns (planned — fill in class/file once coded)
| Pattern | Type | Where | Class / File | Why it fits |
|---------|------|-------|--------------|-------------|
| Factory Method | Creational | Create menu items (entrée / drink / dessert) | `menu/MenuItemFactory` (creator; shared `createItem()`, abstract factory method `newItem()`) → `EntreeFactory`, `DrinkFactory`, `DessertFactory` (concrete creators) → `Entree`, `Drink`, `Dessert` (products) | `Menu` only talks to the abstract `MenuItemFactory`; each subclass decides which concrete item to create. Adding a new category = one new factory, no changes to `Menu` (Open/Closed) |
| Builder | Creational | Build an `Order` step by step | `order/OrderBuilder` → builds `order/Order` | Order is assembled one item at a time (add/remove) before it's final; `build()` hands back a finished, read-only `Order` |
| Decorator | Structural | Add-ons (extra cheese, large size) wrapping a menu item | `addon/AddOnDecorator` → `ExtraCheese`, `LargeSize` (wrap any `MenuItem`) | Add-ons stack in any combination (Burger + Extra Cheese + Large Size) without a subclass for every combo; each wrapper adds to name + price |
| Facade | Structural | `RestaurantFacade` — single entry point for the console | `restaurant/RestaurantFacade` (wires `Menu`, `OrderBuilder`, `OrderHistory`, `OrderCounter`, `Kitchen`, payments, add-ons) | Console only calls simple methods (`addItem`, `undo`, `payByCard`, `serve`…) and never touches the 20+ classes behind them; also the one place that saves Memento snapshots automatically |
| State | Behavioral | Order status: Placed → Preparing → Ready → Served | Context `order/Order` (`startPreparing`/`markReady`/`serve`), State `order/OrderState`, `BaseOrderState` (default: reject), `PlacedState`, `PreparingState`, `ReadyState`, `ServedState` | No if/else or switch on status; each state only allows its one valid move and moves the order on. Invalid moves (e.g. Served → Preparing) throw automatically from `BaseOrderState` |
| Strategy | Behavioral | Payment (cash / card) | `payment/PaymentStrategy` → `CashPayment`, `CardPayment`; context = `order/OrderCounter.placeOrder()` | Counter doesn't care how the customer pays; each payment type has its own rule (cash checks the amount + gives change, card just charges). New payment type = new class, no counter changes |
| Observer | Behavioral | Kitchen notified of new orders | Subject `order/OrderCounter` (`addObserver`/`removeObserver`), Observer `order/OrderObserver`, Concrete observer `kitchen/Kitchen` | Counter doesn't depend on the kitchen directly; any number of listeners can subscribe. Observers are only notified after payment succeeds |
| Memento | Behavioral | Save a snapshot of the order before each change; undo restores the last snapshot | Originator `order/OrderBuilder` (`save()`/`restore()`), Memento `order/OrderMemento`, Caretaker `order/OrderHistory` | Undo just restores the last snapshot; `OrderMemento.getItems()` is package-private so only `OrderBuilder` can read it (encapsulation kept) |

### Refactoring Notes
| # | Before | After | Benefit |
|---|--------|-------|---------|
| R1 | `GameFacade.submitAnswer()` mixed game logic with 9 lines of message building | Message building extracted to `toAnswerEvent(game, question, correct)` | `submitAnswer` reads as 3 steps (check → publish → return) — Clean Code Ch. 3 (small functions, do one thing) |
| R2 | `GameController` held both the routes and the HTTP error mapping | Error mapping moved to `web/ApiExceptionHandler` (`@RestControllerAdvice`) | Controller only translates routes to Facade calls; error rules live in one place — Single Responsibility (Clean Code Ch. 10) |
| R3 | `ClassicScoring` used a `switch` with bare numbers 1/2/3 | Named `POINTS_BY_DIFFICULTY` map | Points table is visible at a glance and changed in one place — Clean Code G25 (named constants instead of magic numbers) |

**Considered but kept**
- Each service has its own copy of the answer message (no shared library) — on purpose: services stay independent and only share the JSON format
- Scoring mode names (`classic`/`streak`) appear in both services — game-service validates input, scoring-service owns the scoring rules
- In-memory storage (no database) — out of scope for the spec

### Message Flow
1. Player → `POST /games/{id}/answers` → `GameController` → `GameFacade.submitAnswer()`
2. `Game` (State) checks the answer, updates lives/streak, maybe → GameOver
3. Facade builds `AnswerSubmittedEvent` (Builder) → `RabbitAnswerPublisher` sends JSON to fanout exchange `trivia.answers`
4. RabbitMQ copies it to queue `scoring.answers`
5. `AnswerListener` (scoring-service, `@RabbitListener`) receives it → `AnswerScoringHandler.handle()` (Template Method: validate → process)
6. `ClassicScoring` / `StreakScoring` (Strategy) computes points → `Scoreboard.addPoints()`
7. Anyone → `GET /scores` → `ScoreController` → leaderboard, highest points first

---

## 🤖 Prompts Used
> Exact wording of each prompt given to the LLM (Claude).

| # | Date | Prompt | Outcome |
|---|------|--------|---------|
| 1 | 12/08 | Good afternoon, this week I will be working on the Final Project for this class. We will come up with two different applications, one for monolith application and one for the distributed application. This means that the application idea must be different. I will provide you the project instruction in a PDF file. Let me know once you've fully understood the project and its requirements. *(+ project PDF)* | Requirements summary for both parts |
| 2 | 12/08 | The language is Java with JUnit 5 (Maven); I'm not sure which broker I should use, RabbitMQ or Kafka; I'd like you to suggest a few app ideas that can be completed by the end of 12/11 11:59PM. Today is 12/08. | Recommended RabbitMQ; app ideas + timeline |
| 3 | 12/08 | Before getting started, make sure that we document down the key ideas or actions to talk about in the video. Also, let's do something else other than Weather Alerts because that was what my professor uses for his demo. Please specify which ones are suggested for Monolith and which ones are suggested for Distributed application. Please suggest some other application ideas well. | Video notes structure; monolith vs distributed idea lists |
| 4 | 12/08 | Looks good. Let's go with Restaurant Ordering and Group Expense Splitter. I'll store the logs (design decisions, pattern locations, refactor notes, prompts used, and other things) in `VIDEO_NOTES.md` for now. Make sure you help me update it along the way. | Created VIDEO_NOTES.md template |
| 5 | 12/08 | I'll keep everything in one repo, with `/monolith` and `/distributed` folder. Keep the design minimal and simple while delivering all the requirements. I'm not sure if I'm setting up the project on my machine and uses LLM to facilitate the project or have LLM do everything based on my prompts. | Compared workflows; recommended local setup + LLM code in chat |
| 6 | 12/08 | I'll definitely go with Option A. The Java version on my machine is currently 26 I believe. Per the `VIDEO_NOTES.md`, can you please make an output file here and update it as we go? | VIDEO_NOTES.md maintained as a file; target Java 21 |
| 7 | 12/08 | Can you think of another project for distributed application that is more unique since I feel like Expense Splitter can be on my classmates' final project ideas? Make sure the ideas can be completed by the end of Friday 12/09 11:59pm | Trivia Tournament, Internship Tracker, Vocab Builder ideas (APIs verified) |
| 8 | 12/08 | Make sure the patterns are what we've learned and please do not add anything beyond what's in the project instruction or not in the class lessons | GoF-only patterns, extra features dropped, 2 services |
| 9 | 12/08 | Yes, those patterns were all covered in the class. I'd go with Spring Boot since I want to learn something new as well. Deadline is Fri 12/11. | Trivia Tournament + Spring Boot locked in |
| 10 | 12/08 | The GitHub repo for this project is the following: https://github.com/gummiebearz/CS_3560-Final_Project | Repo checked; Part 1 requirements + use cases drafted |
| 11 | 12/09 | I'll do pay before serving. I think 2 items per category is good enough. I'll set up the Maven project in `/monolith` now with JetBrains | Requirements approved; pom.xml + IntelliJ setup |
| 12 | 12/09 | Can you explain why we use Java 21 vs Java 26? | LTS + compatibility explanation |
| 13 | 12/09 | Perfect. Please mark that explanation down so I can talk about it in the video. Keep it short and concise and we'll move forward with Java 21. | Added Java 21 talking point |
| 14 | 12/09 | Which line should I change to use Java 21? *(+ pasted pom.xml)* | `maven.compiler.release=21`; pom cleanups suggested |
| 15 | 12/09 | Perfect. Now per instruction, let me know what I need to do for the next step. | TDD step 1 (UC1 menu, Factory Method) |
| 16 | 12/09 | This is the markdown file I have for the monolith application *(+ pasted README section)* | Flagged Memento/Command/Strategy mismatch + table fix |
| 17 | 12/09 | I believe the use case for memento is to save and store snapshot while command does something different right? So I think Memento makes more sense in removing/undoing | Switched undo to Memento |
| 18 | 12/09 | What's the difference if I'm using Command instead? Are you just pushing new item onto the queue and then pop it off? | Command vs Memento explained (stack of actions vs snapshots) |
| 19 | 12/09 | If we're designing a future-proof application, which one is the more suitable here and better for extension? | Command extends better (redo/logging/new actions) |
| 20 | 12/09 | I think for this counter service there is no need to redo or log, since the customer usually removes the item from the order before they place it, or start over again. | Kept Memento (YAGNI); talking point added |
| 21 | 12/09 | Help me fix the markdown table first. It's not showing properly | Fixed README table + typos |
| 22 | 12/09 | Perfect. Let's get start with the empty stub classes and the red tests first. Please do not add anything beyond the specs or what we've agreed on. Also explain why we have nested packages in side the src/main/java. Can you please make the package name more compact and concise? | Package `restaurant.*`; UC1 stubs + 14 red tests |
| 23 | 12/09 | Perfect. Each each step of TDD, make sure you check the repo again to make sure everything is correct: https://github.com/gummiebearz/CS_3560-Final_Project Once you're done, move onto the green implementation. | Repo verified; UC1 green (14 pass) |
| 24 | 12/09 | I'll revise the README.md and other files later. Right now I just wanted to focus on the monolith application. Moving forward when writing tests, can you please return a dummy value instead of throwing an error. I'd prefer to keep it that way. I've already pushed the commits to github so please check them before moving onto the 2nd step. | Dummy-value stubs; UC2 red (Builder + Decorator + Memento) |
| 25 | 12/09 | Please check the repo and move onto the next green step | UC2 green (31 pass) |
| 26 | 12/09 | I've pushed the commits to the repo. Please check and then move onto to step 3 | UC3 red (Strategy + Observer) |
| 27 | 12/09 | Check my commits and move on to the next step | UC3 green (42 pass) |
| 28 | 12/09 | Please check my commits and move onto to step 5 | UC4/UC5 red (State) |
| 29 | 12/09 | Please check the commits and move onto to the next step | UC4/UC5 green (63 pass) |
| 30 | 12/09 | I've pushed the commits. Please check and move onto the last step | Facade red |
| 31 | 12/09 | I've pushed the commit. Please check and move on | Facade green (78 pass) |
| 32 | 12/09 | Give me the console Main and we're finished right? | Console Main + runnable JAR; listed remaining Part 1 work |
| 33 | 12/09 | Of course. Let's go for it. Make sure for each of the step you mark down the prompt that I used as well. | Prompts log rewritten with exact wording; refactor candidates listed for review |
| 34 | 12/09 | Also, why when adding a soda it prompts for add-ons? | Explained: add-ons wrap any MenuItem and nothing restricts them; proposed category-based add-ons for review |
| 35 | 12/09 | I'd go with option B. How do I fix it? | Category-based add-ons — red step (7 new failing tests) |
| 36 | 12/09 | I've pushed the code to GitHub. Let me know what to do next. | Repo verified (78 pass / 7 fail); category add-ons green (85 pass) + console only prompts for available add-ons |
| 37 | 12/09 | Let's work on the refactor and then the UML using `plantUML` | Refactors R1, R3, R4 (behavior unchanged, 85 tests green); R5 dropped; R2 next with TDD |
| 38 | 12/10 | Check and send me R2 | Repo verified (R1/R3/R4, 85 pass); R2 red — `Menu.findItem()` (2 new failing tests) |
| 39 | 12/10 | I've pushed the commits. Please check and provide the green step | Repo verified (85 pass / 2 fail); R2 green — Facade uses `Menu.findItem()` (87 pass) |
| 40 | 12/10 | Since I have work all day tomorrow, I may have a couple of hours to do the remaining tasks. Should I get started on part 2 first before working on the PlantUML for part 1. Please also let me know if I needed to do PlantUML for part 2. | Recommended Part 2 first; Part 1 PlantUML prepared ready-to-paste; Part 2 needs a component + sequence diagram |
| 41 | 12/10 | Of course. Please go ahead and work on the PlantUML for part 1, based on the entire codebase for `monolith` that we just finished (https://github.com/gummiebearz/CS_3560-Final_Project). Use the exact funtion name, member variables, and so on and do not add anything else beyond the specs. Please work on that on the side while helping me with part 2 (distributed application) since I will work on it a little bit right now. | Part 2 setup (2 Spring Boot services + RabbitMQ compose); Part 1 class + use case PlantUML from the actual code (rendered to check) |
| 42 | 12/10 | Perfect. I also need to make sure that part 2 is also written using TDD approach? The `pom.xml` files in part 2 you provided earlier did not specify JUnit, but only SpringBoot so I'm just making sure. | Confirmed TDD for Part 2; JUnit 5 comes with `spring-boot-starter-test` (version managed by the Spring Boot parent) |
| 43 | 12/11 | I've pushed the new commits. Can you please check and make sure that I did not miss anything? Also to confirm that we're writing Trivia Game for part 2 as distributed application? Explain briefly what that app does, make sure to create features just enough for the specs and do not add anything beyond what is required. | Setup verified; Part 2 scope confirmed: 4 game endpoints + 1 scores endpoint, 1 player per game, 3 questions |
| 44 | 12/11 | I ran `docker compose up -d` and started both applications and everything is running smooth. Can you please send me the first chunk as we discussed? Once we're done, I will need to pause the container so that it will not take my my memory. | Chunk 1 (game-service logic: Factory Method, Adapter, State): 26 tests, red then green, sent as zips |
| 45 | 12/11 | I'll add the chunk red first then push a commit. I need a commit  message for that. Do I just unzip the file and copy paste in the project? | Unzip/merge steps + red commit message |
| 46 | 12/11 | What could have been wrong? *(+ screenshot of IntelliJ project tree)* | Extra `src/java/trivia/game` copy outside Maven's source folders; delete it, keep `src/main/java` + `src/test/java` |
| 47 | 12/11 | I've pushed red and green steps as two separate commits. Please check them before moving onto the next step. | Repo verified (chunk 1, 26 pass); chunk 2 — Builder, Facade, publisher + Spring layer |
| 48 | 12/11 | Just a quick question, with the current project set up, do you think that I can finish the rest of the project on GitHub Codespace? I will do the recording on Intellij since I'm currently away from my computer so I'm just wondering if I can finish the rest of code on Codespaces. The Java version on Codespaces is 25 | Yes: Java 25 builds the Java 21 target; Maven + Docker (RabbitMQ) work in Codespaces; ports forwarded |
| 49 | 12/11 | I think my teammate also got the same idea for part 2. I guess we can use the same API but make it different from my friend's: https://github.com/Hugo-Mathus/QuizApplication | Compared both designs (large overlap); proposed ways to differentiate while keeping Open Trivia DB |
| 50 | 12/11 | Let's go with option A. Make sure chunk 1 is also compatible with this change. If there is anything, let me know right now so I can go ahead and make changes to chunk 1 before applying chunk 2. | Chunk 1b (survival State changes: lives, streak, scoring mode, GameOverState) — red + green |
| 51 | 12/11 | I've implemented the changes in chunk 1b, can you please check the repo before I implement the green tests for chunk 1? | Chunk 1b red verified (21 pass / 8 fail); chunk 2 redone for Survival (mode, streak, lives; 10 questions) |
| 52 | 12/11 | Can you please double check red for chunk 2 before I implement green for chunk 2? | Chunk 1b green + chunk 2 red verified (29 pass / 13 fail) |
| 53 | 12/11 | I've pushed both red and green implementation for chunk 2. Can you verify and double check for me? Also make sure to point out any redundant files or files that need to be deleteed. | Chunk 2 green verified (42 pass) except misspelled `RabitAnswerPublisher.java` file name (compile error); IDE `.idea/` folders tracked — root .gitignore + cleanup commands |
| 54 | 12/11 | Please double check the newest commits again. Once everything is clean, let's work on chunk 3! | Cleanup verified; chunk 3 (scoring-service: Strategy, Template Method, listener, leaderboard) — 11 tests red then green |
| 55 | 12/11 | Can you double check my commit for red tests for chunk 3 before I implement the green tests? | Red files landed in game-service (wrong service) and `MessageHandler.java` was empty; gave commands to move them to scoring-service |
| 55 | 12/11 | Can you double check my commit for red tests for chunk 3 before I implement the green tests please? | Red files were committed under game-service, then deleted, but never added to scoring-service (and `MessageHandler.java` was empty); steps to re-apply and commit |
| 56 | 12/11 | Also to make sure for part 2 we do have a UI? | Spec doesn't require a UI (only demonstrating the running system); suggested demo via an IntelliJ `.http` file + RabbitMQ dashboard, optional small HTML page |
| 57 | 12/11 | Please remind me after we're done with the logic code. | Will bring up the `.http` demo file once chunk 3 green is verified |
| 57 | 12/11 | Please remind me after we're done with the logic code. Now I will work on chunk 3 green. | Will remind about the `.http` demo file after the logic; red fix not on GitHub yet — commit red before green |
| 58 | 12/11 | Can you double check the commit(s) for red tests and implementation for chunk 3? | No new commits on GitHub yet (latest is still `ee47e1c`) — likely not pushed; push steps given |
| 58 | 12/11 | Can you double check the commit(s) for red tests and implementation for chunk 3? Make sure that I have put everything in the correct file/ folder. | Red files now in scoring-service ✅, but `MessageHandler.java` is empty (compile error); green not pushed yet |
| 59 | 12/11 | I've pushed the green commits to Github. Please double check. | Chunk 3 red fix + green verified (11 pass); all Part 2 logic done; reminded about the `.http` demo file |
| 60 | 12/11 | When I ran command `docker compose start`, Codespaces said that I have no container for `rabbitmq` to start. | `start` only restarts an existing container; first run in Codespaces needs `docker compose up -d` |
| 61 | 12/11 | What do I do with these ports? *(+ screenshot of Codespaces Ports tab: 5672, 15672)* | 5672 = app connection (nothing to do); 15672 = open dashboard in browser; keep both Private; 8080/8081 appear when apps start |
| 61 | 12/11 | What do I do with these ports and how do I start the app and open the dashboard? *(+ screenshot of Codespaces Ports tab)* | 5672 = app connection (nothing to do), 15672 = dashboard (globe icon); run each service with `mvn spring-boot:run` in its own terminal; test with curl |
| 62 | 12/11 | I'd rather have a UI than a `demo.http` since working in the terminal is too messy to explain in the video | Static HTML page served by game-service (create/start game, answer buttons, lives/streak, leaderboard) + `@CrossOrigin` on `GET /scores`; tested against a mock API in a headless browser |
| 63 | 12/11 | Perfect. Do I need to restart the container to restart the application? | No — RabbitMQ container keeps running; only restart the changed apps (Ctrl+C, `mvn spring-boot:run`) |
| 64 | 12/11 | The score could not load after I started the game and selected the correct answer for the first question *(+ screenshot)* | Game + Open Trivia DB work; "Failed to fetch" = browser blocked the call to port 8081 (private Codespaces port or scoring-service not restarted with @CrossOrigin); steps to check |
| 65 | 12/11 | *(screenshot of Ports tab: 5672, 8080 public, 15672 — no 8081)* | Port 8081 missing → scoring-service isn't running (or crashed at startup); start it, check terminal, add port 8081 manually if needed, set Public |
| 66 | 12/11 | Even so it did not load the score *(+ screenshots: port 8081 added manually with no running process; UI still "Failed to fetch")* | 8081 has no process behind it → scoring-service not running; asked for its terminal output + curl check |
| 66 | 12/11 | Even so it did not load the score. Please also double check my Github for the final implementation as well. *(+ screenshots)* | Found it: `ScoreController` is missing `import ...CrossOrigin;` so scoring-service doesn't compile/start (8081 has no process); everything else on GitHub matches |
| 67 | 12/11 | Please provide the refactor review all at once, simple and concise | Part 2 refactors R1–R3 (behavior unchanged: 42 + 11 tests green) in one zip |
| 68 | 12/11 | I'm working on my laptop again. Should I run git pull to get all updates and changes? | Yes — commit/push from Codespaces first, then `git pull` on the laptop; Maven reload in IntelliJ |
| 68 | 12/11 | I'm working on my laptop again. Should I run git pull --rebase to get all updates and changes? | Yes after checking `git status` (stash local changes); warned that pulling the IDE-cleanup commit deletes local .idea folders (IntelliJ recreates them) |
| 69 | 12/11 | I've pushed the refactor commits. Please check | Part 2 refactor verified (42 + 11 pass); prepared Part 2 diagrams + full README |
