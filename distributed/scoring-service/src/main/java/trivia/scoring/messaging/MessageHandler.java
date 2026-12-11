package trivia.scoring.messaging;

/**
 * Template Method: handle() fixes the steps (validate, then process);
 * subclasses fill in what "valid" and "process" mean.
 */
public abstract class MessageHandler<T> {

    public final boolean handle(T message) {
        if (message == null || !isValid(message)) {
            return false;
        }
        process(message);
        return true;
    }

    protected abstract boolean isValid(T message);

    protected abstract void process(T message);
}
