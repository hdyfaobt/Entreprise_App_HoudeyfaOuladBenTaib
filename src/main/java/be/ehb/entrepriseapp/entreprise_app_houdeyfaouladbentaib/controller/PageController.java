package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    /** About: general info about the NGO. */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
