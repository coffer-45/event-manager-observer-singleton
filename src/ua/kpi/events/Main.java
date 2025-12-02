package ua.kpi.events;

public class Main {
    public static void main(String[] args) {
        // створюємо підписників
        LoggingModule loggingModule = new LoggingModule();
        UserInterfaceModule uiModule = new UserInterfaceModule();

        // модуль авторизації – генератор подій
        AuthModule authModule = new AuthModule();

        authModule.login("andrew");
        System.out.println("----------");
        authModule.accessDenied("andrew");
        System.out.println("----------");
        authModule.logout("andrew");
    }
}
