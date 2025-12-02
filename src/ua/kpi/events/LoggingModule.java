package ua.kpi.events;

public class LoggingModule implements EventListener {

    public LoggingModule() {
        EventManager.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(Event event) {
        // Реально тут можна писати у файл, але для прикладу – консоль
        System.out.println("LoggingModule: [LOG] " +
                event.getType() + " - " + event.getMessage());
    }
}
