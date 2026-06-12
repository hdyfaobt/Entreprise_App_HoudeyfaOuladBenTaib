package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.controller;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.dto.ContactForm;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.service.MailService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactController {

    private final MailService mailService;

    public ContactController(MailService mailService) {
        this.mailService = mailService;
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("contactForm", new ContactForm());
        return "contact";
    }

    @PostMapping("/contact")
    public String sendMessage(@Valid @ModelAttribute("contactForm") ContactForm contactForm,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (bindingResult.hasErrors()) {
            return "contact";
        }
        try {
            mailService.sendContactMessage(contactForm);
            redirectAttributes.addFlashAttribute("success",
                    "Je bericht werd verzonden. We nemen zo snel mogelijk contact op.");
        } catch (Exception e) {
            model.addAttribute("error",
                    "Het bericht kon niet worden verzonden. Probeer het later opnieuw.");
            return "contact";
        }
        return "redirect:/contact";
    }
}
