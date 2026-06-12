package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.service;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.dto.ContactForm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * Sends contact messages to the administrators.
 * Configured for Mailtrap (sandbox SMTP) in application.properties.
 */
@Service
public class MailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.admin}")
    private String adminAddress;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactMessage(ContactForm form) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(adminAddress);
        message.setFrom(adminAddress);
        message.setReplyTo(form.getEmail());
        message.setSubject("[Contactformulier] " + form.getSubject());
        message.setText("Bericht van: " + form.getName() + " <" + form.getEmail() + ">\n\n"
                + form.getMessage());
        mailSender.send(message);
    }
}
