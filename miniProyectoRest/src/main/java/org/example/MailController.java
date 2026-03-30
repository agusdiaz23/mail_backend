package logica;

import org.springframework.web.bind.annotation.*;
import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.errors.*;


@RestController
@RequestMapping("/mail")
public class MailController {

    private final MailService mailService;

    public MailController(MailService mailService) {
        this.mailService = mailService;
    }

    @GetMapping("/send")
    public String sendMail(@RequestParam String to, @RequestParam String subject, @RequestParam String message) {
        try {
            mailService.sendEmail(to, subject, message);
            return "Correo enviado a " + to;
        } catch (MailjetException e) {
            e.printStackTrace();
            return "Error enviando correo: " + e.getMessage();
        }
    }
}