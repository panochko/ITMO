package language;

import java.util.ListResourceBundle;
import java.util.Locale;

public class LanguageBundle extends ListResourceBundle {

    public static final Locale RUSSIAN = new Locale.Builder()
            .setLanguage("ru")
            .setRegion("RU")
            .build();
    public static final Locale ICELANDIC = new Locale.Builder()
            .setLanguage("is")
            .setRegion("IS")
            .build();
    public static final Locale FRENCH = new Locale.Builder()
            .setLanguage("fr")
            .setRegion("FR")
            .build();
    public static final Locale SPANISH_SALVADOR = new Locale.Builder()
            .setLanguage("es")
            .setRegion("SV")
            .build();
    @Override
    protected Object[][] getContents() {
        return CONTENTS;
    }
    private static final Object[][] CONTENTS = {
            {"app.title", "Worker management"},
            {"login.title", "Authorization"},
            {"login.username", "User ISU:"},
            {"login.password", "Password:"},
            {"login.button", "Log in"},
            {"login.error", "Authorization error"},
            {"user.current", "Current user:"},
            {"table.title", "Workers list"},
            {"table.id", "ID"},
            {"table.name", "Name"},
            {"table.coordinates", "Coordinates"},
            {"table.salary", "Salary"},
            {"table.position", "Position"},
            {"table.status", "Status"},
            {"table.creationDate", "Creation date"},
            {"table.owner", "Owner"},
            {"visualization.title", "Visualization"},
            {"filter.placeholder", "Filter..."},
            {"button.add", "Add"},
            {"button.update", "Update"},
            {"button.delete", "Delete"},
            {"button.clear", "Clear"},
            {"button.refresh", "Refresh"},
            {"button.logout", "Log out"},
            {"command.add", "Add worker"},
            {"command.update", "Update worker"},
            {"command.delete", "Delete worker"},
            {"animation.add", "Adding"},
            {"animation.remove", "Removing"},
            {"animation.update", "Updating"}
    };
}