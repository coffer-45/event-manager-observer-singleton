package ua.kpi.events;

public class AuthModule {

    private final EventManager eventManager = EventManager.getInstance();

    public void login(String username) {
        System.out.println("AuthModule: Користувач " + username + " авторизувався.");
        eventManager.publish(
                new Event(EventType.USER_LOGIN, "Користувач " + username + " авторизувався.")
        );
    }

    public void logout(String username) {
        System.out.println("AuthModule: Користувач " + username + " вийшов із системи.");
        eventManager.publish(
                new Event(EventType.USER_LOGOUT, "Користувач " + username + " вийшов із системи.")
        );
    }

    public void accessDenied(String username) {
        System.out.println("AuthModule: Помилка доступу для користувача " + username + ".");
        eventManager.publish(
                new Event(EventType.ACCESS_ERROR, "Помилка доступу для користувача " + username + ".")
        );
    }
}
