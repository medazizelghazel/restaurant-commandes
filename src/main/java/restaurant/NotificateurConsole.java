package restaurant;

public class NotificateurConsole implements Notificateur {
    @Override public void notifier(String message) {
        System.out.println("[CUISINE/SALLE] " + message);
    }
}