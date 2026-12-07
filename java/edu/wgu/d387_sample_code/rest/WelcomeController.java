package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.i18n.WelcomeMessage;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

@RestController
@CrossOrigin
public class WelcomeController {

    @GetMapping("welcome")
    public Map<String, String> getWelcome() throws InterruptedException {
        WelcomeMessage english = new WelcomeMessage(new Locale("en", "CA"));
        WelcomeMessage french = new WelcomeMessage(new Locale("fr", "CA"));

        Thread englishThread = new Thread(english);
        Thread frenchThread = new Thread(french);

        englishThread.start();
        frenchThread.start();
        englishThread.join();
        frenchThread.join();

        Map<String, String> messages = new LinkedHashMap<>();
        messages.put("english", english.getMessage());
        messages.put("french", french.getMessage());
        return messages;
    }
}
