package util;

import java.util.Locale;
import java.util.ResourceBundle;

public class Localization {

    private static Locale locale = Locale.ENGLISH;

    private static ResourceBundle bundle =
            ResourceBundle.getBundle(
                    "location.messages", locale);

    public static void setLanguage(String language) {

        locale = Locale.forLanguageTag(language);

        bundle = ResourceBundle.getBundle(
                "location.messages", locale);
    }

    public static String get(String key) {
        return bundle.getString(key);
    }

    public static Locale getLocale() {
        return locale;
    }
}