package edu.wgu.d387_sample_code.i18n;

import java.util.Locale;
import java.util.ResourceBundle;

public class WelcomeMessage implements Runnable {
    private final Locale locale;
    private volatile String message;

    public WelcomeMessage(Locale locale) {
        this.locale = locale;
    }

    @Override
    public void run() {
        ResourceBundle bundle = ResourceBundle.getBundle("welcome", locale);
        message = bundle.getString("welcome.message");
        System.out.println(message);
    }

    public String getMessage() {
        return message;
    }

}
