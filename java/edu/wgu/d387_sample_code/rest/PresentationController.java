package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.i18n.TimeZoneConverter;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class PresentationController {

    @GetMapping("/presentation")
    public Map<String, String> getPresentation() {
        return Map.of("message", TimeZoneConverter.getPresentationMessage());
    }
}
