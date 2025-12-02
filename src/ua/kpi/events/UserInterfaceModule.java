package ua.kpi.events;

public class UserInterfaceModule implements EventListener {

    public UserInterfaceModule() {
        EventManager.getInstance().subscribe(this);
    }

    @Override
    public void onEvent(Event event) {
        switch (event.getType()) {
            case USER_LOGIN -> System.out.println(
                    "UserInterface: Ласкаво просимо! " + event.getMessage()
            );
            case USER_LOGOUT -> System.out.println(
                    "UserInterface: До побачення! " + event.getMessage()
            );
            case ACCESS_ERROR -> System.out.println(
                    "UserInterface: Відмова в доступі! " + event.getMessage()
            );
        }
    }
}
