package ua.kpi.events;

import java.util.ArrayList;
import java.util.List;

public class EventManager {

    private static final EventManager INSTANCE = new EventManager();

    private final List<EventListener> listeners = new ArrayList<>();

    private EventManager() {
    }

    public static EventManager getInstance() {
        return INSTANCE;
    }

    public void subscribe(EventListener listener) {
        listeners.add(listener);
    }

    public void unsubscribe(EventListener listener) {
        listeners.remove(listener);
    }

    public void publish(Event event) {
        // копія списку, щоб не зловити ConcurrentModificationException
        List<EventListener> snapshot = new ArrayList<>(listeners);
        for (EventListener listener : snapshot) {
            listener.onEvent(event);
        }
    }
}
