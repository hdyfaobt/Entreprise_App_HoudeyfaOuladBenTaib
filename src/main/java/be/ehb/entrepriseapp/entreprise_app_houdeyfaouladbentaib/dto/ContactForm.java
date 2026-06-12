package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Form object for the contact page.
 */
public class ContactForm {

    @NotBlank(message = "Naam is verplicht")
    private String name;

    @NotBlank(message = "E-mailadres is verplicht")
    @Email(message = "Geef een geldig e-mailadres op")
    private String email;

    @NotBlank(message = "Onderwerp is verplicht")
    private String subject;

    @NotBlank(message = "Bericht is verplicht")
    private String message;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
