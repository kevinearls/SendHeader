package dev.kearls.sendheader;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
public class MainController {
    private final Logger logger = LoggerFactory.getLogger(MainController.class);

    @GetMapping("/greeting")
    public String greetingForm(Model model) {
        logger.info(">>>>> In Greeting Form");
        model.addAttribute("greeting", new Greeting());
        return "greeting";
    }

    @PostMapping("/greeting")
    public String greetingSubmit(@ModelAttribute Greeting greeting,
                                 @RequestHeader(value="X-Travle-user-uuid", required = false, defaultValue = "") String authToken,
                                 Model model) {
        logger.info(">>>>> In Greeting Submit");
        logger.info("AuthToken: "  + authToken);

        model.addAttribute("greeting", greeting);
        return "result";
    }
}
